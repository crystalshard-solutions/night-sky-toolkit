package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Preview;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;

import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;
import com.crystalshard.nightskytoolkit.databinding.FragmentClinometerCompassBinding;
import com.google.common.util.concurrent.ListenableFuture;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ClinometerCompassFragment extends Fragment implements Utility.SensorListener, SensorEventListener {

    public ClinometerCompassFragment() {}
    private FragmentClinometerCompassBinding binding;
    private ExecutorService cameraExecutor;
    private Camera camera;
    private float maxZoomRatio = 1f;
    private float minZoomRatio = 1f;
    private Utility.SensorHandler sensorHandler;
    private SensorManager sensorManager;
    private Sensor magnetometerSensor;
    private Sensor accelerometerSensor;

    // Matrizes para o Filtro Passa-Baixa
    private float[] accelerometerValues = null;
    private float[] magnetometerValues = null;

    private float altitude;
    private float azimuth;

    private long lastRadeUpdate = 0;
    private static final float ALPHA = 0.15f;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentClinometerCompassBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        sensorHandler = new Utility.SensorHandler(context, this);
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        magnetometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);
        accelerometerSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.zoomSeekBar.setProgress(0);
        cameraExecutor = Executors.newSingleThreadExecutor();
        setupZoomSeekBar();
        checkCameraPermission();
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            startCamera();
        }
    }

    private void setupZoomSeekBar() {
        binding.zoomSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (camera != null) {
                    float zoomRatio = minZoomRatio + (maxZoomRatio - minZoomRatio) * (progress / 100f);
                    camera.getCameraControl().setZoomRatio(zoomRatio);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void startCamera() {
        ListenableFuture<ProcessCameraProvider> cameraProviderFuture = ProcessCameraProvider.getInstance(requireContext());

        cameraProviderFuture.addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider = cameraProviderFuture.get();
                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(binding.previewView.getSurfaceProvider());
                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;
                cameraProvider.unbindAll();
                camera = cameraProvider.bindToLifecycle(this, cameraSelector, preview);

                ZoomState zoomState = camera.getCameraInfo().getZoomState().getValue();
                if (zoomState != null) {
                    maxZoomRatio = zoomState.getMaxZoomRatio();
                    minZoomRatio = zoomState.getMinZoomRatio();
                    binding.zoomSeekBar.setMax(100);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }, ContextCompat.getMainExecutor(requireContext()));
    }

    @Override
    public void onResume() {
        super.onResume();
        binding.zoomSeekBar.setProgress(0);
        sensorHandler.start();
        if (magnetometerSensor != null && accelerometerSensor != null) {
            // SENSOR_DELAY_UI poupa bateria e calibra a taxa de atualização com os quadros da tela
            sensorManager.registerListener(this, magnetometerSensor, SensorManager.SENSOR_DELAY_UI);
            sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        sensorHandler.stop();
        if (magnetometerSensor != null && accelerometerSensor != null) {
            sensorManager.unregisterListener(this, magnetometerSensor);
            sensorManager.unregisterListener(this, accelerometerSensor);
        }
    }

    // --- FILTRO PASSA-BAIXA (Cria a média móvel dos sensores) ---
    private float[] applyLowPassFilter(float[] input, float[] output) {
        if (output == null) return input.clone();
        for (int i = 0; i < input.length; i++) {
            output[i] = output[i] + ALPHA * (input[i] - output[i]);
        }
        return output;
    }

    @Override
    public void onSensorChanged(float x, float y, float z) {}

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            accelerometerValues = applyLowPassFilter(event.values, accelerometerValues);

            float x = accelerometerValues[0];
            float y = accelerometerValues[1];
            float z = accelerometerValues[2];

            float norm = (float) Math.sqrt(x*x + y*y + z*z);
            float zRatio = -z / norm;
            zRatio = Math.max(-1f, Math.min(1f, zRatio));

            altitude = (float) Math.toDegrees(Math.asin(zRatio));

            float density = requireContext().getResources().getDisplayMetrics().density;
            float p = 256f * density;

            float cl = (-p * altitude) / 180f;
            binding.crossAlt.setTranslationY(cl);

            binding.altitudetext.setText((int) altitude + "º");

        } else if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            magnetometerValues = applyLowPassFilter(event.values, magnetometerValues);
        }

        if (accelerometerValues != null && magnetometerValues != null) {
            updateCompassTextView();
        }

        long nowMillis = System.currentTimeMillis();
        if (nowMillis - lastRadeUpdate > 500) {
            lastRadeUpdate = nowMillis;

            double latitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
            double longitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

            GregorianCalendar currentTime = new GregorianCalendar();
            Calendar utcDate = DateTime.getUTCTime(currentTime);

            HorizonCoordinate horCoord = new HorizonCoordinate();
            horCoord.altitude = altitude;
            horCoord.azimuth = azimuth;

            EquatorialCoordinate rade = Coordinate.convertHorToEqu(utcDate, longitude, latitude, horCoord);

            String raStr = rade.getRightAscensionHMS().getString(1);
            String decStr = rade.getDeclinationDMS().getString(1);

            raStr = raStr.replaceAll("\\.\\d+s", "s");
            decStr = decStr.replaceAll("\\.\\d+''", "''");

            binding.rade.setText(raStr + ", " + decStr);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    private void updateCompassTextView() {
        float[] rotationMatrix = new float[9];

        if (SensorManager.getRotationMatrix(rotationMatrix, null, accelerometerValues, magnetometerValues)) {

            // CORREÇÃO DA SINGULARIDADE DE 45º
            // Usando o negativo no seno, o vetor flui da Câmera (-Z) para a Base (-Y),
            // garantindo que os vetores se somem em vez de se anularem.
            float altRad = (float) Math.toRadians(altitude);
            float vy = (float) -Math.sin(altRad);
            float vz = (float) -Math.cos(altRad);

            // Projeta esse vetor na malha magnética da terra
            float east  = rotationMatrix[1] * vy + rotationMatrix[2] * vz;
            float north = rotationMatrix[4] * vy + rotationMatrix[5] * vz;

            azimuth = (float) Math.toDegrees(Math.atan2(east, north));
            azimuth = (azimuth + 360f) % 360f;

            float density = requireContext().getResources().getDisplayMetrics().density;

            // Movimentação Fluida da Régua
            if (azimuth >= 10 && azimuth < 190) {
                binding.azimuthLeft.setX((-2 * (azimuth - 10f) + 128f) * density);
                if (azimuth <= 100) {
                    binding.azimuthRight.setX((-2 * (azimuth - 10f) - 232f) * density);
                } else {
                    binding.azimuthRight.setX((-2 * (azimuth - 10f) + 488f) * density);
                }
            } else if (azimuth >= 190) {
                binding.azimuthRight.setX((-2 * (azimuth - 190f) + 128f) * density);
                if (azimuth <= 280) {
                    binding.azimuthLeft.setX((-2 * (azimuth - 190f) - 232f) * density);
                } else {
                    binding.azimuthLeft.setX((-2 * (azimuth - 190f) + 488f) * density);
                }
            } else {
                binding.azimuthRight.setX((-2 * azimuth - 212f) * density);
                binding.azimuthLeft.setX((-2 * azimuth + 148f) * density);
            }

            binding.azimuthtext.setText((int) azimuth + "º");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        cameraExecutor.shutdown();
        binding = null;
    }
}