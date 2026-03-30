package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class NGCICDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ngcic.db";
    private static final String DATABASE_STORED_NAME = "en/ngcic.mp3";
    private static final int VERSION = 6;

    private final Context context;

    public NGCICDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);

        if (!dbFile.exists()) {
            dbFile.getParentFile().mkdirs();

            // Fecha qualquer conexão aberta para liberar o arquivo no disco
            close();

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile);
            } catch (IOException e) {
                e.printStackTrace();
                // Forçamos o erro para não rodar com um banco "oco"
                throw new RuntimeException("Falha ao extrair banco NGC/IC. Verifique se assets/" + DATABASE_STORED_NAME + " existe.", e);
            }
        }
    }

    private void copyDatabase(File dbFile) throws IOException {
        try (InputStream in = context.getAssets().open(DATABASE_STORED_NAME);
             OutputStream out = new FileOutputStream(dbFile)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Vazio: o banco já vem pronto dos assets
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
        checkAndCopyDatabaseIfNeeded();
    }
}