package com.crystalshard.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;


import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.tables.DateTime;
import com.crystalshard.tables.PlanetEnum;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;


@SuppressLint({"SimpleDateFormat"})
public class Utility {
    public static float SCALEREFERENCELONG = 1280.0f;
    public static float SCALEREFERENCESHORT = 720.0f;
    public static DecimalFormat coordDecimalFormat = new DecimalFormat("#0.####");
    public static DateFormat dateMediumFormat = SimpleDateFormat.getDateInstance(2, Locale.getDefault());
    public static DateFormat dateShortFormat = new SimpleDateFormat("dd MMM yyyy");
    public static SimpleDateFormat dateTimeFormat = new SimpleDateFormat("dd MMM yyyy HH:mm:ss");
    public static SimpleDateFormat dateTimeFormatShort = new SimpleDateFormat("dd MMM yyyy");
    public static SimpleDateFormat dateTimeFormatZoned = new SimpleDateFormat("dd MMM yyyy HH:mm:ss z");
    public static DecimalFormat decimalLongFixedFormat = new DecimalFormat("#.00000");
    public static DecimalFormat decimalLongFormat = new DecimalFormat("#0.#####");
    public static DecimalFormat decimalScienceFormat = new DecimalFormat("0.#####E0");
    public static DecimalFormat decimalShortFormat = new DecimalFormat("#0.##");
    public static DateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
    public static DateFormat timeShortFormat = new SimpleDateFormat("HH:mm");

    public static String toSuperscript(int exponent) {
        String normalDigits = String.valueOf(exponent);
        StringBuilder builder = new StringBuilder();

        for (char c : normalDigits.toCharArray()) {
            switch (c) {
                case '0': builder.append('\u2070'); break;
                case '1': builder.append('\u00B9'); break;
                case '2': builder.append('\u00B2'); break;
                case '3': builder.append('\u00B3'); break;
                case '4': builder.append('\u2074'); break;
                case '5': builder.append('\u2075'); break;
                case '6': builder.append('\u2076'); break;
                case '7': builder.append('\u2077'); break;
                case '8': builder.append('\u2078'); break;
                case '9': builder.append('\u2079'); break;
                case '-': builder.append('\u207B'); break; // Handle negative exponents
                default:  builder.append(c); break;
            }
        }
        return builder.toString();
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static String convertURL(String str) {
        try {
            String url = new String(str.trim().replace(" ", "%20").replace("&", "%26").replace(",", "%2c").replace("(", "%28").replace(")", "%29").replace("!", "%21").replace("=", "%3D").replace("<", "%3C").replace(">", "%3E").replace("#", "%23").replace("$", "%24").replace("'", "%27").replace("*", "%2A").replace("-", "%2D").replace(".", "%2E").replace("/", "%2F").replace(":", "%3A").replace(";", "%3B").replace("?", "%3F").replace("@", "%40").replace("[", "%5B").replace("\\", "%5C").replace("]", "%5D").replace("_", "%5F").replace("`", "%60").replace("{", "%7B").replace("|", "%7C").replace("}", "%7D").replace("+", "%2B"));
            return url;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter != null) {
            int totalHeight = 0;
            int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getHeight(), View.MeasureSpec.AT_MOST);
            for (int i = 0; i < listAdapter.getCount(); i++) {
                View listItem = listAdapter.getView(i, (View) null, listView);
                int desiredHeight = View.MeasureSpec.makeMeasureSpec(listItem.getHeight(), View.MeasureSpec.UNSPECIFIED);
                listItem.setLayoutParams(new ViewGroup.LayoutParams(desiredWidth, desiredHeight));
                listItem.measure(desiredHeight, 0);
                totalHeight += listItem.getMeasuredHeight();
            }
            ViewGroup.LayoutParams params = listView.getLayoutParams();
            params.height = (listView.getDividerHeight() * (listAdapter.getCount() - 1)) + totalHeight;
            listView.setLayoutParams(params);
            listView.requestLayout();
        }
    }

