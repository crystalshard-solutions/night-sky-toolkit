package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.VariableStarsDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.VariableStarsTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class VariableStarsContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.variablestars";
    private static final String BASE_PATH = "variablestars";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/variablestars";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/variablestars";
    private static final int VARIABLESTAROBJECTS = 10;
    private static final int VARIABLESTAROBJECTS_LOCATION = 20;
    private static final int VARIABLESTAROBJECT_ID = 30;
    private static final int VARIABLESTAROBJECTS_ALL = 40;
    private VariableStarsDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.variablestars/variablestars");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.variablestars/variablestars/search/");
    public static final Uri SEARCHLOCATION_URI = Uri.parse("content://com.crystalshard.contentprovider.variablestars/variablestars/searchbylocation/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.variablestars/variablestars/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "variablestars", VARIABLESTAROBJECTS_ALL);
        sURIMatcher.addURI(AUTHORITY, "variablestars/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "variablestars/searchbylocation/*", 20);
        sURIMatcher.addURI(AUTHORITY, "variablestars/fetch/#", 30);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = new VariableStarsDatabaseHelper(getContext());
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(VariableStarsTable.TABLE_VARIABLESTARS);
        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case VARIABLESTAROBJECTS_ALL:
                break;
            case VARIABLESTAROBJECTS:
                queryBuilder.appendWhere("name like '%" + uri.getLastPathSegment() + "%'");
                break;
            case VARIABLESTAROBJECTS_LOCATION:
                String[] valsStr = uri.getLastPathSegment().split(",");
                double[] vals = new double[valsStr.length];
                for (int i = 0; i < valsStr.length; i++) {
                    vals[i] = Double.parseDouble(valsStr[i]);
                }
                queryBuilder.appendWhere("ra >= " + String.valueOf(vals[0] - (vals[2] / 15.0d)) + " AND ra <= " + String.valueOf(vals[0] + (vals[2] / 15.0d)) + " AND decl >= " + String.valueOf(vals[1] - vals[2]) + " AND decl <= " + String.valueOf(vals[1] + vals[2]));
                break;
            case VARIABLESTAROBJECT_ID:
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
        String[] available = {"id", "name", "ra", "decl", VariableStarsTable.COLUMN_MAGMAX, VariableStarsTable.COLUMN_MAGMIN1, VariableStarsTable.COLUMN_MAGMIN2, "period", VariableStarsTable.COLUMN_EPOCHMAX, VariableStarsTable.COLUMN_OUTBURSTYEAR, VariableStarsTable.COLUMN_PHOTOMETRICSYSTEM, VariableStarsTable.COLUMN_RISINGTIME, VariableStarsTable.COLUMN_SPECTRALTYPE, VariableStarsTable.COLUMN_VARIABLETYPE};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
