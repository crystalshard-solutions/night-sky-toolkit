package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;
import static java.lang.Math.abs;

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

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.crystalshard.tables.Coordinate;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.EquatorialCoordinate;
import com.crystalshard.tables.HorizonCoordinate;
import com.crystalshard.utils.Utility;
import android.widget.SeekBar;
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
    private float[] accelerometerValues = new float[3];
    private float[] magnetometerValues = new float[3];
    private float altitude;
    private float lastAlt = 0f;
    private float azimuth;
    private float lastAzi = 0f;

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
        } else {
            return;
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
            sensorManager.registerListener(this, magnetometerSensor, SensorManager.SENSOR_DELAY_NORMAL);
            sensorManager.registerListener(this, accelerometerSensor, SensorManager.SENSOR_DELAY_NORMAL);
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

    // A simple low-pass filter function
    private float[] lowPass(float[] input, float[] output) {
        if (output == null) return input;
        float alpha = 0.05f; // This value determines the amount of smoothing. Play with it (0.0 to 1.0)
        for (int i = 0; i < input.length; i++) {
            output[i] = output[i] + alpha * (input[i] - output[i]);
        }
        return output;
    }


    @Override
    public void onSensorChanged(float x, float y, float z) {}

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            // Apply low-pass filter to accelerometer data
            accelerometerValues = lowPass(event.values.clone(), accelerometerValues);
            Log.d("Accelerometer", "X: " + accelerometerValues[0] + ", Y: " + accelerometerValues[1]+ ", z: " + accelerometerValues[2]);

            if (accelerometerValues == null) return; // a null check to be safe

            float ax = accelerometerValues[0];
            float ay = accelerometerValues[1];
            float az = accelerometerValues[2];
            float pitch = (float) (Math.atan2(ax, Math.sqrt(ay*ay + az*az))*180/Math.PI);
            float density = requireContext().getResources().getDisplayMetrics().density;
            float p = 256f * density;
            if(az < 0){
                altitude = (90f - pitch);
            } else{
                altitude = (pitch - 90f);
            }

            // The 'abs(altitude - lastAlt)' check also helps smoothing the sensors.
            if(abs(altitude - lastAlt) >= 1) {
                lastAlt = altitude;
            }

            float cl = (-p*lastAlt)/(180f);
            int alt = (int) lastAlt;
            binding.crossAlt.setTranslationY((int) cl);
            binding.altitudetext.setText(alt + "º");

        } else if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            // Apply low-pass filter to magnetometer data
            magnetometerValues = lowPass(event.values.clone(), magnetometerValues);
        }
        if (accelerometerValues != null && magnetometerValues != null) {
            updateCompassTextView();
        }

        double latitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        double longitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        GregorianCalendar currentTime = new GregorianCalendar();
        Calendar utcDate = DateTime.getUTCTime(currentTime);
        HorizonCoordinate horCoord = new HorizonCoordinate();
        horCoord.altitude = altitude;
        horCoord.azimuth = azimuth;
        EquatorialCoordinate rade = Coordinate.convertHorToEqu(utcDate, longitude, latitude, horCoord);
        binding.rade.setText(rade.getRightAscensionHMS().getString(1) + ", " + rade.getDeclinationDMS().getString(1));
    }


    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    private void updateCompassTextView() {
        float[] rotationMatrix = new float[9];
        float[] orientationValues = new float[3];

        if (SensorManager.getRotationMatrix(rotationMatrix, null, accelerometerValues, magnetometerValues)) {
            SensorManager.getOrientation(rotationMatrix, orientationValues);
            azimuth = (float) Math.toDegrees(orientationValues[0]);
            if(altitude < 0){
                azimuth = (azimuth + 360f) % 360f;
            } else{
                azimuth = (azimuth + 360f + 180f) % 360f;
            }
            if(abs(azimuth - lastAzi) >= 1){
                lastAzi = azimuth;
            }
            // Change values here to make the compass point better
            float density = requireContext().getResources().getDisplayMetrics().density;
            if(lastAzi >= 10 && lastAzi < 190){
                binding.azimuthLeft.setX((-2*(lastAzi-10f)+128f)*density);
                if(lastAzi <= 100){
                    binding.azimuthRight.setX((-2*(lastAzi-10f)-232f)*density);
                } else{
                    binding.azimuthRight.setX((-2*(lastAzi-10f)+488f)*density);
                }
            } else if (lastAzi >= 190){
                binding.azimuthRight.setX((-2*(lastAzi-190f)+128f)*density);
                if(lastAzi <= 280){
                    binding.azimuthLeft.setX((-2*(lastAzi-190f)-232f)*density);
                } else{
                    binding.azimuthLeft.setX((-2*(lastAzi-190f)+488f)*density);
                }
            } else{
                binding.azimuthRight.setX((-2*lastAzi-212f)*density);
                binding.azimuthLeft.setX((-2*lastAzi+148f)*density);
            }
            binding.azimuthtext.setText((int) lastAzi + "º");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        cameraExecutor.shutdown();
        binding = null;
    }
}