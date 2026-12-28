package com.samsung.android.app.smartcapture.aiassist.controller;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity$special$$inlined$viewModels$default$17 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m14256d2 = {"Landroidx/lifecycle/b1;", "VM", "Landroidx/lifecycle/f1;", "invoke", "()Landroidx/lifecycle/f1;", "<anonymous>"}, m14257k = 3, m14258mv = {2, 2, 0})
public final class C2248xb35fe06d extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AiAssistSmartSelectActivity f10436b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248xb35fe06d(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        super(0);
        this.f10436b = aiAssistSmartSelectActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f10436b.getViewModelStore();
    }
}
