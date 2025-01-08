package com.crystalshard.nightskytoolkit.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

import java.io.File;

public class CometsDatabaseHelper extends SQLiteOpenHelper {
    private static File DATABASE_FILE = null;
    private static final String DATABASE_NAME = "comets.db";
    private static final String DATABASE_STORED_NAME = "comets.mp3";
    private static final int VERSION = 1;
    private static CometsDatabaseHelper mInstance;
    private boolean mInvalidDatabaseFile = false;
    private boolean mIsUpgraded = false;
    private int mOpenConnections = 0;

    public static synchronized CometsDatabaseHelper getInstance(Context context) {
        CometsDatabaseHelper cometsDatabaseHelper;
        synchronized (CometsDatabaseHelper.class) {
            if (mInstance == null) {
                mInstance = new CometsDatabaseHelper(context.getApplicationContext());
            }
            cometsDatabaseHelper = mInstance;
        }
        return cometsDatabaseHelper;
    }

    public CometsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 1);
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

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002d A[SYNTHETIC, Splitter:B:12:0x002d] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0032 A[SYNTHETIC, Splitter:B:15:0x0032] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004d A[SYNTHETIC, Splitter:B:30:0x004d] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0052 A[SYNTHETIC, Splitter:B:33:0x0052] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void copyDatabase(Context r9) {
        /*
            r8 = this;
            r7 = 0
            android.content.res.Resources r6 = r9.getResources()
            android.content.res.AssetManager r0 = r6.getAssets()
            r2 = 0
            r3 = 0
            java.lang.String r6 = "comets.mp3"
            java.io.InputStream r2 = r0.open(r6)     // Catch:{ IOException -> 0x0063, all -> 0x004a }
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x0063, all -> 0x004a }
            java.io.File r6 = DATABASE_FILE     // Catch:{ IOException -> 0x0063, all -> 0x004a }
            r4.<init>(r6)     // Catch:{ IOException -> 0x0063, all -> 0x004a }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r6]     // Catch:{ IOException -> 0x0029, all -> 0x0060 }
            r5 = 0
        L_0x001d:
            int r5 = r2.read(r1)     // Catch:{ IOException -> 0x0029, all -> 0x0060 }
            r6 = -1
            if (r5 == r6) goto L_0x003b
            r6 = 0
            r4.write(r1, r6, r5)     // Catch:{ IOException -> 0x0029, all -> 0x0060 }
            goto L_0x001d
        L_0x0029:
            r6 = move-exception
            r3 = r4
        L_0x002b:
            if (r2 == 0) goto L_0x0030
            r2.close()     // Catch:{ IOException -> 0x0058 }
        L_0x0030:
            if (r3 == 0) goto L_0x0035
            r3.close()     // Catch:{ IOException -> 0x005a }
        L_0x0035:
            r8.setDatabaseVersion()
            r8.mInvalidDatabaseFile = r7
            return
        L_0x003b:
            if (r2 == 0) goto L_0x0040
            r2.close()     // Catch:{ IOException -> 0x0056 }
        L_0x0040:
            if (r4 == 0) goto L_0x0065
            r4.close()     // Catch:{ IOException -> 0x0047 }
            r3 = r4
            goto L_0x0035
        L_0x0047:
            r6 = move-exception
            r3 = r4
            goto L_0x0035
        L_0x004a:
            r6 = move-exception
        L_0x004b:
            if (r2 == 0) goto L_0x0050
            r2.close()     // Catch:{ IOException -> 0x005c }
        L_0x0050:
            if (r3 == 0) goto L_0x0055
            r3.close()     // Catch:{ IOException -> 0x005e }
        L_0x0055:
            throw r6
        L_0x0056:
            r6 = move-exception
            goto L_0x0040
        L_0x0058:
            r6 = move-exception
            goto L_0x0030
        L_0x005a:
            r6 = move-exception
            goto L_0x0035
        L_0x005c:
            r7 = move-exception
            goto L_0x0050
        L_0x005e:
            r7 = move-exception
            goto L_0x0055
        L_0x0060:
            r6 = move-exception
            r3 = r4
            goto L_0x004b
        L_0x0063:
            r6 = move-exception
            goto L_0x002b
        L_0x0065:
            r3 = r4
            goto L_0x0035
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crystalshard.nightskytoolkit.database.CometsDatabaseHelper.copyDatabase(android.content.Context):void");
    }

    private void setDatabaseVersion() {
        SQLiteDatabase db = null;
        try {
            db = SQLiteDatabase.openDatabase(DATABASE_FILE.getAbsolutePath(), (SQLiteDatabase.CursorFactory) null, 0);
            db.execSQL("PRAGMA user_version = 1");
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
