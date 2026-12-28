package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C6826t extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f29725H;

    /* JADX INFO: renamed from: e */
    public String f29726e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f29727f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6815m0 f29728s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6826t(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29728s = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29727f = obj;
        this.f29725H |= Integer.MIN_VALUE;
        return this.f29728s.m15002h(null, this);
    }
}
