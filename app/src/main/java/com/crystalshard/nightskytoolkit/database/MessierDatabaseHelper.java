package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.crystalshard.utils.Utility;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.HashSet;

public class MessierDatabaseHelper extends SQLiteOpenHelper {
    private static File DATABASE_FILE = null;
    private static final String DATABASE_NAME = "messier.db";
    private static final String DATABASE_STORED_NAME = "messier_{0}.db";
    private static final int VERSION = 5;
    private static MessierDatabaseHelper mInstance;
    private String languageCode;
    private boolean mInvalidDatabaseFile;
    private boolean mIsUpgraded;
    private int mOpenConnections;

    public static synchronized MessierDatabaseHelper getInstance(Context context) {
        MessierDatabaseHelper messierDatabaseHelper;
        synchronized (MessierDatabaseHelper.class) {
            if (mInstance == null) {
                mInstance = new MessierDatabaseHelper(context.getApplicationContext());
            }
            messierDatabaseHelper = mInstance;
        }
        return messierDatabaseHelper;
    }

    public MessierDatabaseHelper(Context context) {
        super(context, DATABASE_NAME,  null, VERSION);

        DATABASE_FILE = context.getDatabasePath(DATABASE_NAME);
        Log.d("MessierDatabaseHelper", "Banco de dados localizado em: " + DATABASE_FILE.getAbsolutePath());
        if (!DATABASE_FILE.exists()) {
            Log.d("MessierDatabaseHelper", "Banco de dados não encontrado, iniciando cópia");
            copyDatabase(context);
        } else {
            Log.d("MessierDatabaseHelper", "Banco de dados já existe");
        }

        this.mInvalidDatabaseFile = false;
        this.mIsUpgraded = false;
        this.mOpenConnections = 0;
        this.languageCode = Utility.GetLanguage(context);
        SQLiteDatabase db = null;
        try {
            db = getReadableDatabase();
            if (db != null) {
                db.close();
            }
            DATABASE_FILE = context.getDatabasePath(DATABASE_NAME);
            if (this.mInvalidDatabaseFile) {
                copyDatabase(context);
            }
            if (this.mIsUpgraded) {
                doUpgrade(context);
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        } catch (SQLiteException e) {
            if (db != null && db.isOpen()) {
                db.close();
            }
        } catch (Throwable th) {
            if (db != null && db.isOpen()) {
                db.close();
            }
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        this.mInvalidDatabaseFile = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase database, int old_version, int new_version) {
        this.mInvalidDatabaseFile = true;
        this.mIsUpgraded = true;
    }

    private void doUpgrade(Context context) {
        if (DATABASE_FILE.exists()) {
            DATABASE_FILE.delete();
        }
        copyDatabase(context);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        this.mOpenConnections++;
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        this.mOpenConnections--;
        if (this.mOpenConnections == 0) {
            super.close();
        }
    }

    private void copyDatabase(Context context) {
        Log.d("MessierDatabaseHelper", "Iniciando cópia do banco de dados dos assets");
        AssetManager assetManager = context.getResources().getAssets();
        InputStream in = null;
        OutputStream out = null;
        Throwable th;
        try {
            String assetPath = Utility.GetLocalisedFilename(this.languageCode, DATABASE_STORED_NAME);
            Log.d("MessierDatabaseHelper", "Arquivo de origem: " + assetPath);
            in = assetManager.open(Utility.GetLocalisedFilename(this.languageCode, DATABASE_STORED_NAME));
            Log.d("MessierDatabaseHelper", "Abrindo arquivo de destino: " + DATABASE_FILE.getAbsolutePath());
            OutputStream out2 = new FileOutputStream(DATABASE_FILE);
            try {
                byte[] buffer = new byte[1024];
                while (true) {
                    int read = in.read(buffer);
                    if (read == -1) {
                        break;
                    } else {
                        out2.write(buffer, 0, read);
                    }
                    Log.d("MessierDatabaseHelper", "Banco de dados copiado com sucesso");
                }
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException e) {
                    }
                }
                if (out2 != null) {
                    try {
                        out2.close();
                    } catch (IOException e2) {
                    }
                }
            } catch (IOException e3) {
                Log.e("MessierDatabaseHelper", "Erro ao copiar banco de dados: " + e3.getMessage(), e3);
                out = out2;
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException e4) {
                    }
                }
                if (out != null) {
                    try {
                        out.close();
                    } catch (IOException e5) {
                    }
                }
                setDatabaseVersion();
                this.mInvalidDatabaseFile = false;
            } catch (Throwable throwable) {
                th = throwable;
                out = out2;
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException e6) {
                    }
                }
                if (out == null) {
                    throw throwable;
                }
                try {
                    out.close();
                    throw throwable;
                } catch (IOException e7) {
                    throw throwable;
                }
            }
        } catch (IOException e8) {
        } catch (Throwable th2) {
            th = th2;
        }
        setDatabaseVersion();
        this.mInvalidDatabaseFile = false;
    }

    private void setDatabaseVersion() {
        SQLiteDatabase db = null;
        try {
            db = SQLiteDatabase.openDatabase(DATABASE_FILE.getAbsolutePath(), null, 0);
            db.execSQL("PRAGMA user_version = 5");
            if (db != null && db.isOpen()) {
                db.close();
            }
        } catch (SQLiteException e) {
            if (db != null && db.isOpen()) {
                db.close();
            }
        } catch (Throwable th) {
            if (db != null && db.isOpen()) {
                db.close();
            }
            throw th;
        }
    }


}