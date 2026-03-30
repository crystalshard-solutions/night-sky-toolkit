package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.CometsDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.CometsTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import androidx.annotation.NonNull;

public class CometsContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.comets";
    private static final String BASE_PATH = "comets";
    private static final int COMETOBJECTS = 10;
    private static final int COMETOBJECTSALL = 20;
    private static final int COMETOBJECT_ID = 30;
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/comets";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/comets";
    private CometsDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets");
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/all");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/search/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "comets/all", 20);
        sURIMatcher.addURI(AUTHORITY, "comets/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "comets/fetch/#", 30);
    }

    @Override
    public boolean onCreate() {
        this.database = new CometsDatabaseHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        //checkColumns(projection);
        queryBuilder.setTables("comets"); // Use o nome direto da tabela

        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case 10:
                queryBuilder.appendWhere("name LIKE '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        // O Android agora chama o onCreate do Helper automaticamente aqui se o banco não existir
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "500");

        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override
    public int bulkInsert(@NonNull Uri uri, @NonNull ContentValues[] values) {
        SQLiteDatabase db = this.database.getWritableDatabase();
        db.beginTransaction();
        int rowsInserted = 0;
        try {
            for (ContentValues value : values) {
                if (db.insert("comets", null, value) != -1) {
                    rowsInserted++;
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        if (getContext() != null) getContext().getContentResolver().notifyChange(uri, null);
        return rowsInserted;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        long id = sqlDB.insert(CometsTable.TABLE_COMETS, null, values);
        return Uri.parse(BASE_PATH + "/" + id);
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        int rowsDeleted = sqlDB.delete(CometsTable.TABLE_COMETS, null, null);
        return rowsDeleted;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        String[] available = {CometsTable.COLUMN_ID, CometsTable.COLUMN_NAME, CometsTable.COLUMN_COMETTYPE, CometsTable.COLUMN_PERIHELIONJD, CometsTable.COLUMN_PERIHELIONDISTANCE, CometsTable.COLUMN_PERIHELIONLONGITUDE, CometsTable.COLUMN_ECCENTRICITY, CometsTable.COLUMN_ASCENDINGNODE, CometsTable.COLUMN_INCLINATION, CometsTable.COLUMN_PERIOD, CometsTable.COLUMN_PERTURBEDEPOCHJD, CometsTable.COLUMN_ABSOLUTEMAGNITUDE, CometsTable.COLUMN_SLOPEPARAMETER};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}