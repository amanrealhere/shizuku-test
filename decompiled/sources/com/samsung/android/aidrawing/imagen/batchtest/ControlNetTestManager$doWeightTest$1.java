package com.samsung.android.aidrawing.imagen.batchtest;

import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {153}, m18693m = "doWeightTest", m18694v = 1)
final class ControlNetTestManager$doWeightTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public String f9121H;

    /* JADX INFO: renamed from: L */
    public String f9122L;

    /* JADX INFO: renamed from: M */
    public String f9123M;

    /* JADX INFO: renamed from: Q */
    public String f9124Q;

    /* JADX INFO: renamed from: X */
    public /* synthetic */ Object f9125X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ ControlNetTestManager f9126Y;

    /* JADX INFO: renamed from: Z */
    public int f9127Z;

    /* JADX INFO: renamed from: e */
    public int f9128e;

    /* JADX INFO: renamed from: f */
    public int f9129f;

    /* JADX INFO: renamed from: s */
    public int f9130s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doWeightTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9126Y = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9125X = obj;
        this.f9127Z |= Integer.MIN_VALUE;
        return this.f9126Y.m4945f(0, 0, null, null, this);
    }
}
