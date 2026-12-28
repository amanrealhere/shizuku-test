package io.ktor.client.engine.cio;

import p508vs.C10794i;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5719g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public Object f25920H;

    /* JADX INFO: renamed from: L */
    public C10794i f25921L;

    /* JADX INFO: renamed from: M */
    public int f25922M;

    /* JADX INFO: renamed from: Q */
    public int f25923Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C5726n f25924V1;

    /* JADX INFO: renamed from: X */
    public long f25925X;

    /* JADX INFO: renamed from: Y */
    public long f25926Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ Object f25927Z;

    /* JADX INFO: renamed from: e */
    public C5726n f25928e;

    /* JADX INFO: renamed from: f */
    public Object f25929f;

    /* JADX INFO: renamed from: h2 */
    public int f25930h2;

    /* JADX INFO: renamed from: s */
    public Object f25931s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5719g(C5726n c5726n, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f25924V1 = c5726n;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f25927Z = obj;
        this.f25930h2 |= Integer.MIN_VALUE;
        return this.f25924V1.m13264a(null, this);
    }
}
