package com.samsung.android.lvmmanager.p065ai.rdu;

import android.content.Context;
import androidx.room.AbstractC0677t0;
import androidx.room.C0679u0;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper$ValidationResult;
import androidx.sqlite.p018db.SupportSQLiteDatabase;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0119a;
import p046c6.C1569i;
import p046c6.C1572l;
import p186h6.C5325a;
import p474u9.AbstractC10122g0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes.dex */
public final class RduTokenDatabase_Impl extends RduTokenDatabase {
    private volatile RduTokenDao _rduTokenDao;

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `RduToken`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "RduToken");
    }

    @Override // androidx.room.RoomDatabase
    public SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        C0679u0 c0679u0 = new C0679u0(configuration, new AbstractC0677t0(1) { // from class: com.samsung.android.lvmmanager.ai.rdu.RduTokenDatabase_Impl.1
            @Override // androidx.room.AbstractC0677t0
            public void createAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `RduToken` (`ssp_app_id` TEXT NOT NULL, `access_token` TEXT, `serverUrl` TEXT, `valid_time` INTEGER NOT NULL, PRIMARY KEY(`ssp_app_id`))");
                _db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35958d29aa62f06c3261ded4586ed55b')");
            }

            @Override // androidx.room.AbstractC0677t0
            public void dropAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `RduToken`");
                if (((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((C0119a) ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.get(i11)).getClass();
                    }
                }
            }

            @Override // androidx.room.AbstractC0677t0
            public void onCreate(SupportSQLiteDatabase db2) {
                if (((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((C0119a) ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.get(i11)).getClass();
                        AbstractC6405j.m14278f(db2, "db");
                    }
                }
            }

            @Override // androidx.room.AbstractC0677t0
            public void onOpen(SupportSQLiteDatabase _db) {
                ((RoomDatabase) RduTokenDatabase_Impl.this).mDatabase = _db;
                RduTokenDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks != null) {
                    int size = ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        ((C0119a) ((RoomDatabase) RduTokenDatabase_Impl.this).mCallbacks.get(i11)).m340a(_db);
                    }
                }
            }

            @Override // androidx.room.AbstractC0677t0
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            @Override // androidx.room.AbstractC0677t0
            public void onPreMigrate(SupportSQLiteDatabase db2) {
                AbstractC6405j.m14278f(db2, "db");
                AbstractC10319z.m19573a(new C5325a(db2));
            }

            @Override // androidx.room.AbstractC0677t0
            public RoomOpenHelper$ValidationResult onValidateSchema(SupportSQLiteDatabase database) {
                HashMap map = new HashMap(4);
                map.put("ssp_app_id", new C1569i("ssp_app_id", "TEXT", true, 1, null, 1));
                map.put("access_token", new C1569i("access_token", "TEXT", false, 0, null, 1));
                map.put("serverUrl", new C1569i("serverUrl", "TEXT", false, 0, null, 1));
                map.put("valid_time", new C1569i("valid_time", "INTEGER", true, 0, null, 1));
                C1572l c1572l = new C1572l("RduToken", map, new HashSet(0), new HashSet(0));
                AbstractC6405j.m14278f(database, "database");
                C1572l c1572lM19365a = AbstractC10122g0.m19365a("RduToken", new C5325a(database));
                if (c1572l.equals(c1572lM19365a)) {
                    return new RoomOpenHelper$ValidationResult(true, null);
                }
                return new RoomOpenHelper$ValidationResult(false, "RduToken(com.samsung.android.lvmmanager.ai.rdu.RduToken).\n Expected:\n" + c1572l + "\n Found:\n" + c1572lM19365a);
            }
        });
        Context context = configuration.f3079a;
        AbstractC6405j.m14278f(context, "context");
        return configuration.f3081c.create(new SupportSQLiteOpenHelper.Configuration(context, configuration.f3080b, c0679u0, false, false));
    }

    @Override // com.samsung.android.lvmmanager.p065ai.rdu.RduTokenDatabase
    public RduTokenDao getRduTokenDao() {
        RduTokenDao rduTokenDao;
        if (this._rduTokenDao != null) {
            return this._rduTokenDao;
        }
        synchronized (this) {
            try {
                if (this._rduTokenDao == null) {
                    this._rduTokenDao = new RduTokenDao_Impl(this);
                }
                rduTokenDao = this._rduTokenDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rduTokenDao;
    }
}
