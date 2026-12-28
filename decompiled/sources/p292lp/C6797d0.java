package p292lp;

import p403qr.C8677w1;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6797d0 extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public int f29582H;

    /* JADX INFO: renamed from: e */
    public C8677w1 f29583e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f29584f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C6815m0 f29585s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6797d0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29585s = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29584f = obj;
        this.f29582H |= Integer.MIN_VALUE;
        return this.f29585s.m15005k(null, null, false, this);
    }
}
