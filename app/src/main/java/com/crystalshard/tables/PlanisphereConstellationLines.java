package com.crystalshard.tables;

import android.content.Context;
import android.util.Log;
import com.crystalshard.nightskytoolkit.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PlanisphereConstellationLines {
    public ConstellationLineData[] constellationLines = new ConstellationLineData[340];

    public PlanisphereConstellationLines(Context context) {
        InputStream inputStream = context.getResources().openRawResource(R.raw.constlines);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int i = 0;
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null && i < constellationLines.length) {
                i++;
                String[] lineArr = line.split(",");
                if (lineArr.length >= 6) {
                    this.constellationLines[i - 1] = new ConstellationLineData();
                    this.constellationLines[i - 1].ra1 = Double.parseDouble(lineArr[2]);
                    this.constellationLines[i - 1].declination1 = Double.parseDouble(lineArr[3]);
                    this.constellationLines[i - 1].ra2 = Double.parseDouble(lineArr[4]);
                    this.constellationLines[i - 1].declination2 = Double.parseDouble(lineArr[5]);
                } else {
                    Log.e("PlanisphereConstellationLines", "Invalid line format: " + line);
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
