package p082d3;

import java.util.ArrayList;
import p043c3.C1515a;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.EnumC1518d;
import p043c3.EnumC1521g;

/* JADX INFO: renamed from: d3.m */
/* JADX INFO: loaded from: classes.dex */
public final class C3838m extends AbstractC3845t {

    /* JADX INFO: renamed from: k */
    public static final int[] f20352k = new int[2];

    /* JADX INFO: renamed from: m */
    public static void m11210m(int[] iArr, int i11, int i12, int i13, int i14, float f11, int i15) {
        int i16 = i12 - i11;
        int i17 = i14 - i13;
        if (i15 != -1) {
            if (i15 == 0) {
                iArr[0] = (int) ((i17 * f11) + 0.5f);
                iArr[1] = i17;
                return;
            } else {
                if (i15 != 1) {
                    return;
                }
                iArr[0] = i16;
                iArr[1] = (int) ((i16 * f11) + 0.5f);
                return;
            }
        }
        int i18 = (int) ((i17 * f11) + 0.5f);
        int i19 = (int) ((i16 / f11) + 0.5f);
        if (i18 <= i16) {
            iArr[0] = i18;
            iArr[1] = i17;
        } else if (i19 <= i17) {
            iArr[0] = i16;
            iArr[1] = i19;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0262  */
    /* JADX WARN: Code duplicated, block: B:117:0x0271  */
    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        int iM11222g;
        int i11;
        int iM11222g2;
        float f11;
        float f12;
        float f13;
        int i12;
        if (AbstractC3837l.f20351a[this.f20374j.ordinal()] == 3) {
            C1522h c1522h = this.f20366b;
            m11223l(c1522h.f6133H, c1522h.f6135J, 0);
            return;
        }
        C3833h c3833h = this.f20369e;
        boolean z9 = c3833h.f20346j;
        C3832g c3832g = this.f20372h;
        C3832g c3832g2 = this.f20373i;
        if (!z9 && this.f20368d == EnumC1521g.MATCH_CONSTRAINT) {
            C1522h c1522h2 = this.f20366b;
            int i13 = c1522h2.f6184r;
            if (i13 == 2) {
                C1522h c1522h3 = c1522h2.f6145T;
                if (c1522h3 != null) {
                    C3833h c3833h2 = c1522h3.f6158d.f20369e;
                    if (c3833h2.f20346j) {
                        c3833h.mo11198d((int) ((c3833h2.f20343g * c1522h2.f6189w) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = c1522h2.f6185s;
                if (i14 == 0 || i14 == 3) {
                    C3841p c3841p = c1522h2.f6160e;
                    C3832g c3832g3 = c3841p.f20372h;
                    C3832g c3832g4 = c3841p.f20373i;
                    boolean z11 = c1522h2.f6133H.f6120f != null;
                    boolean z12 = c1522h2.f6134I.f6120f != null;
                    boolean z13 = c1522h2.f6135J.f6120f != null;
                    boolean z14 = c1522h2.f6136K.f6120f != null;
                    int i15 = c1522h2.f6149X;
                    if (z11 && z12 && z13 && z14) {
                        float f14 = c1522h2.f6148W;
                        boolean z15 = c3832g3.f20346j;
                        ArrayList arrayList = c3832g3.f20348l;
                        int[] iArr = f20352k;
                        if (z15 && c3832g4.f20346j) {
                            if (c3832g.f20339c && c3832g2.f20339c) {
                                m11210m(iArr, ((C3832g) c3832g.f20348l.get(0)).f20343g + c3832g.f20342f, ((C3832g) c3832g2.f20348l.get(0)).f20343g - c3832g2.f20342f, c3832g3.f20343g + c3832g3.f20342f, c3832g4.f20343g - c3832g4.f20342f, f14, i15);
                                c3833h.mo11198d(iArr[0]);
                                this.f20366b.f6160e.f20369e.mo11198d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        if (c3832g.f20346j && c3832g2.f20346j) {
                            if (!c3832g3.f20339c || !c3832g4.f20339c) {
                                return;
                            }
                            m11210m(iArr, c3832g.f20343g + c3832g.f20342f, c3832g2.f20343g - c3832g2.f20342f, ((C3832g) arrayList.get(0)).f20343g + c3832g3.f20342f, ((C3832g) c3832g4.f20348l.get(0)).f20343g - c3832g4.f20342f, f14, i15);
                            c3833h.mo11198d(iArr[0]);
                            this.f20366b.f6160e.f20369e.mo11198d(iArr[1]);
                        }
                        if (!c3832g.f20339c || !c3832g2.f20339c || !c3832g3.f20339c || !c3832g4.f20339c) {
                            return;
                        }
                        m11210m(iArr, ((C3832g) c3832g.f20348l.get(0)).f20343g + c3832g.f20342f, ((C3832g) c3832g2.f20348l.get(0)).f20343g - c3832g2.f20342f, ((C3832g) arrayList.get(0)).f20343g + c3832g3.f20342f, ((C3832g) c3832g4.f20348l.get(0)).f20343g - c3832g4.f20342f, f14, i15);
                        c3833h.mo11198d(iArr[0]);
                        this.f20366b.f6160e.f20369e.mo11198d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!c3832g.f20339c || !c3832g2.f20339c) {
                            return;
                        }
                        float f15 = c1522h2.f6148W;
                        int i16 = ((C3832g) c3832g.f20348l.get(0)).f20343g + c3832g.f20342f;
                        int i17 = ((C3832g) c3832g2.f20348l.get(0)).f20343g - c3832g2.f20342f;
                        if (i15 == -1 || i15 == 0) {
                            int iM11222g3 = m11222g(i17 - i16, 0);
                            int i18 = (int) ((iM11222g3 * f15) + 0.5f);
                            int iM11222g4 = m11222g(i18, 1);
                            if (i18 != iM11222g4) {
                                iM11222g3 = (int) ((iM11222g4 / f15) + 0.5f);
                            }
                            c3833h.mo11198d(iM11222g3);
                            this.f20366b.f6160e.f20369e.mo11198d(iM11222g4);
                        } else if (i15 == 1) {
                            int iM11222g5 = m11222g(i17 - i16, 0);
                            int i19 = (int) ((iM11222g5 / f15) + 0.5f);
                            int iM11222g6 = m11222g(i19, 1);
                            if (i19 != iM11222g6) {
                                iM11222g5 = (int) ((iM11222g6 * f15) + 0.5f);
                            }
                            c3833h.mo11198d(iM11222g5);
                            this.f20366b.f6160e.f20369e.mo11198d(iM11222g6);
                        }
                    } else if (z12 && z14) {
                        if (!c3832g3.f20339c || !c3832g4.f20339c) {
                            return;
                        }
                        float f16 = c1522h2.f6148W;
                        int i21 = ((C3832g) c3832g3.f20348l.get(0)).f20343g + c3832g3.f20342f;
                        int i22 = ((C3832g) c3832g4.f20348l.get(0)).f20343g - c3832g4.f20342f;
                        if (i15 == -1) {
                            iM11222g = m11222g(i22 - i21, 1);
                            i11 = (int) ((iM11222g / f16) + 0.5f);
                            iM11222g2 = m11222g(i11, 0);
                            if (i11 != iM11222g2) {
                                iM11222g = (int) ((iM11222g2 * f16) + 0.5f);
                            }
                            c3833h.mo11198d(iM11222g2);
                            this.f20366b.f6160e.f20369e.mo11198d(iM11222g);
                        } else if (i15 == 0) {
                            int iM11222g7 = m11222g(i22 - i21, 1);
                            int i23 = (int) ((iM11222g7 * f16) + 0.5f);
                            int iM11222g8 = m11222g(i23, 0);
                            if (i23 != iM11222g8) {
                                iM11222g7 = (int) ((iM11222g8 / f16) + 0.5f);
                            }
                            c3833h.mo11198d(iM11222g8);
                            this.f20366b.f6160e.f20369e.mo11198d(iM11222g7);
                        } else if (i15 == 1) {
                            iM11222g = m11222g(i22 - i21, 1);
                            i11 = (int) ((iM11222g / f16) + 0.5f);
                            iM11222g2 = m11222g(i11, 0);
                            if (i11 != iM11222g2) {
                                iM11222g = (int) ((iM11222g2 * f16) + 0.5f);
                            }
                            c3833h.mo11198d(iM11222g2);
                            this.f20366b.f6160e.f20369e.mo11198d(iM11222g);
                        }
                    }
                } else {
                    int i24 = c1522h2.f6149X;
                    if (i24 != -1) {
                        if (i24 == 0) {
                            f13 = c1522h2.f6160e.f20369e.f20343g / c1522h2.f6148W;
                            i12 = (int) (f13 + 0.5f);
                        } else if (i24 != 1) {
                            i12 = 0;
                        } else {
                            f11 = c1522h2.f6160e.f20369e.f20343g;
                            f12 = c1522h2.f6148W;
                        }
                        c3833h.mo11198d(i12);
                    } else {
                        f11 = c1522h2.f6160e.f20369e.f20343g;
                        f12 = c1522h2.f6148W;
                    }
                    f13 = f11 * f12;
                    i12 = (int) (f13 + 0.5f);
                    c3833h.mo11198d(i12);
                }
            }
        }
        boolean z16 = c3832g.f20339c;
        ArrayList arrayList2 = c3832g.f20348l;
        if (z16) {
            boolean z17 = c3832g2.f20339c;
            ArrayList arrayList3 = c3832g2.f20348l;
            if (z17) {
                if (c3832g.f20346j && c3832g2.f20346j && c3833h.f20346j) {
                    return;
                }
                if (!c3833h.f20346j && this.f20368d == EnumC1521g.MATCH_CONSTRAINT) {
                    C1522h c1522h4 = this.f20366b;
                    if (c1522h4.f6184r == 0 && !c1522h4.m3397v()) {
                        C3832g c3832g5 = (C3832g) arrayList2.get(0);
                        C3832g c3832g6 = (C3832g) arrayList3.get(0);
                        int i25 = c3832g5.f20343g + c3832g.f20342f;
                        int i26 = c3832g6.f20343g + c3832g2.f20342f;
                        c3832g.mo11198d(i25);
                        c3832g2.mo11198d(i26);
                        c3833h.mo11198d(i26 - i25);
                        return;
                    }
                }
                if (!c3833h.f20346j && this.f20368d == EnumC1521g.MATCH_CONSTRAINT && this.f20365a == 1 && arrayList2.size() > 0 && arrayList3.size() > 0) {
                    int iMin = Math.min((((C3832g) arrayList3.get(0)).f20343g + c3832g2.f20342f) - (((C3832g) arrayList2.get(0)).f20343g + c3832g.f20342f), c3833h.f20349m);
                    C1522h c1522h5 = this.f20366b;
                    int i27 = c1522h5.f6188v;
                    int iMax = Math.max(c1522h5.f6187u, iMin);
                    if (i27 > 0) {
                        iMax = Math.min(i27, iMax);
                    }
                    c3833h.mo11198d(iMax);
                }
                if (c3833h.f20346j) {
                    C3832g c3832g7 = (C3832g) arrayList2.get(0);
                    C3832g c3832g8 = (C3832g) arrayList3.get(0);
                    int i28 = c3832g7.f20343g;
                    int i29 = c3832g.f20342f + i28;
                    int i31 = c3832g8.f20343g;
                    int i32 = c3832g2.f20342f + i31;
                    float f17 = this.f20366b.f6159d0;
                    if (c3832g7 == c3832g8) {
                        f17 = 0.5f;
                    } else {
                        i28 = i29;
                        i31 = i32;
                    }
                    c3832g.mo11198d((int) ((((i31 - i28) - c3833h.f20343g) * f17) + i28 + 0.5f));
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
        EnumC1521g enumC1521g;
        C1522h c1522h3;
        C1522h c1522h4;
        EnumC1521g enumC1521g2;
        C1522h c1522h5 = this.f20366b;
        boolean z9 = c1522h5.f6152a;
        C3833h c3833h = this.f20369e;
        if (z9) {
            c3833h.mo11198d(c1522h5.m3390o());
        }
        boolean z11 = c3833h.f20346j;
        ArrayList arrayList = c3833h.f20347k;
        ArrayList arrayList2 = c3833h.f20348l;
        C3832g c3832g = this.f20373i;
        C3832g c3832g2 = this.f20372h;
        if (z11) {
            EnumC1521g enumC1521g3 = this.f20368d;
            EnumC1521g enumC1521g4 = EnumC1521g.MATCH_PARENT;
            if (enumC1521g3 == enumC1521g4 && (c1522h2 = (c1522h = this.f20366b).f6145T) != null && ((enumC1521g = c1522h2.f6144S[0]) == EnumC1521g.FIXED || enumC1521g == enumC1521g4)) {
                AbstractC3845t.m11218b(c3832g2, c1522h2.f6158d.f20372h, c1522h.f6133H.m3359d());
                AbstractC3845t.m11218b(c3832g, c1522h2.f6158d.f20373i, -this.f20366b.f6135J.m3359d());
                return;
            }
        } else {
            C1522h c1522h6 = this.f20366b;
            EnumC1521g enumC1521g5 = c1522h6.f6144S[0];
            this.f20368d = enumC1521g5;
            if (enumC1521g5 != EnumC1521g.MATCH_CONSTRAINT) {
                EnumC1521g enumC1521g6 = EnumC1521g.MATCH_PARENT;
                if (enumC1521g5 == enumC1521g6 && (c1522h4 = c1522h6.f6145T) != null && ((enumC1521g2 = c1522h4.f6144S[0]) == EnumC1521g.FIXED || enumC1521g2 == enumC1521g6)) {
                    int iM3390o = (c1522h4.m3390o() - this.f20366b.f6133H.m3359d()) - this.f20366b.f6135J.m3359d();
                    AbstractC3845t.m11218b(c3832g2, c1522h4.f6158d.f20372h, this.f20366b.f6133H.m3359d());
                    AbstractC3845t.m11218b(c3832g, c1522h4.f6158d.f20373i, -this.f20366b.f6135J.m3359d());
                    c3833h.mo11198d(iM3390o);
                    return;
                }
                if (enumC1521g5 == EnumC1521g.FIXED) {
                    c3833h.mo11198d(c1522h6.m3390o());
                }
            }
        }
        if (c3833h.f20346j) {
            C1522h c1522h7 = this.f20366b;
            if (c1522h7.f6152a) {
                C1519e[] c1519eArr = c1522h7.f6141P;
                C1519e c1519e = c1519eArr[0];
                C1519e c1519e2 = c1519e.f6120f;
                if (c1519e2 != null && c1519eArr[1].f6120f != null) {
                    if (c1522h7.m3397v()) {
                        c3832g2.f20342f = this.f20366b.f6141P[0].m3359d();
                        c3832g.f20342f = -this.f20366b.f6141P[1].m3359d();
                        return;
                    }
                    C3832g c3832gM11219h = AbstractC3845t.m11219h(this.f20366b.f6141P[0]);
                    if (c3832gM11219h != null) {
                        AbstractC3845t.m11218b(c3832g2, c3832gM11219h, this.f20366b.f6141P[0].m3359d());
                    }
                    C3832g c3832gM11219h2 = AbstractC3845t.m11219h(this.f20366b.f6141P[1]);
                    if (c3832gM11219h2 != null) {
                        AbstractC3845t.m11218b(c3832g, c3832gM11219h2, -this.f20366b.f6141P[1].m3359d());
                    }
                    c3832g2.f20338b = true;
                    c3832g.f20338b = true;
                    return;
                }
                if (c1519e2 != null) {
                    C3832g c3832gM11219h3 = AbstractC3845t.m11219h(c1519e);
                    if (c3832gM11219h3 != null) {
                        AbstractC3845t.m11218b(c3832g2, c3832gM11219h3, this.f20366b.f6141P[0].m3359d());
                        AbstractC3845t.m11218b(c3832g, c3832g2, c3833h.f20343g);
                        return;
                    }
                    return;
                }
                C1519e c1519e3 = c1519eArr[1];
                if (c1519e3.f6120f != null) {
                    C3832g c3832gM11219h4 = AbstractC3845t.m11219h(c1519e3);
                    if (c3832gM11219h4 != null) {
                        AbstractC3845t.m11218b(c3832g, c3832gM11219h4, -this.f20366b.f6141P[1].m3359d());
                        AbstractC3845t.m11218b(c3832g2, c3832g, -c3833h.f20343g);
                        return;
                    }
                    return;
                }
                if ((c1522h7 instanceof C1515a) || c1522h7.f6145T == null || c1522h7.mo3384g(EnumC1518d.CENTER).f6120f != null) {
                    return;
                }
                C1522h c1522h8 = this.f20366b;
                AbstractC3845t.m11218b(c3832g2, c1522h8.f6145T.f6158d.f20372h, c1522h8.m3391p());
                AbstractC3845t.m11218b(c3832g, c3832g2, c3833h.f20343g);
                return;
            }
        }
        if (this.f20368d == EnumC1521g.MATCH_CONSTRAINT) {
            C1522h c1522h9 = this.f20366b;
            int i11 = c1522h9.f6184r;
            if (i11 == 2) {
                C1522h c1522h10 = c1522h9.f6145T;
                if (c1522h10 != null) {
                    C3833h c3833h2 = c1522h10.f6160e.f20369e;
                    arrayList2.add(c3833h2);
                    c3833h2.f20347k.add(c3833h);
                    c3833h.f20338b = true;
                    arrayList.add(c3832g2);
                    arrayList.add(c3832g);
                }
            } else if (i11 == 3) {
                if (c1522h9.f6185s == 3) {
                    c3832g2.f20337a = this;
                    c3832g.f20337a = this;
                    C3841p c3841p = c1522h9.f6160e;
                    c3841p.f20372h.f20337a = this;
                    c3841p.f20373i.f20337a = this;
                    c3833h.f20337a = this;
                    if (c1522h9.m3398w()) {
                        arrayList2.add(this.f20366b.f6160e.f20369e);
                        this.f20366b.f6160e.f20369e.f20347k.add(c3833h);
                        C3841p c3841p2 = this.f20366b.f6160e;
                        c3841p2.f20369e.f20337a = this;
                        arrayList2.add(c3841p2.f20372h);
                        arrayList2.add(this.f20366b.f6160e.f20373i);
                        this.f20366b.f6160e.f20372h.f20347k.add(c3833h);
                        this.f20366b.f6160e.f20373i.f20347k.add(c3833h);
                    } else if (this.f20366b.m3397v()) {
                        this.f20366b.f6160e.f20369e.f20348l.add(c3833h);
                        arrayList.add(this.f20366b.f6160e.f20369e);
                    } else {
                        this.f20366b.f6160e.f20369e.f20348l.add(c3833h);
                    }
                } else {
                    C3833h c3833h3 = c1522h9.f6160e.f20369e;
                    arrayList2.add(c3833h3);
                    c3833h3.f20347k.add(c3833h);
                    this.f20366b.f6160e.f20372h.f20347k.add(c3833h);
                    this.f20366b.f6160e.f20373i.f20347k.add(c3833h);
                    c3833h.f20338b = true;
                    arrayList.add(c3832g2);
                    arrayList.add(c3832g);
                    c3832g2.f20348l.add(c3833h);
                    c3832g.f20348l.add(c3833h);
                }
            }
        }
        C1522h c1522h11 = this.f20366b;
        C1519e[] c1519eArr2 = c1522h11.f6141P;
        C1519e c1519e4 = c1519eArr2[0];
        C1519e c1519e5 = c1519e4.f6120f;
        if (c1519e5 != null && c1519eArr2[1].f6120f != null) {
            if (c1522h11.m3397v()) {
                c3832g2.f20342f = this.f20366b.f6141P[0].m3359d();
                c3832g.f20342f = -this.f20366b.f6141P[1].m3359d();
                return;
            }
            C3832g c3832gM11219h5 = AbstractC3845t.m11219h(this.f20366b.f6141P[0]);
            C3832g c3832gM11219h6 = AbstractC3845t.m11219h(this.f20366b.f6141P[1]);
            if (c3832gM11219h5 != null) {
                c3832gM11219h5.m11196b(this);
            }
            if (c3832gM11219h6 != null) {
                c3832gM11219h6.m11196b(this);
            }
            this.f20374j = EnumC3844s.CENTER;
            return;
        }
        if (c1519e5 != null) {
            C3832g c3832gM11219h7 = AbstractC3845t.m11219h(c1519e4);
            if (c3832gM11219h7 != null) {
                AbstractC3845t.m11218b(c3832g2, c3832gM11219h7, this.f20366b.f6141P[0].m3359d());
                m11221c(c3832g, c3832g2, 1, c3833h);
                return;
            }
            return;
        }
        C1519e c1519e6 = c1519eArr2[1];
        if (c1519e6.f6120f != null) {
            C3832g c3832gM11219h8 = AbstractC3845t.m11219h(c1519e6);
            if (c3832gM11219h8 != null) {
                AbstractC3845t.m11218b(c3832g, c3832gM11219h8, -this.f20366b.f6141P[1].m3359d());
                m11221c(c3832g2, c3832g, -1, c3833h);
                return;
            }
            return;
        }
        if ((c1522h11 instanceof C1515a) || (c1522h3 = c1522h11.f6145T) == null) {
            return;
        }
        AbstractC3845t.m11218b(c3832g2, c1522h3.f6158d.f20372h, c1522h11.m3391p());
        m11221c(c3832g, c3832g2, 1, c3833h);
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: e */
    public final void mo11183e() {
        C3832g c3832g = this.f20372h;
        if (c3832g.f20346j) {
            this.f20366b.f6150Y = c3832g.f20343g;
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: f */
    public final void mo11184f() {
        this.f20367c = null;
        this.f20372h.m11197c();
        this.f20373i.m11197c();
        this.f20369e.m11197c();
        this.f20371g = false;
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: k */
    public final boolean mo11186k() {
        return this.f20368d != EnumC1521g.MATCH_CONSTRAINT || this.f20366b.f6184r == 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m11211n() {
        this.f20371g = false;
        C3832g c3832g = this.f20372h;
        c3832g.m11197c();
        c3832g.f20346j = false;
        C3832g c3832g2 = this.f20373i;
        c3832g2.m11197c();
        c3832g2.f20346j = false;
        this.f20369e.f20346j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f20366b.f6167h0;
    }
}
