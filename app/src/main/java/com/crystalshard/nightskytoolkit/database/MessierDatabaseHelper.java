package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.crystalshard.utils.Utility;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class MessierDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "messier.db";
    private static final String PREFS_NAME = "MessierPrefs";
    private static final String KEY_DB_LANG = "db_language";
    private static final int VERSION = 5;

    private final Context context;

    public MessierDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Define o idioma exigido pela UI
        String currentLang = Utility.GetLanguage(context).startsWith("pt") ? "pt" : "en";
        String savedLang = prefs.getString(KEY_DB_LANG, "");

        // Se o arquivo não existir ou o idioma mudou, força a cópia
        if (!dbFile.exists() || !currentLang.equals(savedLang)) {
            dbFile.getParentFile().mkdirs();

            close(); // Fecha conexões ativas

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile, currentLang);
                prefs.edit().putString(KEY_DB_LANG, currentLang).apply();
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Falha ao extrair banco Messier (" + currentLang + ")", e);
            }
        }
    }

    private void copyDatabase(File dbFile, String lang) throws IOException {
        String assetName = lang + "/messier.db";

        try (InputStream in = context.getAssets().open(assetName);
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
        // Vazio: o banco já vem estruturado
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