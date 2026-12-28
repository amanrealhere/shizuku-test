package p082d3;

import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.EnumC1521g;

/* JADX INFO: renamed from: d3.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3845t implements InterfaceC3829d {

    /* JADX INFO: renamed from: a */
    public int f20365a;

    /* JADX INFO: renamed from: b */
    public C1522h f20366b;

    /* JADX INFO: renamed from: c */
    public C3839n f20367c;

    /* JADX INFO: renamed from: d */
    public EnumC1521g f20368d;

    /* JADX INFO: renamed from: e */
    public final C3833h f20369e = new C3833h(this);

    /* JADX INFO: renamed from: f */
    public int f20370f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f20371g = false;

    /* JADX INFO: renamed from: h */
    public final C3832g f20372h = new C3832g(this);

    /* JADX INFO: renamed from: i */
    public final C3832g f20373i = new C3832g(this);

    /* JADX INFO: renamed from: j */
    public EnumC3844s f20374j = EnumC3844s.NONE;

    public AbstractC3845t(C1522h c1522h) {
        this.f20366b = c1522h;
    }

    /* JADX INFO: renamed from: b */
    public static void m11218b(C3832g c3832g, C3832g c3832g2, int i11) {
        c3832g.f20348l.add(c3832g2);
        c3832g.f20342f = i11;
        c3832g2.f20347k.add(c3832g);
    }

    /* JADX INFO: renamed from: h */
    public static C3832g m11219h(C1519e c1519e) {
        C1519e c1519e2 = c1519e.f6120f;
        if (c1519e2 == null) {
            return null;
        }
        C1522h c1522h = c1519e2.f6118d;
        int i11 = AbstractC3843r.f20364a[c1519e2.f6119e.ordinal()];
        if (i11 == 1) {
            return c1522h.f6158d.f20372h;
        }
        if (i11 == 2) {
            return c1522h.f6158d.f20373i;
        }
        if (i11 == 3) {
            return c1522h.f6160e.f20372h;
        }
        if (i11 == 4) {
            return c1522h.f6160e.f20356k;
        }
        if (i11 != 5) {
            return null;
        }
        return c1522h.f6160e.f20373i;
    }

    /* JADX INFO: renamed from: i */
    public static C3832g m11220i(C1519e c1519e, int i11) {
        C1519e c1519e2 = c1519e.f6120f;
        if (c1519e2 == null) {
            return null;
        }
        C1522h c1522h = c1519e2.f6118d;
        AbstractC3845t abstractC3845t = i11 == 0 ? c1522h.f6158d : c1522h.f6160e;
        int i12 = AbstractC3843r.f20364a[c1519e2.f6119e.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 5) {
                        return null;
                    }
                }
            }
            return abstractC3845t.f20373i;
        }
        return abstractC3845t.f20372h;
    }

    /* JADX INFO: renamed from: c */
    public final void m11221c(C3832g c3832g, C3832g c3832g2, int i11, C3833h c3833h) {
        c3832g.f20348l.add(c3832g2);
        c3832g.f20348l.add(this.f20369e);
        c3832g.f20344h = i11;
        c3832g.f20345i = c3833h;
        c3832g2.f20347k.add(c3832g);
        c3833h.f20347k.add(c3832g);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo11182d();

    /* JADX INFO: renamed from: e */
    public abstract void mo11183e();

    /* JADX INFO: renamed from: f */
    public abstract void mo11184f();

    /* JADX INFO: renamed from: g */
    public final int m11222g(int i11, int i12) {
        if (i12 == 0) {
            C1522h c1522h = this.f20366b;
            int i13 = c1522h.f6188v;
            int iMax = Math.max(c1522h.f6187u, i11);
            if (i13 > 0) {
                iMax = Math.min(i13, i11);
            }
            if (iMax != i11) {
                return iMax;
            }
        } else {
            C1522h c1522h2 = this.f20366b;
            int i14 = c1522h2.f6191y;
            int iMax2 = Math.max(c1522h2.f6190x, i11);
            if (i14 > 0) {
                iMax2 = Math.min(i14, i11);
            }
            if (iMax2 != i11) {
                return iMax2;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: j */
    public long mo11185j() {
        C3833h c3833h = this.f20369e;
        if (c3833h.f20346j) {
            return c3833h.f20343g;
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k */
    public abstract boolean mo11186k();

    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX INFO: renamed from: l */
    public final void m11223l(C1519e c1519e, C1519e c1519e2, int i11) {
        C3833h c3833h;
        float f11;
        int i12;
        C3832g c3832gM11219h = m11219h(c1519e);
        C3832g c3832gM11219h2 = m11219h(c1519e2);
        if (c3832gM11219h.f20346j && c3832gM11219h2.f20346j) {
            int iM3359d = c1519e.m3359d() + c3832gM11219h.f20343g;
            int iM3359d2 = c3832gM11219h2.f20343g - c1519e2.m3359d();
            int i13 = iM3359d2 - iM3359d;
            C3833h c3833h2 = this.f20369e;
            if (!c3833h2.f20346j) {
                EnumC1521g enumC1521g = this.f20368d;
                EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g == enumC1521g2) {
                    int i14 = this.f20365a;
                    if (i14 == 0) {
                        c3833h2.mo11198d(m11222g(i13, i11));
                    } else if (i14 == 1) {
                        c3833h2.mo11198d(Math.min(m11222g(c3833h2.f20349m, i11), i13));
                    } else if (i14 == 2) {
                        C1522h c1522h = this.f20366b;
                        C1522h c1522h2 = c1522h.f6145T;
                        if (c1522h2 != null) {
                            C3833h c3833h3 = (i11 == 0 ? c1522h2.f6158d : c1522h2.f6160e).f20369e;
                            if (c3833h3.f20346j) {
                                c3833h2.mo11198d(m11222g((int) ((c3833h3.f20343g * (i11 == 0 ? c1522h.f6189w : c1522h.f6192z)) + 0.5f), i11));
                            }
                        }
                    } else if (i14 == 3) {
                        C1522h c1522h3 = this.f20366b;
                        AbstractC3845t abstractC3845t = c1522h3.f6158d;
                        if (abstractC3845t.f20368d == enumC1521g2 && abstractC3845t.f20365a == 3) {
                            C3841p c3841p = c1522h3.f6160e;
                            if (c3841p.f20368d != enumC1521g2 || c3841p.f20365a != 3) {
                                if (i11 == 0) {
                                    abstractC3845t = c1522h3.f6160e;
                                }
                                c3833h = abstractC3845t.f20369e;
                                if (c3833h.f20346j) {
                                    f11 = c1522h3.f6148W;
                                    if (i11 == 1) {
                                        i12 = (int) ((c3833h.f20343g / f11) + 0.5f);
                                    } else {
                                        i12 = (int) ((f11 * c3833h.f20343g) + 0.5f);
                                    }
                                    c3833h2.mo11198d(i12);
                                }
                            }
                        } else {
                            if (i11 == 0) {
                                abstractC3845t = c1522h3.f6160e;
                            }
                            c3833h = abstractC3845t.f20369e;
                            if (c3833h.f20346j) {
                                f11 = c1522h3.f6148W;
                                if (i11 == 1) {
                                    i12 = (int) ((c3833h.f20343g / f11) + 0.5f);
                                } else {
                                    i12 = (int) ((f11 * c3833h.f20343g) + 0.5f);
                                }
                                c3833h2.mo11198d(i12);
                            }
                        }
                    }
                }
            }
            if (c3833h2.f20346j) {
                int i15 = c3833h2.f20343g;
                C3832g c3832g = this.f20373i;
                C3832g c3832g2 = this.f20372h;
                if (i15 == i13) {
                    c3832g2.mo11198d(iM3359d);
                    c3832g.mo11198d(iM3359d2);
                    return;
                }
                C1522h c1522h4 = this.f20366b;
                float f12 = i11 == 0 ? c1522h4.f6159d0 : c1522h4.f6161e0;
                if (c3832gM11219h == c3832gM11219h2) {
                    iM3359d = c3832gM11219h.f20343g;
                    iM3359d2 = c3832gM11219h2.f20343g;
                    f12 = 0.5f;
                }
                c3832g2.mo11198d((int) ((((iM3359d2 - iM3359d) - i15) * f12) + iM3359d + 0.5f));
                c3832g.mo11198d(c3832g2.f20343g + c3833h2.f20343g);
            }
        }
    }
}
