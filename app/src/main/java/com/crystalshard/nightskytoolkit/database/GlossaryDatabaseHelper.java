package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class GlossaryDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "glossary.db";
    // Mantendo o nome de arquivo camuflado do seu legado
    //private static final String DATABASE_STORED_NAME = "glossary_{0}.mp3";
    private static final int VERSION = 6;

    private final Context context;

    public GlossaryDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;

        // Copia o banco do assets ANTES do SQLite tentar abri-lo
        checkAndCopyDatabase();
    }

    private void checkAndCopyDatabase() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);

        if (!dbFile.exists()) {
            // Garante que o diretório "databases" do app exista
            dbFile.getParentFile().mkdirs();

            try {
                copyDatabase(dbFile);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Falha ao copiar o banco de dados do Glossário", e);
            }
        }
    }

    private String getAssetFileName() {
        // Se o aparelho estiver em português, puxa o banco BR. Senão, vai de EN.
        if (java.util.Locale.getDefault().getLanguage().startsWith("pt")) {
            return "glossary_br.mp3";
        }
        return "glossary_en.mp3";
    }

    private void copyDatabase(File dbFile) throws java.io.IOException {
        String assetName = getAssetFileName();

        try (java.io.InputStream in = context.getAssets().open(assetName);
             java.io.OutputStream out = new java.io.FileOutputStream(dbFile)) {

            byte[] buffer = new byte[1024];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Vazio de propósito. O banco já vem estruturado do assets.
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se a versão subir, apagamos o banco velho e forçamos a cópia do novo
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