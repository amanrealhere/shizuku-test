package com.samsung.android.sdk.routines.p070v3.interfaces;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
public /* synthetic */ class RoutineHandlerRegistry$add$handler$1 extends AbstractC6403h implements Function1 {
    public RoutineHandlerRegistry$add$handler$1(UnifiedToolHandlerFactory unifiedToolHandlerFactory) {
        super(1, 0, UnifiedToolHandlerFactory.class, unifiedToolHandlerFactory, "create", "create(Landroid/content/Context;)Lcom/samsung/android/sdk/routines/v3/interfaces/UnifiedToolHandler;");
    }

    @Override // kotlin.jvm.functions.Function1
    public final UnifiedToolHandler invoke(Context p3) {
        AbstractC6405j.m14278f(p3, "p0");
        return ((UnifiedToolHandlerFactory) this.receiver).create(p3);
    }
}
