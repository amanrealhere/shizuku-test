package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import java.util.Comparator;
import kotlin.Metadata;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AddToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1<T> implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num = 1;
        return AbstractC11726g0.m21021b(((AddToMyCollectionFtuTooltip.TooltipPlacement) obj).f11238e ? 0 : num, ((AddToMyCollectionFtuTooltip.TooltipPlacement) obj2).f11238e ? 0 : 1);
    }
}
