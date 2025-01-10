package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;

import com.crystalshard.nightskytoolkit.database.MessierDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.MessierTable;

import java.util.Arrays;
import java.util.HashSet;

public class MessierContentProvider extends ContentProvider {
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/all/");
    private static final String AUTHORITY = "com.crystalshard.contentprovider.messier";
    private static final String BASE_PATH = "messierobject";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/messierobject";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/messierobject";
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/fetch/");
    private static final int MESSIERALLOBJECTS = 20;
    private static final int MESSIEROBJECTS = 10;
    private static final int MESSIEROBJECT_ID = 30;
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/search/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);
    private MessierDatabaseHelper database;

    static {
        sURIMatcher.addURI(AUTHORITY, "messierobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "messierobject/all/", 20);
        sURIMatcher.addURI(AUTHORITY, "messierobject/fetch/#", 30);
    }

    public boolean onCreate() {
        this.database = new MessierDatabaseHelper(getContext());
        return false;
    }

    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(MessierTable.TABLE_MESSIER);
        switch (sURIMatcher.match(uri)) {
            case 10:
                queryBuilder.appendWhere("name like '%" + uri.getLastPathSegment() + "%' OR " + "otherdesignations" + " like '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        Cursor cursor = queryBuilder.query(this.database.getReadableDatabase(), projection, selection, selectionArgs, (String) null, (String) null, sortOrder, "200");
        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    public String getType(Uri uri) {
        return null;
    }

    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        String[] available = {"id", "name", "otherdesignations", "constellation", "ra", "decl", "mag", "diametertext", "largediam", "smalldiam", "positionangle", "distance", "type"};
        if (projection != null) {
            if (!new HashSet<>(Arrays.asList(available)).containsAll(new HashSet<>(Arrays.asList(projection)))) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
