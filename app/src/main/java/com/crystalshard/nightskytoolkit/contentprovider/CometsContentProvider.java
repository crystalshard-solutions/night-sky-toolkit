package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;

import com.crystalshard.nightskytoolkit.database.CometsDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.CometsTable;

import java.util.Arrays;
import java.util.HashSet;

public class CometsContentProvider extends ContentProvider {
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/all");
    private static final String AUTHORITY = "com.crystalshard.contentprovider.comets";
    private static final String BASE_PATH = "comets";
    private static final int COMETOBJECTS = 10;
    private static final int COMETOBJECTSALL = 20;
    private static final int COMETOBJECT_ID = 30;
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/comets";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/comets";
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/fetch/");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.comets/comets/search/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);
    private CometsDatabaseHelper database;

    static {
        sURIMatcher.addURI(AUTHORITY, "comets/all", 20);
        sURIMatcher.addURI(AUTHORITY, "comets/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "comets/fetch/#", 30);
    }

    public boolean onCreate() {
        this.database = new CometsDatabaseHelper(getContext());
        return false;
    }

    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(CometsTable.TABLE_COMETS);
        switch (sURIMatcher.match(uri)) {
            case 10:
                queryBuilder.appendWhere("name like '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        Cursor cursor = queryBuilder.query(this.database.getReadableDatabase(), projection, selection, selectionArgs, (String) null, (String) null, sortOrder, "500");
        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    public String getType(Uri uri) {
        return null;
    }

    public Uri insert(Uri uri, ContentValues values) {
        return Uri.parse("comets/" + this.database.getWritableDatabase().insert(CometsTable.TABLE_COMETS, (String) null, values));
    }

    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return this.database.getWritableDatabase().delete(CometsTable.TABLE_COMETS, (String) null, (String[]) null);
    }

    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        String[] available = {"id", "name", CometsTable.COLUMN_COMETTYPE, "perihelionJD", "perihelionDistance", "perihelionLongitude", "eccentricity", "ascendingNode", "inclination", "period", CometsTable.COLUMN_PERTURBEDEPOCHJD, "absoluteMagnitude", "slopeParameter"};
        if (projection != null) {
            if (!new HashSet<>(Arrays.asList(available)).containsAll(new HashSet<>(Arrays.asList(projection)))) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
