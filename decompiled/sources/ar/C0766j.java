package ar;

import java.io.File;
import p302m4.C7149a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: ar.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C0766j extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f3710H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C0768l f3711L;

    /* JADX INFO: renamed from: M */
    public int f3712M;

    /* JADX INFO: renamed from: e */
    public Object f3713e;

    /* JADX INFO: renamed from: f */
    public File f3714f;

    /* JADX INFO: renamed from: s */
    public C7149a f3715s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0766j(C0768l c0768l, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3711L = c0768l;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3710H = obj;
        this.f3712M |= Integer.MIN_VALUE;
        return this.f3711L.m2294g(this);
    }
}
