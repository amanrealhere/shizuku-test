package p292lp;

import kotlin.jvm.functions.Function0;
import su.AbstractC9529c;

/* JADX INFO: renamed from: lp.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C6830x extends AbstractC9529c {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f29747H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C6815m0 f29748L;

    /* JADX INFO: renamed from: M */
    public int f29749M;

    /* JADX INFO: renamed from: e */
    public Object f29750e;

    /* JADX INFO: renamed from: f */
    public byte[] f29751f;

    /* JADX INFO: renamed from: s */
    public Function0 f29752s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6830x(C6815m0 c6815m0, AbstractC9529c abstractC9529c) {
        super(abstractC9529c);
        this.f29748L = c6815m0;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        this.f29747H = obj;
        this.f29749M |= Integer.MIN_VALUE;
        return this.f29748L.m15007m(null, null, null, this);
    }
}
