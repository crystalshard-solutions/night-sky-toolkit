package com.crystalshard.nightskytoolkit.ui.solar_system;
import static android.content.Context.MODE_PRIVATE;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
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
import com.crystalshard.nightskytoolkit.databinding.FragmentSaturnMoonsBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.SaturnMoonConstants;
import com.crystalshard.tables.SaturnsMoons;
import com.crystalshard.tables.Planets;
import com.crystalshard.tables.Planisphere;
import com.crystalshard.tables.Point;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Objects;

public class SaturnMoonsFragment extends Fragment implements SurfaceHolder.Callback {

    public SaturnMoonsFragment() {}
    private FragmentSaturnMoonsBinding binding;
    Double latitude, longitude;
    Calendar utcDate;
    int speed = 1;
    int direction = 1;
    String speedType = "";
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    private static final String[] quantity = {"1", "2", "5", "6", "7", "10", "15"};
    String[] kind;
    Bitmap saturnBitmap;
    SaturnMoonConstants saturnMoonConstants;
    Calendar currentDate = new GregorianCalendar();
    float screenScaleFactor = 1.0f;
    int saturnRadius = 16;


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kind = new String[] {getString(R.string.hour), getString(R.string.day), getString(R.string.month), getString(R.string.year)};
        binding = FragmentSaturnMoonsBinding.inflate(inflater, container, false);
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        Calendar currentDate = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentDate);

        saturnBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.saturnsmall);
        saturnMoonConstants = new SaturnMoonConstants();
        drawingHandler.post(drawSaturnMoonsOnSurface);

        ArrayAdapter<String> quantadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, quantity);
        quantadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.quantity.setAdapter(quantadapter);

        ArrayAdapter<String> kindadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, kind);
        kindadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.kind.setAdapter(kindadapter);

        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawSaturnMoonsOnSurface);

        return binding.getRoot();
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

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
                Calendar date = new GregorianCalendar();
                currentDate = DateTime.getUTCTime(date);
                drawingHandler.post(drawSaturnMoonsOnSurface);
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
        Calendar date = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(date);
        int year = utcDate.get(Calendar.YEAR);
        int month = utcDate.get(Calendar.MONTH);
        int day = utcDate.get(Calendar.DAY_OF_MONTH);
        int hour = utcDate.get(Calendar.HOUR_OF_DAY);
        int minute = utcDate.get(Calendar.MINUTE);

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

                // Draw SaturnMoons if handler is available
                if (drawingHandler != null) {
                    drawingHandler.post(drawSaturnMoonsOnSurface);
                }

            }, hour, minute, true);

            timePickerDialog.show();
        }, year, month, day);

        datePickerDialog.show();
    }


    private final Runnable drawSaturnMoonsOnSurface = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
        }
    };

    private void updateDisplay(){
        if (!binding.drawingSurfaceView.getHolder().getSurface().isValid()) {
            drawingHandler.postDelayed(drawSaturnMoonsOnSurface, 200L);
            return;
        }
        Calendar utcDate = DateTime.getUTCTime(currentDate);
        Point[] moonPositions = SaturnsMoons.getMoonRectPositions(utcDate);
        Canvas canvas = binding.drawingSurfaceView.getHolder().lockCanvas();
        double xOffset = 0.0d;
        screenScaleFactor = binding.drawingSurfaceView.getWidth() / Utility.SCALEREFERENCESHORT;
        if (screenScaleFactor < 0.8d) {
            screenScaleFactor = 0.8f;
        } else if (screenScaleFactor > 1.5d) {
            screenScaleFactor = 1.5f;
        }
        double sideWidth = binding.drawingSurfaceView.getWidth();
        double sideCenterX = sideWidth / 2.0d;
        double sideCenterY = (350.0d / 2.0d) + xOffset;
        saturnRadius = (int) Math.floor(sideWidth / 60.0d);
        Paint paint = new Paint();
        canvas.drawColor(-7829368);
        Rect border = new Rect(0, 3, (int) sideWidth, (int) ((350.0d + xOffset) - 3.0d));
        paint.setStrokeWidth(1.0f);
        paint.setColor(-16777216);
        canvas.drawRect(border, paint);
        paint.setAntiAlias(true);
        paint.setColor(-16776961);
        canvas.drawLine(0.0f, (float) sideCenterY, (float) sideWidth, (float) sideCenterY, paint);
        canvas.drawBitmap(saturnBitmap, (Rect) null, new Rect((int) (sideCenterX - ((saturnRadius * 2) * 1.2d)), (int) (sideCenterY - ((saturnRadius * 2) * 1.2d)), (int) (((saturnRadius + 8) * 1.2d) + sideCenterX), (int) (((saturnRadius + 8) * 1.2d) + sideCenterY)), paint);
        for (int i = 0; i < moonPositions.length; i++) {
            paint.setColor(saturnMoonConstants.moons[i].color);
            canvas.drawCircle((float) ((moonPositions[i].x * saturnRadius) + sideCenterX), (float) ((moonPositions[i].y * saturnRadius) + sideCenterY), 4.0f * screenScaleFactor, paint);
            canvas.drawCircle(10.0f + (i * 105 * screenScaleFactor), (float) ((350.0d + xOffset) - 20.0d), 4.0f * screenScaleFactor, paint);
            paint.setColor(-1);
            paint.setTextSize(20.0f * screenScaleFactor);
            canvas.drawText(getResources().getString(saturnMoonConstants.moons[i].name), 20.0f + (i * 105 * screenScaleFactor), (float) ((350.0d + xOffset) - (10.0f * screenScaleFactor)), paint);
        }
        canvas.drawText(Utility.dateTimeFormat.format(currentDate.getTime()), 5.0f, (int) ((20.0f * screenScaleFactor) + xOffset), paint);
        double spiralHeight = (binding.drawingSurfaceView.getHeight() - 350.0d) - xOffset;
        double spiralCenterX = sideWidth / 2.0d;
        double spiralTop = 350.0d + xOffset;
        Paint paint2 = new Paint();
        Rect border2 = new Rect(0, (int) (3.0d + spiralTop), (int) sideWidth, (int) ((spiralHeight + spiralTop) - 3.0d));
        paint2.setStrokeWidth(1.0f);
        paint2.setColor(-16777216);
        paint2.setAntiAlias(true);
        canvas.drawRect(border2, paint2);
        paint2.setColor(-1);
        canvas.drawRect((int) (spiralCenterX - saturnRadius), (int) (4.0d + spiralTop), (int) (saturnRadius + spiralCenterX), (int) ((spiralHeight + spiralTop) - 4.0d), paint2);
        Calendar toDate = DateTime.getDatePart(currentDate);
        toDate.add(6, 31);
        toDate.add(11, -2);
        Calendar curDate = DateTime.getDatePart(currentDate);
        paint2.setStrokeWidth(2.0f);
        Calendar utcDate2 = DateTime.getUTCTime(curDate);
        Point[] prevPos = SaturnsMoons.getMoonRectPositions(utcDate2);
        int i2 = (int) (3.0d + spiralTop);
        curDate.add(11, -2);
        while (curDate.getTimeInMillis() < toDate.getTimeInMillis()) {
            curDate.add(11, 2);
            if (curDate.get(11) % 2 == 1) {
                curDate.add(11, 1);
                curDate.set(12, 0);
            }
            Calendar utcDate3 = DateTime.getUTCTime(curDate);
            if (curDate.get(11) == 0) {
                paint2.setColor(-16711681);
                canvas.drawRect(0.0f, i2 + 3, (int) sideWidth, i2 + 3 + 1, paint2);
                paint2.setColor(-1);
                canvas.drawRect((int) (spiralCenterX - saturnRadius), i2 + 3, (int) (saturnRadius + spiralCenterX), i2 + 3 + 1, paint2);
                paint2.setColor(-1);
                paint2.setTextSize(16.0f * screenScaleFactor);
                canvas.drawText(Utility.dateShortFormat.format(curDate.getTime()), 8.0f, i2 + 3 + (16.0f * screenScaleFactor), paint2);
            }
            Point[] curPos = SaturnsMoons.getMoonRectPositions(utcDate3);
            for (int j = 0; j < curPos.length; j++) {
                paint2.setColor(saturnMoonConstants.moons[j].color);
                canvas.drawLine((float) ((prevPos[j].x * saturnRadius) + spiralCenterX), i2 + 3, (float) ((curPos[j].x * saturnRadius) + spiralCenterX), i2 + 3 + 6, paint2);
            }
            prevPos = (Point[]) curPos.clone();
            i2 += 6;
        }
        binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);

    }

    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        drawingHandler.post(drawSaturnMoonsOnSurface);
    }

    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {
        // Handle surface changes if needed
    }

    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
        // Handle surface destruction if needed
    }

    public void updateDate(){
        if (speedType.equals(getResources().getString(R.string.hour))) {
            currentDate.add(11, speed * direction);
        } else if (speedType.equals(getResources().getString(R.string.day))) {
            currentDate.add(6, speed * direction);
        } else if (speedType.equals(getResources().getString(R.string.month))) {
            currentDate.add(2, speed * direction);
        } else if (speedType.equals(getResources().getString(R.string.year))) {
            currentDate.add(1, speed * direction);
        }
        drawingHandler.post(drawSaturnMoonsOnSurface);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        drawingHandler.removeCallbacks(drawSaturnMoonsOnSurface);
        binding = null;
    }
}