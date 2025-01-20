package com.crystalshard.tables;

import android.content.Context;
import com.crystalshard.nightskytoolkit.R;
import com.crystalshard.utils.Utility;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class PolarFinderConstellationNames {
    public String[] northNames = new String[3];
    public String[] southNames = new String[3];
    public EquatorialCoordinate[] northNamePoints = new EquatorialCoordinate[3];
    public EquatorialCoordinate[] southNamePoints = new EquatorialCoordinate[3];

    public PolarFinderConstellationNames(Context context) {
        int file;
        int file2;
        if (Utility.GetLanguage(context).equals("en")) {
            file = R.raw.polarnorthconstnames_en;
        } else {
            file = R.raw.polarnorthconstnames_br;
        }
        InputStream inputStream = context.getResources().openRawResource(file);
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        int i = 0;
        try {
            String line;
            while ((line = bufferedReader.readLine()) != null && i < 3) {
                String[] lineArr = line.split(",");
                this.northNames[i] = lineArr[0].trim();
                this.northNamePoints[i] = new EquatorialCoordinate(Double.parseDouble(lineArr[1]), Double.parseDouble(lineArr[2]));
                i++;
            }
            inputStream.close();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        if (Utility.GetLanguage(context).equals("en")) {
            file2 = R.raw.polarsouthconstnames_en;
        } else {
            file2 = R.raw.polarsouthconstnames_br;
        }
        InputStream inputStream2 = context.getResources().openRawResource(file2);
        InputStreamReader inputStreamReader2 = new InputStreamReader(inputStream2);
        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
        int i2 = 0;
        try {
            String line2;
            while ((line2 = bufferedReader2.readLine()) != null && i2 < 3) {
                String[] lineArr2 = line2.split(",");
                this.southNames[i2] = lineArr2[0].trim();
                this.southNamePoints[i2] = new EquatorialCoordinate(Double.parseDouble(lineArr2[1]), Double.parseDouble(lineArr2[2]));
                i2++;
            }
            inputStream2.close();
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }
}