package com.sec.spac.core.data.local.p075db.dao;

import androidx.room.AbstractC0635e;
import androidx.room.AbstractC0638f;
import androidx.room.RoomDatabase;
import androidx.sqlite.SQLiteConnection;
import cg.C1700b;
import cg.C1701c;
import com.sec.spac.core.data.local.p075db.model.PolicyModel;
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
public final class PolicyDao_Impl implements PolicyDao {
    private final RoomDatabase __db;
    private final AbstractC0638f __insertAdapterOfPolicyModel = new AbstractC0638f() { // from class: com.sec.spac.core.data.local.db.dao.PolicyDao_Impl.1
        @Override // androidx.room.AbstractC0638f
        public String createQuery() {
            return "INSERT OR REPLACE INTO `policy` (`service_name`,`endpoint_address`,`ohttp_gateway_endpoint`,`polling_interval_seconds`,`policy_id`) VALUES (?,?,?,?,nullif(?, 0))";
        }

        @Override // androidx.room.AbstractC0638f
        public void bind(InterfaceC4197a interfaceC4197a, PolicyModel policyModel) {
            if (policyModel.getServiceName() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, policyModel.getServiceName());
            }
            if (policyModel.getEndpointAddress() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, policyModel.getEndpointAddress());
            }
            if (policyModel.getOhttpGatewayEndpoint() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, policyModel.getOhttpGatewayEndpoint());
            }
            if (policyModel.getPollingIntervalSeconds() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.bindLong(4, policyModel.getPollingIntervalSeconds().longValue());
            }
            interfaceC4197a.bindLong(5, policyModel.getPolicyId());
        }
    };
    private final AbstractC0635e __deleteAdapterOfPolicyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.PolicyDao_Impl.2
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "DELETE FROM `policy` WHERE `policy_id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, PolicyModel policyModel) {
            interfaceC4197a.bindLong(1, policyModel.getPolicyId());
        }
    };
    private final AbstractC0635e __updateAdapterOfPolicyModel = new AbstractC0635e() { // from class: com.sec.spac.core.data.local.db.dao.PolicyDao_Impl.3
        @Override // androidx.room.AbstractC0635e
        public String createQuery() {
            return "UPDATE OR ABORT `policy` SET `service_name` = ?,`endpoint_address` = ?,`ohttp_gateway_endpoint` = ?,`polling_interval_seconds` = ?,`policy_id` = ? WHERE `policy_id` = ?";
        }

        @Override // androidx.room.AbstractC0635e
        public void bind(InterfaceC4197a interfaceC4197a, PolicyModel policyModel) {
            if (policyModel.getServiceName() == null) {
                interfaceC4197a.bindNull(1);
            } else {
                interfaceC4197a.mo2056u(1, policyModel.getServiceName());
            }
            if (policyModel.getEndpointAddress() == null) {
                interfaceC4197a.bindNull(2);
            } else {
                interfaceC4197a.mo2056u(2, policyModel.getEndpointAddress());
            }
            if (policyModel.getOhttpGatewayEndpoint() == null) {
                interfaceC4197a.bindNull(3);
            } else {
                interfaceC4197a.mo2056u(3, policyModel.getOhttpGatewayEndpoint());
            }
            if (policyModel.getPollingIntervalSeconds() == null) {
                interfaceC4197a.bindNull(4);
            } else {
                interfaceC4197a.bindLong(4, policyModel.getPollingIntervalSeconds().longValue());
            }
            interfaceC4197a.bindLong(5, policyModel.getPolicyId());
            interfaceC4197a.bindLong(6, policyModel.getPolicyId());
        }
    };

    public PolicyDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$delete$2(PolicyModel policyModel, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.__deleteAdapterOfPolicyModel.handle(sQLiteConnection, policyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteAll$10(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM policy");
        try {
            interfaceC4197aMo2099d0.step();
            return Integer.valueOf(AbstractC10078c0.m19333b(sQLiteConnection));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$deleteByPolicyId$9(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("DELETE FROM policy WHERE policy_id = ?");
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
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM policy ORDER BY policy_id ASC");
        try {
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "service_name");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "endpoint_address");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ohttp_gateway_endpoint");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "polling_interval_seconds");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                Long lValueOf = null;
                String strMo2055H = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4)) {
                    lValueOf = Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                }
                PolicyModel policyModel = new PolicyModel(strMo2055H, strMo2055H2, strMo2055H3, lValueOf);
                policyModel.setPolicyId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                arrayList.add(policyModel);
            }
            return arrayList;
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getByPolicyId$6(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM policy WHERE policy_id = ? ORDER BY policy_id ASC");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "service_name");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "endpoint_address");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ohttp_gateway_endpoint");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "polling_interval_seconds");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                Long lValueOf = null;
                String strMo2055H = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4)) {
                    lValueOf = Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                }
                PolicyModel policyModel = new PolicyModel(strMo2055H, strMo2055H2, strMo2055H3, lValueOf);
                policyModel.setPolicyId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                arrayList.add(policyModel);
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getByServiceName$7(String str, SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("SELECT * FROM policy WHERE service_name = ? ORDER BY policy_id ASC");
        try {
            if (str == null) {
                interfaceC4197aMo2099d0.bindNull(1);
            } else {
                interfaceC4197aMo2099d0.mo2056u(1, str);
            }
            int iM19342d = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "service_name");
            int iM19342d2 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "endpoint_address");
            int iM19342d3 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "ohttp_gateway_endpoint");
            int iM19342d4 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "polling_interval_seconds");
            int iM19342d5 = AbstractC10089d0.m19342d(interfaceC4197aMo2099d0, "policy_id");
            ArrayList arrayList = new ArrayList();
            while (interfaceC4197aMo2099d0.step()) {
                Long lValueOf = null;
                String strMo2055H = interfaceC4197aMo2099d0.isNull(iM19342d) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d);
                String strMo2055H2 = interfaceC4197aMo2099d0.isNull(iM19342d2) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d2);
                String strMo2055H3 = interfaceC4197aMo2099d0.isNull(iM19342d3) ? null : interfaceC4197aMo2099d0.mo2055H(iM19342d3);
                if (!interfaceC4197aMo2099d0.isNull(iM19342d4)) {
                    lValueOf = Long.valueOf(interfaceC4197aMo2099d0.getLong(iM19342d4));
                }
                PolicyModel policyModel = new PolicyModel(strMo2055H, strMo2055H2, strMo2055H3, lValueOf);
                policyModel.setPolicyId(interfaceC4197aMo2099d0.getLong(iM19342d5));
                arrayList.add(policyModel);
            }
            interfaceC4197aMo2099d0.close();
            return arrayList;
        } catch (Throwable th2) {
            interfaceC4197aMo2099d0.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getPollingIntervalSeconds$8(SQLiteConnection sQLiteConnection) throws Exception {
        InterfaceC4197a interfaceC4197aMo2099d0 = sQLiteConnection.mo2099d0("\n        SELECT polling_interval_seconds FROM policy\n        WHERE polling_interval_seconds IS NOT NULL\n        LIMIT 1\n        ");
        try {
            return (!interfaceC4197aMo2099d0.step() || interfaceC4197aMo2099d0.isNull(0)) ? null : Long.valueOf(interfaceC4197aMo2099d0.getLong(0));
        } finally {
            interfaceC4197aMo2099d0.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long lambda$insert$0(PolicyModel policyModel, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.__insertAdapterOfPolicyModel.insertAndReturnId(sQLiteConnection, policyModel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$insertAll$1(List list, SQLiteConnection sQLiteConnection) {
        return this.__insertAdapterOfPolicyModel.insertAndReturnIdsList(sQLiteConnection, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$update$3(PolicyModel policyModel, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfPolicyModel.handle(sQLiteConnection, policyModel);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$updateAll$4(List list, SQLiteConnection sQLiteConnection) {
        this.__updateAdapterOfPolicyModel.handleMultiple(sQLiteConnection, list);
        return Unit.f28134a;
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object delete(PolicyModel policyModel, Continuation<? super Integer> continuation) {
        policyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3357r(this, policyModel, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object deleteAll(Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1701c(23), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object deleteByPolicyId(String str, Continuation<? super Integer> continuation) {
        return AbstractC10319z.m19577e(this.__db, false, true, new C1700b(str, 11), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object getAll(Continuation<? super List<PolicyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(24), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object getByPolicyId(String str, Continuation<? super List<PolicyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1700b(str, 9), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object getByServiceName(String str, Continuation<? super List<PolicyModel>> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1700b(str, 10), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object getPollingIntervalSeconds(Continuation<? super Long> continuation) {
        return AbstractC10319z.m19577e(this.__db, true, false, new C1701c(25), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object insert(PolicyModel policyModel, Continuation<? super Long> continuation) {
        policyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3357r(this, policyModel, 2), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object insertAll(List<PolicyModel> list, Continuation<? super List<Long>> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3358s(this, list, 1), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object update(PolicyModel policyModel, Continuation<? super Unit> continuation) {
        policyModel.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3357r(this, policyModel, 0), continuation);
    }

    @Override // com.sec.spac.core.data.local.p075db.dao.PolicyDao
    public Object updateAll(List<PolicyModel> list, Continuation<? super Unit> continuation) {
        list.getClass();
        return AbstractC10319z.m19577e(this.__db, false, true, new C3358s(this, list, 0), continuation);
    }
}
