package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.crystalshard.nightskytoolkit.database.SatellitesDatabaseHelper;
import java.net.URLDecoder;

public class SatellitesContentProvider extends ContentProvider {

    private static final String AUTHORITY = "com.crystalshard.contentprovider.satellites";
    private static final String BASE_PATH = "satellites";

    private static final int SATELLITES_SEARCH = 10;
    private static final int SATELLITES_SEARCH_TYPE = 15;
    private static final int SATELLITES_ALL = 20;
    private static final int SATELLITES_ALL_TYPE = 25;
    private static final int SATELLITE_ID = 30;

    private SatellitesDatabaseHelper database;

    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH);
    public static final Uri ALL_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/all");
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/search/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/fetch/");
    public static final Uri SEARCHTYPE_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/searchtype/");
    public static final Uri ALLTYPE_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/alltype/");

    private static final UriMatcher sURIMatcher = new UriMatcher(UriMatcher.NO_MATCH);
    static {
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/all", SATELLITES_ALL);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/search/*", SATELLITES_SEARCH);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/searchtype/*", SATELLITES_SEARCH_TYPE);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/alltype/*", SATELLITES_ALL_TYPE);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/fetch/#", SATELLITE_ID);
    }

    @Override
    public boolean onCreate() {
        this.database = SatellitesDatabaseHelper.getInstance(getContext());
        return true;
    }

    @Override
    public Cursor query(@NonNull Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        queryBuilder.setTables("satellites");

        int uriType = sURIMatcher.match(uri);
        String[] internalArgs = selectionArgs;

        switch (uriType) {
            case SATELLITES_ALL:
                break;

            case SATELLITES_SEARCH:
                queryBuilder.appendWhere("name LIKE ?");
                internalArgs = appendToArgs(internalArgs, "%" + decode(uri.getLastPathSegment()) + "%");
                break;

            case SATELLITES_SEARCH_TYPE:
                queryBuilder.appendWhere("norad_id LIKE ?");
                internalArgs = appendToArgs(internalArgs, "%" + decode(uri.getLastPathSegment()) + "%");
                break;

            case SATELLITES_ALL_TYPE:
                queryBuilder.appendWhere("classification_type = ?");
                internalArgs = appendToArgs(internalArgs, decode(uri.getLastPathSegment()));
                break;

            case SATELLITE_ID:
                queryBuilder.appendWhere("_id = " + uri.getLastPathSegment());
                break;

            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        // O sistema agora chama o onCreate do Helper automaticamente aqui
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, internalArgs, null, null, sortOrder);

        if (getContext() != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override
    public Uri insert(@NonNull Uri uri, ContentValues values) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        long id = sqlDB.insert("satellites", null, values);
        if (id > 0) {
            Uri newUri = Uri.withAppendedPath(CONTENT_URI, String.valueOf(id));
            if (getContext() != null) getContext().getContentResolver().notifyChange(uri, null);
            return newUri;
        }
        return null;
    }

    @Override
    public int bulkInsert(@NonNull Uri uri, @NonNull ContentValues[] values) {
        SQLiteDatabase db = this.database.getWritableDatabase();
        db.beginTransaction();
        int rowsInserted = 0;
        try {
            for (ContentValues value : values) {
                if (db.insert("satellites", null, value) != -1) {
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
    public int delete(@NonNull Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        int rows = sqlDB.delete("satellites", selection, selectionArgs);
        if (getContext() != null) getContext().getContentResolver().notifyChange(uri, null);
        return rows;
    }

    @Override public String getType(@NonNull Uri uri) { return null; }
    @Override public int update(@NonNull Uri uri, ContentValues v, String s, String[] sa) { return 0; }

    private String decode(String val) {
        if (val == null) return "";
        try { return URLDecoder.decode(val, "utf-8"); } catch (Exception e) { return val; }
    }

    private String[] appendToArgs(String[] args, String newValue) {
        if (args == null) return new String[]{newValue};
        String[] newArgs = new String[args.length + 1];
        System.arraycopy(args, 0, newArgs, 0, args.length);
        newArgs[args.length] = newValue;
        return newArgs;
    }
}