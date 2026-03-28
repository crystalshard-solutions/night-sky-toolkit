package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.GlossaryDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.GlossaryTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class GlossaryContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.glossary";
    private static final String BASE_PATH = "glossary";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/glossary";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/glossary";
    private static final int GLOSSARYENTRIES = 10;
    private GlossaryDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.glossary/glossary");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.glossary/glossary/search/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "glossary/search/*", 10);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = new GlossaryDatabaseHelper(getContext());
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(GlossaryTable.TABLE_GLOSSARY);
        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case 10:
                queryBuilder.appendWhere("name like '" + uri.getLastPathSegment() + "%'");
                SQLiteDatabase db = this.database.getReadableDatabase();
                Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "100");
                if (cursor != null) {
                    cursor.setNotificationUri(getContext().getContentResolver(), uri);
                }
                return cursor;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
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
        String[] available = {"name", GlossaryTable.COLUMN_ENTRY};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
