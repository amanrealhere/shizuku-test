package p082d3;

import p043c3.C1522h;
import p043c3.C1525k;

/* JADX INFO: renamed from: d3.j */
/* JADX INFO: loaded from: classes.dex */
public final class C3835j extends AbstractC3845t {
    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        C3832g c3832g = this.f20372h;
        if (c3832g.f20339c && !c3832g.f20346j) {
            c3832g.mo11198d((int) ((((C3832g) c3832g.f20348l.get(0)).f20343g * ((C1525k) this.f20366b).f6216p0) + 0.5f));
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: d */
    public final void mo11182d() {
        C1522h c1522h = this.f20366b;
        C1525k c1525k = (C1525k) c1522h;
        int i11 = c1525k.f6217q0;
        int i12 = c1525k.f6218r0;
        int i13 = c1525k.f6220t0;
        C3832g c3832g = this.f20372h;
        if (i13 == 1) {
            if (i11 != -1) {
                c3832g.f20348l.add(c1522h.f6145T.f6158d.f20372h);
                this.f20366b.f6145T.f6158d.f20372h.f20347k.add(c3832g);
                c3832g.f20342f = i11;
            } else if (i12 != -1) {
                c3832g.f20348l.add(c1522h.f6145T.f6158d.f20373i);
                this.f20366b.f6145T.f6158d.f20373i.f20347k.add(c3832g);
                c3832g.f20342f = -i12;
            } else {
                c3832g.f20338b = true;
                c3832g.f20348l.add(c1522h.f6145T.f6158d.f20373i);
                this.f20366b.f6145T.f6158d.f20373i.f20347k.add(c3832g);
            }
            m11208m(this.f20366b.f6158d.f20372h);
            m11208m(this.f20366b.f6158d.f20373i);
            return;
        }
        if (i11 != -1) {
            c3832g.f20348l.add(c1522h.f6145T.f6160e.f20372h);
            this.f20366b.f6145T.f6160e.f20372h.f20347k.add(c3832g);
            c3832g.f20342f = i11;
        } else if (i12 != -1) {
            c3832g.f20348l.add(c1522h.f6145T.f6160e.f20373i);
            this.f20366b.f6145T.f6160e.f20373i.f20347k.add(c3832g);
            c3832g.f20342f = -i12;
        } else {
            c3832g.f20338b = true;
            c3832g.f20348l.add(c1522h.f6145T.f6160e.f20373i);
            this.f20366b.f6145T.f6160e.f20373i.f20347k.add(c3832g);
        }
        m11208m(this.f20366b.f6160e.f20372h);
        m11208m(this.f20366b.f6160e.f20373i);
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: e */
    public final void mo11183e() {
        C1522h c1522h = this.f20366b;
        int i11 = ((C1525k) c1522h).f6220t0;
        C3832g c3832g = this.f20372h;
        if (i11 == 1) {
            c1522h.f6150Y = c3832g.f20343g;
        } else {
            c1522h.f6151Z = c3832g.f20343g;
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: f */
    public final void mo11184f() {
        this.f20372h.m11197c();
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: k */
    public final boolean mo11186k() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final void m11208m(C3832g c3832g) {
        C3832g c3832g2 = this.f20372h;
        c3832g2.f20347k.add(c3832g);
        c3832g.f20348l.add(c3832g2);
    }
}
