package aq;

import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C0737h extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f3548H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C0745o f3549L;

    /* JADX INFO: renamed from: M */
    public int f3550M;

    /* JADX INFO: renamed from: e */
    public C0745o f3551e;

    /* JADX INFO: renamed from: f */
    public AbstractC3458i f3552f;

    /* JADX INFO: renamed from: s */
    public AbstractC3458i f3553s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0737h(C0745o c0745o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3549L = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3548H = obj;
        this.f3550M |= Integer.MIN_VALUE;
        return this.f3549L.m2284r(this);
    }
}
