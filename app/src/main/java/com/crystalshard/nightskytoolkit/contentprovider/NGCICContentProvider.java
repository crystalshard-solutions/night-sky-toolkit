package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.NGCICDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.NGCICTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes.dex */
public class NGCICContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.smeunier.contentprovider.ngcic";
    private static final String BASE_PATH = "ngcicobject";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/ngcicobject";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/ngcicobject";
    private static final int NGCICOBJECTS = 10;
    private static final int NGCICOBJECTS_LOCATION = 20;
    private static final int NGCICOBJECT_ID = 30;
    private NGCICDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.smeunier.contentprovider.ngcic/ngcicobject");
    public static final Uri SEARCH_URI = Uri.parse("content://com.smeunier.contentprovider.ngcic/ngcicobject/search/");
    public static final Uri SEARCHLOCATION_URI = Uri.parse("content://com.smeunier.contentprovider.ngcic/ngcicobject/searchbylocation/");
    public static final Uri FETCH_URI = Uri.parse("content://com.smeunier.contentprovider.ngcic/ngcicobject/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "ngcicobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "ngcicobject/searchbylocation/*", 20);
        sURIMatcher.addURI(AUTHORITY, "ngcicobject/fetch/#", 30);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = new NGCICDatabaseHelper(getContext());
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(NGCICTable.TABLE_NGCIC);
        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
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
        String[] available = {"id", "name", "otherdesignations", "constellation", "ra", "decl", NGCICTable.COLUMN_BMAG, NGCICTable.COLUMN_VMAG, NGCICTable.COLUMN_BV, "largediam", "smalldiam", NGCICTable.COLUMN_SURFACEBRIGHTNESS, "positionangle", NGCICTable.COLUMN_REDSHIFT, NGCICTable.COLUMN_REDSHIFTDISTANCE, "type"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}
