package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.TokenValidationPolicyModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\rJ\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\rJ\u001c\u0010\u0013\u001a\u00020\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u0015H§@¢\u0006\u0002\u0010\u0005¨\u0006\u0018"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/TokenValidationPolicyDao;", "", "getAll", "", "Lcom/sec/spac/core/data/local/db/model/TokenValidationPolicyModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByTokenName", "tokenName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "tokenValidationPolicyModel", "(Lcom/sec/spac/core/data/local/db/model/TokenValidationPolicyModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "tokenValidationPolicyModels", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "updateAll", "delete", "", "deleteByTokenName", "deleteAll", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface TokenValidationPolicyDao {
    Object delete(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Integer> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteByTokenName(String str, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<TokenValidationPolicyModel>> continuation);

    Object getByTokenName(String str, Continuation<? super TokenValidationPolicyModel> continuation);

    Object insert(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Long> continuation);

    Object insertAll(List<TokenValidationPolicyModel> list, Continuation<? super List<Long>> continuation);

    Object update(TokenValidationPolicyModel tokenValidationPolicyModel, Continuation<? super Unit> continuation);

    Object updateAll(List<TokenValidationPolicyModel> list, Continuation<? super Unit> continuation);
}
