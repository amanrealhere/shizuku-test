package com.samsung.android.app.smartcapture.solution.solutionadapter.herorect;

import com.samsung.android.app.smartcapture.solution.model.HeroEntity;
import java.util.Comparator;
import kotlin.Metadata;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class RuleBaseModel$findHeroEntity$$inlined$sortedByDescending$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return AbstractC11726g0.m21021b(Integer.valueOf(RuleBaseModel.m8097c(((HeroEntity) obj2).f16677a)), Integer.valueOf(RuleBaseModel.m8097c(((HeroEntity) obj).f16677a)));
    }
}
