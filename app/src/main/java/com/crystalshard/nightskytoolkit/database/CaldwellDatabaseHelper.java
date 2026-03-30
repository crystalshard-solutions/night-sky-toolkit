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

public class CaldwellDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "caldwell.db";
    private static final String PREFS_NAME = "CaldwellPrefs";
    private static final String KEY_DB_LANG = "db_language";
    private static final int VERSION = 5;

    private final Context context;

    public CaldwellDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    public void checkAndCopyDatabaseIfNeeded() {
        File dbFile = context.getDatabasePath(DATABASE_NAME);
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        // Define o idioma atual baseado na utilitária que corrigimos
        String currentLang = Utility.GetLanguage(context).startsWith("pt") ? "pt" : "en";
        String savedLang = prefs.getString(KEY_DB_LANG, "");

        if (!dbFile.exists() || !currentLang.equals(savedLang)) {
            dbFile.getParentFile().mkdirs();

            close(); // Fecha conexões antes de deletar

            if (dbFile.exists()) {
                dbFile.delete();
            }

            try {
                copyDatabase(dbFile, currentLang);
                prefs.edit().putString(KEY_DB_LANG, currentLang).apply();
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Falha ao extrair banco Caldwell (" + currentLang + ")", e);
            }
        }
    }

    private void copyDatabase(File dbFile, String lang) throws IOException {
        // Assume que os bancos estão em assets/pt/caldwell.db e assets/en/caldwell.db
        String assetName = lang + "/caldwell.db";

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
        // Vazio: o banco vem pronto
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