package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.converter.ListConverters;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p113e6.InterfaceC4197a;
import p131ey.InterfaceC4387j;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;
import p578y9.AbstractC12311af;

/* JADX INFO: loaded from: classes2.dex */
public final class LTTDao_Impl implements LTTDao {
    private final RoomDatabase __db;
    private ListConverters __listConverters;
    private final AbstractC0638f __insertAdapterOfLTTModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.LTTDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ltt` (`ltt`,`ttl_in_seconds`,`id`,`tokenValidationPolicyId`,`expiresAtSeconds`,`appId`) VALUES (?,?,nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, LTTModel lTTModel) {
            if (lTTModel.getLtt() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, lTTModel.getLtt());
            }
            if (lTTModel.getTtlInSeconds() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.bindLong(2, lTTModel.getTtlInSeconds().longValue());
            }
            interfaceC4197a.bindLong(3, lTTModel.getId());
            PublicMetadata publicMetadata = lTTModel.getPublicMetadata();
            if (publicMetadata == null) {
                interfaceC4197a.bindNull(4);
                interfaceC4197a.bindNull(5);
                interfaceC4197a.bindNull(6);
                return;
            }
            if (publicMetadata.getTokenValidationPolicyId() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, publicMetadata.getTokenValidationPolicyId());
            }
            byte[] bArrTimestampToByteArray = LTTDao_Impl.this.__listConverters().timestampToByteArray(publicMetadata.getExpiresAtSeconds());
            if (bArrTimestampToByteArray == null) {
                interfaceC4197a.bindNull(5);
            } else {
                interfaceC4197a.bindBlob(5, bArrTimestampToByteArray);
            }
            if (publicMetadata.getAppId() == null) {
                interfaceC4197a.bindNull(6);
            } else {
                interfaceC4197a.mo2056u(6, publicMetadata.getAppId());
            }
        }
    };
    private final AbstractC0635e __deleteAdapterOfLTTModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.LTTDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `ltt` WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, LTTModel lTTModel) {
            interfaceC4197a.bindLong(1, lTTModel.getId());
        }
    };
    private final AbstractC0635e __updateAdapterOfLTTModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.LTTDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `ltt` SET `ltt` = ?,`ttl_in_seconds` = ?,`id` = ?,`tokenValidationPolicyId` = ?,`expiresAtSeconds` = ?,`appId` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, LTTModel lTTModel) {
            if (lTTModel.getLtt() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, lTTModel.getLtt());
            }
            if (lTTModel.getTtlInSeconds() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.bindLong(2, lTTModel.getTtlInSeconds().longValue());
            }
            interfaceC4197a.bindLong(3, lTTModel.getId());
            PublicMetadata publicMetadata = lTTModel.getPublicMetadata();
            if (publicMetadata != null) {
                if (publicMetadata.getTokenValidationPolicyId() == null) {
                    interfaceC4197a.bindNull(4);
                } else {
                    interfaceC4197a.mo2056u(4, publicMetadata.getTokenValidationPolicyId());
                }
                byte[] bArrTimestampToByteArray = LTTDao_Impl.this.__listConverters().timestampToByteArray(publicMetadata.getExpiresAtSeconds());
                if (bArrTimestampToByteArray == null) {
                    interfaceC4197a.bindNull(5);
                } else {
                    interfaceC4197a.bindBlob(5, bArrTimestampToByteArray);
                }
                if (publicMetadata.getAppId() == null) {
                    interfaceC4197a.bindNull(6);
                } else {
                    interfaceC4197a.mo2056u(6, publicMetadata.getAppId());
                }
            } else {
                interfaceC4197a.bindNull(4);
                interfaceC4197a.bindNull(5);
                interfaceC4197a.bindNull(6);
            }
            interfaceC4197a.bindLong(7, lTTModel.getId());
        }
    };

    public LTTDao_Impl(RoomDatabase roomDatabase) {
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
    public /* synthetic */ Integer lambda$delete$2(LTTModel lTTModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfLTTModel.handle(sQLiteConnection, lTTModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$9(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ltt");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAllExcept$10(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ltt WHERE id != ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteById$11(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ltt WHERE id = ?");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteExpiredLtts$12(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM ltt WHERE ttl_in_seconds <= ? AND ttl_in_seconds IS NOT NULL");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getAllInternal$5(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ltt");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_LTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                String strMo2055H = null;
                PublicMetadata publicMetadata = null;
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d2));
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4) || !interfaceC4197aMo2099d0.isNull(iM19342d5) || !interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                    String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d5));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H3, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                LTTModel lTTModel = new LTTModel(strMo2055H2, publicMetadata, lValueOf);
                lTTModel.setId(interfaceC4197aMo2099d0.getLong(iM19342d3));
                arrayList.add(lTTModel);
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LTTModel lambda$getFirstFlow$8(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ltt ORDER BY id ASC LIMIT 1");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_LTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            LTTModel lTTModel = null;
            PublicMetadata publicMetadata = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d2));
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4) || !interfaceC4197aMo2099d0.isNull(iM19342d5) || !interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                    String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d5));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H3, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                LTTModel lTTModel2 = new LTTModel(strMo2055H2, publicMetadata, lValueOf);
                lTTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d3));
                lTTModel = lTTModel2;
            }
            return lTTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LTTModel lambda$getFirstInternal$6(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ltt ORDER BY id ASC LIMIT 1");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_LTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            LTTModel lTTModel = null;
            PublicMetadata publicMetadata = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d2));
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4) || !interfaceC4197aMo2099d0.isNull(iM19342d5) || !interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                    String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d5));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H3, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                LTTModel lTTModel2 = new LTTModel(strMo2055H2, publicMetadata, lValueOf);
                lTTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d3));
                lTTModel = lTTModel2;
            }
            return lTTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LTTModel lambda$getNewestInternal$7(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM ltt ORDER BY id DESC LIMIT 1");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_LTT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            LTTModel lTTModel = null;
            PublicMetadata publicMetadata = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d2));
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4) || !interfaceC4197aMo2099d0.isNull(iM19342d5) || !interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                    String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d5));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d6)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d6);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H3, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                LTTModel lTTModel2 = new LTTModel(strMo2055H2, publicMetadata, lValueOf);
                lTTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d3));
                lTTModel = lTTModel2;
            }
            return lTTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(LTTModel lTTModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfLTTModel.insertAndReturnId(sQLiteConnection, lTTModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfLTTModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$update$3(LTTModel lTTModel, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfLTTModel.handle(sQLiteConnection, lTTModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__updateAdapterOfLTTModel.handleMultiple(sQLiteConnection, list));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object delete(LTTModel lTTModel, Continuation<? super Integer> continuation) {
        lTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3352m(this, lTTModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(19), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object deleteAllExcept(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(4, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object deleteById(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(5, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object deleteExpiredLtts(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(3, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getAll(Continuation<? super List<LTTModel>> continuation) {
        return LTTDao.DefaultImpls.getAll(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getAllInternal(Continuation<? super List<LTTModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3351l(this, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getFirst(Continuation<? super LTTModel> continuation) {
        return LTTDao.DefaultImpls.getFirst(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public InterfaceC4387j getFirstFlow() {
        return AbstractC12311af.m21843a(this.__db, new String[]{ProactiveRenewalPolicy.TOKEN_LTT}, new C3351l(this, 1));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getFirstInternal(Continuation<? super LTTModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3351l(this, 3), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getNewest(Continuation<? super LTTModel> continuation) {
        return LTTDao.DefaultImpls.getNewest(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object getNewestInternal(Continuation<? super LTTModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3351l(this, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object insert(LTTModel lTTModel, Continuation<? super Long> continuation) {
        lTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3352m(this, lTTModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object insertAll(List<LTTModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3350k(this, list, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object update(LTTModel lTTModel, Continuation<? super Unit> continuation) {
        lTTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3352m(this, lTTModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.LTTDao
    public Object updateAll(List<LTTModel> list, Continuation<? super Integer> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3350k(this, list, 1), continuation);
    }
}
