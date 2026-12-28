package p292lp;

import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6801f0 extends AbstractC9529c {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f29593e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C6815m0 f29594f;

    /* JADX INFO: renamed from: s */
    public int f29595s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6801f0(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29594f = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29593e = obj;
        this.f29595s |= Integer.MIN_VALUE;
        return this.f29594f.m15003i(null, null, this);
    }
}
