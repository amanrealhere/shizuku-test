package p517w1;

import p021ay.C0915p1;
import su.AbstractC9527a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: w1.t */
/* JADX INFO: loaded from: classes.dex */
public final class C10915t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f43500H;

    /* JADX INFO: renamed from: e */
    public C0915p1 f43501e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f43502f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C10916u f43503s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10915t(C10916u c10916u, AbstractC9527a abstractC9527a) {
        super(abstractC9527a);
        this.f43503s = c10916u;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f43502f = obj;
        this.f43500H |= Integer.MIN_VALUE;
        return this.f43503s.m20306e(0L, null, this);
    }
}
