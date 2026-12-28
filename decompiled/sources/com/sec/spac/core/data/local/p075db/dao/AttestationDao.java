package com.sec.spac.core.data.local.p075db.dao;

import com.sec.spac.core.data.local.p075db.model.AttestationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b \ba\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\tJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\tJ\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u000fH§@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J.\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H§@¢\u0006\u0002\u0010#J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0015J,\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u000fH§@¢\u0006\u0002\u0010'J4\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u000fH§@¢\u0006\u0002\u0010*J8\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H§@¢\u0006\u0002\u0010,J>\u0010-\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H§@¢\u0006\u0002\u0010.J&\u0010/\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0007H§@¢\u0006\u0002\u00100J&\u00101\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0007H§@¢\u0006\u0002\u00100J>\u00102\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H§@¢\u0006\u0002\u0010.J \u00103\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0018¨\u00064"}, m14256d2 = {"Lcom/sec/spac/core/data/local/db/dao/AttestationDao;", "", "getAll", "", "Lcom/sec/spac/core/data/local/db/model/AttestationModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "", "attestationModel", "(Lcom/sec/spac/core/data/local/db/model/AttestationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAll", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "", "updateAll", "", "delete", "deleteAll", "deleteByNodeId", "nodeId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteByModelAndNodeId", "model", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteByCheckpointDigest", "checkpointDigest", "deleteByModelAndKeyId", "keyId", "deleteByModel", "deleteIneligible", "now", "hardcap", "idleTimeoutSeconds", "absoluteTimeoutSeconds", "(JIJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByModel", "getNonExpiredByModel", "limit", "(Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNonExpiredByModelPreferring", "preferredNodeId", "(Ljava/lang/String;JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPreferred", "(Ljava/lang/String;JIJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reserveReuse", "(Ljava/lang/String;Ljava/lang/String;JIJJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "touchLastUsed", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markFirstUse", "incrementReuse", "getByModelAndKeyId", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface AttestationDao {
    Object delete(AttestationModel attestationModel, Continuation<? super Integer> continuation);

    Object deleteAll(Continuation<? super Integer> continuation);

    Object deleteByCheckpointDigest(String str, Continuation<? super Integer> continuation);

    Object deleteByModel(String str, Continuation<? super Integer> continuation);

    Object deleteByModelAndKeyId(String str, String str2, Continuation<? super Integer> continuation);

    Object deleteByModelAndNodeId(String str, String str2, Continuation<? super Integer> continuation);

    Object deleteByNodeId(String str, Continuation<? super Integer> continuation);

    Object deleteIneligible(long j11, int i11, long j12, long j13, Continuation<? super Integer> continuation);

    Object getAll(Continuation<? super List<AttestationModel>> continuation);

    Object getByModel(String str, Continuation<? super List<AttestationModel>> continuation);

    Object getByModelAndKeyId(String str, String str2, Continuation<? super AttestationModel> continuation);

    Object getNonExpiredByModel(String str, long j11, int i11, Continuation<? super List<AttestationModel>> continuation);

    Object getNonExpiredByModelPreferring(String str, long j11, String str2, int i11, Continuation<? super List<AttestationModel>> continuation);

    Object getPreferred(String str, long j11, int i11, long j12, long j13, Continuation<? super AttestationModel> continuation);

    Object incrementReuse(String str, String str2, long j11, int i11, long j12, long j13, Continuation<? super Integer> continuation);

    Object insert(AttestationModel attestationModel, Continuation<? super Long> continuation);

    Object insertAll(List<AttestationModel> list, Continuation<? super List<Long>> continuation);

    Object markFirstUse(String str, String str2, long j11, Continuation<? super Integer> continuation);

    Object reserveReuse(String str, String str2, long j11, int i11, long j12, long j13, Continuation<? super Integer> continuation);

    Object touchLastUsed(String str, String str2, long j11, Continuation<? super Integer> continuation);

    Object update(AttestationModel attestationModel, Continuation<? super Unit> continuation);

    Object updateAll(List<AttestationModel> list, Continuation<? super Integer> continuation);
}
