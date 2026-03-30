package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.NEADatabaseHelper;
import com.crystalshard.nightskytoolkit.database.NEATable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class NEAContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.nea";
    private static final String BASE_PATH = "nea";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/nea";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/nea";

    private static final int NEAOBJECTS = 10;
    private static final int NEAOBJECTSALL = 20;
    private static final int NEAOBJECT_ID = 30;

    private NEADatabaseHelper database;

    // URIs formadas com segurança usando constantes
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH);
    public static final Uri ALL_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/all");
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/search/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/fetch/");

    private static final UriMatcher sURIMatcher = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/all", NEAOBJECTSALL);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/search/*", NEAOBJECTS);
        sURIMatcher.addURI(AUTHORITY, BASE_PATH + "/fetch/#", NEAOBJECT_ID);
    }

    @Override
    public boolean onCreate() {
        // Correção 1 e 2: Uso correto do Singleton e permissão de inicialização do Provider
        this.database = NEADatabaseHelper.getInstance(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        //checkColumns(projection);
        queryBuilder.setTables(NEATable.TABLE_NEA);
        int uriType = sURIMatcher.match(uri);

        String[] internalSelectionArgs = selectionArgs;

        switch (uriType) {
            case NEAOBJECTS:
                // Usamos o placeholder '?' para evitar crash com nomes como "O'Keefe"
                queryBuilder.appendWhere(NEATable.COLUMN_NAME + " LIKE ?");

                // Expandimos os argumentos de seleção para incluir o parâmetro da busca
                String searchTerm = "%" + uri.getLastPathSegment() + "%";
                if (internalSelectionArgs == null) {
                    internalSelectionArgs = new String[]{searchTerm};
                } else {
                    // Caso já existam argumentos, concatenamos (lógica simples de expansão)
                    String[] newArgs = new String[internalSelectionArgs.length + 1];
                    System.arraycopy(internalSelectionArgs, 0, newArgs, 0, internalSelectionArgs.length);
                    newArgs[newArgs.length - 1] = searchTerm;
                    internalSelectionArgs = newArgs;
                }
                break;
            case NEAOBJECTSALL:
                break;
            case NEAOBJECT_ID:
                queryBuilder.appendWhere(NEATable.COLUMN_ID + "=" + uri.getLastPathSegment());
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        SQLiteDatabase db = this.database.getReadableDatabase();

        // Passamos os selectionArgs agora tratados com segurança
        Cursor cursor = queryBuilder.query(db, projection, selection, internalSelectionArgs, null, null, sortOrder, "100");

        if (cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }
    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        long id = sqlDB.insert(NEATable.TABLE_NEA, null, values);
        getContext().getContentResolver().notifyChange(uri, null);
        return Uri.parse(BASE_PATH + "/" + id);
    }

    // Injeção de arquitetura focada em performance
    @Override
    public int bulkInsert(Uri uri, ContentValues[] values) {
        SQLiteDatabase db = database.getWritableDatabase();
        db.beginTransaction();
        int rowsInserted = 0;
        try {
            for (ContentValues value : values) {
                long id = db.insert(NEATable.TABLE_NEA, null, value);
                if (id != -1) {
                    rowsInserted++;
                }
            }
            db.setTransactionSuccessful();
        } finally {
            db.endTransaction();
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return rowsInserted;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        int rowsDeleted = sqlDB.delete(NEATable.TABLE_NEA, selection, selectionArgs);
        getContext().getContentResolver().notifyChange(uri, null);
        return rowsDeleted;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    private void checkColumns(String[] projection) {
        // Correção 3: Substituição das hard-strings por constantes sólidas.
        String[] available = {
                NEATable.COLUMN_ID, NEATable.COLUMN_NAME, NEATable.COLUMN_PERIHELIONJD,
                NEATable.COLUMN_PERIHELIONDISTANCE, NEATable.COLUMN_PERIHELIONLONGITUDE,
                NEATable.COLUMN_ECCENTRICITY, NEATable.COLUMN_ASCENDINGNODE,
                NEATable.COLUMN_INCLINATION, NEATable.COLUMN_PERIOD,
                NEATable.COLUMN_SEMIMAJORAXIS, NEATable.COLUMN_ABSOLUTEMAGNITUDE,
                NEATable.COLUMN_SLOPEPARAMETER
        };
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}