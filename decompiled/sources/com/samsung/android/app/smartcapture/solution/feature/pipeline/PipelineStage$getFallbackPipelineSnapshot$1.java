package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage", m18691f = "PipelineStage.kt", m18692l = {206}, m18693m = "getFallbackPipelineSnapshot", m18694v = 1)
final class PipelineStage$getFallbackPipelineSnapshot$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f16599H;

    /* JADX INFO: renamed from: e */
    public ScreenAiOption f16600e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f16601f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PipelineStage f16602s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineStage$getFallbackPipelineSnapshot$1(PipelineStage pipelineStage, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16602s = pipelineStage;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16601f = obj;
        this.f16599H |= Integer.MIN_VALUE;
        return this.f16602s.m7861b(null, this);
    }
}
