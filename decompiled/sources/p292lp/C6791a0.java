package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6791a0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f29545H;

    /* JADX INFO: renamed from: e */
    public C6815m0 f29546e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f29547f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6815m0 f29548s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6791a0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29548s = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29547f = obj;
        this.f29545H |= Integer.MIN_VALUE;
        return this.f29548s.m15010t(this);
    }
}
