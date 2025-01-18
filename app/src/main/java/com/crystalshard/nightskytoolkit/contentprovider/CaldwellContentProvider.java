package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.CaldwellDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.CaldwellTable;
import java.util.Arrays;
import java.util.HashSet;

public class CaldwellContentProvider extends ContentProvider {
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.caldwell/caldwellobject/all/");
    private static final String AUTHORITY = "com.crystalshard.contentprovider.caldwell";
    private static final String BASE_PATH = "caldwellobject";
    private static final int CALDWELLALLOBJECTS = 20;
    private static final int CALDWELLOBJECTS = 10;
    private static final int CALDWELLOBJECT_ID = 30;
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/caldwellobject";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/caldwellobject";
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.caldwell/caldwellobject");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.caldwell/caldwellobject/fetch/");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.caldwell/caldwellobject/search/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);
    private CaldwellDatabaseHelper database;

    static {
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/all/", 20);
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/fetch/#", 30);
    }

    public boolean onCreate() {
        this.database = new CaldwellDatabaseHelper(getContext());
        return false;
    }

    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(CaldwellTable.TABLE_CALDWELL);
        switch (sURIMatcher.match(uri)) {
            case 10:
                queryBuilder.appendWhere(CaldwellTable.COLUMN_NAME + "like '%" + uri.getLastPathSegment() + "%' OR " + CaldwellTable.COLUMN_OTHERDESIGNATIONS + " like '%" + uri.getLastPathSegment() + "%'");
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
        String[] available = {CaldwellTable.COLUMN_ID, CaldwellTable.COLUMN_NAME, CaldwellTable.COLUMN_OTHERDESIGNATIONS, CaldwellTable.COLUMN_CONSTELLATION, CaldwellTable.COLUMN_RA, CaldwellTable.COLUMN_DECLINATION, CaldwellTable.COLUMN_MAG, CaldwellTable.COLUMN_DIAMETERTEXT, CaldwellTable.COLUMN_LARGEDIAM, CaldwellTable.COLUMN_SMALLDIAM, CaldwellTable.COLUMN_POSITIONANGLE, CaldwellTable.COLUMN_DISTANCE, CaldwellTable.COLUMN_TYPE};
        if (projection != null) {
            if (!new HashSet<>(Arrays.asList(available)).containsAll(new HashSet<>(Arrays.asList(projection)))) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
