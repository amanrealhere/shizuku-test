package com.samsung.android.aidrawing.imagen.batchtest;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {39, 44}, m18693m = "doSketchToImageStyleTest", m18694v = 1)
final class ControlNetTestManager$doSketchToImageStyleTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f9087H;

    /* JADX INFO: renamed from: e */
    public String f9088e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f9089f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ControlNetTestManager f9090s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doSketchToImageStyleTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9090s = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9089f = obj;
        this.f9087H |= Integer.MIN_VALUE;
        return this.f9090s.m4942c(null, null, null, this);
    }
}
