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
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.databinding.FragmentJupiterMoonsBinding;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.JupiterMoonConstants;
import com.crystalshard.tables.JupitersMoons;
import com.crystalshard.tables.Planets;
import com.crystalshard.tables.Point;
import com.crystalshard.utils.Utility;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class JupiterMoonsFragment extends Fragment implements SurfaceHolder.Callback {

    public JupiterMoonsFragment() {}
    private FragmentJupiterMoonsBinding binding;
    int speed = 1;
    int direction = 1;
    String speedType = "";
    Handler drawingHandler = new Handler(Looper.getMainLooper());
    private static final String[] quantity = {"1", "2", "5", "6", "7", "10", "15"};
    String[] kind;
    Bitmap jupiterBitmap;
    JupiterMoonConstants jupiterMoonConstants;
    Calendar currentDate = new GregorianCalendar();;
    float screenScaleFactor = 1.0f;
    int jupiterRadius = 16;


    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kind = new String[] {getString(R.string.hour), getString(R.string.day), getString(R.string.month), getString(R.string.year)};
        binding = FragmentJupiterMoonsBinding.inflate(inflater, container, false);

        jupiterBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.jupitersmall);
        this.jupiterMoonConstants = new JupiterMoonConstants();
        this.drawingHandler.post(drawJupiterMoonsOnSurface);

        ArrayAdapter<String> quantadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, quantity);
        quantadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.quantity.setAdapter(quantadapter);

        ArrayAdapter<String> kindadapter = new ArrayAdapter<String>(requireActivity(), R.layout.spinner_item, kind);
        kindadapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.kind.setAdapter(kindadapter);

        binding.drawingSurfaceView.getHolder().addCallback(this);
        drawingHandler.post(drawJupiterMoonsOnSurface);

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
                currentDate = new GregorianCalendar();
                drawingHandler.post(drawJupiterMoonsOnSurface);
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
        int year = date.get(Calendar.YEAR);
        int month = date.get(Calendar.MONTH);
        int day = date.get(Calendar.DAY_OF_MONTH);
        int hour = date.get(Calendar.HOUR_OF_DAY);
        int minute = date.get(Calendar.MINUTE);

        // Create DatePickerDialog
        DatePickerDialog datePickerDialog = new DatePickerDialog(requireActivity(), (view, year1, month1, dayOfMonth) -> {
            // Update date with selected date
            currentDate.set(Calendar.YEAR, year1);
            currentDate.set(Calendar.MONTH, month1);
            currentDate.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Show TimePickerDialog after DatePickerDialog
            TimePickerDialog timePickerDialog = new TimePickerDialog(requireActivity(), (view1, hourOfDay, minute1) -> {
                // Update utcDate with selected time
                currentDate.set(Calendar.HOUR_OF_DAY, hourOfDay);
                currentDate.set(Calendar.MINUTE, minute1);

                // Draw JupiterMoons if handler is available
                if (drawingHandler != null) {
                    drawingHandler.post(drawJupiterMoonsOnSurface);
                }

            }, hour, minute, true);

            timePickerDialog.show();
        }, year, month, day);

        datePickerDialog.show();
    }


    private final Runnable drawJupiterMoonsOnSurface = new Runnable() {
        @Override
        public void run() {
            updateDisplay();
        }
    };

    private void updateDisplay() {
        if (!binding.drawingSurfaceView.getHolder().getSurface().isValid()) {
            drawingHandler.postDelayed(drawJupiterMoonsOnSurface, 200L);
            return;
        }

        // Paleta Stellar
        int colorBackground = 0xFF0B0D17;
        int colorPanel      = 0xFF111421;
        int colorBorder     = 0xFF1E2235;
        int colorTextMain   = 0xFFFFFFFF;
        int colorTextDim    = 0xFF8E94B2;
        int colorAccent     = 0xFFFFD700; // Dourado para GRS

        Canvas canvas = binding.drawingSurfaceView.getHolder().lockCanvas();
        if (canvas == null) return;

        try {
            screenScaleFactor = binding.drawingSurfaceView.getWidth() / Utility.SCALEREFERENCESHORT;
            screenScaleFactor = Math.max(0.8f, Math.min(1.5f, screenScaleFactor));

            double sideWidth = binding.drawingSurfaceView.getWidth();
            double sideHeight = 350.0d;
            double sideCenterX = sideWidth / 2.0d;
            double sideCenterY = sideHeight / 2.0d;
            jupiterRadius = (int) Math.floor(sideWidth / 60.0d);

            Paint paint = new Paint();
            paint.setAntiAlias(true);

            // 1. Fundo e Moldura
            canvas.drawColor(colorBackground);
            Rect border = new Rect(0, 3, (int) sideWidth, (int) (sideHeight - 3.0d));
            paint.setColor(colorPanel);
            canvas.drawRect(border, paint);

            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(colorBorder);
            canvas.drawRect(border, paint);
            paint.setStyle(Paint.Style.FILL);

            // Linha orbital (Equador)
            paint.setColor(colorBorder);
            canvas.drawLine(0.0f, (float) sideCenterY, (float) sideWidth, (float) sideCenterY, paint);

            // Cálculos de Posição
            Calendar utcDate = DateTime.getUTCTime(currentDate);
            Point[] moonPositions = JupitersMoons.getMoonRectPositions(utcDate);

            // 2. DESENHO 3D: Luas ATRÁS de Júpiter (y < 0)
            for (int i = 0; i < moonPositions.length; i++) {
                if (moonPositions[i].y < 0) {
                    paint.setColor(jupiterMoonConstants.moons[i].color);
                    canvas.drawCircle((float) ((moonPositions[i].x * jupiterRadius) + sideCenterX),
                            (float) ((moonPositions[i].y * jupiterRadius) + sideCenterY),
                            6.0f * screenScaleFactor, paint);
                }
            }

            // 3. DESENHO 3D: Júpiter (Cobre as luas de trás)
            Rect jupRect = new Rect(
                    (int) (sideCenterX - (jupiterRadius * 1.5d)),
                    (int) (sideCenterY - (jupiterRadius * 1.5d)),
                    (int) (sideCenterX + (jupiterRadius * 1.5d)),
                    (int) (sideCenterY + (jupiterRadius * 1.5d)));
            canvas.drawBitmap(jupiterBitmap, null, jupRect, paint);

            // 4. DESENHO 3D: Luas na FRENTE de Júpiter (y >= 0)
            for (int i = 0; i < moonPositions.length; i++) {
                if (moonPositions[i].y >= 0) {
                    paint.setColor(jupiterMoonConstants.moons[i].color);
                    canvas.drawCircle((float) ((moonPositions[i].x * jupiterRadius) + sideCenterX),
                            (float) ((moonPositions[i].y * jupiterRadius) + sideCenterY),
                            6.0f * screenScaleFactor, paint);
                }
            }

            // 5. Legendas e Textos
            for (int i = 0; i < moonPositions.length; i++) {
                float legendX = 20.0f + (i * 160 * screenScaleFactor);
                float legendY = (float) (sideHeight - 25.0d);
                paint.setColor(jupiterMoonConstants.moons[i].color);
                canvas.drawCircle(legendX, legendY, 5.0f * screenScaleFactor, paint);
                paint.setColor(colorTextMain);
                paint.setTextSize(18.0f * screenScaleFactor);
                canvas.drawText(getString(jupiterMoonConstants.moons[i].name), legendX + 15f, legendY + 6f, paint);
            }

            paint.setColor(colorTextDim);
            paint.setTextSize(20.0f * screenScaleFactor);
            canvas.drawText(Utility.dateTimeFormat.format(currentDate.getTime()), 15.0f, 35.0f, paint);

            // Lógica GRS
            Calendar grsDateStart = (Calendar) currentDate.clone();
            grsDateStart.add(Calendar.MINUTE, -50);
            Calendar grsDate = Planets.getNextGreatRedSpotTransit(grsDateStart);
            long diff = Math.abs(currentDate.getTimeInMillis() - grsDate.getTimeInMillis());
            paint.setTextAlign(Paint.Align.RIGHT);
            if (diff < 50 * 60 * 1000) {
                paint.setColor(colorAccent);
                canvas.drawText(getString(R.string.jupiter_great_red_spot_visible), (float) (sideWidth - 15.0d), 35.0f, paint);
            } else {
                paint.setColor(colorTextDim);
                canvas.drawText("Next GRS: " + Utility.dateShortFormat.format(grsDate.getTime()), (float) (sideWidth - 15.0d), 35.0f, paint);
            }
            paint.setTextAlign(Paint.Align.LEFT);

            // 6. Diagrama de Espiral (Evolução Temporal)
            drawTimeSpiral(canvas, sideWidth, sideHeight, colorPanel, colorBorder, colorTextDim);

        } finally {
            binding.drawingSurfaceView.getHolder().unlockCanvasAndPost(canvas);
        }
    }

    private void drawTimeSpiral(Canvas canvas, double sideWidth, double sideHeight, int colorPanel, int colorBorder, int colorTextDim) {
        double spiralTop = sideHeight + 10.0d;
        double spiralHeight = binding.drawingSurfaceView.getHeight() - spiralTop;
        double spiralCenterX = sideWidth / 2.0d;

        Paint paint = new Paint();
        paint.setAntiAlias(true);

        // Fundo do Painel do Diagrama
        Rect borderSpiral = new Rect(0, (int) spiralTop, (int) sideWidth, (int) (spiralTop + spiralHeight));
        paint.setColor(colorPanel);
        canvas.drawRect(borderSpiral, paint);

        // Silhueta de Júpiter no centro do diagrama (transparência leve)
        paint.setColor(0x1AFFFFFF);
        canvas.drawRect((int) (spiralCenterX - jupiterRadius), (int) spiralTop,
                (int) (spiralCenterX + jupiterRadius), (int) (spiralTop + spiralHeight), paint);

        // Preparação do Loop (31 dias à frente)
        Calendar toDate = DateTime.getDatePart(currentDate);
        toDate.add(Calendar.DAY_OF_YEAR, 31);
        Calendar curDate = DateTime.getDatePart(currentDate);
        curDate.add(Calendar.HOUR_OF_DAY, -2);

        int drawY = (int) spiralTop;
        Point[] prevPos = JupitersMoons.getMoonRectPositions(DateTime.getUTCTime(curDate));

        while (curDate.getTimeInMillis() < toDate.getTimeInMillis()) {
            curDate.add(Calendar.HOUR_OF_DAY, 2);
            Calendar utcDateIter = DateTime.getUTCTime(curDate);

            // Indicador de Novo Dia
            if (curDate.get(Calendar.HOUR_OF_DAY) == 0) {
                paint.setColor(colorBorder);
                paint.setStrokeWidth(1.0f);
                canvas.drawLine(0, drawY, (float) sideWidth, drawY, paint);

                paint.setColor(colorTextDim);
                paint.setTextSize(14.0f * screenScaleFactor);
                canvas.drawText(Utility.dateShortFormat.format(curDate.getTime()), 10.0f, drawY + 15f, paint);
            }

            // Desenha as linhas de órbita para cada lua
            Point[] curPos = JupitersMoons.getMoonRectPositions(utcDateIter);
            for (int j = 0; j < curPos.length; j++) {
                paint.setColor(jupiterMoonConstants.moons[j].color);
                paint.setStrokeWidth(2.0f);
                canvas.drawLine((float) ((prevPos[j].x * jupiterRadius) + spiralCenterX), drawY,
                        (float) ((curPos[j].x * jupiterRadius) + spiralCenterX), drawY + 6, paint);
            }

            prevPos = curPos.clone();
            drawY += 6;
            if (drawY > spiralTop + spiralHeight) break;
        }
    }

    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        drawingHandler.post(drawJupiterMoonsOnSurface);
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
        drawingHandler.post(drawJupiterMoonsOnSurface);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        drawingHandler.removeCallbacks(drawJupiterMoonsOnSurface);
        binding = null;
    }
}