package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage$process$3$1", m18691f = "PipelineStage.kt", m18692l = {99}, m18693m = "emit", m18694v = 1)
final class PipelineStage$process$3$1$emit$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16635e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PipelineStage$process$3.C26231 f16636f;

    /* JADX INFO: renamed from: s */
    public int f16637s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineStage$process$3$1$emit$1(PipelineStage$process$3.C26231 c26231, Continuation continuation) {
        super(continuation);
        this.f16636f = c26231;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16635e = obj;
        this.f16637s |= Integer.MIN_VALUE;
        return this.f16636f.mo2071h(null, this);
    }
}
