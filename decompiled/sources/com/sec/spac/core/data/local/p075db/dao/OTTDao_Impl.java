package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.converter.ListConverters;
import com.sec.spac.core.data.local.p075db.model.OTTModel;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class OTTDao_Impl implements OTTDao {
    private final RoomDatabase __db;
    private ListConverters __listConverters;
    private final AbstractC0638f __insertAdapterOfOTTModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.OTTDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ott` (`ott`,`ott_salt`,`ttl_in_seconds`,`ltt_id`,`id`,`tokenValidationPolicyId`,`expiresAtSeconds`,`appId`) VALUES (?,?,?,?,nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, OTTModel oTTModel) {
            if (oTTModel.getOtt() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, oTTModel.getOtt());
            }
            if (oTTModel.getOttSalt() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, oTTModel.getOttSalt());
            }
            if (oTTModel.getTtlInSeconds() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.bindLong(3, oTTModel.getTtlInSeconds().longValue());
            }
            if (oTTModel.getLttId() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.bindLong(4, oTTModel.getLttId().longValue());
            }
            interfaceC4197a.bindLong(5, oTTModel.getId());
            PublicMetadata publicMetadata = oTTModel.getPublicMetadata();
            if (publicMetadata == null) {
                interfaceC4197a.bindNull(6);
                interfaceC4197a.bindNull(7);
                interfaceC4197a.bindNull(8);
                return;
            }
            if (publicMetadata.getTokenValidationPolicyId() == null) {
                interfaceC4197a.bindNull(6);
            } else {
                interfaceC4197a.mo2056u(6, publicMetadata.getTokenValidationPolicyId());
            }
            byte[] bArrTimestampToByteArray = OTTDao_Impl.this.__listConverters().timestampToByteArray(publicMetadata.getExpiresAtSeconds());
            if (bArrTimestampToByteArray == null) {
                interfaceC4197a.bindNull(7);
            } else {
                interfaceC4197a.bindBlob(7, bArrTimestampToByteArray);
            }
            if (publicMetadata.getAppId() == null) {
                interfaceC4197a.bindNull(8);
            } else {
                interfaceC4197a.mo2056u(8, publicMetadata.getAppId());
            }
        }
    };
    private final AbstractC0635e __deleteAdapterOfOTTModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.OTTDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `ott` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, OTTModel oTTModel) {
            interfaceC4197a.bindLong(1, oTTModel.getId());
        }
    };
    private final AbstractC0635e __updateAdapterOfOTTModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.OTTDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `ott` SET `ott` = ?,`ott_salt` = ?,`ttl_in_seconds` = ?,`ltt_id` = ?,`id` = ?,`tokenValidationPolicyId` = ?,`expiresAtSeconds` = ?,`appId` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, OTTModel oTTModel) {
            if (oTTModel.getOtt() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, oTTModel.getOtt());
            }
            if (oTTModel.getOttSalt() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, oTTModel.getOttSalt());
            }
            if (oTTModel.getTtlInSeconds() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.bindLong(3, oTTModel.getTtlInSeconds().longValue());
            }
            if (oTTModel.getLttId() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.bindLong(4, oTTModel.getLttId().longValue());
            }
            interfaceC4197a.bindLong(5, oTTModel.getId());
            PublicMetadata publicMetadata = oTTModel.getPublicMetadata();
            if (publicMetadata != null) {
                if (publicMetadata.getTokenValidationPolicyId() == null) {
                    interfaceC4197a.bindNull(6);
                } else {
                    interfaceC4197a.mo2056u(6, publicMetadata.getTokenValidationPolicyId());
                }
                byte[] bArrTimestampToByteArray = OTTDao_Impl.this.__listConverters().timestampToByteArray(publicMetadata.getExpiresAtSeconds());
                if (bArrTimestampToByteArray == null) {
                    interfaceC4197a.bindNull(7);
                } else {
                    interfaceC4197a.bindBlob(7, bArrTimestampToByteArray);
                }
                if (publicMetadata.getAppId() == null) {
                    interfaceC4197a.bindNull(8);
                } else {
                    interfaceC4197a.mo2056u(8, publicMetadata.getAppId());
                }
            } else {
                interfaceC4197a.bindNull(6);
                interfaceC4197a.bindNull(7);
                interfaceC4197a.bindNull(8);
            }
            interfaceC4197a.bindLong(9, oTTModel.getId());
        }
    };

    public OTTDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ListConverters __listConverters() {
        try {
            if (this.__listConverters == null) {
                this.__listConverters = (ListConverters) this.__db.getTypeConverter(ListConverters.class);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.__listConverters;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Arrays.asList(ListConverters.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$delete$2(OTTModel oTTModel, SQLiteConnection sQLiteConnection) {
        this.__deleteAdapterOfOTTModel.handle(sQLiteConnection, oTTModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$17(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAllExceptLtt$16(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott WHERE ltt_id IS NULL OR ltt_id != ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteById$14(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott WHERE id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByLttId$15(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott WHERE ltt_id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteExpiredOtts$12(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott WHERE ttl_in_seconds <= ? AND ttl_in_seconds IS NOT NULL");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteOrphanedOtts$13(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ott WHERE ltt_id IS NOT NULL AND ltt_id NOT IN (SELECT id FROM ltt)");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllInternal$5(SQLiteConnection sQLiteConnection) throws Exception {
        PublicMetadata publicMetadata;
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ott");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_OTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ott_salt");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ltt_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                String strMo2055H = null;
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3));
                Long lValueOf2 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                if (interfaceC4197aMo2099d0.isNull(iM19342d6) && interfaceC4197aMo2099d0.isNull(iM19342d7) && interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                    publicMetadata = null;
                } else {
                    String strMo2055H4 = interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d7));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d8);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H4, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                OTTModel oTTModel = new OTTModel(strMo2055H2, strMo2055H3, publicMetadata, lValueOf, lValueOf2);
                oTTModel.setId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                arrayList.add(oTTModel);
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getByIdInternal$6(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        PublicMetadata publicMetadata;
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ott WHERE id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_OTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ott_salt");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ltt_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                String strMo2055H = null;
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3));
                Long lValueOf2 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                if (interfaceC4197aMo2099d0.isNull(iM19342d6) && interfaceC4197aMo2099d0.isNull(iM19342d7) && interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                    publicMetadata = null;
                } else {
                    String strMo2055H4 = interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d7));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d8);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H4, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                OTTModel oTTModel = new OTTModel(strMo2055H2, strMo2055H3, publicMetadata, lValueOf, lValueOf2);
                oTTModel.setId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                arrayList.add(oTTModel);
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCountForLttInternal$9(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT COUNT(*) FROM ott WHERE ltt_id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            return (!interfaceC4197aMo2099d0.step() || interfaceC4197aMo2099d0.isNull(0)) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(0));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getCountInternal$11(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT COUNT(*) FROM ott");
        try {
            return (!interfaceC4197aMo2099d0.step() || interfaceC4197aMo2099d0.isNull(0)) ? null : Integer.valueOf((int) interfaceC4197aMo2099d0.getLong(0));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ OTTModel lambda$getFirstForLttInternal$8(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        PublicMetadata publicMetadata;
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ott WHERE ltt_id = ? ORDER BY id ASC LIMIT 1");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_OTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ott_salt");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ltt_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            OTTModel oTTModel = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3));
                Long lValueOf2 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                if (interfaceC4197aMo2099d0.isNull(iM19342d6) && interfaceC4197aMo2099d0.isNull(iM19342d7) && interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                    publicMetadata = null;
                } else {
                    String strMo2055H4 = interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d7));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d8);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H4, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                OTTModel oTTModel2 = new OTTModel(strMo2055H2, strMo2055H3, publicMetadata, lValueOf, lValueOf2);
                oTTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                oTTModel = oTTModel2;
            }
            return oTTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ OTTModel lambda$getFirstInternal$7(SQLiteConnection sQLiteConnection) throws Exception {
        PublicMetadata publicMetadata;
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ott ORDER BY id ASC LIMIT 1");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_OTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ott_salt");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ltt_id");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            OTTModel oTTModel = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d3));
                Long lValueOf2 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                if (interfaceC4197aMo2099d0.isNull(iM19342d6) && interfaceC4197aMo2099d0.isNull(iM19342d7) && interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                    publicMetadata = null;
                } else {
                    String strMo2055H4 = interfaceC4197aMo2099d0.isNull(iM19342d6) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d7));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d8)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d8);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H4, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                OTTModel oTTModel2 = new OTTModel(strMo2055H2, strMo2055H3, publicMetadata, lValueOf, lValueOf2);
                oTTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                oTTModel = oTTModel2;
            }
            return oTTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getMaxTtlForLttInternal$10(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT MAX(ttl_in_seconds) FROM ott WHERE ltt_id = ? AND ttl_in_seconds IS NOT NULL");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            return (!interfaceC4197aMo2099d0.step() || interfaceC4197aMo2099d0.isNull(0)) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(0));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(OTTModel oTTModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfOTTModel.insertAndReturnId(sQLiteConnection, oTTModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfOTTModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$update$3(OTTModel oTTModel, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfOTTModel.handle(sQLiteConnection, oTTModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfOTTModel.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object delete(OTTModel oTTModel, Continuation<? super Unit> continuation) {
        oTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3355p(this, oTTModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(22), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteAllExceptLtt(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(7, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteById(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(9, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteByLttId(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(8, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteExpiredOtts(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(6, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object deleteOrphanedOtts(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(21), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getAll(Continuation<? super List<OTTModel>> continuation) {
        return OTTDao.DefaultImpls.getAll(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getAllInternal(Continuation<? super List<OTTModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3353n(this, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getById(long j11, Continuation<? super List<OTTModel>> continuation) {
        return OTTDao.DefaultImpls.getById(this, j11, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getByIdInternal(long j11, Continuation<? super List<OTTModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3354o(this, j11, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getCount(Continuation<? super Integer> continuation) {
        return OTTDao.DefaultImpls.getCount(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getCountForLtt(long j11, Continuation<? super Integer> continuation) {
        return OTTDao.DefaultImpls.getCountForLtt(this, j11, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getCountForLttInternal(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C0759c(11, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getCountInternal(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(20), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getFirst(Continuation<? super OTTModel> continuation) {
        return OTTDao.DefaultImpls.getFirst(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getFirstForLtt(long j11, Continuation<? super OTTModel> continuation) {
        return OTTDao.DefaultImpls.getFirstForLtt(this, j11, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getFirstForLttInternal(long j11, Continuation<? super OTTModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3354o(this, j11, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getFirstInternal(Continuation<? super OTTModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3353n(this, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getMaxTtlForLtt(long j11, Continuation<? super Long> continuation) {
        return OTTDao.DefaultImpls.getMaxTtlForLtt(this, j11, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object getMaxTtlForLttInternal(long j11, Continuation<? super Long> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C0759c(10, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object insert(OTTModel oTTModel, Continuation<? super Long> continuation) {
        oTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3355p(this, oTTModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object insertAll(List<OTTModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3356q(this, list, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object update(OTTModel oTTModel, Continuation<? super Unit> continuation) {
        oTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3355p(this, oTTModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.OTTDao
    public Object updateAll(List<OTTModel> list, Continuation<? super Integer> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3356q(this, list, 0), continuation);
    }
}
