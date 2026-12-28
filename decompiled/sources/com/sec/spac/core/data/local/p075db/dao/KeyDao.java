package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.KeyModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\ba\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\u001c\u0010\u0015\u001a\u00020\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0005¨\u0006\u0019"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/KeyDao;", "", "getAll", "", "Lcom/sec/spac/core/data/local/db/model/KeyModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByKeyId", "keyId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByPolicyId", "policyId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "keyModel", "(Lcom/sec/spac/core/data/local/db/model/KeyModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "updateAll", "delete", "deleteByKeyId", "deleteAll", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface KeyDao {
    Object delete(KeyModel keyModel, Continuation<? super Integer> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteByKeyId(String str, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<KeyModel>> continuation);

    Object getByKeyId(String str, Continuation<? super List<KeyModel>> continuation);

    Object getByPolicyId(long j11, Continuation<? super List<KeyModel>> continuation);

    Object insert(KeyModel keyModel, Continuation<? super Long> continuation);

    Object insertAll(List<KeyModel> list, Continuation<? super List<Long>> continuation);

    Object update(KeyModel keyModel, Continuation<? super Integer> continuation);

    Object updateAll(List<KeyModel> list, Continuation<? super Integer> continuation);
}
