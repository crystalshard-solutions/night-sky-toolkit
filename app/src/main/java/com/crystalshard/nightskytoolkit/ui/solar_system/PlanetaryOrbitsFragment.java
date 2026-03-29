package com.crystalshard.nightskytoolkit.ui.solar_system;
import static android.content.Context.MODE_PRIVATE;
import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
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
import com.crystalshard.nightskytoolkit.databinding.FragmentPlanetaryOrbitsBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.Drawing;
import com.crystalshard.tables.HeliocentricPosition;
import com.crystalshard.tables.MathExt;
import com.crystalshard.tables.PlanetConstants;
import com.crystalshard.tables.PlanetEnum;
import com.crystalshard.tables.Planets;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class PlanetaryOrbitsFragment extends Fragment implements SurfaceHolder.Callback {

    public PlanetaryOrbitsFragment() {
    }

    private FragmentPlanetaryOrbitsBinding binding;
    Double latitude, longitude;
    Calendar utcDate;
    int speed = 1;
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    private ScaleGestureDetector detector;
    Bitmap sunBitmap;
    PlanetConstants planetConstants = new PlanetConstants();
    double zoom = 100.0d;
    boolean enabled = true;
    double MIN_ZOOM = 10.0d;
    double MAX_ZOOM = 700.0d;
    Bitmap[] planetBitmaps = new Bitmap[8];
    int[] planetBitmapRadius = new int[8];


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentPlanetaryOrbitsBinding.inflate(inflater, container, false);
        latitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLatitude", 0.0F);
        longitude = (double) requireActivity().getSharedPreferences("user_info", MODE_PRIVATE).getFloat("prefLastKnownLongitude", 0.0F);
        Calendar currentDate = new GregorianCalendar();
        utcDate = DateTime.getUTCTime(currentDate);
        binding.quantity.setText(String.valueOf(speed + " d/s"));
        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawOrbitsOnSurface);

        return binding.getRoot();
    }

    @SuppressLint("ClickableViewAccessibility")
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        detector = new ScaleGestureDetector(requireContext(), new ScaleListener());

        binding.drawingSurfaceView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                detector.onTouchEvent(event);

                if (event.getAction() == MotionEvent.ACTION_UP) {
                    v.performClick();
                }

                return true;
            }
        });

        binding.forward.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enabled = true;
                if (speed == 100) {
                    speed = 365;
                }
                if(speed >= -10 && speed < 10){
                    speed += 1;
                } else if ((speed >= 10 && speed < 100) || (speed < -10 && speed >= -100)) {
                    speed += 10;
                }
                if (speed == 0){
                    speed = 1;
                }
                if (speed == -365) {
                    speed = -100;
                }

                binding.quantity.setText(String.valueOf(speed + " d/s"));
            }
        });

        binding.reverse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enabled = true;
                if (speed == -100) {
                    speed = -365;
                }
                if(speed > -10 && speed <= 10){
                    speed -= 1;
                } else if ((speed > 10 && speed <= 100) || (speed <= -10 && speed > -100)) {
                    speed -= 10;
                }
                if (speed == 0){
                    speed = -1;
                }
                if (speed == 365) {
                    speed = 100;
                }

                binding.quantity.setText(String.valueOf(speed + " d/s"));

            }
        });

        binding.pause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (enabled){
                    binding.quantity.setText(R.string.pause);
                    enabled = false;
                }else{
                    enabled = true;
                    binding.quantity.setText(String.valueOf(speed + " d/s"));
                }
            }
        });

        binding.now.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar currentDate = new GregorianCalendar();
                utcDate = DateTime.getUTCTime(currentDate);
                enabled = true;
                speed = 1;
                binding.quantity.setText(String.valueOf(speed + " d/s"));
                if (drawingHandler != null) {
                    drawingHandler.post(drawOrbitsOnSurface);
                }
            }
        });

        binding.clock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enabled = false;
                speed = 1;
                binding.quantity.setText(R.string.pause);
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

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), (view, year1, month1, dayOfMonth) -> {
            // Update utcDate with selected date
            utcDate.set(Calendar.YEAR, year1);
            utcDate.set(Calendar.MONTH, month1);
            utcDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

        }, year, month, day);

        datePickerDialog.show();
    }


    private final Runnable drawOrbitsOnSurface = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
        }
    };

    private void updateDisplay() {
        try {
            sunBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.sunsmall);
            planetBitmaps[0] = BitmapFactory.decodeResource(getResources(), R.drawable.mercurysmall);
            planetBitmaps[1] = BitmapFactory.decodeResource(getResources(), R.drawable.venussmall);
            planetBitmaps[2] = BitmapFactory.decodeResource(getResources(), R.drawable.earthsmall);
            planetBitmaps[3] = BitmapFactory.decodeResource(getResources(), R.drawable.marssmall);
            planetBitmaps[4] = BitmapFactory.decodeResource(getResources(), R.drawable.jupitersmall);
            planetBitmaps[5] = BitmapFactory.decodeResource(getResources(), R.drawable.saturnsmall);
            planetBitmaps[6] = BitmapFactory.decodeResource(getResources(), R.drawable.uranussmall);
            planetBitmaps[7] = BitmapFactory.decodeResource(getResources(), R.drawable.neptunesmall);
        } catch (OutOfMemoryError e) {
            System.gc();
            try {
                sunBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.sunsmall);
                planetBitmaps[0] = BitmapFactory.decodeResource(getResources(), R.drawable.mercurysmall);
                planetBitmaps[1] = BitmapFactory.decodeResource(getResources(), R.drawable.venussmall);
                planetBitmaps[2] = BitmapFactory.decodeResource(getResources(), R.drawable.earthsmall);
                planetBitmaps[3] = BitmapFactory.decodeResource(getResources(), R.drawable.marssmall);
                planetBitmaps[4] = BitmapFactory.decodeResource(getResources(), R.drawable.jupitersmall);
                planetBitmaps[5] = BitmapFactory.decodeResource(getResources(), R.drawable.saturnsmall);
                planetBitmaps[6] = BitmapFactory.decodeResource(getResources(), R.drawable.uranussmall);
                planetBitmaps[7] = BitmapFactory.decodeResource(getResources(), R.drawable.neptunesmall);
            } catch (OutOfMemoryError e2) {
                Toast.makeText(requireContext(), getResources().getString(R.string.no_memory_image), Toast.LENGTH_LONG).show();
                return;
            }
        }
        planetBitmapRadius[0] = 8;
        planetBitmapRadius[1] = 9;
        planetBitmapRadius[2] = 9;
        planetBitmapRadius[3] = 8;
        planetBitmapRadius[4] = 16;
        planetBitmapRadius[5] = 22;
        planetBitmapRadius[6] = 13;
        planetBitmapRadius[7] = 13;

        if (!binding.drawingSurfaceView.getHolder().getSurface().isValid()) {
            drawingHandler.postDelayed(drawOrbitsOnSurface, 200L);
            return;
        }
        Canvas canvas = binding.drawingSurfaceView.getHolder().lockCanvas();
        if (canvas == null) {
            Toast.makeText(requireContext(), getResources().getString(R.string.unable_draw_on_canvas), Toast.LENGTH_LONG).show();
            return;
        }
        canvas.drawColor(-16777216);
        double width = binding.drawingSurfaceView.getWidth();
        double height = binding.drawingSurfaceView.getHeight();
        double centerX = width / 2.0d;
        double centerY = height / 2.5d;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        for (int i = 0; i < 8; i++) {
            PlanetEnum planet = GetPlanetEnum(i);
            HeliocentricPosition heliocentricPos = Planets.getHeliocentricPos(utcDate, planet);
            double planetX = heliocentricPos.radius * zoom * MathExt.cos(heliocentricPos.longitude);
            double planetY = heliocentricPos.radius * zoom * MathExt.sin(heliocentricPos.longitude) * (-1.0d);
            int lineColor = Color.argb(140, 69, 74, 102);
            Drawing.ellipse(canvas, centerX, centerY, Planets.getSemiMajorAxisfunction(utcDate, planet) * zoom, Planets.getEccentricity(utcDate, planet), Planets.getPerihelionLongitude(utcDate, planet) + 180.0d, lineColor);
            paint.setColor(planetConstants.planets[i].color);
            canvas.drawBitmap(planetBitmaps[i], (Rect) null, new Rect((int) ((centerX + planetX) - planetBitmapRadius[i]), (int) ((centerY + planetY) - planetBitmapRadius[i]), (int) (centerX + planetX + planetBitmapRadius[i]), (int) (centerY + planetY + planetBitmapRadius[i])), paint);
        }
        canvas.drawBitmap(sunBitmap, (Rect) null, new Rect((int) (centerX - 30.0d), (int) (centerY - 30.0d), (int) (30.0d + centerX), (int) (30.0d + centerY)), paint);

        Paint sunGlow = new Paint();
        sunGlow.setColor(Color.parseColor(String.valueOf(R.color.stellar_gold)));
        sunGlow.setAlpha(40);
        canvas.drawCircle((float)centerX, (float)centerY, 30f, sunGlow);

        binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);

        if (enabled) {
            utcDate.add(11, speed);
        }

        binding.dateText.setText(Utility.dateShortFormat.format(utcDate.getTime()));

        drawingHandler.postDelayed(drawOrbitsOnSurface, 100L);

    }

    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        drawingHandler.post(drawOrbitsOnSurface);
    }

    public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {
        // Handle surface changes if needed
    }

    public void surfaceDestroyed(@NonNull SurfaceHolder holder) {
        // Handle surface destruction if needed
    }

    public PlanetEnum GetPlanetEnum(int planet) {
        if (planet == 0) {
            return PlanetEnum.Mercury;
        }
        if (planet == 1) {
            return PlanetEnum.Venus;
        }
        if (planet == 2) {
            return PlanetEnum.Earth;
        }
        if (planet == 3) {
            return PlanetEnum.Mars;
        }
        if (planet == 4) {
            return PlanetEnum.Jupiter;
        }
        if (planet == 5) {
            return PlanetEnum.Saturn;
        }
        if (planet == 6) {
            return PlanetEnum.Uranus;
        }
        if (planet == 7) {
            return PlanetEnum.Neptune;
        }
        return PlanetEnum.Earth;
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private ScaleListener() {
        }

        @Override
        public boolean onScale(ScaleGestureDetector detector) {
            zoom *= detector.getScaleFactor();
            zoom = Math.max(MIN_ZOOM, Math.min(zoom, MAX_ZOOM));
            return true;
        }
    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        drawingHandler.removeCallbacks(drawOrbitsOnSurface);
        binding = null;
    }
}
