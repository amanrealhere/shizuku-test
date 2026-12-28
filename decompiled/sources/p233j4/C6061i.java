package p233j4;

import aq.C0726b0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.i */
/* JADX INFO: loaded from: classes.dex */
public final class C6061i extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f27034e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0726b0 f27035f;

    /* JADX INFO: renamed from: s */
    public int f27036s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6061i(C0726b0 c0726b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f27035f = c0726b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f27034e = obj;
        this.f27036s |= Integer.MIN_VALUE;
        return this.f27035f.m2227L(this);
    }
}
