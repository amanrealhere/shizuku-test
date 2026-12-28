package com.samsung.android.lvmmanager.p065ai.rdu;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.C0683w0;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.sqlite.p018db.SupportSQLiteStatement;
import java.util.TreeMap;
import jo.AbstractC6179q;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10309y;

/* JADX INFO: loaded from: classes.dex */
public final class RduTokenDao_Impl implements RduTokenDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter __insertionAdapterOfRduToken;

    public RduTokenDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfRduToken = new EntityInsertionAdapter(__db) { // from class: com.samsung.android.lvmmanager.ai.rdu.RduTokenDao_Impl.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(__db);
                AbstractC6405j.m14278f(__db, "database");
            }

            @Override // androidx.room.AbstractC0685x0
            public String createQuery() {
                return "INSERT OR REPLACE INTO `RduToken` (`ssp_app_id`,`access_token`,`serverUrl`,`valid_time`) VALUES (?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, RduToken value) {
                String str = value.sspAppId;
                if (str == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, str);
                }
                String str2 = value.accessToken;
                if (str2 == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, str2);
                }
                String str3 = value.serverUrl;
                if (str3 == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, str3);
                }
                stmt.bindLong(4, value.validTime);
            }
        };
    }

    @Override // com.samsung.android.lvmmanager.p065ai.rdu.RduTokenDao
    public RduToken getRduToken(final String sspAppId) {
        TreeMap treeMap = C0683w0.f3309L;
        C0683w0 c0683w0M13983a = AbstractC6179q.m13983a(1, "SELECT * FROM RduToken WHERE ssp_app_id = ?");
        if (sspAppId == null) {
            c0683w0M13983a.bindNull(1);
        } else {
            c0683w0M13983a.bindString(1, sspAppId);
        }
        this.__db.assertNotSuspendingTransaction();
        RoomDatabase db2 = this.__db;
        AbstractC6405j.m14278f(db2, "db");
        Cursor cursorQuery = db2.query(c0683w0M13983a, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? new RduToken(cursorQuery.getString(AbstractC10309y.m19570a("ssp_app_id", cursorQuery)), cursorQuery.getString(AbstractC10309y.m19570a("access_token", cursorQuery)), cursorQuery.getString(AbstractC10309y.m19570a("serverUrl", cursorQuery)), cursorQuery.getLong(AbstractC10309y.m19570a("valid_time", cursorQuery))) : null;
        } finally {
            cursorQuery.close();
            c0683w0M13983a.m2096a();
        }
    }

    @Override // com.samsung.android.lvmmanager.p065ai.rdu.RduTokenDao
    public void insertRduToken(final RduToken rduToken) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfRduToken.insert(rduToken);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
