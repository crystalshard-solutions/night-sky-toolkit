package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.content.res.AssetManager;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ObservationLogDatabaseHelper extends SQLiteOpenHelper {
    private static File DATABASE_FILE = null;
    private static final String DATABASE_NAME = "observinglog.db";
    private static final String DATABASE_STORED_NAME = "en/observinglog.mp3";
    private static final int VERSION = 10;
    private static ObservationLogDatabaseHelper mInstance;
    private int mOpenConnections = 0;

    public static synchronized ObservationLogDatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new ObservationLogDatabaseHelper(context.getApplicationContext());
        }
        return mInstance;
    }

    public ObservationLogDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        DATABASE_FILE = context.getDatabasePath(DATABASE_NAME);

        // Verifica se o arquivo físico existe no disco ANTES de abrir qualquer conexão
        if (!DATABASE_FILE.exists()) {
            copyDatabaseFromAssets(context);
        }
    }

    private void copyDatabaseFromAssets(Context context) {
        // Garante que o diretório 'databases' do aplicativo exista
        File dbDir = DATABASE_FILE.getParentFile();
        if (dbDir != null && !dbDir.exists()) {
            dbDir.mkdirs();
        }

        AssetManager assetManager = context.getResources().getAssets();
        try (InputStream in = assetManager.open(DATABASE_STORED_NAME);
             OutputStream out = new FileOutputStream(DATABASE_FILE)) {

            byte[] buffer = new byte[1024];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
        } catch (IOException e) {
            throw new RuntimeException("Falha ao extrair o banco de dados base do arquivo MP3.", e);
        }
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Como copiamos o banco antecipadamente, o SQLiteOpenHelper lerá o arquivo pronto
        // e este método só será disparado se a cópia falhar e o Android criar um banco vazio.
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old_version, int new_version) throws SQLException {
        if (old_version < 9) {
            try { db.execSQL("ALTER TABLE Eyepieces ADD COLUMN epfocaltype text;"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE Eyepieces ADD COLUMN maxifocallength real;"); } catch (Exception ignored) {}
        }
        if (old_version < 10) {
            db.execSQL("CREATE TABLE IF NOT EXISTS Mount(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, vendor TEXT, model TEXT, mounttype TEXT, trackingtype TEXT, notes TEXT);");
            try { db.execSQL("ALTER TABLE MiscEquipment ADD COLUMN equipmenttype text;"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE LogItems ADD COLUMN miscequipment2 integer;"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE LogItems ADD COLUMN miscequipment3 integer;"); } catch (Exception ignored) {}
            try { db.execSQL("ALTER TABLE LogItems ADD COLUMN mount integer;"); } catch (Exception ignored) {}
        }
    }

    @Override
    public synchronized void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        mOpenConnections++;
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }

    @Override
    public synchronized void close() {
        mOpenConnections--;
        if (mOpenConnections <= 0) {
            mOpenConnections = 0;
            super.close();
        }
    }
}