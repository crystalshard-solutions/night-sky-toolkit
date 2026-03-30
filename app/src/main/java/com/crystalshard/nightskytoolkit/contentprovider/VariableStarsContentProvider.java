package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.crystalshard.nightskytoolkit.database.VariableStarsDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.VariableStarsTable;
import java.util.Arrays;
import java.util.HashSet;

public class VariableStarsContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.variablestars";
    private static final String BASE_PATH = "variablestars";

    private static final int VARIABLESTAROBJECTS = 10;
    private static final int VARIABLESTAROBJECTS_LOCATION = 20;
    private static final int VARIABLESTAROBJECT_ID = 30;
    private static final int VARIABLESTAROBJECTS_ALL = 40;

    private VariableStarsDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH);
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/search/");
    public static final Uri SEARCHLOCATION_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/searchbylocation/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/fetch/");

    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, BASE_PATH, VARIABLESTAROBJECTS_ALL);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/searchbylocation/*", 20);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/fetch/#", 30);
    }

    @Override
    public boolean onCreate() {
        this.database = new VariableStarsDatabaseHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(@NonNull Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(VariableStarsTable.TABLE_VARIABLESTARS);

        int uriType = sURIMatcher.match(uri);
        String[] internalArgs = selectionArgs;

        switch (uriType) {
            case VARIABLESTAROBJECTS_ALL:
                break;
            case 10: // Busca por NOME
                queryBuilder.appendWhere("name LIKE ?");
                String query = "%" + uri.getLastPathSegment() + "%";
                internalArgs = new String[]{query};
                break;
            case 20: // Busca por LOCALIZAÇÃO
                String[] valsStr = uri.getLastPathSegment().split(",");
                double ra = Double.parseDouble(valsStr[0]);
                double decl = Double.parseDouble(valsStr[1]);
                double radius = Double.parseDouble(valsStr[2]);

                queryBuilder.appendWhere("ra >= " + (ra - (radius / 15.0d)) +
                        " AND ra <= " + (ra + (radius / 15.0d)) +
                        " AND decl >= " + (decl - radius) +
                        " AND decl <= " + (decl + radius));
                break;
            case 30: // Busca por ID
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        // Garante que o banco está pronto antes de abrir a conexão
        this.database.checkAndCopyDatabaseIfNeeded();

        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, internalArgs, null, null, sortOrder, "100");

        if (cursor != null && getContext() != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override public String getType(@NonNull Uri uri) { return null; }
    @Override public Uri insert(@NonNull Uri uri, ContentValues values) { return null; }
    @Override public int delete(@NonNull Uri uri, String selection, String[] selectionArgs) { return 0; }
    @Override public int update(@NonNull Uri uri, ContentValues values, String selection, String[] selectionArgs) { return 0; }

    private void checkColumns(String[] projection) {
        String[] available = {"id", "name", "ra", "decl", VariableStarsTable.COLUMN_MAGMAX,
                VariableStarsTable.COLUMN_MAGMIN1, VariableStarsTable.COLUMN_MAGMIN2, "period",
                VariableStarsTable.COLUMN_EPOCHMAX, VariableStarsTable.COLUMN_OUTBURSTYEAR,
                VariableStarsTable.COLUMN_PHOTOMETRICSYSTEM, VariableStarsTable.COLUMN_RISINGTIME,
                VariableStarsTable.COLUMN_SPECTRALTYPE, VariableStarsTable.COLUMN_VARIABLETYPE};
        if (projection != null) {
            HashSet<String> requested = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableSet = new HashSet<>(Arrays.asList(available));
            if (!availableSet.containsAll(requested)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}