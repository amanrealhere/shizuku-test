package p082d3;

import java.util.ArrayList;
import java.util.HashSet;
import p043c3.C1515a;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.C1525k;
import p043c3.EnumC1518d;
import p043c3.EnumC1521g;
import p137f3.C4543i;

/* JADX INFO: renamed from: d3.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3834i {

    /* JADX INFO: renamed from: a */
    public static final C3827b f20350a = new C3827b();

    /* JADX INFO: renamed from: a */
    public static boolean m11199a(C1522h c1522h) {
        EnumC1521g enumC1521g;
        EnumC1521g enumC1521g2;
        EnumC1521g[] enumC1521gArr = c1522h.f6144S;
        EnumC1521g enumC1521g3 = enumC1521gArr[0];
        EnumC1521g enumC1521g4 = enumC1521gArr[1];
        C1522h c1522h2 = c1522h.f6145T;
        C1523i c1523i = c1522h2 != null ? (C1523i) c1522h2 : null;
        if (c1523i != null) {
            EnumC1521g enumC1521g5 = c1523i.f6144S[0];
            EnumC1521g enumC1521g6 = EnumC1521g.FIXED;
        }
        if (c1523i != null) {
            EnumC1521g enumC1521g7 = c1523i.f6144S[1];
            EnumC1521g enumC1521g8 = EnumC1521g.FIXED;
        }
        EnumC1521g enumC1521g9 = EnumC1521g.FIXED;
        boolean z9 = enumC1521g3 == enumC1521g9 || c1522h.mo3354y() || enumC1521g3 == EnumC1521g.WRAP_CONTENT || (enumC1521g3 == (enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT) && c1522h.f6184r == 0 && c1522h.f6148W == 0.0f && c1522h.m3393r(0)) || (enumC1521g3 == enumC1521g2 && c1522h.f6184r == 1 && c1522h.m3394s(0, c1522h.m3390o()));
        boolean z11 = enumC1521g4 == enumC1521g9 || c1522h.mo3355z() || enumC1521g4 == EnumC1521g.WRAP_CONTENT || (enumC1521g4 == (enumC1521g = EnumC1521g.MATCH_CONSTRAINT) && c1522h.f6185s == 0 && c1522h.f6148W == 0.0f && c1522h.m3393r(1)) || (enumC1521g4 == enumC1521g && c1522h.f6185s == 1 && c1522h.m3394s(1, c1522h.m3386i()));
        return (c1522h.f6148W > 0.0f && (z9 || z11)) || (z9 && z11);
    }

    /* JADX INFO: renamed from: b */
    public static C3842q m11200b(C1522h c1522h, int i11, ArrayList arrayList, C3842q c3842q) {
        int i12;
        int i13 = i11 == 0 ? c1522h.f6179n0 : c1522h.f6181o0;
        if (i13 != -1 && (c3842q == null || i13 != c3842q.f20360b)) {
            for (int i14 = 0; i14 < arrayList.size(); i14++) {
                C3842q c3842q2 = (C3842q) arrayList.get(i14);
                if (c3842q2.f20360b == i13) {
                    if (c3842q != null) {
                        c3842q.m11217c(i11, c3842q2);
                        arrayList.remove(c3842q);
                    }
                    c3842q = c3842q2;
                    break;
                }
            }
        } else if (i13 != -1) {
            return c3842q;
        }
        if (c3842q == null) {
            if (c1522h instanceof C1515a) {
                C1515a c1515a = (C1515a) c1522h;
                int i15 = 0;
                while (true) {
                    if (i15 >= c1515a.f6092q0) {
                        i12 = -1;
                        break;
                    }
                    C1522h c1522h2 = c1515a.f6091p0[i15];
                    if ((i11 == 0 && (i12 = c1522h2.f6179n0) != -1) || (i11 == 1 && (i12 = c1522h2.f6181o0) != -1)) {
                        break;
                    }
                    i15++;
                }
                if (i12 != -1) {
                    for (int i16 = 0; i16 < arrayList.size(); i16++) {
                        C3842q c3842q3 = (C3842q) arrayList.get(i16);
                        if (c3842q3.f20360b == i12) {
                            c3842q = c3842q3;
                            break;
                        }
                    }
                }
            }
            if (c3842q == null) {
                c3842q = new C3842q();
                c3842q.f20359a = new ArrayList();
                c3842q.f20362d = null;
                c3842q.f20363e = -1;
                int i17 = C3842q.f20358f;
                C3842q.f20358f = i17 + 1;
                c3842q.f20360b = i17;
                c3842q.f20361c = i11;
            }
            arrayList.add(c3842q);
        }
        int i18 = c3842q.f20360b;
        ArrayList arrayList2 = c3842q.f20359a;
        if (arrayList2.contains(c1522h)) {
            return c3842q;
        }
        arrayList2.add(c1522h);
        if (c1522h instanceof C1525k) {
            C1525k c1525k = (C1525k) c1522h;
            c1525k.f6219s0.m3357b(c1525k.f6220t0 == 0 ? 1 : 0, c3842q, arrayList);
        }
        if (i11 == 0) {
            c1522h.f6179n0 = i18;
            c1522h.f6133H.m3357b(i11, c3842q, arrayList);
            c1522h.f6135J.m3357b(i11, c3842q, arrayList);
        } else {
            c1522h.f6181o0 = i18;
            c1522h.f6134I.m3357b(i11, c3842q, arrayList);
            c1522h.f6137L.m3357b(i11, c3842q, arrayList);
            c1522h.f6136K.m3357b(i11, c3842q, arrayList);
        }
        c1522h.f6140O.m3357b(i11, c3842q, arrayList);
        return c3842q;
    }

    /* JADX INFO: renamed from: c */
    public static void m11201c(int i11, C1522h c1522h, C4543i c4543i, boolean z9) {
        C1519e c1519e;
        C1519e c1519e2;
        char c11;
        C1519e c1519e3;
        C1519e c1519e4;
        if (c1522h.f6176m) {
            return;
        }
        if (!(c1522h instanceof C1523i) && c1522h.m3399x() && m11199a(c1522h)) {
            C1523i.m3400R(c1522h, c4543i, new C3827b());
        }
        C1519e c1519eMo3384g = c1522h.mo3384g(EnumC1518d.LEFT);
        C1519e c1519eMo3384g2 = c1522h.mo3384g(EnumC1518d.RIGHT);
        int iM3358c = c1519eMo3384g.m3358c();
        int iM3358c2 = c1519eMo3384g2.m3358c();
        HashSet<C1519e> hashSet = c1519eMo3384g.f6115a;
        if (hashSet != null && c1519eMo3384g.f6117c) {
            for (C1519e c1519e5 : hashSet) {
                C1522h c1522h2 = c1519e5.f6118d;
                int i12 = i11 + 1;
                boolean zM11199a = m11199a(c1522h2);
                C1519e c1519e6 = c1522h2.f6133H;
                C1519e c1519e7 = c1522h2.f6135J;
                if (c1522h2.m3399x() && zM11199a) {
                    c11 = 0;
                    C1523i.m3400R(c1522h2, c4543i, new C3827b());
                } else {
                    c11 = 0;
                }
                char c12 = ((c1519e5 == c1519e6 && (c1519e4 = c1519e7.f6120f) != null && c1519e4.f6117c) || (c1519e5 == c1519e7 && (c1519e3 = c1519e6.f6120f) != null && c1519e3.f6117c)) ? (char) 1 : c11;
                EnumC1521g enumC1521g = c1522h2.f6144S[c11];
                EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g != enumC1521g2 || zM11199a) {
                    if (!c1522h2.m3399x()) {
                        if (c1519e5 == c1519e6 && c1519e7.f6120f == null) {
                            int iM3359d = c1519e6.m3359d() + iM3358c;
                            c1522h2.m3372F(iM3359d, c1522h2.m3390o() + iM3359d);
                            m11201c(i12, c1522h2, c4543i, z9);
                        } else if (c1519e5 == c1519e7 && c1519e6.f6120f == null) {
                            int iM3359d2 = iM3358c - c1519e7.m3359d();
                            c1522h2.m3372F(iM3359d2 - c1522h2.m3390o(), iM3359d2);
                            m11201c(i12, c1522h2, c4543i, z9);
                        } else if (c12 != 0 && !c1522h2.m3397v()) {
                            m11202d(i12, c1522h2, c4543i, z9);
                        }
                    }
                } else if (enumC1521g == enumC1521g2 && c1522h2.f6188v >= 0 && c1522h2.f6187u >= 0 && (c1522h2.f6165g0 == 8 || (c1522h2.f6184r == 0 && c1522h2.f6148W == 0.0f))) {
                    if (!c1522h2.m3397v() && c12 != 0 && !c1522h2.m3397v()) {
                        m11203e(i12, c1522h, c4543i, c1522h2, z9);
                    }
                }
            }
        }
        if (c1522h instanceof C1525k) {
            return;
        }
        HashSet<C1519e> hashSet2 = c1519eMo3384g2.f6115a;
        if (hashSet2 != null && c1519eMo3384g2.f6117c) {
            for (C1519e c1519e8 : hashSet2) {
                C1522h c1522h3 = c1519e8.f6118d;
                int i13 = i11 + 1;
                boolean zM11199a2 = m11199a(c1522h3);
                C1519e c1519e9 = c1522h3.f6133H;
                C1519e c1519e10 = c1522h3.f6135J;
                if (c1522h3.m3399x() && zM11199a2) {
                    C1523i.m3400R(c1522h3, c4543i, new C3827b());
                }
                boolean z11 = (c1519e8 == c1519e9 && (c1519e2 = c1519e10.f6120f) != null && c1519e2.f6117c) || (c1519e8 == c1519e10 && (c1519e = c1519e9.f6120f) != null && c1519e.f6117c);
                EnumC1521g enumC1521g3 = c1522h3.f6144S[0];
                EnumC1521g enumC1521g4 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g3 != enumC1521g4 || zM11199a2) {
                    if (!c1522h3.m3399x()) {
                        if (c1519e8 == c1519e9 && c1519e10.f6120f == null) {
                            int iM3359d3 = c1519e9.m3359d() + iM3358c2;
                            c1522h3.m3372F(iM3359d3, c1522h3.m3390o() + iM3359d3);
                            m11201c(i13, c1522h3, c4543i, z9);
                        } else if (c1519e8 == c1519e10 && c1519e9.f6120f == null) {
                            int iM3359d4 = iM3358c2 - c1519e10.m3359d();
                            c1522h3.m3372F(iM3359d4 - c1522h3.m3390o(), iM3359d4);
                            m11201c(i13, c1522h3, c4543i, z9);
                        } else if (z11 && !c1522h3.m3397v()) {
                            m11202d(i13, c1522h3, c4543i, z9);
                        }
                    }
                } else if (enumC1521g3 == enumC1521g4 && c1522h3.f6188v >= 0 && c1522h3.f6187u >= 0) {
                    if (c1522h3.f6165g0 == 8 || (c1522h3.f6184r == 0 && c1522h3.f6148W == 0.0f)) {
                        if (!c1522h3.m3397v() && z11 && !c1522h3.m3397v()) {
                            m11203e(i13, c1522h, c4543i, c1522h3, z9);
                        }
                    }
                }
            }
        }
        c1522h.f6176m = true;
    }

    /* JADX INFO: renamed from: d */
    public static void m11202d(int i11, C1522h c1522h, C4543i c4543i, boolean z9) {
        float f11 = c1522h.f6159d0;
        C1519e c1519e = c1522h.f6133H;
        int iM3358c = c1519e.f6120f.m3358c();
        C1519e c1519e2 = c1522h.f6135J;
        int iM3358c2 = c1519e2.f6120f.m3358c();
        int iM3359d = c1519e.m3359d() + iM3358c;
        int iM3359d2 = iM3358c2 - c1519e2.m3359d();
        if (iM3358c == iM3358c2) {
            f11 = 0.5f;
        } else {
            iM3358c = iM3359d;
            iM3358c2 = iM3359d2;
        }
        int iM3390o = c1522h.m3390o();
        int i12 = (iM3358c2 - iM3358c) - iM3390o;
        if (iM3358c > iM3358c2) {
            i12 = (iM3358c - iM3358c2) - iM3390o;
        }
        int i13 = ((int) (i12 > 0 ? (f11 * i12) + 0.5f : f11 * i12)) + iM3358c;
        int i14 = i13 + iM3390o;
        if (iM3358c > iM3358c2) {
            i14 = i13 - iM3390o;
        }
        c1522h.m3372F(i13, i14);
        m11201c(i11 + 1, c1522h, c4543i, z9);
    }

    /* JADX INFO: renamed from: e */
    public static void m11203e(int i11, C1522h c1522h, C4543i c4543i, C1522h c1522h2, boolean z9) {
        float f11 = c1522h2.f6159d0;
        C1519e c1519e = c1522h2.f6133H;
        int iM3359d = c1519e.m3359d() + c1519e.f6120f.m3358c();
        C1519e c1519e2 = c1522h2.f6135J;
        int iM3358c = c1519e2.f6120f.m3358c() - c1519e2.m3359d();
        if (iM3358c >= iM3359d) {
            int iM3390o = c1522h2.m3390o();
            if (c1522h2.f6165g0 != 8) {
                int i12 = c1522h2.f6184r;
                if (i12 == 2) {
                    iM3390o = (int) (c1522h2.f6159d0 * 0.5f * (c1522h instanceof C1523i ? c1522h.m3390o() : c1522h.f6145T.m3390o()));
                } else if (i12 == 0) {
                    iM3390o = iM3358c - iM3359d;
                }
                iM3390o = Math.max(c1522h2.f6187u, iM3390o);
                int i13 = c1522h2.f6188v;
                if (i13 > 0) {
                    iM3390o = Math.min(i13, iM3390o);
                }
            }
            int i14 = iM3359d + ((int) ((f11 * ((iM3358c - iM3359d) - iM3390o)) + 0.5f));
            c1522h2.m3372F(i14, iM3390o + i14);
            m11201c(i11 + 1, c1522h2, c4543i, z9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m11204f(int i11, C1522h c1522h, C4543i c4543i) {
        float f11 = c1522h.f6161e0;
        C1519e c1519e = c1522h.f6134I;
        int iM3358c = c1519e.f6120f.m3358c();
        C1519e c1519e2 = c1522h.f6136K;
        int iM3358c2 = c1519e2.f6120f.m3358c();
        int iM3359d = c1519e.m3359d() + iM3358c;
        int iM3359d2 = iM3358c2 - c1519e2.m3359d();
        if (iM3358c == iM3358c2) {
            f11 = 0.5f;
        } else {
            iM3358c = iM3359d;
            iM3358c2 = iM3359d2;
        }
        int iM3386i = c1522h.m3386i();
        int i12 = (iM3358c2 - iM3358c) - iM3386i;
        if (iM3358c > iM3358c2) {
            i12 = (iM3358c - iM3358c2) - iM3386i;
        }
        int i13 = (int) (i12 > 0 ? (f11 * i12) + 0.5f : f11 * i12);
        int i14 = iM3358c + i13;
        int i15 = i14 + iM3386i;
        if (iM3358c > iM3358c2) {
            i14 = iM3358c - i13;
            i15 = i14 - iM3386i;
        }
        c1522h.m3373G(i14, i15);
        m11207i(i11 + 1, c1522h, c4543i);
    }

    /* JADX INFO: renamed from: g */
    public static void m11205g(int i11, C1522h c1522h, C4543i c4543i, C1522h c1522h2) {
        float f11 = c1522h2.f6161e0;
        C1519e c1519e = c1522h2.f6134I;
        int iM3359d = c1519e.m3359d() + c1519e.f6120f.m3358c();
        C1519e c1519e2 = c1522h2.f6136K;
        int iM3358c = c1519e2.f6120f.m3358c() - c1519e2.m3359d();
        if (iM3358c >= iM3359d) {
            int iM3386i = c1522h2.m3386i();
            if (c1522h2.f6165g0 != 8) {
                int i12 = c1522h2.f6185s;
                if (i12 == 2) {
                    iM3386i = (int) (f11 * 0.5f * (c1522h instanceof C1523i ? c1522h.m3386i() : c1522h.f6145T.m3386i()));
                } else if (i12 == 0) {
                    iM3386i = iM3358c - iM3359d;
                }
                iM3386i = Math.max(c1522h2.f6190x, iM3386i);
                int i13 = c1522h2.f6191y;
                if (i13 > 0) {
                    iM3386i = Math.min(i13, iM3386i);
                }
            }
            int i14 = iM3359d + ((int) ((f11 * ((iM3358c - iM3359d) - iM3386i)) + 0.5f));
            c1522h2.m3373G(i14, iM3386i + i14);
            m11207i(i11 + 1, c1522h2, c4543i);
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m11206h(EnumC1521g enumC1521g, EnumC1521g enumC1521g2, EnumC1521g enumC1521g3, EnumC1521g enumC1521g4) {
        EnumC1521g enumC1521g5;
        EnumC1521g enumC1521g6;
        EnumC1521g enumC1521g7 = EnumC1521g.FIXED;
        return (enumC1521g3 == enumC1521g7 || enumC1521g3 == (enumC1521g6 = EnumC1521g.WRAP_CONTENT) || (enumC1521g3 == EnumC1521g.MATCH_PARENT && enumC1521g != enumC1521g6)) || (enumC1521g4 == enumC1521g7 || enumC1521g4 == (enumC1521g5 = EnumC1521g.WRAP_CONTENT) || (enumC1521g4 == EnumC1521g.MATCH_PARENT && enumC1521g2 != enumC1521g5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX INFO: renamed from: i */
    public static void m11207i(int i11, C1522h c1522h, C4543i c4543i) {
        boolean z9;
        C1519e c1519e;
        C1519e c1519e2;
        float f11;
        C1519e c1519e3;
        C1519e c1519e4;
        if (c1522h.f6178n) {
            return;
        }
        if (!(c1522h instanceof C1523i) && c1522h.m3399x() && m11199a(c1522h)) {
            C1523i.m3400R(c1522h, c4543i, new C3827b());
        }
        C1519e c1519eMo3384g = c1522h.mo3384g(EnumC1518d.TOP);
        C1519e c1519eMo3384g2 = c1522h.mo3384g(EnumC1518d.BOTTOM);
        int iM3358c = c1519eMo3384g.m3358c();
        int iM3358c2 = c1519eMo3384g2.m3358c();
        HashSet<C1519e> hashSet = c1519eMo3384g.f6115a;
        char c11 = 1;
        if (hashSet != null && c1519eMo3384g.f6117c) {
            for (C1519e c1519e5 : hashSet) {
                C1522h c1522h2 = c1519e5.f6118d;
                int i12 = i11 + 1;
                boolean zM11199a = m11199a(c1522h2);
                C1519e c1519e6 = c1522h2.f6134I;
                C1519e c1519e7 = c1522h2.f6136K;
                if (c1522h2.m3399x() && zM11199a) {
                    f11 = 0.0f;
                    C1523i.m3400R(c1522h2, c4543i, new C3827b());
                } else {
                    f11 = 0.0f;
                }
                char c12 = ((c1519e5 == c1519e6 && (c1519e4 = c1519e7.f6120f) != null && c1519e4.f6117c) || (c1519e5 == c1519e7 && (c1519e3 = c1519e6.f6120f) != null && c1519e3.f6117c)) ? c11 : (char) 0;
                EnumC1521g enumC1521g = c1522h2.f6144S[c11];
                char c13 = c11;
                EnumC1521g enumC1521g2 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g != enumC1521g2 || zM11199a) {
                    if (!c1522h2.m3399x()) {
                        if (c1519e5 == c1519e6 && c1519e7.f6120f == null) {
                            int iM3359d = c1519e6.m3359d() + iM3358c;
                            c1522h2.m3373G(iM3359d, c1522h2.m3386i() + iM3359d);
                            m11207i(i12, c1522h2, c4543i);
                        } else if (c1519e5 == c1519e7 && c1519e6.f6120f == null) {
                            int iM3359d2 = iM3358c - c1519e7.m3359d();
                            c1522h2.m3373G(iM3359d2 - c1522h2.m3386i(), iM3359d2);
                            m11207i(i12, c1522h2, c4543i);
                        } else if (c12 != 0 && !c1522h2.m3398w()) {
                            m11204f(i12, c1522h2, c4543i);
                        }
                    }
                } else if (enumC1521g == enumC1521g2 && c1522h2.f6191y >= 0 && c1522h2.f6190x >= 0 && ((c1522h2.f6165g0 == 8 || (c1522h2.f6185s == 0 && c1522h2.f6148W == f11)) && !c1522h2.m3398w() && c12 != 0 && !c1522h2.m3398w())) {
                    m11205g(i12, c1522h, c4543i, c1522h2);
                }
                c11 = c13;
            }
        }
        ?? r17 = c11;
        if (c1522h instanceof C1525k) {
            return;
        }
        HashSet<C1519e> hashSet2 = c1519eMo3384g2.f6115a;
        if (hashSet2 != null && c1519eMo3384g2.f6117c) {
            for (C1519e c1519e8 : hashSet2) {
                C1522h c1522h3 = c1519e8.f6118d;
                int i13 = i11 + 1;
                boolean zM11199a2 = m11199a(c1522h3);
                C1519e c1519e9 = c1522h3.f6134I;
                C1519e c1519e10 = c1522h3.f6136K;
                if (c1522h3.m3399x() && zM11199a2) {
                    C1523i.m3400R(c1522h3, c4543i, new C3827b());
                }
                ?? r11 = ((c1519e8 == c1519e9 && (c1519e2 = c1519e10.f6120f) != null && c1519e2.f6117c) || (c1519e8 == c1519e10 && (c1519e = c1519e9.f6120f) != null && c1519e.f6117c)) ? r17 == true ? 1 : 0 : 0;
                EnumC1521g enumC1521g3 = c1522h3.f6144S[r17 == true ? 1 : 0];
                EnumC1521g enumC1521g4 = EnumC1521g.MATCH_CONSTRAINT;
                if (enumC1521g3 != enumC1521g4 || zM11199a2) {
                    if (!c1522h3.m3399x()) {
                        if (c1519e8 == c1519e9 && c1519e10.f6120f == null) {
                            int iM3359d3 = c1519e9.m3359d() + iM3358c2;
                            c1522h3.m3373G(iM3359d3, c1522h3.m3386i() + iM3359d3);
                            m11207i(i13, c1522h3, c4543i);
                        } else if (c1519e8 == c1519e10 && c1519e9.f6120f == null) {
                            int iM3359d4 = iM3358c2 - c1519e10.m3359d();
                            c1522h3.m3373G(iM3359d4 - c1522h3.m3386i(), iM3359d4);
                            m11207i(i13, c1522h3, c4543i);
                        } else if (r11 != 0 && !c1522h3.m3398w()) {
                            m11204f(i13, c1522h3, c4543i);
                        }
                    }
                } else if (enumC1521g3 == enumC1521g4 && c1522h3.f6191y >= 0 && c1522h3.f6190x >= 0 && (c1522h3.f6165g0 == 8 || (c1522h3.f6185s == 0 && c1522h3.f6148W == 0.0f))) {
                    if (!c1522h3.m3398w() && r11 != 0 && !c1522h3.m3398w()) {
                        m11205g(i13, c1522h, c4543i, c1522h3);
                    }
                }
            }
        }
        C1519e c1519eMo3384g3 = c1522h.mo3384g(EnumC1518d.BASELINE);
        if (c1519eMo3384g3.f6115a != null && c1519eMo3384g3.f6117c) {
            int iM3358c3 = c1519eMo3384g3.m3358c();
            for (C1519e c1519e11 : c1519eMo3384g3.f6115a) {
                C1522h c1522h4 = c1519e11.f6118d;
                int i14 = i11 + 1;
                boolean zM11199a3 = m11199a(c1522h4);
                C1519e c1519e12 = c1522h4.f6137L;
                if (c1522h4.m3399x() && zM11199a3) {
                    C1523i.m3400R(c1522h4, c4543i, new C3827b());
                }
                if (c1522h4.f6144S[r17 == true ? 1 : 0] != EnumC1521g.MATCH_CONSTRAINT || zM11199a3) {
                    if (!c1522h4.m3399x()) {
                        if (c1519e11 == c1519e12) {
                            int iM3359d5 = c1519e11.m3359d() + iM3358c3;
                            if (c1522h4.f6130E) {
                                int i15 = iM3359d5 - c1522h4.f6153a0;
                                int i16 = c1522h4.f6147V + i15;
                                c1522h4.f6151Z = i15;
                                c1522h4.f6134I.m3364i(i15);
                                c1522h4.f6136K.m3364i(i16);
                                c1519e12.m3364i(iM3359d5);
                                z9 = r17 == true ? 1 : 0;
                                c1522h4.f6174l = z9;
                            } else {
                                z9 = r17 == true ? 1 : 0;
                            }
                            m11207i(i14, c1522h4, c4543i);
                        }
                        r17 = z9;
                    }
                }
                z9 = r17 == true ? 1 : 0;
                r17 = z9;
            }
        }
        c1522h.f6178n = r17;
    }
}
