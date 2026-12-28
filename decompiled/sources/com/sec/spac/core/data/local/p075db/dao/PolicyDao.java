package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.PolicyModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0010\u0010\f\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0015\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0019\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u0005¨\u0006\u001a"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/PolicyDao;", "", "getAll", "", "Lcom/sec/spac/core/data/local/db/model/PolicyModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByPolicyId", "policyId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByServiceName", "serviceName", "getPollingIntervalSeconds", "", "insert", "policyModel", "(Lcom/sec/spac/core/data/local/db/model/PolicyModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "updateAll", "delete", "", "deleteByPolicyId", "deleteAll", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface PolicyDao {
    Object delete(PolicyModel policyModel, Continuation<? super Integer> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteByPolicyId(String str, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<PolicyModel>> continuation);

    Object getByPolicyId(String str, Continuation<? super List<PolicyModel>> continuation);

    Object getByServiceName(String str, Continuation<? super List<PolicyModel>> continuation);

    Object getPollingIntervalSeconds(Continuation<? super Long> continuation);

    Object insert(PolicyModel policyModel, Continuation<? super Long> continuation);

    Object insertAll(List<PolicyModel> list, Continuation<? super List<Long>> continuation);

    Object update(PolicyModel policyModel, Continuation<? super Unit> continuation);

    Object updateAll(List<PolicyModel> list, Continuation<? super Unit> continuation);
}
