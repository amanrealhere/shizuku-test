package p206i0;

import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.C9691x0;

/* JADX INFO: renamed from: i0.x */
/* JADX INFO: loaded from: classes.dex */
public final class C5583x {

    /* JADX INFO: renamed from: a */
    public final Object f25527a;

    /* JADX INFO: renamed from: b */
    public final C5584y f25528b;

    /* JADX INFO: renamed from: c */
    public final C9691x0 f25529c = C9629d.m18747E(-1);

    /* JADX INFO: renamed from: d */
    public final C9691x0 f25530d = C9629d.m18747E(0);

    /* JADX INFO: renamed from: e */
    public final C9619a1 f25531e;

    /* JADX INFO: renamed from: f */
    public final C9619a1 f25532f;

    public C5583x(Object obj, C5584y c5584y) {
        this.f25527a = obj;
        this.f25528b = c5584y;
        C9664o0 c9664o0 = C9664o0.f39924f;
        this.f25531e = C9629d.m18748F(null, c9664o0);
        this.f25532f = C9629d.m18748F(null, c9664o0);
    }

    /* JADX INFO: renamed from: a */
    public final C5583x m13102a() {
        C9691x0 c9691x0 = this.f25530d;
        if (c9691x0.m18965d() == 0) {
            this.f25528b.f25533a.add(this);
            C5583x c5583x = (C5583x) this.f25532f.getValue();
            if (c5583x != null) {
                c5583x.m13102a();
            } else {
                c5583x = null;
            }
            this.f25531e.setValue(c5583x);
        }
        c9691x0.m18966g(c9691x0.m18965d() + 1);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m13103b() {
        C9691x0 c9691x0 = this.f25530d;
        if (c9691x0.m18965d() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        c9691x0.m18966g(c9691x0.m18965d() - 1);
        if (c9691x0.m18965d() == 0) {
            this.f25528b.f25533a.remove(this);
            C9619a1 c9619a1 = this.f25531e;
            C5583x c5583x = (C5583x) c9619a1.getValue();
            if (c5583x != null) {
                c5583x.m13103b();
            }
            c9619a1.setValue(null);
        }
    }
}
