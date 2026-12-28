package p082d3;

import java.util.ArrayList;
import p043c3.C1515a;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.EnumC1518d;
import p043c3.EnumC1521g;

/* JADX INFO: renamed from: d3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3841p extends AbstractC3845t {

    /* JADX INFO: renamed from: k */
    public C3832g f20356k;

    /* JADX INFO: renamed from: l */
    public C3826a f20357l;

    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        float f11;
        float f12;
        float f13;
        int i11;
        if (AbstractC3840o.f20355a[this.f20374j.ordinal()] == 3) {
            C1522h c1522h = this.f20366b;
            m11223l(c1522h.f6134I, c1522h.f6136K, 1);
            return;
        }
        C3833h c3833h = this.f20369e;
        if (c3833h.f20339c && !c3833h.f20346j && this.f20368d == EnumC1521g.MATCH_CONSTRAINT) {
            C1522h c1522h2 = this.f20366b;
            int i12 = c1522h2.f6185s;
            if (i12 == 2) {
                C1522h c1522h3 = c1522h2.f6145T;
                if (c1522h3 != null) {
                    C3833h c3833h2 = c1522h3.f6160e.f20369e;
                    if (c3833h2.f20346j) {
                        c3833h.mo11198d((int) ((c3833h2.f20343g * c1522h2.f6192z) + 0.5f));
                    }
                }
            } else if (i12 == 3) {
                C3833h c3833h3 = c1522h2.f6158d.f20369e;
                if (c3833h3.f20346j) {
                    int i13 = c1522h2.f6149X;
                    if (i13 != -1) {
                        if (i13 == 0) {
                            f13 = c3833h3.f20343g * c1522h2.f6148W;
                            i11 = (int) (f13 + 0.5f);
                        } else if (i13 != 1) {
                            i11 = 0;
                        } else {
                            f11 = c3833h3.f20343g;
                            f12 = c1522h2.f6148W;
                        }
                        c3833h.mo11198d(i11);
                    } else {
                        f11 = c3833h3.f20343g;
                        f12 = c1522h2.f6148W;
                    }
                    f13 = f11 / f12;
                    i11 = (int) (f13 + 0.5f);
                    c3833h.mo11198d(i11);
                }
            }
        }
        C3832g c3832g = this.f20372h;
        boolean z9 = c3832g.f20339c;
        ArrayList arrayList = c3832g.f20348l;
        if (z9) {
            C3832g c3832g2 = this.f20373i;
            boolean z11 = c3832g2.f20339c;
            ArrayList arrayList2 = c3832g2.f20348l;
            if (z11) {
                if (c3832g.f20346j && c3832g2.f20346j && c3833h.f20346j) {
                    return;
                }
                if (!c3833h.f20346j && this.f20368d == EnumC1521g.MATCH_CONSTRAINT) {
                    C1522h c1522h4 = this.f20366b;
                    if (c1522h4.f6184r == 0 && !c1522h4.m3398w()) {
                        C3832g c3832g3 = (C3832g) arrayList.get(0);
                        C3832g c3832g4 = (C3832g) arrayList2.get(0);
                        int i14 = c3832g3.f20343g + c3832g.f20342f;
                        int i15 = c3832g4.f20343g + c3832g2.f20342f;
                        c3832g.mo11198d(i14);
                        c3832g2.mo11198d(i15);
                        c3833h.mo11198d(i15 - i14);
                        return;
                    }
                }
                if (!c3833h.f20346j && this.f20368d == EnumC1521g.MATCH_CONSTRAINT && this.f20365a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C3832g c3832g5 = (C3832g) arrayList.get(0);
                    int i16 = (((C3832g) arrayList2.get(0)).f20343g + c3832g2.f20342f) - (c3832g5.f20343g + c3832g.f20342f);
                    int i17 = c3833h.f20349m;
                    if (i16 < i17) {
                        c3833h.mo11198d(i16);
                    } else {
                        c3833h.mo11198d(i17);
                    }
                }
                if (c3833h.f20346j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C3832g c3832g6 = (C3832g) arrayList.get(0);
                    C3832g c3832g7 = (C3832g) arrayList2.get(0);
                    int i18 = c3832g6.f20343g;
                    int i19 = c3832g.f20342f + i18;
                    int i21 = c3832g7.f20343g;
                    int i22 = c3832g2.f20342f + i21;
                    float f14 = this.f20366b.f6161e0;
                    if (c3832g6 == c3832g7) {
                        f14 = 0.5f;
                    } else {
                        i18 = i19;
                        i21 = i22;
                    }
                    c3832g.mo11198d((int) ((((i21 - i18) - c3833h.f20343g) * f14) + i18 + 0.5f));
                    c3832g2.mo11198d(c3832g.f20343g + c3833h.f20343g);
                }
            }
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: d */
    public final void mo11182d() {
        C1522h c1522h;
        C1522h c1522h2;
        C1522h c1522h3;
        C1522h c1522h4;
        C3832g c3832g = this.f20356k;
        C1522h c1522h5 = this.f20366b;
        boolean z9 = c1522h5.f6152a;
        C3833h c3833h = this.f20369e;
        if (z9) {
            c3833h.mo11198d(c1522h5.m3386i());
        }
        boolean z11 = c3833h.f20346j;
        ArrayList arrayList = c3833h.f20347k;
        ArrayList arrayList2 = c3833h.f20348l;
        C3832g c3832g2 = this.f20373i;
        C3832g c3832g3 = this.f20372h;
        if (!z11) {
            C1522h c1522h6 = this.f20366b;
            this.f20368d = c1522h6.f6144S[1];
            if (c1522h6.f6130E) {
                this.f20357l = new C3826a(this);
            }
            EnumC1521g enumC1521g = this.f20368d;
            if (enumC1521g != EnumC1521g.MATCH_CONSTRAINT) {
                if (enumC1521g == EnumC1521g.MATCH_PARENT && (c1522h4 = this.f20366b.f6145T) != null && c1522h4.f6144S[1] == EnumC1521g.FIXED) {
                    int iM3386i = (c1522h4.m3386i() - this.f20366b.f6134I.m3359d()) - this.f20366b.f6136K.m3359d();
                    AbstractC3845t.m11218b(c3832g3, c1522h4.f6160e.f20372h, this.f20366b.f6134I.m3359d());
                    AbstractC3845t.m11218b(c3832g2, c1522h4.f6160e.f20373i, -this.f20366b.f6136K.m3359d());
                    c3833h.mo11198d(iM3386i);
                    return;
                }
                if (enumC1521g == EnumC1521g.FIXED) {
                    c3833h.mo11198d(this.f20366b.m3386i());
                }
            }
        } else if (this.f20368d == EnumC1521g.MATCH_PARENT && (c1522h2 = (c1522h = this.f20366b).f6145T) != null && c1522h2.f6144S[1] == EnumC1521g.FIXED) {
            AbstractC3845t.m11218b(c3832g3, c1522h2.f6160e.f20372h, c1522h.f6134I.m3359d());
            AbstractC3845t.m11218b(c3832g2, c1522h2.f6160e.f20373i, -this.f20366b.f6136K.m3359d());
            return;
        }
        boolean z12 = c3833h.f20346j;
        if (z12) {
            C1522h c1522h7 = this.f20366b;
            if (c1522h7.f6152a) {
                C1519e[] c1519eArr = c1522h7.f6141P;
                C1519e c1519e = c1519eArr[2];
                C1519e c1519e2 = c1519e.f6120f;
                if (c1519e2 != null && c1519eArr[3].f6120f != null) {
                    if (c1522h7.m3398w()) {
                        c3832g3.f20342f = this.f20366b.f6141P[2].m3359d();
                        c3832g2.f20342f = -this.f20366b.f6141P[3].m3359d();
                    } else {
                        C3832g c3832gM11219h = AbstractC3845t.m11219h(this.f20366b.f6141P[2]);
                        if (c3832gM11219h != null) {
                            AbstractC3845t.m11218b(c3832g3, c3832gM11219h, this.f20366b.f6141P[2].m3359d());
                        }
                        C3832g c3832gM11219h2 = AbstractC3845t.m11219h(this.f20366b.f6141P[3]);
                        if (c3832gM11219h2 != null) {
                            AbstractC3845t.m11218b(c3832g2, c3832gM11219h2, -this.f20366b.f6141P[3].m3359d());
                        }
                        c3832g3.f20338b = true;
                        c3832g2.f20338b = true;
                    }
                    C1522h c1522h8 = this.f20366b;
                    if (c1522h8.f6130E) {
                        AbstractC3845t.m11218b(c3832g, c3832g3, c1522h8.f6153a0);
                        return;
                    }
                    return;
                }
                if (c1519e2 != null) {
                    C3832g c3832gM11219h3 = AbstractC3845t.m11219h(c1519e);
                    if (c3832gM11219h3 != null) {
                        AbstractC3845t.m11218b(c3832g3, c3832gM11219h3, this.f20366b.f6141P[2].m3359d());
                        AbstractC3845t.m11218b(c3832g2, c3832g3, c3833h.f20343g);
                        C1522h c1522h9 = this.f20366b;
                        if (c1522h9.f6130E) {
                            AbstractC3845t.m11218b(c3832g, c3832g3, c1522h9.f6153a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C1519e c1519e3 = c1519eArr[3];
                if (c1519e3.f6120f != null) {
                    C3832g c3832gM11219h4 = AbstractC3845t.m11219h(c1519e3);
                    if (c3832gM11219h4 != null) {
                        AbstractC3845t.m11218b(c3832g2, c3832gM11219h4, -this.f20366b.f6141P[3].m3359d());
                        AbstractC3845t.m11218b(c3832g3, c3832g2, -c3833h.f20343g);
                    }
                    C1522h c1522h10 = this.f20366b;
                    if (c1522h10.f6130E) {
                        AbstractC3845t.m11218b(c3832g, c3832g3, c1522h10.f6153a0);
                        return;
                    }
                    return;
                }
                C1519e c1519e4 = c1519eArr[4];
                if (c1519e4.f6120f != null) {
                    C3832g c3832gM11219h5 = AbstractC3845t.m11219h(c1519e4);
                    if (c3832gM11219h5 != null) {
                        AbstractC3845t.m11218b(c3832g, c3832gM11219h5, 0);
                        AbstractC3845t.m11218b(c3832g3, c3832g, -this.f20366b.f6153a0);
                        AbstractC3845t.m11218b(c3832g2, c3832g3, c3833h.f20343g);
                        return;
                    }
                    return;
                }
                if ((c1522h7 instanceof C1515a) || c1522h7.f6145T == null || c1522h7.mo3384g(EnumC1518d.CENTER).f6120f != null) {
                    return;
                }
                C1522h c1522h11 = this.f20366b;
                AbstractC3845t.m11218b(c3832g3, c1522h11.f6145T.f6160e.f20372h, c1522h11.m3392q());
                AbstractC3845t.m11218b(c3832g2, c3832g3, c3833h.f20343g);
                C1522h c1522h12 = this.f20366b;
                if (c1522h12.f6130E) {
                    AbstractC3845t.m11218b(c3832g, c3832g3, c1522h12.f6153a0);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f20368d != EnumC1521g.MATCH_CONSTRAINT) {
            c3833h.m11196b(this);
        } else {
            C1522h c1522h13 = this.f20366b;
            int i11 = c1522h13.f6185s;
            if (i11 == 2) {
                C1522h c1522h14 = c1522h13.f6145T;
                if (c1522h14 != null) {
                    C3833h c3833h2 = c1522h14.f6160e.f20369e;
                    arrayList2.add(c3833h2);
                    c3833h2.f20347k.add(c3833h);
                    c3833h.f20338b = true;
                    arrayList.add(c3832g3);
                    arrayList.add(c3832g2);
                }
            } else if (i11 == 3 && !c1522h13.m3398w()) {
                C1522h c1522h15 = this.f20366b;
                if (c1522h15.f6184r != 3) {
                    C3833h c3833h3 = c1522h15.f6158d.f20369e;
                    arrayList2.add(c3833h3);
                    c3833h3.f20347k.add(c3833h);
                    c3833h.f20338b = true;
                    arrayList.add(c3832g3);
                    arrayList.add(c3832g2);
                }
            }
        }
        C1522h c1522h16 = this.f20366b;
        C1519e[] c1519eArr2 = c1522h16.f6141P;
        C1519e c1519e5 = c1519eArr2[2];
        C1519e c1519e6 = c1519e5.f6120f;
        if (c1519e6 != null && c1519eArr2[3].f6120f != null) {
            if (c1522h16.m3398w()) {
                c3832g3.f20342f = this.f20366b.f6141P[2].m3359d();
                c3832g2.f20342f = -this.f20366b.f6141P[3].m3359d();
            } else {
                C3832g c3832gM11219h6 = AbstractC3845t.m11219h(this.f20366b.f6141P[2]);
                C3832g c3832gM11219h7 = AbstractC3845t.m11219h(this.f20366b.f6141P[3]);
                if (c3832gM11219h6 != null) {
                    c3832gM11219h6.m11196b(this);
                }
                if (c3832gM11219h7 != null) {
                    c3832gM11219h7.m11196b(this);
                }
                this.f20374j = EnumC3844s.CENTER;
            }
            if (this.f20366b.f6130E) {
                m11221c(c3832g, c3832g3, 1, this.f20357l);
            }
        } else if (c1519e6 != null) {
            C3832g c3832gM11219h8 = AbstractC3845t.m11219h(c1519e5);
            if (c3832gM11219h8 != null) {
                AbstractC3845t.m11218b(c3832g3, c3832gM11219h8, this.f20366b.f6141P[2].m3359d());
                m11221c(c3832g2, c3832g3, 1, c3833h);
                if (this.f20366b.f6130E) {
                    m11221c(c3832g, c3832g3, 1, this.f20357l);
                }
                EnumC1521g enumC1521g2 = this.f20368d;
                EnumC1521g enumC1521g3 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g2 == enumC1521g3) {
                    C1522h c1522h17 = this.f20366b;
                    if (c1522h17.f6148W > 0.0f) {
                        C3838m c3838m = c1522h17.f6158d;
                        if (c3838m.f20368d == enumC1521g3) {
                            c3838m.f20369e.f20347k.add(c3833h);
                            arrayList2.add(this.f20366b.f6158d.f20369e);
                            c3833h.f20337a = this;
                        }
                    }
                }
            }
        } else {
            C1519e c1519e7 = c1519eArr2[3];
            if (c1519e7.f6120f != null) {
                C3832g c3832gM11219h9 = AbstractC3845t.m11219h(c1519e7);
                if (c3832gM11219h9 != null) {
                    AbstractC3845t.m11218b(c3832g2, c3832gM11219h9, -this.f20366b.f6141P[3].m3359d());
                    m11221c(c3832g3, c3832g2, -1, c3833h);
                    if (this.f20366b.f6130E) {
                        m11221c(c3832g, c3832g3, 1, this.f20357l);
                    }
                }
            } else {
                C1519e c1519e8 = c1519eArr2[4];
                if (c1519e8.f6120f != null) {
                    C3832g c3832gM11219h10 = AbstractC3845t.m11219h(c1519e8);
                    if (c3832gM11219h10 != null) {
                        AbstractC3845t.m11218b(c3832g, c3832gM11219h10, 0);
                        m11221c(c3832g3, c3832g, -1, this.f20357l);
                        m11221c(c3832g2, c3832g3, 1, c3833h);
                    }
                } else if (!(c1522h16 instanceof C1515a) && (c1522h3 = c1522h16.f6145T) != null) {
                    AbstractC3845t.m11218b(c3832g3, c1522h3.f6160e.f20372h, c1522h16.m3392q());
                    m11221c(c3832g2, c3832g3, 1, c3833h);
                    if (this.f20366b.f6130E) {
                        m11221c(c3832g, c3832g3, 1, this.f20357l);
                    }
                    EnumC1521g enumC1521g4 = this.f20368d;
                    EnumC1521g enumC1521g5 = EnumC1521g.MATCH_CONSTRAINT;
                    if (enumC1521g4 == enumC1521g5) {
                        C1522h c1522h18 = this.f20366b;
                        if (c1522h18.f6148W > 0.0f) {
                            C3838m c3838m2 = c1522h18.f6158d;
                            if (c3838m2.f20368d == enumC1521g5) {
                                c3838m2.f20369e.f20347k.add(c3833h);
                                arrayList2.add(this.f20366b.f6158d.f20369e);
                                c3833h.f20337a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            c3833h.f20339c = true;
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: e */
    public final void mo11183e() {
        C3832g c3832g = this.f20372h;
        if (c3832g.f20346j) {
            this.f20366b.f6151Z = c3832g.f20343g;
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: f */
    public final void mo11184f() {
        this.f20367c = null;
        this.f20372h.m11197c();
        this.f20373i.m11197c();
        this.f20356k.m11197c();
        this.f20369e.m11197c();
        this.f20371g = false;
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: k */
    public final boolean mo11186k() {
        return this.f20368d != EnumC1521g.MATCH_CONSTRAINT || this.f20366b.f6185s == 0;
    }

    /* JADX INFO: renamed from: m */
    public final void m11214m() {
        this.f20371g = false;
        C3832g c3832g = this.f20372h;
        c3832g.m11197c();
        c3832g.f20346j = false;
        C3832g c3832g2 = this.f20373i;
        c3832g2.m11197c();
        c3832g2.f20346j = false;
        C3832g c3832g3 = this.f20356k;
        c3832g3.m11197c();
        c3832g3.f20346j = false;
        this.f20369e.f20346j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f20366b.f6167h0;
    }
}
