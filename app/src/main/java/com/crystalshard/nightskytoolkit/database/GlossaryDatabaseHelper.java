package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.crystalshard.utils.Utility;

import java.io.File;
import java.io.IOException;

public class GlossaryDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "glossary.db";
    private static final String PREFS_NAME = "GlossaryPrefs";
    private static final String KEY_DB_LANG = "db_language";
    private static final int VERSION = 6;

    private final Context context;

    public GlossaryDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
        // A verificação saiu do construtor para evitar o travamento do Singleton.
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        String currentLang = Utility.GetLanguage(context).startsWith("pt") ? "pt" : "en";
        String savedLang = prefs.getString(KEY_DB_LANG, "");

        // Se o arquivo sumiu ou o idioma da interface ficou diferente do banco salvo
        if (!dbFile.exists() || !currentLang.equals(savedLang)) {
            dbFile.getParentFile().mkdirs();

            // Fecha qualquer conexão aberta antes de apagar o arquivo físico
            close();

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile, currentLang);
                prefs.edit().putString(KEY_DB_LANG, currentLang).apply();
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Falha ao copiar o banco de dados do Glossário no idioma: " + currentLang, e);
            }
        }
    }

    private void copyDatabase(File dbFile, String lang) throws java.io.IOException {
        String assetName = lang + "/glossary.mp3";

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
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        if (dbFile.exists()) {
            dbFile.delete();
        }
        try {
            String currentLang = Utility.GetLanguage(context).startsWith("pt") ? "pt" : "en";
            copyDatabase(dbFile, currentLang);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}