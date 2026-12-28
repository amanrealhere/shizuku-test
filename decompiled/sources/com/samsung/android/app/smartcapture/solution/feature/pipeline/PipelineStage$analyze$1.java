package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import com.samsung.android.app.smartcapture.solution.feature.analyzer.Analyzer;
import com.samsung.android.app.smartcapture.solution.feature.context.ScreenAiContext;
import com.samsung.android.app.smartcapture.solution.feature.option.ScreenAiOption;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.util.List;
import kotlin.Metadata;
import p131ey.InterfaceC4422v0;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage", m18691f = "PipelineStage.kt", m18692l = {128, 151, LlmServiceConst.Error.Code.DEVICE_WATCH_ON_DEVICE_PACKAGE_ERROR}, m18693m = "analyze", m18694v = 1)
final class PipelineStage$analyze$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Bitmap f16586H;

    /* JADX INFO: renamed from: L */
    public Analyzer f16587L;

    /* JADX INFO: renamed from: M */
    public String f16588M;

    /* JADX INFO: renamed from: Q */
    public InterfaceC4422v0 f16589Q;

    /* JADX INFO: renamed from: V1 */
    public /* synthetic */ Object f16590V1;

    /* JADX INFO: renamed from: X */
    public Object f16591X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC4422v0 f16592Y;

    /* JADX INFO: renamed from: Z */
    public long f16593Z;

    /* JADX INFO: renamed from: e */
    public ScreenAiOption f16594e;

    /* JADX INFO: renamed from: f */
    public ScreenAiContext f16595f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ PipelineStage f16596h2;

    /* JADX INFO: renamed from: i2 */
    public int f16597i2;

    /* JADX INFO: renamed from: s */
    public List f16598s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineStage$analyze$1(PipelineStage pipelineStage, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16596h2 = pipelineStage;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16590V1 = obj;
        this.f16597i2 |= Integer.MIN_VALUE;
        return this.f16596h2.m7860a(null, null, null, null, this);
    }
}
