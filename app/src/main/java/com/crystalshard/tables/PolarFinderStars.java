package com.crystalshard.tables;

import android.content.Context;
import android.util.Log;

import com.crystalshard.nightskytoolkit.R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PolarFinderStars {
    public StarData[] northStars = new StarData[19];
    public StarData[] southStars = new StarData[14];

    public PolarFinderStars(Context context) {
        InputStream inputStream = context.getResources().openRawResource(R.raw.polarnorthstars);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        int i = 0;
        String line;
        try {
            while ((line = bufferedReader.readLine()) != null && i < 21) {
                i++;
                String[] lineArr = line.split(",");
                if (lineArr.length > 4) {
                    this.northStars[i - 1] = new StarData();
                    this.northStars[i - 1].name = lineArr[0];
                    this.northStars[i - 1].ra = Double.parseDouble(lineArr[2]);
                    this.northStars[i - 1].declination = Double.parseDouble(lineArr[3]);
                    this.northStars[i - 1].magnitude = Double.parseDouble(lineArr[5]);
                    if (lineArr.length > 5) {
                        this.northStars[i - 1].commonName = lineArr[1];
                    } else {
                        this.northStars[i - 1].commonName = "";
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

        InputStream inputStream2 = context.getResources().openRawResource(R.raw.polarsouthstars);
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream2));
        int i2 = 0;
        String line2;
        try {
            while ((line2 = bufferedReader2.readLine()) != null && i2 < 17) {
                i2++;
                String[] lineArr = line2.split(",");
                if (lineArr.length > 4) {
                    this.southStars[i2 - 1] = new StarData();
                    this.southStars[i2 - 1].name = lineArr[0];
                    this.southStars[i2 - 1].ra = Double.parseDouble(lineArr[2]);
                    this.southStars[i2 - 1].declination = Double.parseDouble(lineArr[3]);
                    this.southStars[i2 - 1].magnitude = Double.parseDouble(lineArr[5]);
                    if (lineArr.length > 5) {
                        this.southStars[i2 - 1].commonName = lineArr[1];
                    } else {
                        this.southStars[i2 - 1].commonName = "";
                    }
                } else {
                    Log.e("PlanisphereStars", "Invalid line format: " + line2);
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
