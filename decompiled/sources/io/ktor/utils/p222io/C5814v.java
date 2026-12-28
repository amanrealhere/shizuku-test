package io.ktor.utils.p222io;

import lt.AbstractC6843a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: io.ktor.utils.io.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5814v extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26294H;

    /* JADX INFO: renamed from: L */
    public int f26295L;

    /* JADX INFO: renamed from: e */
    public C5743c0 f26296e;

    /* JADX INFO: renamed from: f */
    public AbstractC6843a f26297f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f26298s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5814v(C5743c0 c5743c0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f26294H = c5743c0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f26298s = obj;
        this.f26295L |= Integer.MIN_VALUE;
        return this.f26294H.m13329p0(null, this);
    }
}
