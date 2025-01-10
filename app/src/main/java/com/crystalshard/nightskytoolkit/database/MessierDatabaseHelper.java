package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

import com.crystalshard.utils.Utility;

import java.io.File;

public class MessierDatabaseHelper extends SQLiteOpenHelper {
    private static File DATABASE_FILE = null;
    private static final String DATABASE_NAME = "messier.db";
    private static final String DATABASE_STORED_NAME = "messier_{0}.mp3";
    private static final int VERSION = 5;
    private static MessierDatabaseHelper mInstance;
    private String languageCode;
    private boolean mInvalidDatabaseFile = false;
    private boolean mIsUpgraded = false;
    private int mOpenConnections = 0;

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
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 5);
        this.languageCode = Utility.GetLanguage(context);
        SQLiteDatabase db = null;
        try {
            SQLiteDatabase db2 = getReadableDatabase();
            if (db2 != null) {
                db2.close();
            }
            DATABASE_FILE = context.getDatabasePath(DATABASE_NAME);
            if (this.mInvalidDatabaseFile) {
                copyDatabase(context);
            }
            if (this.mIsUpgraded) {
                doUpgrade();
            }
            if (db2 != null && db2.isOpen()) {
                db2.close();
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

    public void onCreate(SQLiteDatabase db) {
        this.mInvalidDatabaseFile = true;
    }

    public void onUpgrade(SQLiteDatabase database, int old_version, int new_version) {
        this.mInvalidDatabaseFile = true;
        this.mIsUpgraded = true;
    }

    private void doUpgrade() {
    }

    public synchronized void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        this.mOpenConnections++;
        if (!db.isReadOnly()) {
            db.execSQL("PRAGMA foreign_keys=ON;");
        }
    }

    public synchronized void close() {
        this.mOpenConnections--;
        if (this.mOpenConnections == 0) {
            super.close();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033 A[SYNTHETIC, Splitter:B:12:0x0033] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0038 A[SYNTHETIC, Splitter:B:15:0x0038] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0053 A[SYNTHETIC, Splitter:B:30:0x0053] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0058 A[SYNTHETIC, Splitter:B:33:0x0058] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void copyDatabase(Context r10) {
        /*
            r9 = this;
            r8 = 0
            android.content.res.Resources r6 = r10.getResources()
            android.content.res.AssetManager r0 = r6.getAssets()
            r2 = 0
            r3 = 0
            java.lang.String r6 = r9.languageCode     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            java.lang.String r7 = "messier_{0}.mp3"
            java.lang.String r6 = com.smeunier.utils.Utility.GetLocalisedFilename((java.lang.String) r6, (java.lang.String) r7)     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            java.io.InputStream r2 = r0.open(r6)     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            java.io.File r6 = DATABASE_FILE     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            r4.<init>(r6)     // Catch:{ IOException -> 0x0069, all -> 0x0050 }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r6]     // Catch:{ IOException -> 0x002f, all -> 0x0066 }
            r5 = 0
        L_0x0023:
            int r5 = r2.read(r1)     // Catch:{ IOException -> 0x002f, all -> 0x0066 }
            r6 = -1
            if (r5 == r6) goto L_0x0041
            r6 = 0
            r4.write(r1, r6, r5)     // Catch:{ IOException -> 0x002f, all -> 0x0066 }
            goto L_0x0023
        L_0x002f:
            r6 = move-exception
            r3 = r4
        L_0x0031:
            if (r2 == 0) goto L_0x0036
            r2.close()     // Catch:{ IOException -> 0x005e }
        L_0x0036:
            if (r3 == 0) goto L_0x003b
            r3.close()     // Catch:{ IOException -> 0x0060 }
        L_0x003b:
            r9.setDatabaseVersion()
            r9.mInvalidDatabaseFile = r8
            return
        L_0x0041:
            if (r2 == 0) goto L_0x0046
            r2.close()     // Catch:{ IOException -> 0x005c }
        L_0x0046:
            if (r4 == 0) goto L_0x006b
            r4.close()     // Catch:{ IOException -> 0x004d }
            r3 = r4
            goto L_0x003b
        L_0x004d:
            r6 = move-exception
            r3 = r4
            goto L_0x003b
        L_0x0050:
            r6 = move-exception
        L_0x0051:
            if (r2 == 0) goto L_0x0056
            r2.close()     // Catch:{ IOException -> 0x0062 }
        L_0x0056:
            if (r3 == 0) goto L_0x005b
            r3.close()     // Catch:{ IOException -> 0x0064 }
        L_0x005b:
            throw r6
        L_0x005c:
            r6 = move-exception
            goto L_0x0046
        L_0x005e:
            r6 = move-exception
            goto L_0x0036
        L_0x0060:
            r6 = move-exception
            goto L_0x003b
        L_0x0062:
            r7 = move-exception
            goto L_0x0056
        L_0x0064:
            r7 = move-exception
            goto L_0x005b
        L_0x0066:
            r6 = move-exception
            r3 = r4
            goto L_0x0051
        L_0x0069:
            r6 = move-exception
            goto L_0x0031
        L_0x006b:
            r3 = r4
            goto L_0x003b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.smeunier.nightskytools.database.MessierDatabaseHelper.copyDatabase(android.content.Context):void");
    }

    private void setDatabaseVersion() {
        SQLiteDatabase db = null;
        try {
            db = SQLiteDatabase.openDatabase(DATABASE_FILE.getAbsolutePath(), (SQLiteDatabase.CursorFactory) null, 0);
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
