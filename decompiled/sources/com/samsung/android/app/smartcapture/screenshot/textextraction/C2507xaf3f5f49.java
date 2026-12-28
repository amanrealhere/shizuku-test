package com.samsung.android.app.smartcapture.screenshot.textextraction;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1$1$emit$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.screenshot.textextraction.ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1$1", m18691f = "ScreenAiDelegate.kt", m18692l = {111}, m18693m = "emit", m18694v = 1)
final class C2507xaf3f5f49 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f15159e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1.C25061 f15160f;

    /* JADX INFO: renamed from: s */
    public int f15161s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2507xaf3f5f49(ScreenAiDelegate$analyze$ocrExtraction$1$1$textExtractionJob$1.C25061 c25061, Continuation continuation) {
        super(continuation);
        this.f15160f = c25061;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f15159e = obj;
        this.f15161s |= Integer.MIN_VALUE;
        return this.f15160f.mo2071h(null, this);
    }
}
