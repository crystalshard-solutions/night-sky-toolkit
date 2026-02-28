package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class SatellitesDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "satellites.db";
    private static final int DATABASE_VERSION = 1;
    private static String DB_PATH = "";
    private final Context mContext;
    private static SatellitesDatabaseHelper mInstance;

    // Use os nomes das colunas conforme seu código SatellitesSearchFragment espera
    // Baseado nos seus logs anteriores e no código do Fragment
    private static final String CREATE_TABLE_SATELLITES = "CREATE TABLE IF NOT EXISTS satellites (" +
            "_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "name TEXT, " +
            "norad_id TEXT, " +
            "international_identifier TEXT, " +
            "classification_type TEXT, " + // Coluna crucial para o filtro de categoria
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

    public SatellitesDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.mContext = context;
        this.DB_PATH = context.getDatabasePath(DATABASE_NAME).getAbsolutePath();

        try {
            createDataBase();
        } catch (IOException e) {
            Log.e("SatDBHelper", "Erro ao criar DB", e);
        }
    }

    public void createDataBase() throws IOException {
        boolean dbExist = checkDataBase();
        if (!dbExist) {
            this.getReadableDatabase();
            this.close();
            try {
                copyDataBase();
            } catch (IOException e) {
                // Se não tiver arquivo no assets, apenas loga e segue a vida.
                // O onOpen vai criar a tabela vazia de qualquer jeito.
                Log.e("SatDBHelper", "Aviso: Arquivo de assets não encontrado ou erro na cópia. Criando novo.");
            }
        }
    }

    private boolean checkDataBase() {
        File dbFile = new File(DB_PATH);
        return dbFile.exists() && dbFile.length() > 0;
    }

    private void copyDataBase() throws IOException {
        InputStream myInput = mContext.getAssets().open(DATABASE_NAME);
        OutputStream myOutput = new FileOutputStream(DB_PATH);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = myInput.read(buffer)) > 0) {
            myOutput.write(buffer, 0, length);
        }
        myOutput.flush();
        myOutput.close();
        myInput.close();
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);

        // VERIFICAÇÃO DE SEGURANÇA:
        // Verifica se a tabela 'satellites' existe. Se não existir (por causa do DB antigo), cria ela.
        if (!isTableExists(db, "satellites")) {
            Log.w("SatDBHelper", "Tabela 'satellites' não encontrada no arquivo. Criando estrutura nova...");
            db.execSQL(CREATE_TABLE_SATELLITES);
        }
    }

    private boolean isTableExists(SQLiteDatabase db, String tableName) {
        Cursor cursor = db.rawQuery("SELECT DISTINCT tbl_name FROM sqlite_master WHERE tbl_name = '"+tableName+"'", null);
        if(cursor!=null) {
            if(cursor.getCount()>0) {
                cursor.close();
                return true;
            }
            cursor.close();
        }
        return false;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Se o banco for criado do zero (sem cópia), cria a tabela
        db.execSQL(CREATE_TABLE_SATELLITES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Simplesmente recria a tabela no upgrade
        db.execSQL("DROP TABLE IF EXISTS satellites");
        onCreate(db);
    }
}