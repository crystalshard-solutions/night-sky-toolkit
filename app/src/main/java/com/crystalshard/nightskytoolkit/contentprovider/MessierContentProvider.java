package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.MessierDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.MessierTable;
import java.util.Arrays;
import java.util.HashSet;

public class MessierContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.messier";
    private static final String BASE_PATH = "messierobject";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/messierobject";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/messierobject";
    private static final int MESSIERALLOBJECTS = 20;
    private static final int MESSIEROBJECTS = 10;
    private static final int MESSIEROBJECT_ID = 30;
    private MessierDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/search/");
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/all/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "messierobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "messierobject/all/", 20);
        sURIMatcher.addURI(AUTHORITY, "messierobject/fetch/#", 30);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {

        this.database = new MessierDatabaseHelper(getContext());
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {

        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(MessierTable.TABLE_MESSIER);
        int uriType = sURIMatcher.match(uri);

        switch (uriType) {
            case 10:
            queryBuilder.appendWhere(MessierTable.COLUMN_NAME + " like '%" + uri.getLastPathSegment() + "%' OR " + MessierTable.COLUMN_OTHERDESIGNATIONS + " like '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "200");
        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        } else{
        }
        return cursor;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        String[] available = {MessierTable.COLUMN_ID, MessierTable.COLUMN_NAME, MessierTable.COLUMN_OTHERDESIGNATIONS, MessierTable.COLUMN_CONSTELLATION, MessierTable.COLUMN_RA, MessierTable.COLUMN_DECLINATION, MessierTable.COLUMN_MAG, MessierTable.COLUMN_DIAMETERTEXT, MessierTable.COLUMN_LARGEDIAM, MessierTable.COLUMN_SMALLDIAM, MessierTable.COLUMN_POSITIONANGLE, MessierTable.COLUMN_DISTANCE, MessierTable.COLUMN_TYPE};
        if (projection != null) {
            HashSet<String> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}