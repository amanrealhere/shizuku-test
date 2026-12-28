package sr;

import p227iz.C5906g;
import p430rr.AbstractRunnableC9008f0;
import p509vt.AbstractC10805b;
import p509vt.C10804a;

/* JADX INFO: renamed from: sr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9482a extends AbstractRunnableC9008f0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38939c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9485c f38940d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9482a(C9485c c9485c, int i11) {
        super(1, c9485c);
        this.f38939c = i11;
        switch (i11) {
            case 1:
                this.f38940d = c9485c;
                super(1, c9485c);
                AbstractC10805b.m20141b();
                break;
            default:
                this.f38940d = c9485c;
                AbstractC10805b.m20141b();
                break;
        }
    }

    @Override // p430rr.AbstractRunnableC9008f0
    /* JADX INFO: renamed from: a */
    public final void mo18308a() {
        C9485c c9485c;
        int i11;
        C9485c c9485c2;
        switch (this.f38939c) {
            case 0:
                C5906g c5906g = new C5906g();
                AbstractC10805b.m20142c();
                try {
                    C10804a c10804a = AbstractC10805b.f43109a;
                    c10804a.getClass();
                    synchronized (this.f38940d.f38949a) {
                        C5906g c5906g2 = this.f38940d.f38950b;
                        c5906g.mo2966g(c5906g2, c5906g2.m13528d());
                        c9485c = this.f38940d;
                        c9485c.f38954f = false;
                        i11 = c9485c.f38948Y;
                        break;
                    }
                    c9485c.f38944L.mo2966g(c5906g, c5906g.f26512b);
                    synchronized (this.f38940d.f38949a) {
                        this.f38940d.f38948Y -= i11;
                        break;
                    }
                    c10804a.getClass();
                    return;
                } catch (Throwable th2) {
                    try {
                        AbstractC10805b.f43109a.getClass();
                        break;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                C5906g c5906g3 = new C5906g();
                AbstractC10805b.m20142c();
                try {
                    C10804a c10804a2 = AbstractC10805b.f43109a;
                    c10804a2.getClass();
                    synchronized (this.f38940d.f38949a) {
                        C5906g c5906g4 = this.f38940d.f38950b;
                        c5906g3.mo2966g(c5906g4, c5906g4.f26512b);
                        c9485c2 = this.f38940d;
                        c9485c2.f38955s = false;
                        break;
                    }
                    c9485c2.f38944L.mo2966g(c5906g3, c5906g3.f26512b);
                    this.f38940d.f38944L.flush();
                    c10804a2.getClass();
                    return;
                } catch (Throwable th4) {
                    try {
                        AbstractC10805b.f43109a.getClass();
                        break;
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
        }
    }
}
