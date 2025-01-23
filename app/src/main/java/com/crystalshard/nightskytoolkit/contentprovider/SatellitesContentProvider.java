package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.SatellitesDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class SatellitesContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.satellites";
    private static final String BASE_PATH = "satellites";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/satellites";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/satellites";
    private static final int SATELLITES = 10;
    private static final int SATELLITESALL = 20;
    private static final int SATELLITESALL_TYPE = 25;
    private static final int SATELLITES_TYPE = 15;
    private static final int SATELLITE_ID = 30;
    private SatellitesDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites");
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites/all");
    public static final Uri ALLTYPE_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites/alltype/");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites/search/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites/fetch/");
    public static final Uri SEARCHTYPE_URI = Uri.parse("content://com.crystalshard.contentprovider.satellites/satellites/searchtype/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "satellites/all", 20);
        sURIMatcher.addURI(AUTHORITY, "satellites/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "satellites/fetch/#", 30);
        sURIMatcher.addURI(AUTHORITY, "satellites/searchtype/*", 15);
        sURIMatcher.addURI(AUTHORITY, "satellites/alltype/*", 25);
    }

    @Override
    public boolean onCreate() {
        this.database = new SatellitesDatabaseHelper(getContext());
        return false;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(SatellitesTable.getTable());
        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case 10:
                String val = uri.getLastPathSegment();
                try {
                    val = URLDecoder.decode(uri.getLastPathSegment(), "utf-8");
                } catch (Exception ignored) {
                }
                queryBuilder.appendWhere("OBJECT_NAME like '%" + val + "%'");
                break;
            case 15:
                String[] arr = new String[2];
                try {
                    arr = URLDecoder.decode(uri.getLastPathSegment(), "utf-8").split("---");
                } catch (UnsupportedEncodingException ignored) {
                }
                queryBuilder.appendWhere("OBJECT_NAME like '%" + arr[1] + "%' and type = '" + arr[0] + "'");
                break;
            case 20:
                break;
            case 25:
                String val2 = uri.getLastPathSegment();
                try {
                    val2 = URLDecoder.decode(uri.getLastPathSegment(), "utf-8");
                } catch (Exception ignored) {
                }
                queryBuilder.appendWhere("type = '" + val2 + "'");
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "100");
        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        long id = sqlDB.insert(SatellitesTable.getTable(), null, values);
        return Uri.parse("satellites/" + id);
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        int rowsDeleted = sqlDB.delete(SatellitesTable.getTable(), null, null);
        return rowsDeleted;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        String[] available = {SatellitesTable.COLUMN_NAME, SatellitesTable.COLUMN_INTERNATIONALIDENTIFIER, SatellitesTable.COLUMN_EPOCH, SatellitesTable.COLUMN_MEANMOTION, SatellitesTable.COLUMN_ECCENTRICITY, SatellitesTable.COLUMN_INCLINATION, SatellitesTable.COLUMN_ASCENDINGNODE, SatellitesTable.COLUMN_PERIGEELONGITUDE, SatellitesTable.COLUMN_MEANANOMALY, SatellitesTable.COLUMN_EPHEMERIS_TYPE, SatellitesTable.COLUMN_CLASSIFICATION_TYPE, SatellitesTable.COLUMN_NORADID, SatellitesTable.COLUMN_ELEMENT_SET_NO, SatellitesTable.COLUMN_EPOCHREVNUMBER, SatellitesTable.COLUMN_BSTAR, SatellitesTable.COLUMN_FIRSTDERIVATIVEMEANMOTION, SatellitesTable.COLUMN_SECONDDERIVATIVEMEANMOTION};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}