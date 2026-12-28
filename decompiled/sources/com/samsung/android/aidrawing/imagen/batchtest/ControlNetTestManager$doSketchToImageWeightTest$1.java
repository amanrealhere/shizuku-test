package com.samsung.android.aidrawing.imagen.batchtest;

import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 107}, m18693m = "doSketchToImageWeightTest", m18694v = 1)
final class ControlNetTestManager$doSketchToImageWeightTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ControlNetTestManager f9091H;

    /* JADX INFO: renamed from: L */
    public int f9092L;

    /* JADX INFO: renamed from: e */
    public String f9093e;

    /* JADX INFO: renamed from: f */
    public int f9094f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f9095s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doSketchToImageWeightTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9091H = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9095s = obj;
        this.f9092L |= Integer.MIN_VALUE;
        return this.f9091H.m4943d(null, null, null, 0, this);
    }
}
