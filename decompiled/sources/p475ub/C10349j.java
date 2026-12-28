package p475ub;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ub.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10349j implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f41499a = -1;

    /* JADX INFO: renamed from: b */
    public C10354o f41500b;

    /* JADX INFO: renamed from: c */
    public Object f41501c;

    /* JADX INFO: renamed from: d */
    public boolean f41502d;

    /* JADX INFO: renamed from: e */
    public boolean f41503e;

    /* JADX INFO: renamed from: f */
    public C10354o f41504f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C10350k f41505s;

    public C10349j(C10350k c10350k) {
        this.f41505s = c10350k;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C10350k c10350k = this.f41505s;
        C10345f c10345f = c10350k.f41507b;
        if (!this.f41503e) {
            this.f41503e = true;
            this.f41501c = null;
            while (this.f41501c == null) {
                int i11 = this.f41499a + 1;
                this.f41499a = i11;
                if (i11 >= c10345f.f41491c.size()) {
                    break;
                }
                C10354o c10354oM19606a = c10345f.m19606a((String) c10345f.f41491c.get(this.f41499a));
                this.f41500b = c10354oM19606a;
                this.f41501c = C10354o.m19619a(c10350k.f41506a, c10354oM19606a.f41522b);
            }
        }
        return this.f41501c != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C10354o c10354o = this.f41500b;
        this.f41504f = c10354o;
        Object obj = this.f41501c;
        this.f41503e = false;
        this.f41502d = false;
        this.f41500b = null;
        this.f41501c = null;
        return new C10348i(this.f41505s, c10354o, obj);
    }

    @Override // java.util.Iterator
    public final void remove() {
        AbstractC12580pf.m22118o((this.f41504f == null || this.f41502d) ? false : true);
        this.f41502d = true;
        this.f41504f.m19623e(this.f41505s.f41506a, null);
    }
}
