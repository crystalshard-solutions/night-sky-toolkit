package com.crystalshard.nightskytoolkit.contentprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.crystalshard.nightskytoolkit.database.OLBarlowTable;
import com.crystalshard.nightskytoolkit.database.OLCameraTable;
import com.crystalshard.nightskytoolkit.database.OLEyepieceTable;
import com.crystalshard.nightskytoolkit.database.OLFilterTable;
import com.crystalshard.nightskytoolkit.database.OLLocationTable;
import com.crystalshard.nightskytoolkit.database.OLLogItemTable;
import com.crystalshard.nightskytoolkit.database.OLMiscEquipmentTable;
import com.crystalshard.nightskytoolkit.database.OLMountTable;
import com.crystalshard.nightskytoolkit.database.OLTelescopeTable;
import com.crystalshard.nightskytoolkit.database.ObservationLogDatabaseHelper;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;

public class ObservationLogContentProvider extends ContentProvider {
    private static final String AUTHORITY = "com.crystalshard.contentprovider.observationlog";
    private static final int BARLOWADD = 300;
    private static final int BARLOWALL = 330;
    private static final int BARLOWDELETE = 310;
    private static final int BARLOWFETCH = 320;
    private static final int BARLOWLOGCOUNT = 995;
    private static final int BARLOWUPDATE = 305;
    private static final String BASE_PATH = "observationlog";
    private static final int CAMERAADD = 400;
    private static final int CAMERAALL = 430;
    private static final int CAMERADELETE = 410;
    private static final int CAMERAFETCH = 420;
    private static final int CAMERALOGCOUNT = 993;
    private static final int CAMERAUPDATE = 405;
    private static final int EYEPIECEADD = 200;
    private static final int EYEPIECEALL = 230;
    private static final int EYEPIECEDELETE = 210;
    private static final int EYEPIECEFETCH = 220;
    private static final int EYEPIECELOGCOUNT = 991;
    private static final int EYEPIECEUPDATE = 205;
    private static final int FILTERADD = 500;
    private static final int FILTERALL = 530;
    private static final int FILTERDELETE = 510;
    private static final int FILTERFETCH = 520;
    private static final int FILTERLOGCOUNT = 992;
    private static final int FILTERUPDATE = 505;
    private static final int LOCATIONADD = 700;
    private static final int LOCATIONALL = 730;
    private static final int LOCATIONDELETE = 710;
    private static final int LOCATIONFETCH = 720;
    private static final int LOCATIONLOGCOUNT = 996;
    private static final int LOCATIONUPDATE = 705;
    private static final int LOGITEMADD = 900;
    private static final int LOGITEMALL = 930;
    private static final int LOGITEMBYDATE = 960;
    private static final int LOGITEMBYLOCATION = 940;
    private static final int LOGITEMBYTARGET = 950;
    private static final int LOGITEMDELETE = 910;
    private static final int LOGITEMFETCH = 920;
    private static final int LOGITEMUPDATE = 905;
    private static final int MISCEQUIPMENTADD = 600;
    private static final int MISCEQUIPMENTALL = 630;
    private static final int MISCEQUIPMENTDELETE = 610;
    private static final int MISCEQUIPMENTFETCH = 620;
    private static final int MISCEQUIPMENTLOGCOUNT = 994;
    private static final int MISCEQUIPMENTUPDATE = 605;
    private static final int MOUNTADD = 800;
    private static final int MOUNTALL = 830;
    private static final int MOUNTDELETE = 810;
    private static final int MOUNTFETCH = 820;
    private static final int MOUNTLOGCOUNT = 997;
    private static final int MOUNTUPDATE = 805;
    private static final int TELESCOPEADD = 100;
    private static final int TELESCOPEALL = 130;
    private static final int TELESCOPEDELETE = 110;
    private static final int TELESCOPEFETCH = 120;
    private static final int TELESCOPELOGCOUNT = 990;
    private static final int TELESCOPEUPDATE = 105;
    private ObservationLogDatabaseHelper database;
    public static final Uri CONTENT_URI = Uri.parse("content://com.crystalshard.contentprovider.observationlog/observationlog");
    public static final Uri TELESCOPE_ADD_URI = Uri.parse(CONTENT_URI + "/telescopeadd/");
    public static final Uri TELESCOPE_UPDATE_URI = Uri.parse(CONTENT_URI + "/telescopeupdate/");
    public static final Uri TELESCOPE_DELETE_URI = Uri.parse(CONTENT_URI + "/telescopedelete/");
    public static final Uri TELESCOPE_FETCH_URI = Uri.parse(CONTENT_URI + "/telescopefetch/");
    public static final Uri TELESCOPE_ALL_URI = Uri.parse(CONTENT_URI + "/telescopeall/");
    public static final Uri EYEPIECE_ADD_URI = Uri.parse(CONTENT_URI + "/eyepieceadd/");
    public static final Uri EYEPIECE_UPDATE_URI = Uri.parse(CONTENT_URI + "/eyepieceupdate/");
    public static final Uri EYEPIECE_DELETE_URI = Uri.parse(CONTENT_URI + "/eyepiecedelete/");
    public static final Uri EYEPIECE_FETCH_URI = Uri.parse(CONTENT_URI + "/eyepiecefetch/");
    public static final Uri EYEPIECE_ALL_URI = Uri.parse(CONTENT_URI + "/eyepieceall/");
    public static final Uri FILTER_ADD_URI = Uri.parse(CONTENT_URI + "/filteradd/");
    public static final Uri FILTER_UPDATE_URI = Uri.parse(CONTENT_URI + "/filterupdate/");
    public static final Uri FILTER_DELETE_URI = Uri.parse(CONTENT_URI + "/filterdelete/");
    public static final Uri FILTER_FETCH_URI = Uri.parse(CONTENT_URI + "/filterfetch/");
    public static final Uri FILTER_ALL_URI = Uri.parse(CONTENT_URI + "/filterall/");
    public static final Uri CAMERA_ADD_URI = Uri.parse(CONTENT_URI + "/cameraadd/");
    public static final Uri CAMERA_UPDATE_URI = Uri.parse(CONTENT_URI + "/cameraupdate/");
    public static final Uri CAMERA_DELETE_URI = Uri.parse(CONTENT_URI + "/cameradelete/");
    public static final Uri CAMERA_FETCH_URI = Uri.parse(CONTENT_URI + "/camerafetch/");
    public static final Uri CAMERA_ALL_URI = Uri.parse(CONTENT_URI + "/cameraall/");
    public static final Uri BARLOW_ADD_URI = Uri.parse(CONTENT_URI + "/barlowadd/");
    public static final Uri BARLOW_UPDATE_URI = Uri.parse(CONTENT_URI + "/barlowupdate/");
    public static final Uri BARLOW_DELETE_URI = Uri.parse(CONTENT_URI + "/barlowdelete/");
    public static final Uri BARLOW_FETCH_URI = Uri.parse(CONTENT_URI + "/barlowfetch/");
    public static final Uri BARLOW_ALL_URI = Uri.parse(CONTENT_URI + "/barlowall/");
    public static final Uri MISCEQUIPMENT_ADD_URI = Uri.parse(CONTENT_URI + "/miscequipmentadd/");
    public static final Uri MISCEQUIPMENT_UPDATE_URI = Uri.parse(CONTENT_URI + "/miscequipmentupdate/");
    public static final Uri MISCEQUIPMENT_DELETE_URI = Uri.parse(CONTENT_URI + "/miscequipmentdelete/");
    public static final Uri MISCEQUIPMENT_FETCH_URI = Uri.parse(CONTENT_URI + "/miscequipmentfetch/");
    public static final Uri MISCEQUIPMENT_ALL_URI = Uri.parse(CONTENT_URI + "/miscequipmentall/");
    public static final Uri LOCATION_ADD_URI = Uri.parse(CONTENT_URI + "/locationadd/");
    public static final Uri LOCATION_UPDATE_URI = Uri.parse(CONTENT_URI + "/locationupdate/");
    public static final Uri LOCATION_DELETE_URI = Uri.parse(CONTENT_URI + "/locationdelete/");
    public static final Uri LOCATION_FETCH_URI = Uri.parse(CONTENT_URI + "/locationfetch/");
    public static final Uri LOCATION_ALL_URI = Uri.parse(CONTENT_URI + "/locationall/");
    public static final Uri MOUNT_ADD_URI = Uri.parse(CONTENT_URI + "/mountadd/");
    public static final Uri MOUNT_UPDATE_URI = Uri.parse(CONTENT_URI + "/mountupdate/");
    public static final Uri MOUNT_DELETE_URI = Uri.parse(CONTENT_URI + "/mountdelete/");
    public static final Uri MOUNT_FETCH_URI = Uri.parse(CONTENT_URI + "/mountfetch/");
    public static final Uri MOUNT_ALL_URI = Uri.parse(CONTENT_URI + "/mountall/");
    public static final Uri LOGITEM_ADD_URI = Uri.parse(CONTENT_URI + "/logitemadd/");
    public static final Uri LOGITEM_UPDATE_URI = Uri.parse(CONTENT_URI + "/logitemupdate/");
    public static final Uri LOGITEM_DELETE_URI = Uri.parse(CONTENT_URI + "/logitemdelete/");
    public static final Uri LOGITEM_FETCH_URI = Uri.parse(CONTENT_URI + "/logitemfetch/");
    public static final Uri LOGITEM_ALL_URI = Uri.parse(CONTENT_URI + "/logitemall/");
    public static final Uri LOGITEM_BYLOCATION_URI = Uri.parse(CONTENT_URI + "/logitembylocation/");
    public static final Uri LOGITEM_BYDATE_URI = Uri.parse(CONTENT_URI + "/logitembydate/");
    public static final Uri LOGITEM_BYTARGET_URI = Uri.parse(CONTENT_URI + "/logitembytarget/");
    public static final Uri TELESCOPE_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/telescopelogcount/");
    public static final Uri EYEPIECE_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/eyepiecelogcount/");
    public static final Uri FILTER_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/filterlogcount/");
    public static final Uri BARLOW_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/barlowlogcount/");
    public static final Uri CAMERA_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/cameralogcount/");
    public static final Uri LOCATION_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/locationlogcount/");
    public static final Uri MISCEQUIPMENT_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/miscequipmentlogcount/");
    public static final Uri MOUNT_LOGCOUNT_URI = Uri.parse(CONTENT_URI + "/mountlogcount/");
    private static final UriMatcher sURIMatcher = new UriMatcher(-1);

