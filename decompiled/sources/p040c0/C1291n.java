package p040c0;

import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.InterfaceC9698z1;

/* JADX INFO: renamed from: c0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1291n implements InterfaceC9698z1 {

    /* JADX INFO: renamed from: a */
    public final C1304t0 f5332a;

    /* JADX INFO: renamed from: b */
    public final C9619a1 f5333b;

    /* JADX INFO: renamed from: c */
    public AbstractC1301s f5334c;

    /* JADX INFO: renamed from: d */
    public long f5335d;

    /* JADX INFO: renamed from: e */
    public long f5336e;

    /* JADX INFO: renamed from: f */
    public boolean f5337f;

    public /* synthetic */ C1291n(C1304t0 c1304t0, Object obj, AbstractC1301s abstractC1301s, int i11) {
        this(c1304t0, obj, (i11 & 4) != 0 ? null : abstractC1301s, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    @Override // p450t0.InterfaceC9698z1
    public final Object getValue() {
        return this.f5333b.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.f5333b.getValue() + ", velocity=" + this.f5332a.f5394b.invoke(this.f5334c) + ", isRunning=" + this.f5337f + ", lastFrameTimeNanos=" + this.f5335d + ", finishedTimeNanos=" + this.f5336e + ')';
    }

    public C1291n(C1304t0 c1304t0, Object obj, AbstractC1301s abstractC1301s, long j11, long j12, boolean z9) {
        AbstractC1301s abstractC1301sM3007e;
        this.f5332a = c1304t0;
        this.f5333b = C9629d.m18748F(obj, C9664o0.f39924f);
        if (abstractC1301s != null) {
            abstractC1301sM3007e = AbstractC1273e.m3007e(abstractC1301s);
        } else {
            abstractC1301sM3007e = (AbstractC1301s) c1304t0.f5393a.invoke(obj);
            abstractC1301sM3007e.mo3026d();
        }
        this.f5334c = abstractC1301sM3007e;
        this.f5335d = j11;
        this.f5336e = j12;
        this.f5337f = z9;
    }
}
