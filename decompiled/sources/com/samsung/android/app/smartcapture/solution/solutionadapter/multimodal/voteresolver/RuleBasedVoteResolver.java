package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver;

import com.samsung.android.app.smartcapture.solution.model.MultimodalEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/voteresolver/RuleBasedVoteResolver;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/voteresolver/VoteResolver;", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RuleBasedVoteResolver implements VoteResolver {
    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.voteresolver.VoteResolver
    /* JADX INFO: renamed from: a */
    public final List mo8238a(List collectedOnScreenEntityList, ArrayList arrayList, List list) {
        AbstractC6405j.m14278f(collectedOnScreenEntityList, "collectedOnScreenEntityList");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((MultimodalEntity) obj).f16687b > 0.75d) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
