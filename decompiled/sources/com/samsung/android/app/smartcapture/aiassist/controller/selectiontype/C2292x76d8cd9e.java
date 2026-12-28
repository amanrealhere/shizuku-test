package com.samsung.android.app.smartcapture.aiassist.controller.selectiontype;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import java.util.Comparator;
import kotlin.Metadata;
import p545x9.AbstractC11726g0;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.selectiontype.BaseSelectionTypeFactory$getSortedIntersectDataList$$inlined$sortBy$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class C2292x76d8cd9e<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Rect rect = ((OnScreenEntity) obj).getRect();
        Integer numValueOf = Integer.valueOf(rect.height() * rect.width());
        Rect rect2 = ((OnScreenEntity) obj2).getRect();
        return AbstractC11726g0.m21021b(numValueOf, Integer.valueOf(rect2.height() * rect2.width()));
    }
}
