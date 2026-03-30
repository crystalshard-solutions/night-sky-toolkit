package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class VariableStarsDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "variablestars.db";
    private static final String DATABASE_STORED_NAME = "en/variablestars.mp3";
    private static final int VERSION = 6;

    private final Context context;

    public VariableStarsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);

        if (!dbFile.exists()) {
            dbFile.getParentFile().mkdirs();

            // Fecha qualquer conexão pendente antes de sobrescrever o arquivo
            close();

            try {
                copyDatabase(dbFile);
            } catch (IOException e) {
                e.printStackTrace();
                // Lançamos o erro explicitamente para evitar que o app rode com um banco oco
                throw new RuntimeException("Falha ao extrair banco de estrelas variáveis. Verifique assets/" + DATABASE_STORED_NAME, e);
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
        // Vazio: o banco já vem populado dos assets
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