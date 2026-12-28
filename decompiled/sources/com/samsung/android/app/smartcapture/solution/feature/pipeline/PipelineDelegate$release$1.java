package com.samsung.android.app.smartcapture.solution.feature.pipeline;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineDelegate", m18691f = "PipelineDelegate.kt", m18692l = {169}, m18693m = "release", m18694v = 1)
final class PipelineDelegate$release$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f16571e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PipelineDelegate f16572f;

    /* JADX INFO: renamed from: s */
    public int f16573s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PipelineDelegate$release$1(PipelineDelegate pipelineDelegate, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f16572f = pipelineDelegate;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f16571e = obj;
        this.f16573s |= Integer.MIN_VALUE;
        return this.f16572f.m7857h(this);
    }
}
