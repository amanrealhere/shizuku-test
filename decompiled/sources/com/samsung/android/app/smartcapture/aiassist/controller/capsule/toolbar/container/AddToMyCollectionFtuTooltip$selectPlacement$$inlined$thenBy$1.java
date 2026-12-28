package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import java.util.Comparator;
import kotlin.Metadata;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AddToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AddToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1 f11240a;

    public AddToMyCollectionFtuTooltip$selectPlacement$$inlined$thenBy$1(AddToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1 addToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1) {
        this.f11240a = addToMyCollectionFtuTooltip$selectPlacement$$inlined$compareBy$1;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f11240a.compare(obj, obj2);
        return iCompare != 0 ? iCompare : AbstractC11726g0.m21021b(Float.valueOf(((AddToMyCollectionFtuTooltip.TooltipPlacement) obj).f11239f), Float.valueOf(((AddToMyCollectionFtuTooltip.TooltipPlacement) obj2).f11239f));
    }
}
