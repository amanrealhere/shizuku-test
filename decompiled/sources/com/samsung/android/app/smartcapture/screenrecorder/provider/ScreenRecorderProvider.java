package com.samsung.android.app.smartcapture.screenrecorder.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderProvider extends ContentProvider {

    /* JADX INFO: renamed from: s */
    public static final Uri f14202s = Uri.parse("content://com.samsung.android.app.screenrecorder.provider/status");

    /* JADX INFO: renamed from: c */
    public DatabaseHelper f14205c;

    /* JADX INFO: renamed from: d */
    public SQLiteDatabase f14206d;

    /* JADX INFO: renamed from: a */
    public final Uri f14203a = Uri.parse("content://com.samsung.android.app.screenrecorder.provider/screen_recorder_settings/profile_size");

    /* JADX INFO: renamed from: b */
    public final Uri f14204b = Uri.parse("content://com.samsung.android.app.screenrecorder.provider/screen_recorder_settings/recording_save_path");

    /* JADX INFO: renamed from: e */
    public final RecorderStatusManager f14207e = RecorderStatusManager.f13877f;

    /* JADX INFO: renamed from: f */
    public final RecorderStatusManager.RecorderStatusManagerListener f14208f = new C24171();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.provider.ScreenRecorderProvider$1 */
    public class C24171 implements RecorderStatusManager.RecorderStatusManagerListener {
        @Override // com.samsung.android.app.smartcapture.screenrecorder.RecorderStatusManager.RecorderStatusManagerListener
        /* JADX INFO: renamed from: a */
        public final void mo7009a(ContextThemeWrapper contextThemeWrapper) {
            if (contextThemeWrapper != null) {
                contextThemeWrapper.getContentResolver().notifyChange(ScreenRecorderProvider.f14202s, (ContentObserver) null, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
            } else {
                Log.m7176b("ScreenRecorderProvider", "can't notifyChange()");
            }
        }
    }

    public static class DatabaseHelper extends SQLiteOpenHelper {
        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(" CREATE TABLE screen_recorder_settings (id TEXT PRIMARY KEY, value TEXT NOT NULL);");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        }
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        try {
            Log.m7175a("ScreenRecorderProvider", getCallingPackage() + " calls " + str);
        } catch (SecurityException unused) {
            Log.m7175a("ScreenRecorderProvider", "\"unknown\" calls " + str);
        }
        if (!"getScreenRecorderStatus()".equals(str)) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("screen_recorder_status", this.f14207e.m7006a());
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        if (this.f14206d == null) {
            return 0;
        }
        if (uri.equals(this.f14203a)) {
            return this.f14206d.delete("screen_recorder_settings", "id = ?", new String[]{"profile_size"});
        }
        if (uri.equals(this.f14204b)) {
            return this.f14206d.delete("screen_recorder_settings", "id = ?", new String[]{"recording_save_path"});
        }
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        if (this.f14206d != null) {
            if (uri.equals(this.f14203a)) {
                this.f14206d.insert("screen_recorder_settings", null, contentValues);
                return uri;
            }
            if (uri.equals(this.f14204b)) {
                this.f14206d.insert("screen_recorder_settings", null, contentValues);
                return uri;
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Log.m7178d("ScreenRecorderProvider", "onCreate()");
        this.f14207e.f13882e = this.f14208f;
        DatabaseHelper databaseHelper = new DatabaseHelper(getContext(), "settings_database", null, 1);
        this.f14205c = databaseHelper;
        try {
            this.f14206d = databaseHelper.getWritableDatabase();
        } catch (SQLiteException e2) {
            Log.m7177c("ScreenRecorderProvider", "onCreate() : mDatabaseHelper", e2);
        }
        return this.f14206d != null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            Log.m7175a("ScreenRecorderProvider", getCallingPackage() + " queries " + uri.getLastPathSegment());
        } catch (SecurityException unused) {
            Log.m7175a("ScreenRecorderProvider", "\"unknown\" queries " + uri.getLastPathSegment());
        }
        if (this.f14206d == null) {
            return null;
        }
        if (uri.equals(this.f14203a)) {
            return this.f14206d.query("screen_recorder_settings", new String[]{"value"}, "id = ?", new String[]{"profile_size"}, null, null, null);
        }
        if (uri.equals(this.f14204b)) {
            return this.f14206d.query("screen_recorder_settings", new String[]{"value"}, "id = ?", new String[]{"recording_save_path"}, null, null, null);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        super.shutdown();
        SQLiteDatabase sQLiteDatabase = this.f14206d;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        this.f14205c.close();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (this.f14206d == null) {
            return 0;
        }
        if (uri.equals(this.f14203a)) {
            return this.f14206d.update("screen_recorder_settings", contentValues, "id = ?", new String[]{"profile_size"});
        }
        if (uri.equals(this.f14204b)) {
            return this.f14206d.update("screen_recorder_settings", contentValues, "id = ?", new String[]{"recording_save_path"});
        }
        return 0;
    }
}
