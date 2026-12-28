package com.samsung.android.aidrawing.imagen.batchtest;

import com.samsung.android.ocr.MOCRLang;
import kotlin.Metadata;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {MOCRLang.HINDI}, m18693m = "doStyleTest", m18694v = 1)
final class ControlNetTestManager$doStyleTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public String f9096H;

    /* JADX INFO: renamed from: L */
    public String f9097L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f9098M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ ControlNetTestManager f9099Q;

    /* JADX INFO: renamed from: X */
    public int f9100X;

    /* JADX INFO: renamed from: e */
    public int f9101e;

    /* JADX INFO: renamed from: f */
    public int f9102f;

    /* JADX INFO: renamed from: s */
    public int f9103s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doStyleTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9099Q = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9098M = obj;
        this.f9100X |= Integer.MIN_VALUE;
        return this.f9099Q.m4944e(0, 0, null, null, this);
    }
}
