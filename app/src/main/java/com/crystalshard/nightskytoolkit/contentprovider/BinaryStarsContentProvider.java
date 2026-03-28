package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.BinaryStarsDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.BinaryStarsTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class BinaryStarsContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.binarystars";
    private static final String BASE_PATH = "binarystars";
    private static final int BINARYSTAROBJECTS = 10;
    private static final int BINARYSTAROBJECTS_LOCATION = 20;
    private static final int BINARYSTAROBJECT_ID = 30;
    private static final int BINARYSTAROBJECTS_ALL = 40;
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/binarystars";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/binarystars";
    private BinaryStarsDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.binarystars/binarystars");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.binarystars/binarystars/search/");
    public static final Uri SEARCHLOCATION_URI = Uri.parse("content://com.crystalshard.contentprovider.binarystars/binarystars/searchbylocation/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.binarystars/binarystars/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "binarystars", BINARYSTAROBJECTS_ALL);
        sURIMatcher.addURI(AUTHORITY, "binarystars/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "binarystars/searchbylocation/*", 20);
        sURIMatcher.addURI(AUTHORITY, "binarystars/fetch/#", 30);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = new BinaryStarsDatabaseHelper(getContext());
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(BinaryStarsTable.TABLE_BINARYSTARS);
        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case BINARYSTAROBJECTS_ALL:
                break;
            case 10:
                queryBuilder.appendWhere("name like '%" + uri.getLastPathSegment() + "%' OR otherdesignations like '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                String[] valsStr = uri.getLastPathSegment().split(",");
                double[] vals = new double[valsStr.length];
                for (int i = 0; i < valsStr.length; i++) {
                    vals[i] = Double.parseDouble(valsStr[i]);
                }
                queryBuilder.appendWhere("ra >= " + String.valueOf(vals[0] - (vals[2] / 15.0d)) + " AND ra <= " + String.valueOf(vals[0] + (vals[2] / 15.0d)) + " AND decl >= " + String.valueOf(vals[1] - vals[2]) + " AND decl <= " + String.valueOf(vals[1] + vals[2]));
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
        String[] available = {"id", "name", "otherdesignations", "ra", "decl", BinaryStarsTable.COLUMN_MAGA, BinaryStarsTable.COLUMN_MAGB, "period", "sma", "inclination", "ascendingNode", "eccentricity", BinaryStarsTable.COLUMN_PERIASTRONTIME, BinaryStarsTable.COLUMN_PERIASTRONLONG, BinaryStarsTable.COLUMN_GRADE};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
