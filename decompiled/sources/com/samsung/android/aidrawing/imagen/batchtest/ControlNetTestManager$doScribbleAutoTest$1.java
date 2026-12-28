package com.samsung.android.aidrawing.imagen.batchtest;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C6414s;
import su.AbstractC9529c;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.imagen.batchtest.ControlNetTestManager", m18691f = "ControlNetTestManager.kt", m18692l = {211, 212}, m18693m = "doScribbleAutoTest", m18694v = 1)
final class ControlNetTestManager$doScribbleAutoTest$1 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public CopyOnWriteArrayList f9054H;

    /* JADX INFO: renamed from: L */
    public CopyOnWriteArrayList f9055L;

    /* JADX INFO: renamed from: M */
    public C6414s f9056M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f9057Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ ControlNetTestManager f9058X;

    /* JADX INFO: renamed from: Y */
    public int f9059Y;

    /* JADX INFO: renamed from: e */
    public int f9060e;

    /* JADX INFO: renamed from: f */
    public String f9061f;

    /* JADX INFO: renamed from: s */
    public CopyOnWriteArrayList f9062s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ControlNetTestManager$doScribbleAutoTest$1(ControlNetTestManager controlNetTestManager, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f9058X = controlNetTestManager;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f9057Q = obj;
        this.f9059Y |= Integer.MIN_VALUE;
        return this.f9058X.m4940a(0, null, null, null, this);
    }
}
