package com.samsung.android.aidrawing.imagen.batchtest;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {164, 169}, m18693m = "doSketchToImageScribbleAutoTest", m18694v = 1)
final class ControlNetTestManager$doSketchToImageScribbleAutoTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f9081H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ ControlNetTestManager f9082L;

    /* JADX INFO: renamed from: M */
    public int f9083M;

    /* JADX INFO: renamed from: e */
    public String f9084e;

    /* JADX INFO: renamed from: f */
    public String f9085f;

    /* JADX INFO: renamed from: s */
    public String f9086s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doSketchToImageScribbleAutoTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9082L = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9081H = obj;
        this.f9083M |= Integer.MIN_VALUE;
        return this.f9082L.m4941b(null, null, null, null, this);
    }
}
