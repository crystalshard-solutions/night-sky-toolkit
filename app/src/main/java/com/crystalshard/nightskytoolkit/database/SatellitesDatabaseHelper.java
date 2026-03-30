package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SatellitesDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "satellites.db";
    private static final int DATABASE_VERSION = 2; // Incrementei para garantir limpeza de restos anteriores
    private static SatellitesDatabaseHelper mInstance;

    private static final String CREATE_TABLE_SATELLITES = "CREATE TABLE satellites (" +
            "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT, " +
            "norad_id TEXT, " +
            "international_identifier TEXT, " +
            "classification_type TEXT, " + // Agora a coluna nasce aqui obrigatoriamente
            "class TEXT, " +
            "classification TEXT, " +
            "ascendingNode REAL, " +
            "bstar REAL, " +
            "eccentricity REAL, " +
            "epochJD REAL, " +
            "epochRevNumber REAL, " +
            "firstDerivativeMeanMotion REAL, " +
            "secondDerivativeMeanMotion REAL, " +
            "inclination REAL, " +
            "meanAnomaly REAL, " +
            "meanMotion REAL, " +
            "perigeeLongitude REAL" +
            ");";

    public static synchronized SatellitesDatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SatellitesDatabaseHelper(context.getApplicationContext());
        }
        return mInstance;
    }

    private SatellitesDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Cria a estrutura do zero no primeiro acesso
        db.execSQL(CREATE_TABLE_SATELLITES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se mudar a versão, limpa o cache para baixar dados novos com a nova estrutura
        db.execSQL("DROP TABLE IF EXISTS satellites");
        onCreate(db);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }
}