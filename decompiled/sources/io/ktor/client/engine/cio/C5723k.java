package io.ktor.client.engine.cio;

import io.ktor.utils.p222io.InterfaceC5793k0;
import p155ft.C4882b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5723k extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public InterfaceC5793k0 f25942H;

    /* JADX INFO: renamed from: L */
    public C4882b f25943L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f25944M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C5726n f25945Q;

    /* JADX INFO: renamed from: X */
    public int f25946X;

    /* JADX INFO: renamed from: e */
    public Object f25947e;

    /* JADX INFO: renamed from: f */
    public Object f25948f;

    /* JADX INFO: renamed from: s */
    public Object f25949s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5723k(C5726n c5726n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25945Q = c5726n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25944M = obj;
        this.f25946X |= Integer.MIN_VALUE;
        return this.f25945Q.m13266h(null, null, this);
    }
}
