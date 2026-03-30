package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class BinaryStarsDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "binarystars.db";
    private static final String DATABASE_STORED_NAME = "en/binarystars.mp3";
    private static final int VERSION = 6;

    private final Context context;

    public BinaryStarsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);

        if (!dbFile.exists()) {
            dbFile.getParentFile().mkdirs();

            // Fecha qualquer conexão nativa antes de manipular o disco
            close();

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile);
            } catch (IOException e) {
                e.printStackTrace();
                // Quebra a execução intencionalmente para expor falhas de I/O no Release
                throw new RuntimeException("Falha ao extrair banco de estrelas binárias. O arquivo " + DATABASE_STORED_NAME + " existe na pasta assets?", e);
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
        // Vazio de propósito. O banco vem pronto do assets.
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