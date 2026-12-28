package com.sec.spac.core.data.local.p075db.dao;

import ai.C0261d;
import androidx.room.AbstractC0638f;
import androidx.room.C0624a0;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import ar.C0759c;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.converter.ListConverters;
import com.sec.spac.core.data.local.p075db.model.FPTModel;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.Arrays;
import java.util.List;
import kotlin.coroutines.Continuation;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class FPTDao_Impl implements FPTDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfFPTModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.FPTDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `fpt` (`fpt`,`ttl_in_seconds`,`challenge_key_id`,`fraud_nonce`,`ltt_id`,`id`,`tokenValidationPolicyId`,`expiresAtSeconds`,`appId`) VALUES (?,?,?,?,?,nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, FPTModel fPTModel) {
            if (fPTModel.getFpt() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, fPTModel.getFpt());
            }
            if (fPTModel.getTtlInSeconds() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.bindLong(2, fPTModel.getTtlInSeconds().longValue());
            }
            if (fPTModel.getChallengeKeyId() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, fPTModel.getChallengeKeyId());
            }
            if (fPTModel.getFraudNonce() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.mo2056u(4, fPTModel.getFraudNonce());
            }
            if (fPTModel.getLttId() == null) {
                interfaceC4197a.bindNull(5);
            } else {
                interfaceC4197a.bindLong(5, fPTModel.getLttId().longValue());
            }
            interfaceC4197a.bindLong(6, fPTModel.getId());
            PublicMetadata publicMetadata = fPTModel.getPublicMetadata();
            if (publicMetadata == null) {
                interfaceC4197a.bindNull(7);
                interfaceC4197a.bindNull(8);
                interfaceC4197a.bindNull(9);
                return;
            }
            if (publicMetadata.getTokenValidationPolicyId() == null) {
                interfaceC4197a.bindNull(7);
            } else {
                interfaceC4197a.mo2056u(7, publicMetadata.getTokenValidationPolicyId());
            }
            byte[] bArrTimestampToByteArray = FPTDao_Impl.this.__listConverters().timestampToByteArray(publicMetadata.getExpiresAtSeconds());
            if (bArrTimestampToByteArray == null) {
                interfaceC4197a.bindNull(8);
            } else {
                interfaceC4197a.bindBlob(8, bArrTimestampToByteArray);
            }
            if (publicMetadata.getAppId() == null) {
                interfaceC4197a.bindNull(9);
            } else {
                interfaceC4197a.mo2056u(9, publicMetadata.getAppId());
            }
        }
    };
    private ListConverters __listConverters;

    public FPTDao_Impl(RoomDatabase roomDatabase) {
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
    public static /* synthetic */ Integer lambda$deleteAll$2(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM fpt");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteExpiredFpts$3(long j11, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM fpt WHERE ttl_in_seconds <= ? AND ttl_in_seconds IS NOT NULL");
        try {
            interfaceC4197aMo2099d0.bindLong(1, j11);
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FPTModel lambda$getFirstInternal$1(SQLiteConnection sQLiteConnection) throws Exception {
        PublicMetadata publicMetadata;
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM fpt ORDER BY id ASC LIMIT 1");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, ProactiveRenewalPolicy.TOKEN_FPT);
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ttl_in_seconds");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "challenge_key_id");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "fraud_nonce");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ltt_id");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "id");
            int iM19342d7 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "tokenValidationPolicyId");
            int iM19342d8 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "expiresAtSeconds");
            int iM19342d9 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "appId");
            FPTModel fPTModel = null;
            String strMo2055H = null;
            if (interfaceC4197aMo2099d0.step()) {
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                Long lValueOf = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d2));
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                String strMo2055H4 = interfaceC4197aMo2099d0.isNull(iM19342d4) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d4);
                Long lValueOf2 = interfaceC4197aMo2099d0.isNull(iM19342d5) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d5));
                if (interfaceC4197aMo2099d0.isNull(iM19342d7) && interfaceC4197aMo2099d0.isNull(iM19342d8) && interfaceC4197aMo2099d0.isNull(iM19342d9)) {
                    publicMetadata = null;
                } else {
                    String strMo2055H5 = interfaceC4197aMo2099d0.isNull(iM19342d7) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d7);
                    C3520y1 c3520y1ByteArrayToTimestamp = __listConverters().byteArrayToTimestamp(interfaceC4197aMo2099d0.isNull(iM19342d8) ? null : interfaceC4197aMo2099d0.getBlob(iM19342d8));
                    if (!interfaceC4197aMo2099d0.isNull(iM19342d9)) {
                        strMo2055H = interfaceC4197aMo2099d0.mo2055H(iM19342d9);
                    }
                    publicMetadata = new PublicMetadata(strMo2055H5, c3520y1ByteArrayToTimestamp, strMo2055H);
                }
                FPTModel fPTModel2 = new FPTModel(strMo2055H2, publicMetadata, lValueOf, strMo2055H3, strMo2055H4, lValueOf2);
                fPTModel2.setId(interfaceC4197aMo2099d0.getLong(iM19342d6));
                fPTModel = fPTModel2;
            }
            return fPTModel;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(FPTModel fPTModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfFPTModel.insertAndReturnId(sQLiteConnection, fPTModel));
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.FPTDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(16), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.FPTDao
    public Object deleteExpiredFpts(long j11, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C0759c(1, j11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.FPTDao
    public Object getFirst(Continuation<? super FPTModel> continuation) {
        return FPTDao.DefaultImpls.getFirst(this, continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.FPTDao
    public Object getFirstInternal(Continuation<? super FPTModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C0624a0(17, this), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.FPTDao
    public Object insert(FPTModel fPTModel, Continuation<? super Long> continuation) {
        fPTModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C0261d(5, this, fPTModel), continuation);
    }
}
