package p082d3;

import java.util.ArrayList;
import java.util.Iterator;
import p043c3.C1515a;
import p043c3.C1522h;

/* JADX INFO: renamed from: d3.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3836k extends AbstractC3845t {
    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        C1515a c1515a = (C1515a) this.f20366b;
        int i11 = c1515a.f6093r0;
        C3832g c3832g = this.f20372h;
        Iterator it = c3832g.f20348l.iterator();
        int i12 = 0;
        int i13 = -1;
        while (it.hasNext()) {
            int i14 = ((C3832g) it.next()).f20343g;
            if (i13 == -1 || i14 < i13) {
                i13 = i14;
            }
            if (i12 < i14) {
                i12 = i14;
            }
        }
        if (i11 == 0 || i11 == 2) {
            c3832g.mo11198d(i13 + c1515a.f6095t0);
        } else {
            c3832g.mo11198d(i12 + c1515a.f6095t0);
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: d */
    public final void mo11182d() {
        C1522h c1522h = this.f20366b;
        if (c1522h instanceof C1515a) {
            C3832g c3832g = this.f20372h;
            c3832g.f20338b = true;
            ArrayList arrayList = c3832g.f20348l;
            C1515a c1515a = (C1515a) c1522h;
            int i11 = c1515a.f6093r0;
            boolean z9 = c1515a.f6094s0;
            int i12 = 0;
            if (i11 == 0) {
                c3832g.f20341e = EnumC3831f.LEFT;
                while (i12 < c1515a.f6092q0) {
                    C1522h c1522h2 = c1515a.f6091p0[i12];
                    if (z9 || c1522h2.f6165g0 != 8) {
                        C3832g c3832g2 = c1522h2.f6158d.f20372h;
                        c3832g2.f20347k.add(c3832g);
                        arrayList.add(c3832g2);
                    }
                    i12++;
                }
                m11209m(this.f20366b.f6158d.f20372h);
                m11209m(this.f20366b.f6158d.f20373i);
                return;
            }
            if (i11 == 1) {
                c3832g.f20341e = EnumC3831f.RIGHT;
                while (i12 < c1515a.f6092q0) {
                    C1522h c1522h3 = c1515a.f6091p0[i12];
                    if (z9 || c1522h3.f6165g0 != 8) {
                        C3832g c3832g3 = c1522h3.f6158d.f20373i;
                        c3832g3.f20347k.add(c3832g);
                        arrayList.add(c3832g3);
                    }
                    i12++;
                }
                m11209m(this.f20366b.f6158d.f20372h);
                m11209m(this.f20366b.f6158d.f20373i);
                return;
            }
            if (i11 == 2) {
                c3832g.f20341e = EnumC3831f.TOP;
                while (i12 < c1515a.f6092q0) {
                    C1522h c1522h4 = c1515a.f6091p0[i12];
                    if (z9 || c1522h4.f6165g0 != 8) {
                        C3832g c3832g4 = c1522h4.f6160e.f20372h;
                        c3832g4.f20347k.add(c3832g);
                        arrayList.add(c3832g4);
                    }
                    i12++;
                }
                m11209m(this.f20366b.f6160e.f20372h);
                m11209m(this.f20366b.f6160e.f20373i);
                return;
            }
            if (i11 != 3) {
                return;
            }
            c3832g.f20341e = EnumC3831f.BOTTOM;
            while (i12 < c1515a.f6092q0) {
                C1522h c1522h5 = c1515a.f6091p0[i12];
                if (z9 || c1522h5.f6165g0 != 8) {
                    C3832g c3832g5 = c1522h5.f6160e.f20373i;
                    c3832g5.f20347k.add(c3832g);
                    arrayList.add(c3832g5);
                }
                i12++;
            }
            m11209m(this.f20366b.f6160e.f20372h);
            m11209m(this.f20366b.f6160e.f20373i);
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: e */
    public final void mo11183e() {
        C1522h c1522h = this.f20366b;
        if (c1522h instanceof C1515a) {
            int i11 = ((C1515a) c1522h).f6093r0;
            C3832g c3832g = this.f20372h;
            if (i11 == 0 || i11 == 1) {
                c1522h.f6150Y = c3832g.f20343g;
            } else {
                c1522h.f6151Z = c3832g.f20343g;
            }
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: f */
    public final void mo11184f() {
        this.f20367c = null;
        this.f20372h.m11197c();
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: k */
    public final boolean mo11186k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m11209m(C3832g c3832g) {
        C3832g c3832g2 = this.f20372h;
        c3832g2.f20347k.add(c3832g);
        c3832g.f20348l.add(c3832g2);
    }
}
