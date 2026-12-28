package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate$getPipelinesAsStream$1$job$1$1$1", m18691f = "PipelineDelegate.kt", m18692l = {100}, m18693m = "emit", m18694v = 1)
final class PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f16565H;

    /* JADX INFO: renamed from: e */
    public Snapshot f16566e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16567f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineDelegate$getPipelinesAsStream$1$job$1.C26181.AnonymousClass1 f16568s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$getPipelinesAsStream$1$job$1$1$1$emit$1(PipelineDelegate$getPipelinesAsStream$1$job$1.C26181.AnonymousClass1 anonymousClass1, Continuation continuation) {
        super(continuation);
        this.f16568s = anonymousClass1;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16567f = obj;
        this.f16565H |= Integer.MIN_VALUE;
        return this.f16568s.mo2071h(null, this);
    }
}
