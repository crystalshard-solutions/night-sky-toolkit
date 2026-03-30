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

public class NGCICContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.ngcic";
    private static final String BASE_PATH = "ngcicobject";

    private static final int NGCICOBJECTS = 10;
    private static final int NGCICOBJECTS_LOCATION = 20;
    private static final int NGCICOBJECT_ID = 30;
    private static final int NGCICOBJECTS_ALL = 40;

    private NGCICDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH);
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/search/");
    public static final Uri SEARCHLOCATION_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/searchbylocation/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/fetch/");

    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, BASE_PATH, NGCICOBJECTS_ALL);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/search/*", NGCICOBJECTS);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/searchbylocation/*", NGCICOBJECTS_LOCATION);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/fetch/#", NGCICOBJECT_ID);
    }

    @Override
    public boolean onCreate() {
        this.database = new NGCICDatabaseHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(NGCICTable.TABLE_NGCIC);

        int uriType = sURIMatcher.match(uri);
        String[] internalArgs = selectionArgs;

        switch (uriType) {
            case NGCICOBJECTS_ALL:
                break;
            case NGCICOBJECTS:
                // Uso de placeholders '?' para segurança contra caracteres especiais
                queryBuilder.appendWhere("name LIKE ? OR otherdesignations LIKE ?");
                String query = "%" + uri.getLastPathSegment() + "%";
                internalArgs = new String[]{query, query};
                break;
            case NGCICOBJECTS_LOCATION:
                String[] valsStr = uri.getLastPathSegment().split(",");
                double ra = Double.parseDouble(valsStr[0]);
                double decl = Double.parseDouble(valsStr[1]);
                double radius = Double.parseDouble(valsStr[2]);

                queryBuilder.appendWhere("ra >= " + (ra - (radius / 15.0d)) +
                        " AND ra <= " + (ra + (radius / 15.0d)) +
                        " AND decl >= " + (decl - radius) +
                        " AND decl <= " + (decl + radius));
                break;
            case NGCICOBJECT_ID:
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        // Garante a existência do banco antes da leitura
        this.database.checkAndCopyDatabaseIfNeeded();

        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, internalArgs, null, null, sortOrder, "100");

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
        String[] available = {"id", "name", "otherdesignations", "constellation", "ra", "decl",
                NGCICTable.COLUMN_BMAG, NGCICTable.COLUMN_VMAG, NGCICTable.COLUMN_BV,
                "largediam", "smalldiam", NGCICTable.COLUMN_SURFACEBRIGHTNESS,
                "positionangle", NGCICTable.COLUMN_REDSHIFT, NGCICTable.COLUMN_REDSHIFTDISTANCE, "type"};
        if (projection != null) {
            HashSet<String> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}