package p292lp;

import my.C7414b;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6829w extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C6815m0 f29742H;

    /* JADX INFO: renamed from: L */
    public int f29743L;

    /* JADX INFO: renamed from: e */
    public Object f29744e;

    /* JADX INFO: renamed from: f */
    public C7414b f29745f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f29746s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6829w(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29742H = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29746s = obj;
        this.f29743L |= Integer.MIN_VALUE;
        return this.f29742H.m15006l(this);
    }
}
