package com.crystalshard.nightskytoolkit.ui.general;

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
import com.crystalshard.utils.Utility;
import android.widget.SeekBar;
import com.crystalshard.nightskytoolkit.databinding.FragmentClinometerCompassBinding;
import com.google.common.util.concurrent.ListenableFuture;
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
    private float lastZ = 0f;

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

    @Override
    public void onSensorChanged(float x, float y, float z) {}

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            float z = event.values[2];
            float g = 9.80665f;
            if (abs(z) > g){
                z = g;
            }
            if(abs(z - lastZ) > 0.1f){
                float density = requireContext().getResources().getDisplayMetrics().density;
                float p = 255f * density;
                float cl = (p*z)/(2*g);
                float alt = (-90f*z)/g;
                int altint = (int) (100*alt);
                alt = (float) altint / 100;
                binding.crossAlt.setTranslationY(cl);
                binding.altitudetext.setText(alt + "º");
                lastZ = z;
            }

            accelerometerValues = event.values.clone();
        } else if (event.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            magnetometerValues = event.values.clone();
        }

        if (accelerometerValues != null && magnetometerValues != null) {
            updateCompassTextView();
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {}

    private void updateCompassTextView() {
        float[] rotationMatrix = new float[9];
        float[] orientationValues = new float[3];

        if (SensorManager.getRotationMatrix(rotationMatrix, null, accelerometerValues, magnetometerValues)) {
            SensorManager.getOrientation(rotationMatrix, orientationValues);
            float azimuth = (float) Math.toDegrees(orientationValues[2]);
            azimuth = (azimuth + 180) % 360;
            //Log.d("orientationValues", ((int) Math.toDegrees(orientationValues[0])+180)%360 + " " + (int) (Math.toDegrees(orientationValues[1])+180)%360 + " " + (int) (Math.toDegrees(orientationValues[2])+180)%360);
            binding.crossAzi.setRotation(azimuth);
            binding.azimuthtext.setText(azimuth + "º");
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        cameraExecutor.shutdown();
        binding = null;
    }
}