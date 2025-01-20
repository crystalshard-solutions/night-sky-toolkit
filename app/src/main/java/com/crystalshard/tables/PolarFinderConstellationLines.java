package com.crystalshard.tables;

import android.content.Context;
import android.util.Log;

import com.crystalshard.nightskytoolkit.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PolarFinderConstellationLines {
    public ConstellationLineData[] northConstellationLines = new ConstellationLineData[18];
    public ConstellationLineData[] southConstellationLines = new ConstellationLineData[12];

    public PolarFinderConstellationLines(Context context) {
        InputStream inputStream = context.getResources().openRawResource(R.raw.polarnorthconstlines);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int i = 0;
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null && i < 18) {
                i++;
                String[] lineArr = line.split(",");
                if (lineArr.length >= 6) {
                    this.northConstellationLines[i - 1] = new ConstellationLineData();
                    this.northConstellationLines[i - 1].ra1 = Double.parseDouble(lineArr[2]);
                    this.northConstellationLines[i - 1].declination1 = Double.parseDouble(lineArr[3]);
                    this.northConstellationLines[i - 1].ra2 = Double.parseDouble(lineArr[4]);
                    this.northConstellationLines[i - 1].declination2 = Double.parseDouble(lineArr[5]);
                } else {
                    Log.e("PolarConstellationLines", "Invalid line format: " + line);
                }
            }
        } catch (IOException e) {
            Log.e("PlanisphereConstellationLines", "Error reading constellation lines", e);
        } catch (NumberFormatException e) {
            Log.e("PlanisphereConstellationLines", "Error parsing constellation line data", e);
        } finally {
            try {
                inputStream.close();
            } catch (IOException ignored) {}
        }

        InputStream inputStream2 = context.getResources().openRawResource(R.raw.polarsouthconstlines);
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream2));
        int i2 = 0;
        String line2;
        try {
            while ((line2 = bufferedReader2.readLine()) != null && i2 < 19) {
                i2++;
                String[] lineArr = line2.split(",");
                if (lineArr.length >= 6) {
                    this.southConstellationLines[i2 - 1] = new ConstellationLineData();
                    this.southConstellationLines[i2 - 1].ra1 = Double.parseDouble(lineArr[2]);
                    this.southConstellationLines[i2 - 1].declination1 = Double.parseDouble(lineArr[3]);
                    this.southConstellationLines[i2 - 1].ra2 = Double.parseDouble(lineArr[4]);
                    this.southConstellationLines[i2 - 1].declination2 = Double.parseDouble(lineArr[5]);
                } else {
                    Log.e("PolarConstellationLines", "Invalid line format: " + line2);
                }
            }
        } catch (IOException e) {
            Log.e("PlanisphereConstellationLines", "Error reading constellation lines", e);
        } catch (NumberFormatException e) {
            Log.e("PlanisphereConstellationLines", "Error parsing constellation line data", e);
        } finally {
            try {
                inputStream.close();
            } catch (IOException ignored) {}
        }



    }
}
