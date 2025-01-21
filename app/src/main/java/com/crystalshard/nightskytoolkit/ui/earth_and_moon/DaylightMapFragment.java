package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentDaylightMapBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.DaylightMap;
import com.crystalshard.utils.Utility;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class DaylightMapFragment extends Fragment implements SurfaceHolder.Callback {

    public DaylightMapFragment() {}
    private FragmentDaylightMapBinding binding;
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    Bitmap mapBitmap, moonBitmap, sunBitmap, locationBitmap;
    Calendar currentDate = new GregorianCalendar();
    Calendar utcDate;
    double latitude, longitude;



    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDaylightMapBinding.inflate(inflater, container, false);

        utcDate = DateTime.getUTCTime(currentDate);
        latitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawDaylightMapOnSurface);

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));

    }

    private final Runnable drawDaylightMapOnSurface = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
        }
    };

    private void updateDisplay(){
        if (!binding.drawingSurfaceView.getHolder().getSurface().isValid()) {
            drawingHandler.postDelayed(drawDaylightMapOnSurface, 200L);
            return;
        }
        Canvas canvas = binding.drawingSurfaceView.getHolder().lockCanvas();
        if (canvas == null) {
            Toast.makeText(requireActivity(), requireActivity().getResources().getString(R.string.unable_draw_on_canvas), Toast.LENGTH_LONG).show();
            return;
        } else{
            Log.d("Canvas", "Drawing...");
        }

        System.gc();
        try{
            mapBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.earthmap);
            moonBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.moonsmall);
            sunBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.sunsmall);
            locationBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.my_location);
        } catch (OutOfMemoryError e) {
            System.gc();
            try{
                mapBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.earthmap);
                moonBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.moonsmall);
                sunBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.sunsmall);
                locationBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.my_location);
            } catch (OutOfMemoryError e2){
                Log.e("OutOfMemoryError", "Out of memory error");
            }
        }

        canvas.drawColor(-16777216);
        int width = binding.drawingSurfaceView.getWidth();
        int height = binding.drawingSurfaceView.getHeight();
        int k = (int) (height/2.5);
        Paint paint = new Paint();
        canvas.drawBitmap(mapBitmap,null, new Rect(0, 0, width, k), paint);
        DaylightMap.drawDayNightMap(canvas, utcDate, width, k, false, sunBitmap, moonBitmap, locationBitmap, latitude, longitude);
        binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);
        mapBitmap.recycle();
        sunBitmap.recycle();
        moonBitmap.recycle();
        locationBitmap.recycle();
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        drawingHandler.post(drawDaylightMapOnSurface);
    }

    @Override
    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {

    }

    @Override
    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        drawingHandler.removeCallbacks(drawDaylightMapOnSurface);
        binding = null;
    }

}