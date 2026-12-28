package p292lp;

import jo.C6173k;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C6816n extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public byte[] f29669H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f29670L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C6815m0 f29671M;

    /* JADX INFO: renamed from: Q */
    public int f29672Q;

    /* JADX INFO: renamed from: e */
    public Object f29673e;

    /* JADX INFO: renamed from: f */
    public C6173k f29674f;

    /* JADX INFO: renamed from: s */
    public byte[] f29675s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6816n(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29671M = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29670L = obj;
        this.f29672Q |= Integer.MIN_VALUE;
        return C6815m0.m14992c(this.f29671M, null, null, null, this);
    }
}
