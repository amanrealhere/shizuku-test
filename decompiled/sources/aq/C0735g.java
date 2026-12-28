package aq;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C0735g extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0745o f3542H;

    /* JADX INFO: renamed from: L */
    public int f3543L;

    /* JADX INFO: renamed from: e */
    public Object f3544e;

    /* JADX INFO: renamed from: f */
    public C7414b f3545f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3546s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0735g(C0745o c0745o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3542H = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3546s = obj;
        this.f3543L |= Integer.MIN_VALUE;
        return C0745o.m2269n(this.f3542H, this);
    }
}
