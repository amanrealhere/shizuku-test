package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import cg.C1700b;
import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p113e6.InterfaceC4197a;
import p474u9.AbstractC10078c0;
import p474u9.AbstractC10089d0;
import p474u9.AbstractC10319z;

/* JADX INFO: loaded from: classes2.dex */
public final class TokenValidationPolicyDao_Impl implements TokenValidationPolicyDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfTokenValidationPolicyModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.TokenValidationPolicyDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `tokenValidationPolicy` (`token_name`,`token_validation_policy_id`,`validity_seconds`,`window_size_seconds`,`renewal_window_start_before_expiry_seconds`,`renewal_window_end_before_expiry_seconds`) VALUES (?,?,?,?,?,?)";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, TokenValidationPolicyModel tokenValidationPolicyModel) {
            if (tokenValidationPolicyModel.getTokenName() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, tokenValidationPolicyModel.getTokenName());
            }
            if (tokenValidationPolicyModel.getTokenValidationPolicyId() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, tokenValidationPolicyModel.getTokenValidationPolicyId());
            }
            interfaceC4197a.bindLong(3, tokenValidationPolicyModel.getValiditySeconds());
            interfaceC4197a.bindLong(4, tokenValidationPolicyModel.getWindowSizeSeconds());
            interfaceC4197a.bindLong(5, tokenValidationPolicyModel.getRenewalWindowStartBeforeExpirySeconds());
            interfaceC4197a.bindLong(6, tokenValidationPolicyModel.getRenewalWindowEndBeforeExpirySeconds());
        }
    };
    private final AbstractC0635e __deleteAdapterOfTokenValidationPolicyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.TokenValidationPolicyDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `tokenValidationPolicy` WHERE `token_name` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, TokenValidationPolicyModel tokenValidationPolicyModel) {
            if (tokenValidationPolicyModel.getTokenName() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, tokenValidationPolicyModel.getTokenName());
            }
        }
    };
    private final AbstractC0635e __updateAdapterOfTokenValidationPolicyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.TokenValidationPolicyDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `tokenValidationPolicy` SET `token_name` = ?,`token_validation_policy_id` = ?,`validity_seconds` = ?,`window_size_seconds` = ?,`renewal_window_start_before_expiry_seconds` = ?,`renewal_window_end_before_expiry_seconds` = ? WHERE `token_name` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, TokenValidationPolicyModel tokenValidationPolicyModel) {
            if (tokenValidationPolicyModel.getTokenName() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, tokenValidationPolicyModel.getTokenName());
            }
            if (tokenValidationPolicyModel.getTokenValidationPolicyId() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, tokenValidationPolicyModel.getTokenValidationPolicyId());
            }
            interfaceC4197a.bindLong(3, tokenValidationPolicyModel.getValiditySeconds());
            interfaceC4197a.bindLong(4, tokenValidationPolicyModel.getWindowSizeSeconds());
            interfaceC4197a.bindLong(5, tokenValidationPolicyModel.getRenewalWindowStartBeforeExpirySeconds());
            interfaceC4197a.bindLong(6, tokenValidationPolicyModel.getRenewalWindowEndBeforeExpirySeconds());
            if (tokenValidationPolicyModel.getTokenName() == null) {
                interfaceC4197a.bindNull(7);
            } else {
                interfaceC4197a.mo2056u(7, tokenValidationPolicyModel.getTokenName());
            }
        }
    };

    public TokenValidationPolicyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$2(TokenValidationPolicyModel tokenValidationPolicyModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfTokenValidationPolicyModel.handle(sQLiteConnection, tokenValidationPolicyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$8(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM tokenValidationPolicy");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByTokenName$7(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM tokenValidationPolicy WHERE token_name = ?");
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
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM tokenValidationPolicy");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "token_name");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "token_validation_policy_id");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "validity_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "window_size_seconds");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "renewal_window_start_before_expiry_seconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "renewal_window_end_before_expiry_seconds");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                arrayList.add(new TokenValidationPolicyModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.getLong(iM19342d3), interfaceC4197aMo2099d0.getLong(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), interfaceC4197aMo2099d0.getLong(iM19342d6)));
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TokenValidationPolicyModel lambda$getByTokenName$6(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM tokenValidationPolicy WHERE token_name = ?");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "token_name");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "token_validation_policy_id");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "validity_seconds");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "window_size_seconds");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "renewal_window_start_before_expiry_seconds");
            int iM19342d6 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "renewal_window_end_before_expiry_seconds");
            TokenValidationPolicyModel tokenValidationPolicyModel = null;
            if (interfaceC4197aMo2099d0.step()) {
                tokenValidationPolicyModel = new TokenValidationPolicyModel(interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d), interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2), interfaceC4197aMo2099d0.getLong(iM19342d3), interfaceC4197aMo2099d0.getLong(iM19342d4), interfaceC4197aMo2099d0.getLong(iM19342d5), interfaceC4197aMo2099d0.getLong(iM19342d6));
            }
            interfaceC4197aMo2099d0.close();
            return tokenValidationPolicyModel;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(TokenValidationPolicyModel tokenValidationPolicyModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfTokenValidationPolicyModel.insertAndReturnId(sQLiteConnection, tokenValidationPolicyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfTokenValidationPolicyModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$update$3(TokenValidationPolicyModel tokenValidationPolicyModel, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfTokenValidationPolicyModel.handle(sQLiteConnection, tokenValidationPolicyModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfTokenValidationPolicyModel.handleMultiple(sQLiteConnection, list);
        return Unit.f28134a;
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object delete(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Integer> continuation) {
        tokenValidationPolicyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3339a0(this, tokenValidationPolicyModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C3341b0(1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object deleteByTokenName(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 14), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object getAll(Continuation<? super List<TokenValidationPolicyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C3341b0(0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object getByTokenName(String str, Continuation<? super TokenValidationPolicyModel> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1700b(str, 13), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object insert(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Long> continuation) {
        tokenValidationPolicyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3339a0(this, tokenValidationPolicyModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object insertAll(List<TokenValidationPolicyModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3365z(this, list, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object update(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Unit> continuation) {
        tokenValidationPolicyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3339a0(this, tokenValidationPolicyModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.TokenValidationPolicyDao
    public Object updateAll(List<TokenValidationPolicyModel> list, Continuation<? super Unit> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3365z(this, list, 1), continuation);
    }
}
