package p082d3;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p043c3.C1515a;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.C1525k;
import p043c3.EnumC1521g;
import p137f3.C4543i;

/* JADX INFO: renamed from: d3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3830e {

    /* JADX INFO: renamed from: a */
    public C1523i f20329a;

    /* JADX INFO: renamed from: b */
    public boolean f20330b;

    /* JADX INFO: renamed from: c */
    public boolean f20331c;

    /* JADX INFO: renamed from: d */
    public C1523i f20332d;

    /* JADX INFO: renamed from: e */
    public ArrayList f20333e;

    /* JADX INFO: renamed from: f */
    public C4543i f20334f;

    /* JADX INFO: renamed from: g */
    public C3827b f20335g;

    /* JADX INFO: renamed from: h */
    public ArrayList f20336h;

    /* JADX INFO: renamed from: a */
    public final void m11189a(C3832g c3832g, int i11, ArrayList arrayList, C3839n c3839n) {
        AbstractC3845t abstractC3845t = c3832g.f20340d;
        C3839n c3839n2 = abstractC3845t.f20367c;
        C3832g c3832g2 = abstractC3845t.f20373i;
        C3832g c3832g3 = abstractC3845t.f20372h;
        if (c3839n2 == null) {
            C1523i c1523i = this.f20329a;
            if (abstractC3845t == c1523i.f6158d || abstractC3845t == c1523i.f6160e) {
                return;
            }
            if (c3839n == null) {
                c3839n = new C3839n();
                c3839n.f20353a = null;
                c3839n.f20354b = new ArrayList();
                c3839n.f20353a = abstractC3845t;
                arrayList.add(c3839n);
            }
            abstractC3845t.f20367c = c3839n;
            c3839n.f20354b.add(abstractC3845t);
            for (InterfaceC3829d interfaceC3829d : c3832g3.f20347k) {
                if (interfaceC3829d instanceof C3832g) {
                    m11189a((C3832g) interfaceC3829d, i11, arrayList, c3839n);
                }
            }
            for (InterfaceC3829d interfaceC3829d2 : c3832g2.f20347k) {
                if (interfaceC3829d2 instanceof C3832g) {
                    m11189a((C3832g) interfaceC3829d2, i11, arrayList, c3839n);
                }
            }
            if (i11 == 1 && (abstractC3845t instanceof C3841p)) {
                for (InterfaceC3829d interfaceC3829d3 : ((C3841p) abstractC3845t).f20356k.f20347k) {
                    if (interfaceC3829d3 instanceof C3832g) {
                        m11189a((C3832g) interfaceC3829d3, i11, arrayList, c3839n);
                    }
                }
            }
            Iterator it = c3832g3.f20348l.iterator();
            while (it.hasNext()) {
                m11189a((C3832g) it.next(), i11, arrayList, c3839n);
            }
            Iterator it2 = c3832g2.f20348l.iterator();
            while (it2.hasNext()) {
                m11189a((C3832g) it2.next(), i11, arrayList, c3839n);
            }
            if (i11 == 1 && (abstractC3845t instanceof C3841p)) {
                Iterator it3 = ((C3841p) abstractC3845t).f20356k.f20348l.iterator();
                while (it3.hasNext()) {
                    m11189a((C3832g) it3.next(), i11, arrayList, c3839n);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11190b(C1523i c1523i) {
        float f11;
        EnumC1521g enumC1521g;
        int i11;
        EnumC1521g enumC1521g2;
        EnumC1521g enumC1521g3;
        EnumC1521g enumC1521g4;
        EnumC1521g enumC1521g5;
        ArrayList arrayList = c1523i.f6204p0;
        EnumC1521g[] enumC1521gArr = c1523i.f6144S;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1522h c1522h = (C1522h) it.next();
            EnumC1521g[] enumC1521gArr2 = c1522h.f6144S;
            C1519e[] c1519eArr = c1522h.f6141P;
            C1519e c1519e = c1522h.f6136K;
            C1519e c1519e2 = c1522h.f6134I;
            C1519e c1519e3 = c1522h.f6135J;
            C1519e c1519e4 = c1522h.f6133H;
            EnumC1521g enumC1521g6 = enumC1521gArr2[0];
            EnumC1521g enumC1521g7 = enumC1521gArr2[1];
            if (c1522h.f6165g0 == 8) {
                c1522h.f6152a = true;
            } else {
                float f12 = c1522h.f6189w;
                if (f12 < 1.0f && enumC1521g6 == EnumC1521g.MATCH_CONSTRAINT) {
                    c1522h.f6184r = 2;
                }
                float f13 = c1522h.f6192z;
                if (f13 < 1.0f) {
                    f11 = 1.0f;
                    if (enumC1521g7 == EnumC1521g.MATCH_CONSTRAINT) {
                        c1522h.f6185s = 2;
                    }
                } else {
                    f11 = 1.0f;
                }
                if (c1522h.f6148W > 0.0f) {
                    EnumC1521g enumC1521g8 = EnumC1521g.MATCH_CONSTRAINT;
                    if (enumC1521g6 == enumC1521g8 && (enumC1521g7 == EnumC1521g.WRAP_CONTENT || enumC1521g7 == EnumC1521g.FIXED)) {
                        c1522h.f6184r = 3;
                    } else if (enumC1521g7 == enumC1521g8 && (enumC1521g6 == EnumC1521g.WRAP_CONTENT || enumC1521g6 == EnumC1521g.FIXED)) {
                        c1522h.f6185s = 3;
                    } else if (enumC1521g6 == enumC1521g8 && enumC1521g7 == enumC1521g8) {
                        if (c1522h.f6184r == 0) {
                            c1522h.f6184r = 3;
                        }
                        if (c1522h.f6185s == 0) {
                            c1522h.f6185s = 3;
                        }
                    }
                }
                EnumC1521g enumC1521g9 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g6 == enumC1521g9 && c1522h.f6184r == 1 && (c1519e4.f6120f == null || c1519e3.f6120f == null)) {
                    enumC1521g6 = EnumC1521g.WRAP_CONTENT;
                }
                if (enumC1521g7 == enumC1521g9 && c1522h.f6185s == 1 && (c1519e2.f6120f == null || c1519e.f6120f == null)) {
                    enumC1521g7 = EnumC1521g.WRAP_CONTENT;
                }
                C3838m c3838m = c1522h.f6158d;
                c3838m.f20368d = enumC1521g6;
                int i12 = c1522h.f6184r;
                c3838m.f20365a = i12;
                C3841p c3841p = c1522h.f6160e;
                c3841p.f20368d = enumC1521g7;
                int i13 = c1522h.f6185s;
                c3841p.f20365a = i13;
                EnumC1521g enumC1521g10 = EnumC1521g.MATCH_PARENT;
                Iterator it2 = it;
                if ((enumC1521g6 == enumC1521g10 || enumC1521g6 == EnumC1521g.FIXED || enumC1521g6 == EnumC1521g.WRAP_CONTENT) && (enumC1521g7 == enumC1521g10 || enumC1521g7 == EnumC1521g.FIXED || enumC1521g7 == EnumC1521g.WRAP_CONTENT)) {
                    EnumC1521g enumC1521g11 = enumC1521g7;
                    int iM3390o = c1522h.m3390o();
                    if (enumC1521g6 == enumC1521g10) {
                        iM3390o = (c1523i.m3390o() - c1519e4.f6121g) - c1519e3.f6121g;
                        enumC1521g6 = EnumC1521g.FIXED;
                    }
                    int iM3386i = c1522h.m3386i();
                    if (enumC1521g11 == enumC1521g10) {
                        int iM3386i2 = (c1523i.m3386i() - c1519e2.f6121g) - c1519e.f6121g;
                        enumC1521g = EnumC1521g.FIXED;
                        i11 = iM3386i2;
                    } else {
                        enumC1521g = enumC1521g11;
                        i11 = iM3386i;
                    }
                    m11194f(c1522h, enumC1521g6, iM3390o, enumC1521g, i11);
                    c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                    c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                    c1522h.f6152a = true;
                } else {
                    if (enumC1521g6 != enumC1521g9 || (enumC1521g7 != (enumC1521g5 = EnumC1521g.WRAP_CONTENT) && enumC1521g7 != EnumC1521g.FIXED)) {
                        enumC1521g2 = enumC1521g7;
                    } else if (i12 == 3) {
                        if (enumC1521g7 == enumC1521g5) {
                            m11194f(c1522h, enumC1521g5, 0, enumC1521g5, 0);
                        }
                        int iM3386i3 = c1522h.m3386i();
                        int i14 = (int) ((iM3386i3 * c1522h.f6148W) + 0.5f);
                        EnumC1521g enumC1521g12 = EnumC1521g.FIXED;
                        m11194f(c1522h, enumC1521g12, i14, enumC1521g12, iM3386i3);
                        c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                        c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                        c1522h.f6152a = true;
                    } else if (i12 == 1) {
                        m11194f(c1522h, enumC1521g5, 0, enumC1521g7, 0);
                        c1522h.f6158d.f20369e.f20349m = c1522h.m3390o();
                    } else {
                        enumC1521g2 = enumC1521g7;
                        if (i12 == 2) {
                            EnumC1521g enumC1521g13 = enumC1521gArr[0];
                            EnumC1521g enumC1521g14 = EnumC1521g.FIXED;
                            if (enumC1521g13 == enumC1521g14 || enumC1521g13 == enumC1521g10) {
                                m11194f(c1522h, enumC1521g14, (int) ((f12 * c1523i.m3390o()) + 0.5f), enumC1521g2, c1522h.m3386i());
                                c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                                c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                                c1522h.f6152a = true;
                            }
                        } else if (c1519eArr[0].f6120f == null || c1519eArr[1].f6120f == null) {
                            m11194f(c1522h, enumC1521g5, 0, enumC1521g2, 0);
                            c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                            c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                            c1522h.f6152a = true;
                        }
                    }
                    if (enumC1521g2 != enumC1521g9 || (enumC1521g6 != (enumC1521g4 = EnumC1521g.WRAP_CONTENT) && enumC1521g6 != EnumC1521g.FIXED)) {
                        enumC1521g3 = enumC1521g2;
                    } else if (i13 == 3) {
                        if (enumC1521g6 == enumC1521g4) {
                            m11194f(c1522h, enumC1521g4, 0, enumC1521g4, 0);
                        }
                        int iM3390o2 = c1522h.m3390o();
                        float f14 = c1522h.f6148W;
                        if (c1522h.f6149X == -1) {
                            f14 = f11 / f14;
                        }
                        EnumC1521g enumC1521g15 = EnumC1521g.FIXED;
                        m11194f(c1522h, enumC1521g15, iM3390o2, enumC1521g15, (int) ((iM3390o2 * f14) + 0.5f));
                        c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                        c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                        c1522h.f6152a = true;
                    } else if (i13 == 1) {
                        m11194f(c1522h, enumC1521g6, 0, enumC1521g4, 0);
                        c1522h.f6160e.f20369e.f20349m = c1522h.m3386i();
                    } else {
                        EnumC1521g enumC1521g16 = enumC1521g6;
                        if (i13 == 2) {
                            EnumC1521g enumC1521g17 = enumC1521gArr[1];
                            EnumC1521g enumC1521g18 = enumC1521g2;
                            EnumC1521g enumC1521g19 = EnumC1521g.FIXED;
                            if (enumC1521g17 == enumC1521g19 || enumC1521g17 == enumC1521g10) {
                                m11194f(c1522h, enumC1521g16, c1522h.m3390o(), enumC1521g19, (int) ((f13 * c1523i.m3386i()) + 0.5f));
                                c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                                c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                                c1522h.f6152a = true;
                            } else {
                                enumC1521g3 = enumC1521g18;
                                enumC1521g6 = enumC1521g16;
                            }
                        } else {
                            enumC1521g6 = enumC1521g16;
                            EnumC1521g enumC1521g20 = enumC1521g2;
                            if (c1519eArr[2].f6120f == null || c1519eArr[3].f6120f == null) {
                                m11194f(c1522h, enumC1521g4, 0, enumC1521g20, 0);
                                c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                                c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                                c1522h.f6152a = true;
                            } else {
                                enumC1521g3 = enumC1521g20;
                            }
                        }
                    }
                    if (enumC1521g6 == enumC1521g9 && enumC1521g3 == enumC1521g9) {
                        if (i12 == 1 || i13 == 1) {
                            EnumC1521g enumC1521g21 = EnumC1521g.WRAP_CONTENT;
                            m11194f(c1522h, enumC1521g21, 0, enumC1521g21, 0);
                            c1522h.f6158d.f20369e.f20349m = c1522h.m3390o();
                            c1522h.f6160e.f20369e.f20349m = c1522h.m3386i();
                        } else if (i13 == 2 && i12 == 2) {
                            EnumC1521g enumC1521g22 = enumC1521gArr[0];
                            EnumC1521g enumC1521g23 = EnumC1521g.FIXED;
                            if (enumC1521g22 == enumC1521g23 && enumC1521gArr[1] == enumC1521g23) {
                                m11194f(c1522h, enumC1521g23, (int) ((f12 * c1523i.m3390o()) + 0.5f), enumC1521g23, (int) ((f13 * c1523i.m3386i()) + 0.5f));
                                c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                                c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                                c1522h.f6152a = true;
                            }
                        }
                    }
                }
                it = it2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11191c() {
        C1523i c1523i = this.f20329a;
        ArrayList arrayList = this.f20336h;
        ArrayList<AbstractC3845t> arrayList2 = this.f20333e;
        arrayList2.clear();
        C1523i c1523i2 = this.f20332d;
        c1523i2.f6158d.mo11184f();
        c1523i2.f6160e.mo11184f();
        arrayList2.add(c1523i2.f6158d);
        arrayList2.add(c1523i2.f6160e);
        HashSet hashSet = null;
        for (C1522h c1522h : c1523i2.f6204p0) {
            if (c1522h instanceof C1525k) {
                C3835j c3835j = new C3835j(c1522h);
                c1522h.f6158d.mo11184f();
                c1522h.f6160e.mo11184f();
                c3835j.f20370f = ((C1525k) c1522h).f6220t0;
                arrayList2.add(c3835j);
            } else {
                if (c1522h.m3397v()) {
                    if (c1522h.f6154b == null) {
                        c1522h.f6154b = new C3828c(c1522h, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c1522h.f6154b);
                } else {
                    arrayList2.add(c1522h.f6158d);
                }
                if (c1522h.m3398w()) {
                    if (c1522h.f6156c == null) {
                        c1522h.f6156c = new C3828c(c1522h, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c1522h.f6156c);
                } else {
                    arrayList2.add(c1522h.f6160e);
                }
                if (c1522h instanceof C1515a) {
                    arrayList2.add(new C3836k(c1522h));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((AbstractC3845t) it.next()).mo11184f();
        }
        for (AbstractC3845t abstractC3845t : arrayList2) {
            if (abstractC3845t.f20366b != c1523i2) {
                abstractC3845t.mo11182d();
            }
        }
        arrayList.clear();
        m11193e(c1523i.f6158d, 0, arrayList);
        m11193e(c1523i.f6160e, 1, arrayList);
        this.f20330b = false;
    }

    /* JADX INFO: renamed from: d */
    public final int m11192d(C1523i c1523i, int i11) {
        ArrayList arrayList;
        int i12;
        long jMo11185j;
        float f11;
        long j11;
        ArrayList arrayList2 = this.f20336h;
        int size = arrayList2.size();
        long j12 = 0;
        int i13 = 0;
        long jMax = 0;
        while (i13 < size) {
            AbstractC3845t abstractC3845t = ((C3839n) arrayList2.get(i13)).f20353a;
            if (!(abstractC3845t instanceof C3828c) ? !(i11 != 0 ? (abstractC3845t instanceof C3841p) : (abstractC3845t instanceof C3838m)) : ((C3828c) abstractC3845t).f20370f != i11) {
                C3832g c3832g = (i11 == 0 ? c1523i.f6158d : c1523i.f6160e).f20372h;
                C3832g c3832g2 = (i11 == 0 ? c1523i.f6158d : c1523i.f6160e).f20373i;
                C3832g c3832g3 = abstractC3845t.f20372h;
                C3832g c3832g4 = abstractC3845t.f20373i;
                boolean zContains = c3832g3.f20348l.contains(c3832g);
                boolean zContains2 = c3832g4.f20348l.contains(c3832g2);
                long jMo11185j2 = abstractC3845t.mo11185j();
                if (zContains && zContains2) {
                    long jM11213b = C3839n.m11213b(c3832g3, j12);
                    arrayList = arrayList2;
                    long jM11212a = C3839n.m11212a(c3832g4, j12);
                    long j13 = jM11213b - jMo11185j2;
                    int i14 = c3832g4.f20342f;
                    i12 = i13;
                    if (j13 >= (-i14)) {
                        j13 += (long) i14;
                    }
                    long j14 = c3832g3.f20342f;
                    long j15 = ((-jM11212a) - jMo11185j2) - j14;
                    if (j15 >= j14) {
                        j15 -= j14;
                    }
                    C1522h c1522h = abstractC3845t.f20366b;
                    if (i11 == 0) {
                        f11 = c1522h.f6159d0;
                    } else if (i11 == 1) {
                        f11 = c1522h.f6161e0;
                    } else {
                        c1522h.getClass();
                        f11 = -1.0f;
                    }
                    if (f11 > 0.0f) {
                        j11 = (long) ((j13 / (1.0f - f11)) + (j15 / f11));
                    } else {
                        j11 = 0;
                    }
                    float f12 = j11;
                    jMo11185j = (((long) c3832g3.f20342f) + ((((long) ((f12 * f11) + 0.5f)) + jMo11185j2) + ((long) AbstractC2834b.m8484a(1.0f, f11, f12, 0.5f)))) - ((long) c3832g4.f20342f);
                } else {
                    arrayList = arrayList2;
                    i12 = i13;
                    if (zContains) {
                        jMo11185j = Math.max(C3839n.m11213b(c3832g3, c3832g3.f20342f), ((long) c3832g3.f20342f) + jMo11185j2);
                    } else if (zContains2) {
                        jMo11185j = Math.max(-C3839n.m11212a(c3832g4, c3832g4.f20342f), ((long) (-c3832g4.f20342f)) + jMo11185j2);
                    } else {
                        jMo11185j = (abstractC3845t.mo11185j() + ((long) c3832g3.f20342f)) - ((long) c3832g4.f20342f);
                    }
                }
            } else {
                arrayList = arrayList2;
                jMo11185j = j12;
                i12 = i13;
            }
            jMax = Math.max(jMax, jMo11185j);
            i13 = i12 + 1;
            arrayList2 = arrayList;
            j12 = 0;
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: e */
    public final void m11193e(AbstractC3845t abstractC3845t, int i11, ArrayList arrayList) {
        C3832g c3832g = abstractC3845t.f20372h;
        C3832g c3832g2 = abstractC3845t.f20373i;
        for (InterfaceC3829d interfaceC3829d : c3832g.f20347k) {
            if (interfaceC3829d instanceof C3832g) {
                m11189a((C3832g) interfaceC3829d, i11, arrayList, null);
            } else if (interfaceC3829d instanceof AbstractC3845t) {
                m11189a(((AbstractC3845t) interfaceC3829d).f20372h, i11, arrayList, null);
            }
        }
        for (InterfaceC3829d interfaceC3829d2 : c3832g2.f20347k) {
            if (interfaceC3829d2 instanceof C3832g) {
                m11189a((C3832g) interfaceC3829d2, i11, arrayList, null);
            } else if (interfaceC3829d2 instanceof AbstractC3845t) {
                m11189a(((AbstractC3845t) interfaceC3829d2).f20373i, i11, arrayList, null);
            }
        }
        if (i11 == 1) {
            for (InterfaceC3829d interfaceC3829d3 : ((C3841p) abstractC3845t).f20356k.f20347k) {
                if (interfaceC3829d3 instanceof C3832g) {
                    m11189a((C3832g) interfaceC3829d3, i11, arrayList, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11194f(C1522h c1522h, EnumC1521g enumC1521g, int i11, EnumC1521g enumC1521g2, int i12) {
        C3827b c3827b = this.f20335g;
        c3827b.f20317a = enumC1521g;
        c3827b.f20318b = enumC1521g2;
        c3827b.f20319c = i11;
        c3827b.f20320d = i12;
        this.f20334f.m11972b(c1522h, c3827b);
        c1522h.m3377K(c3827b.f20321e);
        c1522h.m3374H(c3827b.f20322f);
        c1522h.f6130E = c3827b.f20324h;
        int i13 = c3827b.f20323g;
        c1522h.f6153a0 = i13;
        c1522h.f6130E = i13 > 0;
    }

    /* JADX INFO: renamed from: g */
    public final void m11195g() {
        C3830e c3830e;
        C3826a c3826a;
        for (C1522h c1522h : this.f20329a.f6204p0) {
            if (!c1522h.f6152a) {
                EnumC1521g[] enumC1521gArr = c1522h.f6144S;
                boolean z9 = false;
                EnumC1521g enumC1521g = enumC1521gArr[0];
                EnumC1521g enumC1521g2 = enumC1521gArr[1];
                int i11 = c1522h.f6184r;
                int i12 = c1522h.f6185s;
                EnumC1521g enumC1521g3 = EnumC1521g.WRAP_CONTENT;
                boolean z11 = enumC1521g == enumC1521g3 || (enumC1521g == EnumC1521g.MATCH_CONSTRAINT && i11 == 1);
                if (enumC1521g2 == enumC1521g3 || (enumC1521g2 == EnumC1521g.MATCH_CONSTRAINT && i12 == 1)) {
                    z9 = true;
                }
                C3833h c3833h = c1522h.f6158d.f20369e;
                boolean z12 = c3833h.f20346j;
                C3833h c3833h2 = c1522h.f6160e.f20369e;
                boolean z13 = c3833h2.f20346j;
                if (z12 && z13) {
                    EnumC1521g enumC1521g4 = EnumC1521g.FIXED;
                    c3830e = this;
                    c3830e.m11194f(c1522h, enumC1521g4, c3833h.f20343g, enumC1521g4, c3833h2.f20343g);
                    c1522h.f6152a = true;
                } else if (z12 && z9) {
                    c3830e = this;
                    c3830e.m11194f(c1522h, EnumC1521g.FIXED, c3833h.f20343g, enumC1521g3, c3833h2.f20343g);
                    if (enumC1521g2 == EnumC1521g.MATCH_CONSTRAINT) {
                        c1522h.f6160e.f20369e.f20349m = c1522h.m3386i();
                    } else {
                        c1522h.f6160e.f20369e.mo11198d(c1522h.m3386i());
                        c1522h.f6152a = true;
                    }
                } else {
                    c3830e = this;
                    if (z13 && z11) {
                        c3830e.m11194f(c1522h, enumC1521g3, c3833h.f20343g, EnumC1521g.FIXED, c3833h2.f20343g);
                        if (enumC1521g == EnumC1521g.MATCH_CONSTRAINT) {
                            c1522h.f6158d.f20369e.f20349m = c1522h.m3390o();
                        } else {
                            c1522h.f6158d.f20369e.mo11198d(c1522h.m3390o());
                            c1522h.f6152a = true;
                        }
                    }
                }
                if (c1522h.f6152a && (c3826a = c1522h.f6160e.f20357l) != null) {
                    c3826a.mo11198d(c1522h.f6153a0);
                }
                this = c3830e;
            }
        }
    }
}
