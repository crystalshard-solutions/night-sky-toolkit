package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class CometsDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "comets.db";
    private static final String DATABASE_STORED_NAME = "comets.db"; // Garanta que o arquivo na pasta assets tem EXATAMENTE esse nome, em minúsculas
    private static final int VERSION = 1;

    private final Context context;

    public CometsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);

        if (!dbFile.exists()) {
            dbFile.getParentFile().mkdirs();

            // Fecha conexões fantasma antes de manipular o disco
            close();

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile);
            } catch (IOException e) {
                e.printStackTrace();
                // Aqui o app DEVE quebrar se falhar, expondo o erro real no logcat
                throw new RuntimeException("Falha ao extrair banco de cometas. O arquivo " + DATABASE_STORED_NAME + " existe na pasta assets?", e);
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
        // Vazio de propósito
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
        try {
            copyDatabase(dbFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}