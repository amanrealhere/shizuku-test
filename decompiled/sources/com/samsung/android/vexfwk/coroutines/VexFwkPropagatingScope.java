package com.samsung.android.vexfwk.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/vexfwk/coroutines/VexFwkPropagatingScope;", "Lcom/samsung/android/vexfwk/coroutines/VexFwkBaseScope;", "parentScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkPropagatingScope extends VexFwkBaseScope {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VexFwkPropagatingScope(CoroutineScope parentScope) {
        super(AbstractC0878d0.m2362d(), parentScope.mo1514d());
        AbstractC6405j.m14278f(parentScope, "parentScope");
    }
}
