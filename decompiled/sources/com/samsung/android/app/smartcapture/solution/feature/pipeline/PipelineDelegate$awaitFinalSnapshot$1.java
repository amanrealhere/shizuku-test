package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate", m18691f = "PipelineDelegate.kt", m18692l = {202}, m18693m = "awaitFinalSnapshot", m18694v = 1)
final class PipelineDelegate$awaitFinalSnapshot$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f16523H;

    /* JADX INFO: renamed from: e */
    public ScreenAiOption f16524e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16525f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineDelegate f16526s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$awaitFinalSnapshot$1(PipelineDelegate pipelineDelegate, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16526s = pipelineDelegate;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16525f = obj;
        this.f16523H |= Integer.MIN_VALUE;
        return PipelineDelegate.m7850a(this.f16526s, null, null, this);
    }
}
