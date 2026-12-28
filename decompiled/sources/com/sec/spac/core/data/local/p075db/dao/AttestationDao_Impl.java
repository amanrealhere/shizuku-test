package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import cg.C1699a;
import cg.C1700b;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class AttestationDao_Impl implements AttestationDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfAttestationModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.AttestationDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `attestation` (`node_id`,`model`,`bundle`,`key_id`,`expired_at`,`reuse_count`,`first_used_at`,`last_used_at`,`checkpoint_digest`) VALUES (?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, AttestationModel attestationModel) {
            if (attestationModel.getNodeId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, attestationModel.getNodeId());
            }
            if (attestationModel.getModel() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, attestationModel.getModel());
            }
            if (attestationModel.getBundle() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, attestationModel.getBundle());
            }
            if (attestationModel.getKeyId() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, attestationModel.getKeyId());
            }
            interfaceC4197a.bindLong(5, attestationModel.getExpiredAt());
            interfaceC4197a.bindLong(6, attestationModel.getReuseCount());
            if (attestationModel.getFirstUsedAt() == null) {
                interfaceC4197a.bindNull(7);
            } else {
                interfaceC4197a.bindLong(7, attestationModel.getFirstUsedAt().longValue());
            }
            if (attestationModel.getLastUsedAt() == null) {
                interfaceC4197a.bindNull(8);
            } else {
                interfaceC4197a.bindLong(8, attestationModel.getLastUsedAt().longValue());
            }
            if (attestationModel.getCheckpointDigest() == null) {
                interfaceC4197a.bindNull(9);
            } else {
                interfaceC4197a.mo2056u(9, attestationModel.getCheckpointDigest());
            }
        }
    };
    private final AbstractC0635e __deleteAdapterOfAttestationModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.AttestationDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `attestation` WHERE `key_id` = ? AND `model` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, AttestationModel attestationModel) {
            if (attestationModel.getKeyId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, attestationModel.getKeyId());
            }
            if (attestationModel.getModel() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, attestationModel.getModel());
            }
        }
    };
    private final AbstractC0635e __updateAdapterOfAttestationModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.AttestationDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `attestation` SET `node_id` = ?,`model` = ?,`bundle` = ?,`key_id` = ?,`expired_at` = ?,`reuse_count` = ?,`first_used_at` = ?,`last_used_at` = ?,`checkpoint_digest` = ? WHERE `key_id` = ? AND `model` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, AttestationModel attestationModel) {
            if (attestationModel.getNodeId() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, attestationModel.getNodeId());
            }
            if (attestationModel.getModel() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, attestationModel.getModel());
            }
            if (attestationModel.getBundle() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, attestationModel.getBundle());
            }
            if (attestationModel.getKeyId() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, attestationModel.getKeyId());
            }
            interfaceC4197a.bindLong(5, attestationModel.getExpiredAt());
            interfaceC4197a.bindLong(6, attestationModel.getReuseCount());
            if (attestationModel.getFirstUsedAt() == null) {
                interfaceC4197a.bindNull(7);
            } else {
                interfaceC4197a.bindLong(7, attestationModel.getFirstUsedAt().longValue());
            }
            if (attestationModel.getLastUsedAt() == null) {
                interfaceC4197a.bindNull(8);
            } else {
                interfaceC4197a.bindLong(8, attestationModel.getLastUsedAt().longValue());
            }
            if (attestationModel.getCheckpointDigest() == null) {
                interfaceC4197a.bindNull(9);
            } else {
                interfaceC4197a.mo2056u(9, attestationModel.getCheckpointDigest());
            }
            if (attestationModel.getKeyId() == null) {
                interfaceC4197a.bindNull(10);
            } else {
                interfaceC4197a.mo2056u(10, attestationModel.getKeyId());
            }
            if (attestationModel.getModel() == null) {
                interfaceC4197a.bindNull(11);
            } else {
                interfaceC4197a.mo2056u(11, attestationModel.getModel());
            }
        }
    };

    public AttestationDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$2(AttestationModel attestationModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfAttestationModel.handle(sQLiteConnection, attestationModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$11(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByCheckpointDigest$14(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation WHERE checkpoint_digest = ?");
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
    public static /* synthetic */ Integer lambda$deleteByModel$16(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation WHERE model = ?");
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
    public static /* synthetic */ Integer lambda$deleteByModelAndKeyId$15(String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation WHERE model = ? and key_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str2);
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
    public static /* synthetic */ Integer lambda$deleteByModelAndNodeId$13(String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation WHERE model = ? AND node_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str2);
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
    public static /* synthetic */ Integer lambda$deleteByNodeId$12(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM attestation WHERE node_id = ?");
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
    public static /* synthetic */ Integer lambda$deleteIneligible$17(long j11, int i11, long j12, long j13, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        DELETE FROM attestation\n        WHERE expired_at <= ?\n           OR (\n             first_used_at IS NOT NULL\n             AND last_used_at IS NOT NULL\n             AND (\n               reuse_count >= ?\n               OR (? - first_used_at) > ?\n               OR (? - last_used_at) > ?\n             )\n           )\n        ");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.bindLong(2, i11);
            interfaceC4197aMo2099d0.bindLong(3, j11);
            interfaceC4197aMo2099d0.bindLong(4, j12);
            interfaceC4197aMo2099d0.bindLong(5, j11);
            interfaceC4197aMo2099d0.bindLong(6, j13);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getAll$5(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM attestation");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9)));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getByModel$6(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM attestation WHERE model = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9)));
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AttestationModel lambda$getByModelAndKeyId$10(String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM attestation WHERE model = ? AND key_id = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str2);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            AttestationModel attestationModel = null;
            if (interfaceC4197aMo2099d0.step()) {
                attestationModel = new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9));
            }
            interfaceC4197aMo2099d0.close();
            return attestationModel;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getNonExpiredByModel$7(String str, long j11, int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM attestation WHERE model = ? AND expired_at > ? LIMIT ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            interfaceC4197aMo2099d0.bindLong(2, j11);
            interfaceC4197aMo2099d0.bindLong(3, i11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9)));
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getNonExpiredByModelPreferring$8(String str, long j11, String str2, int i11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        SELECT * FROM attestation\n        WHERE model = ? AND expired_at > ?\n        ORDER BY (node_id = ?) DESC, expired_at DESC\n        LIMIT ?\n        ");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            interfaceC4197aMo2099d0.bindLong(2, j11);
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.mo2056u(3, str2);
            }
            interfaceC4197aMo2099d0.bindLong(4, i11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9)));
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AttestationModel lambda$getPreferred$9(String str, long j11, int i11, long j12, long j13, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        SELECT * FROM attestation\n        WHERE model = ?\n          AND expired_at > ?\n          AND last_used_at IS NOT NULL\n          AND reuse_count < ?\n          AND (? - first_used_at) <= ?\n          AND (? - last_used_at) <= ?\n        ORDER BY last_used_at DESC\n        LIMIT 1\n        ");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            interfaceC4197aMo2099d0.bindLong(2, j11);
            interfaceC4197aMo2099d0.bindLong(3, i11);
            interfaceC4197aMo2099d0.bindLong(4, j11);
            interfaceC4197aMo2099d0.bindLong(5, j12);
            interfaceC4197aMo2099d0.bindLong(6, j11);
            interfaceC4197aMo2099d0.bindLong(7, j13);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "node_id");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "model");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "bundle");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "key_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expired_at");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "reuse_count");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "first_used_at");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "last_used_at");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "checkpoint_digest");
            AttestationModel attestationModel = null;
            if (interfaceC4197aMo2099d0.step()) {
                attestationModel = new AttestationModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3), interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), (int) interfaceC4197aMo2099d0.getLong(iM19342d6), interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d7)), interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d8)), interfaceC4197aMo2099d0.isNull(iM19342d9) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d9));
            }
            interfaceC4197aMo2099d0.close();
            return attestationModel;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$incrementReuse$21(long j11, String str, String str2, int i11, long j12, long j13, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        UPDATE attestation SET reuse_count = reuse_count + 1, last_used_at = ?\n        WHERE model = ? AND key_id = ?\n          AND expired_at > ?\n          AND reuse_count < ?\n          AND first_used_at IS NOT NULL\n          AND last_used_at IS NOT NULL\n          AND (? - first_used_at) <= ?\n          AND (? - last_used_at) <= ?\n        ");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.mo2056u(3, str2);
            }
            interfaceC4197aMo2099d0.bindLong(4, j11);
            interfaceC4197aMo2099d0.bindLong(5, i11);
            interfaceC4197aMo2099d0.bindLong(6, j11);
            interfaceC4197aMo2099d0.bindLong(7, j12);
            interfaceC4197aMo2099d0.bindLong(8, j11);
            interfaceC4197aMo2099d0.bindLong(9, j13);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(AttestationModel attestationModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfAttestationModel.insertAndReturnId(sQLiteConnection, attestationModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfAttestationModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$markFirstUse$20(long j11, String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        UPDATE attestation SET first_used_at = ?, last_used_at = ?\n        WHERE model = ? AND key_id = ? AND first_used_at IS NULL\n        ");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.bindLong(2, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.mo2056u(3, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(4);
            } else {
                interfaceC4197aMo2099d0.mo2056u(4, str2);
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$reserveReuse$18(String str, String str2, long j11, int i11, long j12, long j13, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        UPDATE attestation SET reuse_count = reuse_count + 1\n        WHERE model = ? AND key_id = ?\n          AND expired_at > ?\n          AND reuse_count < ?\n          AND first_used_at IS NOT NULL\n          AND last_used_at IS NOT NULL\n          AND (? - first_used_at) <= ?\n          AND (? - last_used_at) <= ?\n        ");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str2);
            }
            interfaceC4197aMo2099d0.bindLong(3, j11);
            interfaceC4197aMo2099d0.bindLong(4, i11);
            interfaceC4197aMo2099d0.bindLong(5, j11);
            interfaceC4197aMo2099d0.bindLong(6, j12);
            interfaceC4197aMo2099d0.bindLong(7, j11);
            interfaceC4197aMo2099d0.bindLong(8, j13);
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
    public static /* synthetic */ Integer lambda$touchLastUsed$19(long j11, String str, String str2, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        UPDATE attestation SET last_used_at = ?\n        WHERE model = ? AND key_id = ?\n        ");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(2);
            } else {
                interfaceC4197aMo2099d0.mo2056u(2, str);
            }
            if (str2 == null) {
                interfaceC4197aMo2099d0.bindNull(3);
            } else {
                interfaceC4197aMo2099d0.mo2056u(3, str2);
            }
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$update$3(AttestationModel attestationModel, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfAttestationModel.handle(sQLiteConnection, attestationModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfAttestationModel.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object delete(AttestationModel attestationModel, Continuation<? super Integer> continuation) {
        attestationModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3338a(this, attestationModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(14), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteByCheckpointDigest(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 6), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteByModel(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 3), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteByModelAndKeyId(String str, String str2, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1699a(str, str2, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteByModelAndNodeId(String str, String str2, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1699a(str, str2, 3), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteByNodeId(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 5), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object deleteIneligible(final long j11, final int i11, final long j12, final long j13, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new Function1() { // from class: com.sec.spac.core.data.local.db.dao.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AttestationDao_Impl.lambda$deleteIneligible$17(j11, i11, j13, j12, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getAll(Continuation<? super List<AttestationModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(15), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getByModel(String str, Continuation<? super List<AttestationModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1700b(str, 4), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getByModelAndKeyId(String str, String str2, Continuation<? super AttestationModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1699a(str, str2, 4), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getNonExpiredByModel(final String str, final long j11, final int i11, Continuation<? super List<AttestationModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new Function1() { // from class: com.sec.spac.core.data.local.db.dao.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AttestationDao_Impl.lambda$getNonExpiredByModel$7(str, j11, i11, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getNonExpiredByModelPreferring(final String str, final long j11, final String str2, final int i11, Continuation<? super List<AttestationModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new Function1() { // from class: com.sec.spac.core.data.local.db.dao.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AttestationDao_Impl.lambda$getNonExpiredByModelPreferring$8(str, j11, str2, i11, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object getPreferred(final String str, final long j11, final int i11, final long j12, final long j13, Continuation<? super AttestationModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new Function1() { // from class: com.sec.spac.core.data.local.db.dao.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AttestationDao_Impl.lambda$getPreferred$9(str, j11, i11, j13, j12, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object incrementReuse(String str, String str2, long j11, int i11, long j12, long j13, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3343d(j11, str, str2, i11, j13, j12), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object insert(AttestationModel attestationModel, Continuation<? super Long> continuation) {
        attestationModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3338a(this, attestationModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object insertAll(List<AttestationModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3344e(this, list, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object markFirstUse(String str, String str2, long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3345f(1, j11, str, str2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object reserveReuse(String str, String str2, long j11, int i11, long j12, long j13, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3343d(str, str2, j11, i11, j13, j12), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object touchLastUsed(String str, String str2, long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3345f(0, j11, str, str2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object update(AttestationModel attestationModel, Continuation<? super Unit> continuation) {
        attestationModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3338a(this, attestationModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.AttestationDao
    public Object updateAll(List<AttestationModel> list, Continuation<? super Integer> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3344e(this, list, 1), continuation);
    }
}
