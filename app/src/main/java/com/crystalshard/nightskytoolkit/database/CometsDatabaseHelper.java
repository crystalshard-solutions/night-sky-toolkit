package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class CometsDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "comets.db";
    private static final int VERSION = 2; // Incremente para 2 para limpar restos do banco antigo
    private static CometsDatabaseHelper mInstance;

    private static final String CREATE_TABLE_COMETS =
            "CREATE TABLE comets (" +
                    "id INTEGER PRIMARY KEY, " +
                    "name TEXT, " +
                    "cometType TEXT, " +
                    "perihelionJD REAL, " +
                    "perihelionDistance REAL, " +
                    "perihelionLongitude REAL, " +
                    "eccentricity REAL, " +
                    "ascendingNode REAL, " +
                    "inclination REAL, " +
                    "period REAL, " +
                    "perturbedEpochJD REAL, " +
                    "absoluteMagnitude REAL, " +
                    "slopeParameter REAL" +
                    ");";

    public static synchronized CometsDatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new CometsDatabaseHelper(context.getApplicationContext());
        }
        return mInstance;
    }

    public CometsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Cria a estrutura do zero. O arquivo assets/comets.db não é mais necessário.
        db.execSQL(CREATE_TABLE_COMETS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se a versão mudar, deletamos tudo para garantir que o novo esquema seja aplicado
        db.execSQL("DROP TABLE IF EXISTS comets");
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