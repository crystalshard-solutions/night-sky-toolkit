package com.crystalshard.tables;

import android.content.Context;
import android.util.Log;
import com.crystalshard.nightskytoolkit.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PlanisphereStars {
    public StarData[] stars = new StarData[999];

    public PlanisphereStars(Context context) {
        InputStream inputStream = context.getResources().openRawResource(R.raw.planispherestars);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int i = 0;
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null && i < stars.length) {
                i++;
                String[] lineArr = line.split(",");
                if (lineArr.length > 4) {
                    this.stars[i - 1] = new StarData();
                    this.stars[i - 1].name = lineArr[1];
                    this.stars[i - 1].ra = Double.parseDouble(lineArr[2]);
                    this.stars[i - 1].declination = Double.parseDouble(lineArr[3]);
                    this.stars[i - 1].magnitude = Double.parseDouble(lineArr[4]);
                    if (lineArr.length > 5) {
                        this.stars[i - 1].commonName = lineArr[5];
                    } else {
                        this.stars[i - 1].commonName = "";
                    }
                } else {
                    Log.e("PlanisphereStars", "Invalid line format: " + line);
                }
            }
        } catch (IOException e) {
            Log.e("PlanisphereStars", "Error reading constellation lines", e);
        } catch (NumberFormatException e) {
            Log.e("PlanisphereStars", "Error parsing constellation line data", e);
        } finally {
            try {
                inputStream.close();
            } catch (IOException ignored) {}
        }
    }
}