    static {
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopeadd/", 100);
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopeupdate/#", 105);
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopedelete/#", TELESCOPEDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopefetch/#", TELESCOPEFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopeall/", 130);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepieceadd/", 200);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepieceupdate/#", EYEPIECEUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepiecedelete/#", EYEPIECEDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepiecefetch/#", EYEPIECEFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepieceall/", EYEPIECEALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filteradd/", FILTERADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filterupdate/#", FILTERUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filterdelete/#", FILTERDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filterfetch/#", FILTERFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filterall/", FILTERALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/cameraadd/", CAMERAADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/cameraupdate/#", CAMERAUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/cameradelete/#", CAMERADELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/camerafetch/#", CAMERAFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/cameraall/", CAMERAALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowadd/", BARLOWADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowupdate/#", BARLOWUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowdelete/#", BARLOWDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowfetch/#", BARLOWFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowall/", BARLOWALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentadd/", 600);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentupdate/#", MISCEQUIPMENTUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentdelete/#", MISCEQUIPMENTDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentfetch/#", MISCEQUIPMENTFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentall/", MISCEQUIPMENTALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationadd/", LOCATIONADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationupdate/#", LOCATIONUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationdelete/#", LOCATIONDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationfetch/#", LOCATIONFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationall/", LOCATIONALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountadd/", MOUNTADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountupdate/#", MOUNTUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountdelete/#", MOUNTDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountfetch/#", MOUNTFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountall/", MOUNTALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitemadd/", LOGITEMADD);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitemupdate/#", LOGITEMUPDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitemdelete/#", LOGITEMDELETE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitemfetch/#", LOGITEMFETCH);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitemall/", LOGITEMALL);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitembydate/*", LOGITEMBYDATE);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitembylocation/*", LOGITEMBYLOCATION);
        sURIMatcher.addURI(AUTHORITY, "observationlog/logitembytarget/*", LOGITEMBYTARGET);
        sURIMatcher.addURI(AUTHORITY, "observationlog/telescopelogcount/#", TELESCOPELOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/eyepiecelogcount/#", EYEPIECELOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/filterlogcount/#", FILTERLOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/barlowlogcount/#", BARLOWLOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/cameralogcount/#", CAMERALOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/miscequipmentlogcount/#", MISCEQUIPMENTLOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/locationlogcount/#", LOCATIONLOGCOUNT);
        sURIMatcher.addURI(AUTHORITY, "observationlog/mountlogcount/#", MOUNTLOGCOUNT);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.database = new ObservationLogDatabaseHelper(getContext());
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        SQLiteQueryBuilder queryBuilder = new SQLiteQueryBuilder();
        int uriType = sURIMatcher.match(uri);
        if (uriType == 130 || uriType == TELESCOPEFETCH) {
            checkTelescopeColumns(projection);
            queryBuilder.setTables(OLTelescopeTable.TABLE_TELESCOPE);
            switch (uriType) {
                case TELESCOPEFETCH /* 120 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == EYEPIECEALL || uriType == EYEPIECEFETCH) {
            checkEyepieceColumns(projection);
            queryBuilder.setTables(OLEyepieceTable.TABLE_EYEPIECE);
            switch (uriType) {
                case EYEPIECEFETCH /* 220 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == FILTERALL || uriType == FILTERFETCH) {
            checkFilterColumns(projection);
            queryBuilder.setTables(OLFilterTable.TABLE_FILTER);
            switch (uriType) {
                case FILTERFETCH /* 520 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == BARLOWALL || uriType == BARLOWFETCH) {
            checkBarlowColumns(projection);
            queryBuilder.setTables(OLBarlowTable.TABLE_BARLOW);
            switch (uriType) {
                case BARLOWFETCH /* 320 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == CAMERAALL || uriType == CAMERAFETCH) {
            checkCameraColumns(projection);
            queryBuilder.setTables(OLCameraTable.TABLE_CAMERA);
            switch (uriType) {
                case CAMERAFETCH /* 420 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == MISCEQUIPMENTALL || uriType == MISCEQUIPMENTFETCH) {
            checkMiscEquipmentColumns(projection);
            queryBuilder.setTables(OLMiscEquipmentTable.TABLE_MISCEQUIPMENT);
            switch (uriType) {
                case MISCEQUIPMENTFETCH /* 620 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == MOUNTALL || uriType == MOUNTFETCH) {
            checkMountColumns(projection);
            queryBuilder.setTables(OLMountTable.TABLE_MOUNT);
            switch (uriType) {
                case MOUNTFETCH /* 820 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == LOCATIONALL || uriType == LOCATIONFETCH) {
            checkLocationColumns(projection);
            queryBuilder.setTables("Location");
            switch (uriType) {
                case LOCATIONFETCH /* 720 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
            }
        } else if (uriType == LOGITEMALL || uriType == LOGITEMFETCH || uriType == LOGITEMBYDATE || uriType == LOGITEMBYLOCATION || uriType == LOGITEMBYTARGET) {
            checkLogItemColumns(projection);
            queryBuilder.setTables(OLLogItemTable.TABLE_LOGITEM);
            switch (uriType) {
                case LOGITEMFETCH /* 920 */:
                    queryBuilder.appendWhere("id=" + uri.getLastPathSegment());
                    break;
                case LOGITEMBYLOCATION /* 940 */:
                    queryBuilder.appendWhere("location like '%" + uri.getLastPathSegment() + "'");
                    break;
                case LOGITEMBYTARGET /* 950 */:
                    queryBuilder.appendWhere("target like '%" + uri.getLastPathSegment() + "'");
                    break;
                case LOGITEMBYDATE /* 960 */:
                    String[] valsStr = uri.getLastPathSegment().split("-");
                    queryBuilder.appendWhere("begindateJD>=" + valsStr[0] + " AND " + OLLogItemTable.COLUMN_ENDDATEJD + "<=" + valsStr[1]);
                    break;
            }
        } else if (uriType == TELESCOPELOGCOUNT || uriType == EYEPIECELOGCOUNT || uriType == FILTERLOGCOUNT || uriType == CAMERALOGCOUNT || uriType == MISCEQUIPMENTLOGCOUNT || uriType == MOUNTLOGCOUNT || uriType == BARLOWLOGCOUNT || uriType == LOCATIONLOGCOUNT) {
            queryBuilder.setTables(OLLogItemTable.TABLE_LOGITEM);
            switch (uriType) {
                case TELESCOPELOGCOUNT /* 990 */:
                    queryBuilder.appendWhere("telescope=" + uri.getLastPathSegment());
                    break;
                case EYEPIECELOGCOUNT /* 991 */:
                    queryBuilder.appendWhere("eyepiece=" + uri.getLastPathSegment());
                    break;
                case FILTERLOGCOUNT /* 992 */:
                    queryBuilder.appendWhere("filter=" + uri.getLastPathSegment());
                    break;
                case CAMERALOGCOUNT /* 993 */:
                    queryBuilder.appendWhere("camera=" + uri.getLastPathSegment());
                    break;
                case MISCEQUIPMENTLOGCOUNT /* 994 */:
                    queryBuilder.appendWhere("miscequipment=" + uri.getLastPathSegment());
                    break;
                case BARLOWLOGCOUNT /* 995 */:
                    queryBuilder.appendWhere("barlow=" + uri.getLastPathSegment());
                    break;
                case LOCATIONLOGCOUNT /* 996 */:
                    queryBuilder.appendWhere("location=" + uri.getLastPathSegment());
                    break;
                case MOUNTLOGCOUNT /* 997 */:
                    queryBuilder.appendWhere("mount=" + uri.getLastPathSegment());
                    break;
            }
        } else {
            throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        SQLiteDatabase db = this.database.getReadableDatabase();
        Cursor cursor = null;
        try {
            cursor = queryBuilder.query(db, projection, selection, selectionArgs, null, null, sortOrder, "100");
        } catch (Exception e) {
        }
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
        Uri insertedUri;
        int uriType = sURIMatcher.match(uri);
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        switch (uriType) {
            case 100:
                long id = sqlDB.insert(OLTelescopeTable.TABLE_TELESCOPE, null, values);
                if (id != -1) {
                    insertedUri = Uri.parse(TELESCOPE_FETCH_URI + String.valueOf(id));
                    break;
                } else {
                    return null;
                }
            case 200:
                long id2 = sqlDB.insert(OLEyepieceTable.TABLE_EYEPIECE, null, values);
                if (id2 != -1) {
                    insertedUri = Uri.parse(EYEPIECE_FETCH_URI + String.valueOf(id2));
                    break;
                } else {
                    return null;
                }
            case BARLOWADD /* 300 */:
                long id3 = sqlDB.insert(OLBarlowTable.TABLE_BARLOW, null, values);
                if (id3 != -1) {
                    insertedUri = Uri.parse(BARLOW_FETCH_URI + String.valueOf(id3));
                    break;
                } else {
                    return null;
                }
            case CAMERAADD /* 400 */:
                long id4 = sqlDB.insert(OLCameraTable.TABLE_CAMERA, null, values);
                if (id4 != -1) {
                    insertedUri = Uri.parse(CAMERA_FETCH_URI + String.valueOf(id4));
                    break;
                } else {
                    return null;
                }
            case FILTERADD /* 500 */:
                long id5 = sqlDB.insert(OLFilterTable.TABLE_FILTER, null, values);
                if (id5 != -1) {
                    insertedUri = Uri.parse(FILTER_FETCH_URI + String.valueOf(id5));
                    break;
                } else {
                    return null;
                }
            case 600:
                long id6 = sqlDB.insert(OLMiscEquipmentTable.TABLE_MISCEQUIPMENT, null, values);
                if (id6 != -1) {
                    insertedUri = Uri.parse(MISCEQUIPMENT_FETCH_URI + String.valueOf(id6));
                    break;
                } else {
                    return null;
                }
            case LOCATIONADD /* 700 */:
                long id7 = sqlDB.insert("Location", null, values);
                if (id7 != -1) {
                    insertedUri = Uri.parse(LOCATION_FETCH_URI + String.valueOf(id7));
                    break;
                } else {
                    return null;
                }
            case MOUNTADD /* 800 */:
                long id8 = sqlDB.insert(OLMountTable.TABLE_MOUNT, null, values);
                if (id8 != -1) {
                    insertedUri = Uri.parse(MOUNT_FETCH_URI + String.valueOf(id8));
                    break;
                } else {
                    return null;
                }
            case LOGITEMADD /* 900 */:
                long id9 = sqlDB.insert(OLLogItemTable.TABLE_LOGITEM, null, values);
                if (id9 != -1) {
                    insertedUri = Uri.parse(LOGITEM_FETCH_URI + String.valueOf(id9));
                    break;
                } else {
                    return null;
                }
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return insertedUri;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        int rowsDeleted;
        int uriType = sURIMatcher.match(uri);
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        switch (uriType) {
            case TELESCOPEDELETE /* 110 */:
                String id = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLTelescopeTable.TABLE_TELESCOPE, "id=" + id, null);
                break;
            case EYEPIECEDELETE /* 210 */:
                String id2 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLEyepieceTable.TABLE_EYEPIECE, "id=" + id2, null);
                break;
            case BARLOWDELETE /* 310 */:
                String id3 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLBarlowTable.TABLE_BARLOW, "id=" + id3, null);
                break;
            case CAMERADELETE /* 410 */:
                String id4 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLCameraTable.TABLE_CAMERA, "id=" + id4, null);
                break;
            case FILTERDELETE /* 510 */:
                String id5 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLFilterTable.TABLE_FILTER, "id=" + id5, null);
                break;
            case MISCEQUIPMENTDELETE /* 610 */:
                String id6 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLMiscEquipmentTable.TABLE_MISCEQUIPMENT, "id=" + id6, null);
                break;
            case LOCATIONDELETE /* 710 */:
                String id7 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete("Location", "id=" + id7, null);
                break;
            case MOUNTDELETE /* 810 */:
                String id8 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLMountTable.TABLE_MOUNT, "id=" + id8, null);
                break;
            case LOGITEMDELETE /* 910 */:
                String id9 = uri.getLastPathSegment();
                rowsDeleted = sqlDB.delete(OLLogItemTable.TABLE_LOGITEM, "id=" + id9, null);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return rowsDeleted;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        int rowsUpdated;
        int uriType = sURIMatcher.match(uri);
        SQLiteDatabase sqlDB = this.database.getWritableDatabase();
        switch (uriType) {
            case 105:
                String id = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLTelescopeTable.TABLE_TELESCOPE, values, "id=" + id, null);
                break;
            case EYEPIECEUPDATE /* 205 */:
                String id2 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLEyepieceTable.TABLE_EYEPIECE, values, "id=" + id2, null);
                break;
            case BARLOWUPDATE /* 305 */:
                String id3 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLBarlowTable.TABLE_BARLOW, values, "id=" + id3, null);
                break;
            case CAMERAUPDATE /* 405 */:
                String id4 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLCameraTable.TABLE_CAMERA, values, "id=" + id4, null);
                break;
            case FILTERUPDATE /* 505 */:
                String id5 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLFilterTable.TABLE_FILTER, values, "id=" + id5, null);
                break;
            case MISCEQUIPMENTUPDATE /* 605 */:
                String id6 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLMiscEquipmentTable.TABLE_MISCEQUIPMENT, values, "id=" + id6, null);
                break;
            case LOCATIONUPDATE /* 705 */:
                String id7 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update("Location", values, "id=" + id7, null);
                break;
            case MOUNTUPDATE /* 805 */:
                String id8 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLMountTable.TABLE_MOUNT, values, "id=" + id8, null);
                break;
            case LOGITEMUPDATE /* 905 */:
                String id9 = uri.getLastPathSegment();
                rowsUpdated = sqlDB.update(OLLogItemTable.TABLE_LOGITEM, values, "id=" + id9, null);
                break;
            default:
                throw new IllegalArgumentException("Unknown URI: " + uri);
        }
        getContext().getContentResolver().notifyChange(uri, null);
        return rowsUpdated;
    }

    private void checkTelescopeColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLTelescopeTable.COLUMN_TYPE, "notes", OLTelescopeTable.COLUMN_APERTURE, "eyepiecediameter", OLTelescopeTable.COLUMN_FIXEDFIELDOFVIEW, OLTelescopeTable.COLUMN_FIXEDMAGNIFICATION, "focallength", OLTelescopeTable.COLUMN_ISFIXEDMAG};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkEyepieceColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLEyepieceTable.COLUMN_TYPE, "notes", "diameter", OLEyepieceTable.COLUMN_FIELDOFVIEW, "focallength", OLEyepieceTable.COLUMN_MAXFOCALLENGTH, OLEyepieceTable.COLUMN_FOCALTYPE};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkBarlowColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLBarlowTable.COLUMN_MAGNIFICATION, "notes", "diameter"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkFilterColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", "notes", OLFilterTable.COLUMN_TYPE, "eyepiecediameter", OLFilterTable.COLUMN_FILTERCOLOR, OLFilterTable.COLUMN_SCHOTT, OLFilterTable.COLUMN_WRATTEN};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkCameraColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLCameraTable.COLUMN_TYPE, "notes"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkMiscEquipmentColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLMiscEquipmentTable.COLUMN_EQUIPMENTTYPE, "notes"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkMountColumns(String[] projection) {
        String[] available = {"id", "name", "vendor", "model", OLMountTable.COLUMN_MOUNTTYPE, OLMountTable.COLUMN_TRACKINGTYPE, "notes"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkLocationColumns(String[] projection) {
        String[] available = {"id", "name", OLLocationTable.COLUMN_LATITUDE, OLLocationTable.COLUMN_LONGITUDE, OLLocationTable.COLUMN_ALTITUDE, "notes"};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }

    private void checkLogItemColumns(String[] projection) {
        String[] available = {"id", OLLogItemTable.COLUMN_BARLOW, OLLogItemTable.COLUMN_BEGINDATEJD, OLLogItemTable.COLUMN_CAMERA, OLLogItemTable.COLUMN_CONDITIONS, OLLogItemTable.COLUMN_ENDDATEJD, OLLogItemTable.COLUMN_EYEPIECE, OLLogItemTable.COLUMN_FILTER, OLLogItemTable.COLUMN_LOCATION, OLLogItemTable.COLUMN_MISCEQUIPMENT, OLLogItemTable.COLUMN_MISCEQUIPMENT2, OLLogItemTable.COLUMN_MISCEQUIPMENT3, OLLogItemTable.COLUMN_MOUNT, "notes", OLLogItemTable.COLUMN_TARGET, OLLogItemTable.COLUMN_TELESCOPE};
        if (projection != null) {
            Collection<?> requestedColumns = new HashSet<>(Arrays.asList(projection));
            HashSet<String> availableColumns = new HashSet<>(Arrays.asList(available));
            if (!availableColumns.containsAll(requestedColumns)) {
                throw new IllegalArgumentException("Unknown columns in projection");
            }
        }
    }
}