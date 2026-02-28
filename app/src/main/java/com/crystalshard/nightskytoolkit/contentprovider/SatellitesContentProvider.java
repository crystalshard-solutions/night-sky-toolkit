package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.text.TextUtils;

import com.crystalshard.nightskytoolkit.database.SatellitesDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.SatellitesTable;

import java.net.URLDecoder;
import java.util.Arrays;
import java.util.HashSet;

public class SatellitesContentProvider extends ContentProvider {

    private static final String AUTHORITY = "com.crystalshard.contentprovider.satellites";
    private static final String BASE_PATH = "satellites";

    // Constantes de Identificação (IDs para o UriMatcher)
    private static final int SATELLITES_ROOT = 100;
    private static final int SATELLITES_SEARCH = 10;
    private static final int SATELLITES_SEARCH_TYPE = 15; // ID para Search Type
    private static final int SATELLITES_ALL = 20;
    private static final int SATELLITES_ALL_TYPE = 25;
    private static final int SATELLITE_ID = 30;

    private SatellitesDatabaseHelper database;

    // --- URIs Públicas ---
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH);
    public static final Uri ALL_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/all");
    public static final Uri SEARCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/search/");
    public static final Uri FETCH_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/fetch/");

    // ** AQUI ESTÁ A VARIÁVEL QUE VOCÊ PEDIU **
    public static final Uri SEARCHTYPE_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/searchtype/");
    public static final Uri ALLTYPE_URI = Uri.parse("content://" + AUTHORITY + "/" + BASE_PATH + "/alltype/");

    // Matcher
    private static final UriMatcher sURIMatcher = new UriMatcher(UriMatcher.NO_MATCH);
    static {
        sURIMatcher.addURI(AUTHORITY, "satellites", SATELLITES_ROOT);
        sURIMatcher.addURI(AUTHORITY, "satellites/all", SATELLITES_ALL);
        sURIMatcher.addURI(AUTHORITY, "satellites/search/*", SATELLITES_SEARCH);
        sURIMatcher.addURI(AUTHORITY, "satellites/fetch/#", SATELLITE_ID);

        // Matcher para Search Type
        sURIMatcher.addURI(AUTHORITY, "satellites/searchtype/*", SATELLITES_SEARCH_TYPE);
        sURIMatcher.addURI(AUTHORITY, "satellites/alltype/*", SATELLITES_ALL_TYPE);
    }

    @Override
    public boolean onCreate() {
        this.database = new SatellitesDatabaseHelper(getContext());
        return true;
    }

    @Override
    public Cursor query(@NonNull Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();

        // Define a tabela. Se a classe Table retornar null, usa fallback "satellites"
        String tableName = SatellitesTable.getTable();
        if (tableName == null) tableName = "satellites";
        queryBuilder.setTables(tableName);

        // checkColumns(projection); // Opcional: pode descomentar se quiser validação estrita

        int uriType = sURIMatcher.match(uri);
        switch (uriType) {
            case SATELLITES_ROOT:
            case SATELLITES_ALL:
                break;

            case SATELLITES_SEARCH: // Busca por NOME
                String val = uri.getLastPathSegment();
                if (val != null) {
                    try { val = URLDecoder.decode(val, "utf-8"); } catch (Exception ignored) {}
                    // Usa a coluna NAME definida na sua tabela
                    queryBuilder.appendWhere(SatellitesTable.COLUMN_NAME + " LIKE '%" + val + "%'");
                }
                break;

            case SATELLITES_SEARCH_TYPE: // Busca por NORAD ID (Lógica restaurada)
                String valType = uri.getLastPathSegment();
                if (valType != null) {
                    try { valType = URLDecoder.decode(valType, "utf-8"); } catch (Exception ignored) {}
                    // Usa a coluna NORADID definida na sua tabela
                    queryBuilder.appendWhere(SatellitesTable.COLUMN_NORADID + " LIKE '%" + valType + "%'");
                }
                break;

            case SATELLITES_ALL_TYPE: // Filtro por categoria (ex: GPS, WEATHER)
                String valAllType = uri.getLastPathSegment();
                if (valAllType != null) {
                    try { valAllType = URLDecoder.decode(valAllType, "utf-8"); } catch (Exception ignored) {}
                    // Assume que a coluna de categoria é 'type' ou use SatellitesTable.COLUMN_CLASSIFICATION_TYPE
                    queryBuilder.appendWhere("type = '" + valAllType + "'");
                }
                break;

            case SATELLITE_ID: // Busca por ID único do banco
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;

            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }

        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder);

        if (getContext() != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Nullable
    @Override
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Nullable
    @Override
    public Uri insert(@NonNull Uri uri, ContentValues values) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        String tableName = SatellitesTable.getTable();
        if (tableName == null) tableName = "satellites";

        int uriType = sURIMatcher.match(uri);
        long id = 0;

        // Permite insert nas URIs genéricas
        if (uriType == SATELLITES_ROOT || uriType == SATELLITES_ALL) {
            id = sqlDB.insert(tableName, null, values);
        } else {
            throw new IllegalArgumentException("Invalid URI for insert: " + uri);
        }

        if (getContext() != null) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return Uri.parse(BASE_PATH + "/" + id);
    }

    @Override
    public int delete(@NonNull Uri uri, String selection, String[] selectionArgs) {
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        String tableName = SatellitesTable.getTable();
        if (tableName == null) tableName = "satellites";

        int uriType = sURIMatcher.match(uri);
        int rowsDeleted;

        switch (uriType) {
            case SATELLITES_ROOT: // Permite deletar tudo chamando a raiz
                rowsDeleted = sqlDB.delete(tableName, selection, selectionArgs);
                break;
            case SATELLITES_ALL: // Permite deletar tudo chamando /all
                rowsDeleted = sqlDB.delete(tableName, selection, selectionArgs);
                break;
            case SATELLITE_ID:
                String id = uri.getLastPathSegment();
                if (TextUtils.isEmpty(selection)) {
                    rowsDeleted = sqlDB.delete(tableName, "id=" + id, null);
                } else {
                    rowsDeleted = sqlDB.delete(tableName, "id=" + id + " and " + selection, selectionArgs);
                }
                break;
            default:
                throw new IllegalArgumentException("Unknown URI for delete: " + uri);
        }

        if (getContext() != null) {
            getContext().getContentResolver().notifyChange(uri, null);
        }
        return rowsDeleted;
    }

    @Override
    public int update(@NonNull Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}