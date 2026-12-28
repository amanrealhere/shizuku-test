package p461tq;

import my.C7414b;
import su.AbstractC9529c;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C9870x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public long f40479H;

    /* JADX INFO: renamed from: L */
    public boolean f40480L;

    /* JADX INFO: renamed from: M */
    public /* synthetic */ Object f40481M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C9872y f40482Q;

    /* JADX INFO: renamed from: X */
    public int f40483X;

    /* JADX INFO: renamed from: e */
    public C9872y f40484e;

    /* JADX INFO: renamed from: f */
    public AbstractC9534h f40485f;

    /* JADX INFO: renamed from: s */
    public C7414b f40486s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9870x(C9872y c9872y, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f40482Q = c9872y;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f40481M = obj;
        this.f40483X |= Integer.MIN_VALUE;
        return this.f40482Q.m19081a(0L, false, null, this);
    }
}
