package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class NEADatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "nea.db";
    private static final int VERSION = 2;
    private static NEADatabaseHelper mInstance;

    // Constrói a instrução SQL dinamicamente usando suas próprias constantes
    private static final String CREATE_TABLE_NEA =
            "CREATE TABLE " + NEATable.TABLE_NEA + " (" +
                    NEATable.COLUMN_ID + " INTEGER PRIMARY KEY, " +
                    NEATable.COLUMN_NAME + " TEXT, " +
                    NEATable.COLUMN_PERIHELIONJD + " REAL, " +
                    NEATable.COLUMN_PERIHELIONDISTANCE + " REAL, " +
                    NEATable.COLUMN_PERIHELIONLONGITUDE + " REAL, " +
                    NEATable.COLUMN_ECCENTRICITY + " REAL, " +
                    NEATable.COLUMN_ASCENDINGNODE + " REAL, " +
                    NEATable.COLUMN_INCLINATION + " REAL, " +
                    NEATable.COLUMN_PERIOD + " REAL, " +
                    NEATable.COLUMN_SEMIMAJORAXIS + " REAL, " +
                    NEATable.COLUMN_ABSOLUTEMAGNITUDE + " REAL, " +
                    NEATable.COLUMN_SLOPEPARAMETER + " REAL" +
                    ");";

    public static synchronized NEADatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new NEADatabaseHelper(context.getApplicationContext());
        }
        return mInstance;
    }

    private NEADatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Dispara a criação da tabela vazia assim que o app tenta acessar o banco pela 1ª vez
        db.execSQL(CREATE_TABLE_NEA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Como a base inteira vem da internet sob demanda, não precisamos de scripts complexos de ALTER TABLE.
        // Se a versão do banco subir, implodimos a tabela antiga e geramos uma nova.
        db.execSQL("DROP TABLE IF EXISTS " + NEATable.TABLE_NEA);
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