package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.CaldwellDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.CaldwellTable;
import java.util.Arrays;
import java.util.HashSet;

public class CaldwellContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.caldwell";
    private static final int CALDWELLALLOBJECTS = 20;
    private static final int CALDWELLOBJECTS = 10;
    private static final int CALDWELLOBJECT_ID = 30;

    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/caldwellobject");
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/caldwellobject/search/");
    public static final Uri ALL_URI = Uri.parse("content://" + AUTHORITY + "/caldwellobject/all/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/caldwellobject/fetch/");

    private static final UriMatcher sURIMatcher = new UriMatcher(-1);
    private CaldwellDatabaseHelper database;

    static {
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/all/", 20);
        sURIMatcher.addURI(AUTHORITY, "caldwellobject/fetch/#", 30);
    }

    @Override
    public boolean onCreate() {
        this.database = new CaldwellDatabaseHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(CaldwellTable.TABLE_CALDWELL);

        switch (sURIMatcher.match(uri)) {
            case 10:
                // Espaço adicionado antes do 'LIKE' para evitar erro de sintaxe
                queryBuilder.appendWhere(CaldwellTable.COLUMN_NAME + " LIKE '%" + uri.getLastPathSegment() + "%' OR " +
                        CaldwellTable.COLUMN_OTHERDESIGNATIONS + " LIKE '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                break;
            case 30:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        // Garante que o banco está no idioma certo antes de ler
        this.database.checkAndCopyDatabaseIfNeeded();

        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "200");

        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override public String getType(Uri uri) { return null; }
    @Override public Uri insert(Uri uri, ContentValues values) { return null; }
    @Override public int delete(Uri uri, String selection, String[] selectionArgs) { return 0; }
    @Override public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) { return 0; }

    private void checkColumns(String[] projection) {
        String[] available = {CaldwellTable.COLUMN_ID, CaldwellTable.COLUMN_NAME, CaldwellTable.COLUMN_OTHERDESIGNATIONS,
                CaldwellTable.COLUMN_CONSTELLATION, CaldwellTable.COLUMN_RA, CaldwellTable.COLUMN_DECLINATION,
                CaldwellTable.COLUMN_MAG, CaldwellTable.COLUMN_DIAMETERTEXT, CaldwellTable.COLUMN_LARGEDIAM,
                CaldwellTable.COLUMN_SMALLDIAM, CaldwellTable.COLUMN_POSITIONANGLE, CaldwellTable.COLUMN_DISTANCE,
                CaldwellTable.COLUMN_TYPE};
        if (projection != null) {
            HashSet<String> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}