    public static void setListViewHeightBasedOnChildren(ListView listView, int childHeight) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter != null) {
            ViewGroup.LayoutParams params = listView.getLayoutParams();
            params.height = (listView.getDividerHeight() * (listAdapter.getCount() - 1)) + (listAdapter.getCount() * childHeight);
            listView.setLayoutParams(params);
            listView.requestLayout();
        }
    }

    public static String scientific(String value) {
        if (!value.contains("E")) {
            return value;
        }
        String[] components = value.split("E");
        return components[0] + "x10" + toSuperscript(Integer.parseInt(components[1]));
    }

    public static boolean stringContains(String str, String[] strArr) {
        for (String equals : strArr) {
            if (str.equals(equals)) {
                return true;
            }
        }
        return false;
    }

    public static double getDoubleFromFortranString(String str) {
        double val = Double.parseDouble(str.substring(0, 6)) / 10000.0d;
        String mantissaStr = str.substring(6, 8);
        if (mantissaStr.startsWith("+")) {
            mantissaStr = mantissaStr.substring(1);
        }
        return val * Math.pow(10.0d, (double) Integer.parseInt(mantissaStr));
    }

    public static int dpToPx(Context context, int dp) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, (float) dp, context.getResources().getDisplayMetrics()));
    }

    public static String GetLocalisedFilename(Context context, String filename) {
        return filename.replace("{0}", GetLanguage(context));
    }

    public static String GetLocalisedFilename(String languageCode, String filename) {
        return filename.replace("{0}", languageCode);
    }

    public static String GetLanguage(Context context) {
        try {
            String lang = java.util.Locale.getDefault().getLanguage();

            if (lang.equalsIgnoreCase("pt")) {
                return "pt";
            }

            return "en";
        } catch (Exception e) {
            return "en";
        }
    }
    public static Bitmap rotateImage(Bitmap src, float degree) {
        Matrix matrix = new Matrix();
        matrix.postRotate(degree);
        return Bitmap.createBitmap(src, 0, 0, src.getWidth(), src.getHeight(), matrix, true);
    }

    public static boolean checkGL20Support(Context context) {
        EGL10 egl = (EGL10) EGLContext.getEGL();
        EGLDisplay display = egl.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl.eglInitialize(display, new int[2]);
        int[] num_config = new int[1];
        egl.eglChooseConfig(display, new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344}, new EGLConfig[10], 10, num_config);
        egl.eglTerminate(display);
        return num_config[0] > 0;
    }

    public static String joinArray(ArrayList<String> array) {
        StringBuilder builder = new StringBuilder();
        Iterator<String> it = array.iterator();
        while (it.hasNext()) {
            builder.append(it.next());
        }
        return builder.toString();
    }

    public static boolean hasCommonWord(String text1, String text2) {
        String[] words1 = text1.toLowerCase().split("\\s+");
        String[] words2 = text2.toLowerCase().split("\\s+");

        Set<String> set1 = new HashSet<>(Arrays.asList(words1));

        for (String word : words2) {
            if (set1.contains(word)) {
                return true;
            }
        }
        return false;
    }

    public interface SensorListener {
        void onSensorChanged(float x, float y, float z);
    }

    public static class SensorHandler implements android.hardware.SensorEventListener {

        private final android.hardware.SensorManager sensorManager;
        private final android.hardware.Sensor accelerometerSensor;
        private float lastX = 0f;
        private float lastY = 0f;
        private float lastZ = 0f;
        private final SensorListener listener;

        public SensorHandler(android.content.Context context, SensorListener listener) {
            this.listener = listener;
            sensorManager = (android.hardware.SensorManager) context.getSystemService(android.content.Context.SENSOR_SERVICE);
            accelerometerSensor = sensorManager.getDefaultSensor(android.hardware.Sensor.TYPE_ACCELEROMETER);
        }

        public void start() {
            if (accelerometerSensor != null) {
                sensorManager.registerListener(this, accelerometerSensor, android.hardware.SensorManager.SENSOR_DELAY_NORMAL);
            }
        }

        public void stop() {
            sensorManager.unregisterListener(this);
        }

        @Override
        public void onSensorChanged(android.hardware.SensorEvent event) {
            if (event.sensor.getType() == android.hardware.Sensor.TYPE_ACCELEROMETER) {
                float x = event.values[0];
                float y = event.values[1];
                float z = event.values[2];

                if (lastX != x || lastY != y || lastZ != z) {
                    listener.onSensorChanged(x, y, z);
                    lastX = x;
                    lastY = y;
                    lastZ = z;
                }
            }
        }

        @Override
        public void onAccuracyChanged(android.hardware.Sensor sensor, int accuracy) {}
    }

    public static Calendar convertStringToCalendar(String dateString) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");
            dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            Date date = dateFormat.parse(dateString);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            return calendar;
        } catch (ParseException e) {
            System.err.println("Error parsing date string: " + e.getMessage());
            return null;
        }
    }

    public static int getPlanetIcon(PlanetEnum planet) {
        switch (planet) {
            case Mercury:
                return R.drawable.mercury;
            case Venus:
                return R.drawable.venus;
            case Mars:
                return R.drawable.mars;
            case Jupiter:
                return R.drawable.jupiter;
            case Saturn:
                return R.drawable.saturn;
            case Uranus:
                return R.drawable.uranus;
            case Neptune:
                return R.drawable.neptune;
            case Earth:
            default:
                return R.drawable.earth;
        }
    }

    public static int timeToMinutes(String time) {
        try {
            if (time == null || !time.contains(":")) return 0;
            String[] parts = time.split(":");
            return (Integer.parseInt(parts[0].trim()) * 60) + Integer.parseInt(parts[1].trim());
        } catch (Exception e) { return 0; }
    }

    /**
     * Converte minutos totais de volta para "HH:mm".
     */
    public static String minutesToTime(int minutes) {
        int h = (minutes / 60) % 24;
        int m = minutes % 60;
        return String.format(Locale.getDefault(), "%02d:%02d", h, m);
    }

}
