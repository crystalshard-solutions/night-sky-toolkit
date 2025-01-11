package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.util.Log;

import com.crystalshard.nightskytoolkit.database.MessierDatabaseHelper;
import com.crystalshard.nightskytoolkit.database.MessierTable;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class MessierContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.messier";
    private static final String BASE_PATH = "messierobject";
    public static final String CONTENT_ITEM_TYPE = "vnd.android.cursor.item/messierobject";
    public static final String CONTENT_TYPE = "vnd.android.cursor.dir/messierobject";
    private static final int MESSIERALLOBJECTS = 20;
    private static final int MESSIEROBJECTS = 10;
    private static final int MESSIEROBJECT_ID = 30;
    private MessierDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject");
    public static final Uri SEARCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/search/");
    public static final Uri ALL_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/all/");
    public static final Uri FETCH_URI = Uri.parse("content://com.crystalshard.contentprovider.messier/messierobject/fetch/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "messierobject/search/*", 10);
        sURIMatcher.addURI(AUTHORITY, "messierobject/all/", 20);
        sURIMatcher.addURI(AUTHORITY, "messierobject/fetch/#", 30);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {

        Log.d("MessierContentProvider", "Iniciando ContentProvider");

        this.database = new MessierDatabaseHelper(getContext());

        if (this.database != null) {
            Log.d("MessierContentProvider", "MessierDatabaseHelper inicializado com sucesso");
            return true;
        } else {
            Log.e("MessierContentProvider", "Falha ao inicializar MessierDatabaseHelper");
            return false;
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {

        Log.d("MessierContentProvider", "Query chamada com URI: " + uri.toString());
        Log.d("MessierContentProvider", "Projeção: " + Arrays.toString(projection));
        Log.d("MessierContentProvider", "Seleção: " + selection);
        Log.d("MessierContentProvider", "Argumentos de seleção: " + Arrays.toString(selectionArgs));
        Log.d("MessierContentProvider", "Ordem de classificação: " + sortOrder);


        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        checkColumns(projection);
        queryBuilder.setTables(MessierTable.TABLE_MESSIER);
        int uriType = sURIMatcher.match(uri);

        Log.d("MessierContentProvider", "Tipo de URI correspondente: " + uriType);

        switch (uriType) {
            case 10:
                Log.d("MessierContentProvider", "Realizando busca por: " + uri.getLastPathSegment());
                queryBuilder.appendWhere("name like '%" + uri.getLastPathSegment() + "%' OR otherdesignations like '%" + uri.getLastPathSegment() + "%'");
                break;
            case 20:
                Log.d("MessierContentProvider", "Recuperando todos os objetos");
                break;
            case 30:
                Log.d("MessierContentProvider", "Buscando objeto por ID: " + uri.getLastPathSegment());
                queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                break;
            default:
                Log.e("MessierContentProvider", "URI desconhecida: " + uri);
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "200");
        if (cursor != null) {
            Log.d("MessierContentProvider", "Consulta bem-sucedida, retornando " + cursor.getCount() + " resultados");
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        } else{
            Log.e("MessierContentProvider", "Consulta falhou ou retornou nulo");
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
        String[] available = {"id", "name", "otherdesignations", "constellation", "ra", "decl", "mag", "diametertext", "largediam", "smalldiam", "positionangle", "distance", "type"};
        Log.d("MessierContentProvider", "Colunas disponíveis: " + Arrays.toString(available));
        if (projection != null) {
            Log.d("MessierContentProvider", "Colunas solicitadas: " + Arrays.toString(projection));
            HashSet<String> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                Log.e("MessierContentProvider", "Colunas desconhecidas na projeção: " + requestedColumns.removeAll(availableColumns));
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}