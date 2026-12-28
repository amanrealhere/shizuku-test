package com.samsung.android.app.smartcapture.screenshot.textextraction;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1$1$emit$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$multimodalInferenceJob$1$1", m18691f = "ScreenAiDelegate.kt", m18692l = {87}, m18693m = "emit", m18694v = 1)
final class C2504xafa46c2a extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f15144e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2503xeb11860d.AnonymousClass1 f15145f;

    /* JADX INFO: renamed from: s */
    public int f15146s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2504xafa46c2a(C2503xeb11860d.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.f15145f = anonymousClass1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f15144e = obj;
        this.f15146s |= Integer.MIN_VALUE;
        return this.f15145f.mo2071h(null, this);
    }
}
