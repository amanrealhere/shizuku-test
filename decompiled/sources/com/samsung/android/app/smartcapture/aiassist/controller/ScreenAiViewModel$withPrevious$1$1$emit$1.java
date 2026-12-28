package com.samsung.android.app.smartcapture.aiassist.controller;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel$withPrevious$1$1", m18691f = "ScreenAiViewModel.kt", m18692l = {457}, m18693m = "emit", m18694v = 1)
final class ScreenAiViewModel$withPrevious$1$1$emit$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f10659H;

    /* JADX INFO: renamed from: e */
    public Object f10660e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f10661f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ScreenAiViewModel$withPrevious$1.C22641 f10662s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenAiViewModel$withPrevious$1$1$emit$1(ScreenAiViewModel$withPrevious$1.C22641 c22641, Continuation continuation) {
        super(continuation);
        this.f10662s = c22641;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f10661f = obj;
        this.f10659H |= Integer.MIN_VALUE;
        return this.f10662s.mo2071h(null, this);
    }
}
