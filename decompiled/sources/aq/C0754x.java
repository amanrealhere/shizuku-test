package aq;

import p021ay.C0919r;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C0754x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f3658H;

    /* JADX INFO: renamed from: e */
    public C0919r f3659e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f3660f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C0726b0 f3661s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754x(C0726b0 c0726b0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3661s = c0726b0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3660f = obj;
        this.f3658H |= Integer.MIN_VALUE;
        return this.f3661s.m2265r(this);
    }
}
