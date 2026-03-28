package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class VariableStarsDatabaseHelper extends SQLiteOpenHelper {
    private static File DATABASE_FILE = null;
    private static final String DATABASE_NAME = "variablestars.db";
    private static final String DATABASE_STORED_NAME = "variablestars.mp3";
    private static final int VERSION = 6;
    private static VariableStarsDatabaseHelper mInstance;
    private boolean mInvalidDatabaseFile;
    private boolean mIsUpgraded;
    private int mOpenConnections;

    public static synchronized VariableStarsDatabaseHelper getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new VariableStarsDatabaseHelper(context.getApplicationContext());
        }
        return mInstance;
    }

    public VariableStarsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.mInvalidDatabaseFile = false;
        this.mIsUpgraded = false;
        this.mOpenConnections = 0;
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
                doUpgrade();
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
            try {
                throw th;
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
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

    private void doUpgrade() {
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

    private void copyDatabase(Context context) throws Throwable {
        AssetManager assetManager = context.getResources().getAssets();
        InputStream in = null;
        OutputStream out = null;
        Throwable th;
        try {
            in = assetManager.open(DATABASE_STORED_NAME);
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
            db.execSQL("PRAGMA user_version = 6");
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
