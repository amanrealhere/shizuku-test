package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import android.graphics.Bitmap;
import com.samsung.android.ocr.MOCRLang;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import p131ey.InterfaceC4422v0;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineStage", m18691f = "PipelineStage.kt", m18692l = {MOCRLang.CYRILLIC, 79, 85}, m18693m = "process", m18694v = 1)
final class PipelineStage$process$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public InterfaceC4422v0 f16618H;

    /* JADX INFO: renamed from: L */
    public int f16619L;

    /* JADX INFO: renamed from: M */
    public int f16620M;

    /* JADX INFO: renamed from: Q */
    public int f16621Q;

    /* JADX INFO: renamed from: V1 */
    public int f16622V1;

    /* JADX INFO: renamed from: X */
    public int f16623X;

    /* JADX INFO: renamed from: Y */
    public /* synthetic */ Object f16624Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ PipelineStage f16625Z;

    /* JADX INFO: renamed from: e */
    public Bitmap f16626e;

    /* JADX INFO: renamed from: f */
    public Collection f16627f;

    /* JADX INFO: renamed from: s */
    public Iterator f16628s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineStage$process$1(PipelineStage pipelineStage, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16625Z = pipelineStage;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16624Y = obj;
        this.f16622V1 |= Integer.MIN_VALUE;
        return this.f16625Z.m7862c(null, this);
    }
}
