package com.sec.spac.core.data.local.p075db.dao;

import ai.C0261d;
import android.database.SQLException;
import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.C0641g;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1700b;
import cg.C1701c;
import com.samsung.android.vexfwk.sdk.imagetagger.C3247b;
import com.sec.spac.core.data.local.p075db.model.TiledLogTileCacheModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10111f0;
import p474u9.AbstractC10319z;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes2.dex */
public final class TiledLogTileCacheDao_Impl implements TiledLogTileCacheDao {
    private final RoomDatabase __db;
    private final C0641g __upsertAdapterOfTiledLogTileCacheModel = new C0641g(new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.TiledLogTileCacheDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT INTO `tlog_tile_cache` (`tile_url`,`tile_body`,`last_used_epoch_ms`) VALUES (?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, TiledLogTileCacheModel tiledLogTileCacheModel) {
            if (tiledLogTileCacheModel.getTileUrl() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, tiledLogTileCacheModel.getTileUrl());
            }
            if (tiledLogTileCacheModel.getTileBody() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.bindBlob(2, tiledLogTileCacheModel.getTileBody());
            }
            interfaceC4197a.bindLong(3, tiledLogTileCacheModel.getLastUsedEpochMs());
        }
    }, new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.TiledLogTileCacheDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE `tlog_tile_cache` SET `tile_url` = ?,`tile_body` = ?,`last_used_epoch_ms` = ? WHERE `tile_url` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, TiledLogTileCacheModel tiledLogTileCacheModel) {
            if (tiledLogTileCacheModel.getTileUrl() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, tiledLogTileCacheModel.getTileUrl());
            }
            if (tiledLogTileCacheModel.getTileBody() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.bindBlob(2, tiledLogTileCacheModel.getTileBody());
            }
            interfaceC4197a.bindLong(3, tiledLogTileCacheModel.getLastUsedEpochMs());
            if (tiledLogTileCacheModel.getTileUrl() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, tiledLogTileCacheModel.getTileUrl());
            }
        }
    });

    public TiledLogTileCacheDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$countTiles$3(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT COUNT(*) FROM tlog_tile_cache");
        try {
            return Integer.valueOf(interfaceC4197aMo2099d0.step() ? (int) interfaceC4197aMo2099d0.getLong(0) : 0);
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByUrls$7(String str, List list, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0(str);
        try {
            Iterator it = list.iterator();
            int i11 = 1;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (str2 == null) {
                    interfaceC4197aMo2099d0.bindNull(i11);
                } else {
                    interfaceC4197aMo2099d0.mo2056u(i11, str2);
                }
                i11++;
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteUnusedBefore$6(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM tlog_tile_cache WHERE last_used_epoch_ms < ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getOldestTileUrls$4(int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT tile_url FROM tlog_tile_cache ORDER BY last_used_epoch_ms ASC LIMIT ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, i11);
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(interfaceC4197aMo2099d0.isNull(0) ? null : interfaceC4197aMo2099d0.mo2055H(0));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TiledLogTileCacheModel lambda$getTile$2(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM tlog_tile_cache WHERE tile_url = ? LIMIT 1");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tile_url");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tile_body");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_epoch_ms");
            TiledLogTileCacheModel tiledLogTileCacheModel = null;
            byte[] blob = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                if (!interfaceC4197aMo2099d0.isNull(iM19342d2)) {
                    blob = interfaceC4197aMo2099d0.getBlob(iM19342d2);
                }
                tiledLogTileCacheModel = new TiledLogTileCacheModel(strMo2055H, blob, interfaceC4197aMo2099d0.getLong(iM19342d3));
            }
            interfaceC4197aMo2099d0.close();
            return tiledLogTileCacheModel;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] lambda$getTileAndTouch$0(String str, long j11, SQLiteConnection sQLiteConnection) {
        return TiledLogTileCacheDao.DefaultImpls.getTileAndTouch(this, str, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$touchTile$5(long j11, String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("UPDATE tlog_tile_cache SET last_used_epoch_ms = ? WHERE tile_url = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str);
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object lambda$upsert$1(TiledLogTileCacheModel tiledLogTileCacheModel, SQLiteConnection connection) {
        C0641g c0641g = this.__upsertAdapterOfTiledLogTileCacheModel;
        c0641g.getClass();
        AbstractC6405j.m14278f(connection, "connection");
        try {
            c0641g.f3173a.insert(connection, tiledLogTileCacheModel);
            return null;
        } catch (SQLException e2) {
            String message = e2.getMessage();
            if (message == null) {
                throw e2;
            }
            if (!AbstractC12165o.m21672s(message, "unique", true) && !AbstractC12165o.m21672s(message, "2067", false) && !AbstractC12165o.m21672s(message, "1555", false)) {
                throw e2;
            }
            c0641g.f3174b.handle(connection, tiledLogTileCacheModel);
            return null;
        }
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public int countTiles() {
        return ((Integer) AbstractC10319z.m19575c(this.__db, true, false, new C1701c(29))).intValue();
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public int deleteByUrls(List<String> list) {
        StringBuilder sbM170v = AbstractC0073a.m170v("DELETE FROM tlog_tile_cache WHERE tile_url IN (");
        AbstractC10111f0.m19353a(list.size(), sbM170v);
        sbM170v.append(")");
        return ((Integer) AbstractC10319z.m19575c(this.__db, false, true, new C3362w(1, sbM170v.toString(), list))).intValue();
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public int deleteUnusedBefore(long j11) {
        return ((Integer) AbstractC10319z.m19575c(this.__db, false, true, new C0759c(13, j11))).intValue();
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public List<String> getOldestTileUrls(int i11) {
        return (List) AbstractC10319z.m19575c(this.__db, true, false, new C3247b(i11, 3));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public TiledLogTileCacheModel getTile(String str) {
        return (TiledLogTileCacheModel) AbstractC10319z.m19575c(this.__db, true, false, new C1700b(str, 12));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public byte[] getTileAndTouch(String str, long j11) {
        return (byte[]) AbstractC10319z.m19575c(this.__db, false, true, new C3363x(this, str, j11, 0));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public int touchTile(String str, long j11) {
        return ((Integer) AbstractC10319z.m19575c(this.__db, false, true, new C3364y(0, j11, str))).intValue();
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TiledLogTileCacheDao
    public void upsert(TiledLogTileCacheModel tiledLogTileCacheModel) {
        tiledLogTileCacheModel.getClass();
        AbstractC10319z.m19575c(this.__db, false, true, new C0261d(7, this, tiledLogTileCacheModel));
    }
}
