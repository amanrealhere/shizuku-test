package aq;

import kotlin.jvm.functions.Function2;
import su.AbstractC9529c;

/* JADX INFO: renamed from: aq.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C0744n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0745o f3580H;

    /* JADX INFO: renamed from: L */
    public int f3581L;

    /* JADX INFO: renamed from: e */
    public C0745o f3582e;

    /* JADX INFO: renamed from: f */
    public Function2 f3583f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3584s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0744n(C0745o c0745o, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f3580H = c0745o;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f3584s = obj;
        this.f3581L |= Integer.MIN_VALUE;
        return C0745o.m2267a(this.f3580H, null, this);
    }
}
