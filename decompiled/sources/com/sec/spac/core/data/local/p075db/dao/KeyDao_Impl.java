package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1700b;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.model.KeyModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class KeyDao_Impl implements KeyDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfKeyModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.KeyDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `keys` (`key_id`,`policy_id`,`public_key`,`algorithm`,`not_before`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, KeyModel keyModel) {
            if (keyModel.getKeyId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, keyModel.getKeyId());
            }
            interfaceC4197a.bindLong(2, keyModel.getPolicyId());
            if (keyModel.getPublicKey() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, keyModel.getPublicKey());
            }
            if (keyModel.getAlgorithm() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, keyModel.getAlgorithm());
            }
            if (keyModel.getNotBefore() == null) {
                interfaceC4197a.bindNull(5);
            } else {
                interfaceC4197a.bindLong(5, keyModel.getNotBefore().longValue());
            }
        }
    };
    private final AbstractC0635e __deleteAdapterOfKeyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.KeyDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `keys` WHERE `key_id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, KeyModel keyModel) {
            if (keyModel.getKeyId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, keyModel.getKeyId());
            }
        }
    };
    private final AbstractC0635e __updateAdapterOfKeyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.KeyDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `keys` SET `key_id` = ?,`policy_id` = ?,`public_key` = ?,`algorithm` = ?,`not_before` = ? WHERE `key_id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, KeyModel keyModel) {
            if (keyModel.getKeyId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, keyModel.getKeyId());
            }
            interfaceC4197a.bindLong(2, keyModel.getPolicyId());
            if (keyModel.getPublicKey() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, keyModel.getPublicKey());
            }
            if (keyModel.getAlgorithm() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, keyModel.getAlgorithm());
            }
            if (keyModel.getNotBefore() == null) {
                interfaceC4197a.bindNull(5);
            } else {
                interfaceC4197a.bindLong(5, keyModel.getNotBefore().longValue());
            }
            if (keyModel.getKeyId() == null) {
                interfaceC4197a.bindNull(6);
            } else {
                interfaceC4197a.mo2056u(6, keyModel.getKeyId());
            }
        }
    };

    public KeyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$2(KeyModel keyModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfKeyModel.handle(sQLiteConnection, keyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$9(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM keys");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByKeyId$8(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM keys WHERE key_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            interfaceC4197aMo2099d0.step();
            Integer numValueOf = Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
            interfaceC4197aMo2099d0.close();
            return numValueOf;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAll$5(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM keys");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "public_key");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "algorithm");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "not_before");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new KeyModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d5))));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getByKeyId$6(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM keys WHERE key_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "public_key");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "algorithm");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "not_before");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new KeyModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d5))));
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getByPolicyId$7(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM keys WHERE policy_id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "public_key");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "algorithm");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "not_before");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new KeyModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.getLong(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d5))));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(KeyModel keyModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfKeyModel.insertAndReturnId(sQLiteConnection, keyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfKeyModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$update$3(KeyModel keyModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfKeyModel.handle(sQLiteConnection, keyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfKeyModel.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object delete(KeyModel keyModel, Continuation<? super Integer> continuation) {
        keyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3348i(this, keyModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(18), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object deleteByKeyId(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 8), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object getAll(Continuation<? super List<KeyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(17), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object getByKeyId(String str, Continuation<? super List<KeyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1700b(str, 7), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object getByPolicyId(long j11, Continuation<? super List<KeyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C0759c(2, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object insert(KeyModel keyModel, Continuation<? super Long> continuation) {
        keyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3348i(this, keyModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object insertAll(List<KeyModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3349j(this, list, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object update(KeyModel keyModel, Continuation<? super Integer> continuation) {
        keyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3348i(this, keyModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.KeyDao
    public Object updateAll(List<KeyModel> list, Continuation<? super Integer> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3349j(this, list, 0), continuation);
    }
}
