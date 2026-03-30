package com.crystalshard.nightskytoolkit.ui.general;

import static android.content.Context.MODE_PRIVATE;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.database.ZonesTable;
import com.crystalshard.nightskytoolkit.databinding.FragmentPolarFinderBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.PolarFinder;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

public class PolarFinderFragment extends Fragment implements SurfaceHolder.Callback {

    public PolarFinderFragment() {}
    private FragmentPolarFinderBinding binding;
    PolarFinder polarfinder;
    Double latitude, longitude;
    Double timezone = 0.0d;
    Calendar utcDate;
    int speed = 1;
    int direction = 1;
    String speedType = "";
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    private static final String[] zones = ZonesTable.ZONES;
    private static final String[] quantity = {"1", "2", "5", "6", "7", "10", "15"};
    String[] kind;


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kind = new String[]{getString(R.string.hour), getString(R.string.day), getString(R.string.month), getString(R.string.year)};
        binding = FragmentPolarFinderBinding.inflate(inflater, container, false);
        polarfinder = new PolarFinder(requireContext());
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        Calendar currentDate = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentDate);
        String timezoneIdfull = requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getString("timezone", zones[28]); // 28 means UTC
        int index = timezoneIdfull.indexOf(',');
        String timezoneId = timezoneIdfull.substring(0, index);
        try {
            timezone = DateTime.getTimezone(timezoneId, currentDate.getTime());
        } catch (Exception ignored) {}

        ArrayAdapter<String> quantadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, quantity);
        quantadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.quantity.setAdapter(quantadapter);

        ArrayAdapter<String> kindadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, kind);
        kindadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.kind.setAdapter(kindadapter);

        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawPolarFinderOnSurface);

        binding.quantity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                speed = Integer.parseInt(quantity[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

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
                Calendar currentDate = new GregorianCalendar();
                utcDate = DateTime.getUTCTime(currentDate);
                if(drawingHandler != null){
                    drawingHandler.post(drawPolarFinderOnSurface);
                }
            }
        });

        binding.clock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDateTimePickerDialog();
            }
        });
    }

    private void showDateTimePickerDialog() {
        // Get current date and time components
        Calendar currentDate = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentDate);
        int year = utcDate.get(Calendar.YEAR);
        int month = utcDate.get(Calendar.MONTH);
        int day = utcDate.get(Calendar.DAY_OF_MONTH);
        int hour = utcDate.get(Calendar.HOUR_OF_DAY);
        int minute = utcDate.get(Calendar.MINUTE);

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), (view, year1, month1, dayOfMonth) -> {
            // Update utcDate with selected date
            utcDate.set(Calendar.YEAR, year1);
            utcDate.set(Calendar.MONTH, month1);
            utcDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Show TimePickerDialog after DatePickerDialog
            TimePickerDialog timePickerDialog = new TimePickerDialog(requireActivity(), (view1, hourOfDay, minute1) -> {
                // Update utcDate with selected time
                utcDate.set(Calendar.HOUR_OF_DAY, hourOfDay);
                utcDate.set(Calendar.MINUTE, minute1);
                utcDate = DateTime.getUTCTime(utcDate);

                // Draw planisphere if handler is available
                if (drawingHandler != null) {
                    drawingHandler.post(drawPolarFinderOnSurface);
                }
            }, hour, minute, true);

            timePickerDialog.show();
        }, year, month, day);

        datePickerDialog.show();
    }

    private final Runnable drawPolarFinderOnSurface = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
        }
    };

    private void updateDisplay(){
        int width;
        int height;
        int xOffset;
        int yOffset;
        if (!binding.drawingSurfaceView.getHolder().getSurface().isValid()) {
            drawingHandler.postDelayed(drawPolarFinderOnSurface, 200L);
            return;
        }
        Canvas canvas = binding.drawingSurfaceView.getHolder().lockCanvas();
        if (canvas == null) {
            Toast.makeText(requireActivity(), requireActivity().getResources().getString(R.string.unable_draw_on_canvas), Toast.LENGTH_SHORT).show();
            return;
        }
        canvas.drawColor(-16777216);
        if (binding.drawingSurfaceView.getWidth() > binding.drawingSurfaceView.getHeight()) {
            yOffset = 10;
            height = (binding.drawingSurfaceView.getHeight() - 10) - 60;
            width = height;
            xOffset = (int) ((binding.drawingSurfaceView.getWidth() / 2.0d) - (width / 2.0d));
        } else {
            width = binding.drawingSurfaceView.getWidth();
            height = width;
            xOffset = 0;
            yOffset = 100;
        }
        //polarfinder.drawPolarFinder(requireContext(), canvas, latitude, longitude, width, height, xOffset, yOffset, utcDate, timezone, Color.parseColor(String.valueOf(R.color.stellar_gold)), Color.WHITE, Color.parseColor(String.valueOf(R.color.text_gray)), false);

        polarfinder.drawPolarFinder(
                requireContext(),
                canvas,
                latitude,
                longitude,
                width,
                height,
                xOffset,
                yOffset,
                utcDate,
                timezone,
                ContextCompat.getColor(requireContext(), R.color.stellar_gold),
                Color.WHITE,
                ContextCompat.getColor(requireContext(), R.color.text_gray),
                false
        );

        Paint paint = new Paint();
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, 0.0f, binding.drawingSurfaceView.getWidth(), yOffset, paint);
        canvas.drawRect(0.0f, yOffset + height, binding.drawingSurfaceView.getWidth(), binding.drawingSurfaceView.getHeight(), paint);
        canvas.drawRect(0.0f, 0.0f, xOffset, binding.drawingSurfaceView.getHeight(), paint);
        canvas.drawRect(xOffset + width, 0.0f, binding.drawingSurfaceView.getWidth(), binding.drawingSurfaceView.getHeight(), paint);
        binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);

        // Info field
        int latint = (int) (latitude * 1000);
        float lat = (float) latint / 1000;
        int lonint = (int) (longitude * 1000);
        float lon = (float) lonint / 1000;
        Calendar currentDate = DateTime.getCurrentTimefromUTC(utcDate);
        binding.location.setText("Latitude: " + lat + ", Longitude: " + lon + "\n" + Utility.dateTimeFormatZoned.format(currentDate.getTime()));
    }

    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        drawingHandler.post(drawPolarFinderOnSurface);
    }

    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {
        // Handle surface changes if needed
    }

    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
        // Handle surface destruction if needed
    }

    public void updateDate(){
        if(Objects.equals(speedType, "Hour")){
            utcDate.add(11, direction * speed);
        } else if(Objects.equals(speedType, "Day")){
            utcDate.add(6, direction * speed);
        } else if(Objects.equals(speedType, "Month")){
            utcDate.add(2, direction * speed);
        } else if(Objects.equals(speedType, "Year")){
            utcDate.add(1, direction * speed);
        }
        if(drawingHandler != null){
            drawingHandler.post(drawPolarFinderOnSurface);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        drawingHandler.removeCallbacks(drawPolarFinderOnSurface);
        binding = null;
    }
}