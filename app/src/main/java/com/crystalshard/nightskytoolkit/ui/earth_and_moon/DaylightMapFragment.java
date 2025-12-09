package com.crystalshard.nightskytoolkit.ui.earth_and_moon;

import static android.content.Context.MODE_PRIVATE;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentDaylightMapBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.DaylightMap;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

public class DaylightMapFragment extends Fragment implements SurfaceHolder.Callback {

    public DaylightMapFragment() {}
    private FragmentDaylightMapBinding binding;
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    Bitmap mapBitmap, moonBitmap, sunBitmap, locationBitmap;
    Calendar currentDate = new GregorianCalendar();
    Calendar utcDate;
    double latitude, longitude;
    int speed = 1;
    int direction = 1;
    String speedType = "";
    private static final String[] quantity = {"1", "2", "5", "6", "7", "10", "15"};
    String[] kind;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentDaylightMapBinding.inflate(inflater, container, false);
        kind = new String[] {getString(R.string.hour), getString(R.string.day), getString(R.string.month), getString(R.string.year)};
        utcDate = DateTime.getUTCTime(currentDate);
        latitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);

        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArrayAdapter<String> quantadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, quantity);
        quantadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.quantity.setAdapter(quantadapter);

        binding.quantity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                speed = Integer.parseInt(quantity[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ArrayAdapter<String> kindadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, kind);
        kindadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.kind.setAdapter(kindadapter);

        binding.kind.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                speedType = kind[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        binding.forward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                direction = 1;
                updateDate();
            }
        });

        binding.reverse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                direction = -1;
                updateDate();
            }
        });

        binding.now.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentDate = new GregorianCalendar();
                utcDate = DateTime.getUTCTime(currentDate);
                if(drawingHandler != null){
                    drawingHandler.post(drawDaylightMapOnSurface);
                }
            }
        });

        binding.clock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDateTimePickerDialog();
            }
        });

        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawDaylightMapOnSurface);

    }

    private void showDateTimePickerDialog() {
        // Get current date and time components
        currentDate = new GregorianCalendar();
        int year = currentDate.get(Calendar.YEAR);
        int month = currentDate.get(Calendar.MONTH);
        int day = currentDate.get(Calendar.DAY_OF_MONTH);
        int hour = currentDate.get(Calendar.HOUR_OF_DAY);
        int minute = currentDate.get(Calendar.MINUTE);

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), (view, year1, month1, dayOfMonth) -> {
            // Update utcDate with selected date
            currentDate.set(Calendar.YEAR, year1);
            currentDate.set(Calendar.MONTH, month1);
            currentDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Show TimePickerDialog after DatePickerDialog
            TimePickerDialog timePickerDialog = new TimePickerDialog(requireActivity(), (view1, hourOfDay, minute1) -> {
                // Update utcDate with selected time
                currentDate.set(Calendar.HOUR_OF_DAY, hourOfDay);
                currentDate.set(Calendar.MINUTE, minute1);
                utcDate = DateTime.getUTCTime(currentDate);

                // Draw planisphere if handler is available
                if (drawingHandler != null) {
                    drawingHandler.post(drawDaylightMapOnSurface);
                }
            }, hour, minute, true);

            timePickerDialog.show();
        }, year, month, day);

        datePickerDialog.show();
    }

    public void updateDate(){
        if(Objects.equals(speedType, "Hour")){
            utcDate.add(11, direction * speed);
            currentDate.add(11, direction * speed);
        } else if(Objects.equals(speedType, "Day")){
            utcDate.add(6, direction * speed);
            currentDate.add(6, direction * speed);
        } else if(Objects.equals(speedType, "Month")){
            utcDate.add(2, direction * speed);
            currentDate.add(2, direction * speed);
        } else if(Objects.equals(speedType, "Year")){
            utcDate.add(1, direction * speed);
            currentDate.add(1, direction * speed);
        }
        if(drawingHandler != null){
            drawingHandler.post(drawDaylightMapOnSurface);
        }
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
        int h = height/2;
        Paint paint = new Paint();
        canvas.drawBitmap(mapBitmap,null, new Rect(0, 0, width, h), paint);
        DaylightMap.drawDayNightMap(canvas, utcDate, width, h, sunBitmap, moonBitmap, locationBitmap, latitude, longitude);
        binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);
        mapBitmap.recycle();
        sunBitmap.recycle();
        moonBitmap.recycle();
        locationBitmap.recycle();

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));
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