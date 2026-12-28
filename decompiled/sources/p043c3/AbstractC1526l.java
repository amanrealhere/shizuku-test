package p043c3;

import java.util.ArrayList;
import p004a3.C0075c;
import p004a3.C0077e;
import p004a3.C0083k;

/* JADX INFO: renamed from: c3.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1526l {

    /* JADX INFO: renamed from: a */
    public static final boolean[] f6222a = new boolean[3];

    /* JADX WARN: Code duplicated, block: B:174:0x027e  */
    /* JADX WARN: Code duplicated, block: B:191:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:197:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:219:0x0363  */
    /* JADX WARN: Code duplicated, block: B:221:0x037f  */
    /* JADX WARN: Code duplicated, block: B:223:0x0384  */
    /* JADX WARN: Code duplicated, block: B:227:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:238:0x0418  */
    /* JADX WARN: Code duplicated, block: B:392:0x0688  */
    /* JADX WARN: Code duplicated, block: B:395:0x0693  */
    /* JADX WARN: Code duplicated, block: B:396:0x0696  */
    /* JADX WARN: Code duplicated, block: B:399:0x069c  */
    /* JADX WARN: Code duplicated, block: B:400:0x069f  */
    /* JADX WARN: Code duplicated, block: B:402:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:404:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:407:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:409:0x06b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:419:0x06d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX INFO: renamed from: a */
    public static void m3408a(C1523i c1523i, C0077e c0077e, ArrayList arrayList, int i11) {
        int i12;
        C1516b[] c1516bArr;
        int i13;
        int i14;
        C1519e[] c1519eArr;
        float f11;
        boolean z9;
        boolean z11;
        boolean z12;
        int i15;
        C1522h c1522h;
        C0077e c0077e2;
        C0083k c0083k;
        C1519e c1519e;
        C0083k c0083k2;
        int i16;
        C1519e c1519e2;
        C0083k c0083k3;
        C1522h c1522h2;
        int i17;
        C1519e[] c1519eArr2;
        int i18;
        C1519e c1519e3;
        C1519e c1519e4;
        C0083k c0083k4;
        C1519e c1519e5;
        C0083k c0083k5;
        int size;
        ArrayList arrayList2;
        float f12;
        C0083k c0083k6;
        C0083k c0083k7;
        C0083k c0083k8;
        C0083k c0083k9;
        C0075c c0075cM244l;
        float f13;
        C1519e c1519e6;
        C1522h c1522h3;
        int i19;
        int i21;
        int i22;
        C1522h c1522h4;
        float f14;
        C1523i c1523i2 = c1523i;
        if (i11 == 0) {
            i12 = c1523i2.f6213y0;
            c1516bArr = c1523i2.f6194B0;
            i13 = 0;
        } else {
            i12 = c1523i2.f6214z0;
            c1516bArr = c1523i2.f6193A0;
            i13 = 2;
        }
        int i23 = i12;
        C1516b[] c1516bArr2 = c1516bArr;
        int i24 = 0;
        while (i24 < i23) {
            C1516b c1516b = c1516bArr2[i24];
            boolean z13 = c1516b.f6113q;
            C1522h c1522h5 = c1516b.f6097a;
            C1519e[] c1519eArr3 = c1522h5.f6141P;
            int i25 = 8;
            if (z13) {
                i14 = i24;
                c1519eArr = c1519eArr3;
                f11 = 0.0f;
            } else {
                int i26 = c1516b.f6108l;
                int i27 = i26 * 2;
                C1522h c1522h6 = c1522h5;
                C1522h c1522h7 = c1522h6;
                boolean z14 = false;
                f11 = 0.0f;
                while (!z14) {
                    c1516b.f6105i++;
                    C1522h[] c1522hArr = c1522h6.f6177m0;
                    C1519e[] c1519eArr4 = c1522h6.f6141P;
                    c1522hArr[i26] = null;
                    c1522h6.f6175l0[i26] = null;
                    if (c1522h6.f6165g0 != i25) {
                        c1522h6.m3385h(i26);
                        EnumC1521g enumC1521g = EnumC1521g.MATCH_CONSTRAINT;
                        c1519eArr4[i27].m3359d();
                        int i28 = i27 + 1;
                        c1519eArr4[i28].m3359d();
                        c1519eArr4[i27].m3359d();
                        c1519eArr4[i28].m3359d();
                        if (c1516b.f6098b == null) {
                            c1516b.f6098b = c1522h6;
                        }
                        c1516b.f6100d = c1522h6;
                        EnumC1521g enumC1521g2 = c1522h6.f6144S[i26];
                        if (enumC1521g2 == enumC1521g) {
                            i21 = i24;
                            int i29 = c1522h6.f6186t[i26];
                            i22 = i26;
                            if (i29 == 0 || i29 == 3 || i29 == 2) {
                                c1516b.f6106j++;
                                float f15 = c1522h6.f6173k0[i22];
                                if (f15 > 0.0f) {
                                    f14 = f15;
                                    c1516b.f6107k += f14;
                                } else {
                                    f14 = f15;
                                }
                                if (c1522h6.f6165g0 != 8 && enumC1521g2 == enumC1521g && (i29 == 0 || i29 == 3)) {
                                    if (f14 < 0.0f) {
                                        c1516b.f6110n = true;
                                    } else {
                                        c1516b.f6111o = true;
                                    }
                                    if (c1516b.f6104h == null) {
                                        c1516b.f6104h = new ArrayList();
                                    }
                                    c1516b.f6104h.add(c1522h6);
                                }
                                if (c1516b.f6102f == null) {
                                    c1516b.f6102f = c1522h6;
                                }
                                C1522h c1522h8 = c1516b.f6103g;
                                if (c1522h8 != null) {
                                    c1522h8.f6175l0[i22] = c1522h6;
                                }
                                c1516b.f6103g = c1522h6;
                            }
                        } else {
                            i21 = i24;
                            i22 = i26;
                        }
                    } else {
                        i21 = i24;
                        i22 = i26;
                    }
                    if (c1522h7 != c1522h6) {
                        c1522h7.f6177m0[i22] = c1522h6;
                    }
                    C1519e c1519e7 = c1519eArr4[i27 + 1].f6120f;
                    if (c1519e7 != null) {
                        c1522h4 = c1519e7.f6118d;
                        C1519e c1519e8 = c1522h4.f6141P[i27].f6120f;
                        if (c1519e8 == null || c1519e8.f6118d != c1522h6) {
                            c1522h4 = null;
                        }
                    } else {
                        c1522h4 = null;
                    }
                    if (c1522h4 == null) {
                        c1522h4 = c1522h6;
                        z14 = true;
                    }
                    c1522h7 = c1522h6;
                    i26 = i22;
                    c1519eArr3 = c1519eArr3;
                    i25 = 8;
                    c1522h6 = c1522h4;
                    i24 = i21;
                }
                i14 = i24;
                int i31 = i26;
                c1519eArr = c1519eArr3;
                C1522h c1522h9 = c1516b.f6098b;
                if (c1522h9 != null) {
                    c1522h9.f6141P[i27].m3359d();
                }
                C1522h c1522h10 = c1516b.f6100d;
                if (c1522h10 != null) {
                    c1522h10.f6141P[i27 + 1].m3359d();
                }
                c1516b.f6099c = c1522h6;
                if (i31 == 0 && c1516b.f6109m) {
                    c1516b.f6101e = c1522h6;
                } else {
                    c1516b.f6101e = c1522h5;
                }
                c1516b.f6112p = c1516b.f6111o && c1516b.f6110n;
            }
            c1516b.f6113q = true;
            if (arrayList == 0 || arrayList.contains(c1522h5)) {
                C1522h c1522h11 = c1516b.f6099c;
                C1522h c1522h12 = c1516b.f6098b;
                C1522h c1522h13 = c1516b.f6100d;
                C1522h c1522h14 = c1516b.f6101e;
                float f16 = c1516b.f6107k;
                EnumC1521g[] enumC1521gArr = c1523i2.f6144S;
                C1519e[] c1519eArr5 = c1523i2.f6141P;
                boolean z15 = enumC1521gArr[i11] == EnumC1521g.WRAP_CONTENT;
                if (i11 == 0) {
                    int i32 = c1522h14.f6169i0;
                    boolean z16 = i32 == 0;
                    z9 = i32 == 1;
                    z11 = i32 == 2;
                    z12 = z16;
                } else {
                    int i33 = c1522h14.f6171j0;
                    boolean z17 = i33 == 0;
                    z9 = i33 == 1;
                    z11 = i33 == 2;
                    z12 = z17;
                }
                boolean z18 = false;
                while (!z18) {
                    C1519e[] c1519eArr6 = c1522h5.f6141P;
                    EnumC1521g[] enumC1521gArr2 = c1522h5.f6144S;
                    C1519e c1519e9 = c1519eArr6[i13];
                    int i34 = z11 ? 1 : 4;
                    int iM3359d = c1519e9.m3359d();
                    C1519e[] c1519eArr7 = c1519eArr5;
                    EnumC1521g enumC1521g3 = enumC1521gArr2[i11];
                    boolean z19 = z11;
                    EnumC1521g enumC1521g4 = EnumC1521g.MATCH_CONSTRAINT;
                    boolean z21 = enumC1521g3 == enumC1521g4 && c1522h5.f6186t[i11] == 0;
                    C1519e c1519e10 = c1519e9.f6120f;
                    if (c1519e10 != null && c1522h5 != c1522h5) {
                        iM3359d = c1519e10.m3359d() + iM3359d;
                    }
                    int i35 = iM3359d;
                    if (z19 && c1522h5 != c1522h5 && c1522h5 != c1522h12) {
                        i34 = 8;
                    }
                    C1522h c1522h15 = c1522h5;
                    C1519e c1519e11 = c1519e9.f6120f;
                    if (c1519e11 != null) {
                        if (c1522h5 == c1522h12) {
                            c0077e.m238f(c1519e9.f6123i, c1519e11.f6123i, i35, 6);
                        } else {
                            c0077e.m238f(c1519e9.f6123i, c1519e11.f6123i, i35, 8);
                        }
                        if (z21 && !z19) {
                            i34 = 5;
                        }
                        c0077e.m237e(c1519e9.f6123i, c1519e9.f6120f.f6123i, i35, (c1522h5 == c1522h12 && z19 && c1522h5.f6143R[i11]) ? 5 : i34);
                    } else {
                        i23 = i23;
                    }
                    if (z15) {
                        if (c1522h5.f6165g0 == 8 || enumC1521gArr2[i11] != enumC1521g4) {
                            i19 = 0;
                        } else {
                            i19 = 0;
                            c0077e.m238f(c1519eArr6[i13 + 1].f6123i, c1519eArr6[i13].f6123i, 0, 5);
                        }
                        c0077e.m238f(c1519eArr6[i13].f6123i, c1519eArr7[i13].f6123i, i19, 8);
                    }
                    C1519e c1519e12 = c1519eArr6[i13 + 1].f6120f;
                    if (c1519e12 != null) {
                        c1522h3 = c1519e12.f6118d;
                        C1519e c1519e13 = c1522h3.f6141P[i13].f6120f;
                        if (c1519e13 == null || c1519e13.f6118d != c1522h5) {
                            c1522h3 = null;
                        }
                    } else {
                        c1522h3 = null;
                    }
                    if (c1522h3 != null) {
                        c1522h5 = c1522h3;
                    } else {
                        z18 = true;
                    }
                    c1522h5 = c1522h15;
                    c1519eArr5 = c1519eArr7;
                    z11 = z19;
                    i23 = i23;
                }
                C1519e[] c1519eArr8 = c1519eArr5;
                boolean z22 = z11;
                i15 = i23;
                if (c1522h13 != null) {
                    int i36 = i13 + 1;
                    if (c1522h11.f6141P[i36].f6120f != null) {
                        C1519e c1519e14 = c1522h13.f6141P[i36];
                        if (c1522h13.f6144S[i11] == EnumC1521g.MATCH_CONSTRAINT && c1522h13.f6186t[i11] == 0 && !z22) {
                            C1519e c1519e15 = c1519e14.f6120f;
                            if (c1519e15.f6118d == c1523i2) {
                                c0077e.m237e(c1519e14.f6123i, c1519e15.f6123i, -c1519e14.m3359d(), 5);
                            } else if (z22) {
                                c1519e6 = c1519e14.f6120f;
                                if (c1519e6.f6118d == c1523i2) {
                                    c0077e.m237e(c1519e14.f6123i, c1519e6.f6123i, -c1519e14.m3359d(), 4);
                                }
                            }
                        } else if (z22) {
                            c1519e6 = c1519e14.f6120f;
                            if (c1519e6.f6118d == c1523i2) {
                                c0077e.m237e(c1519e14.f6123i, c1519e6.f6123i, -c1519e14.m3359d(), 4);
                            }
                        }
                        c0077e.m239g(c1519e14.f6123i, c1522h11.f6141P[i36].f6120f.f6123i, -c1519e14.m3359d(), 6);
                    }
                }
                if (z15 != 0) {
                    int i37 = i13 + 1;
                    C0083k c0083k10 = c1519eArr8[i37].f6123i;
                    C1519e c1519e16 = c1522h11.f6141P[i37];
                    c0077e.m238f(c0083k10, c1519e16.f6123i, c1519e16.m3359d(), 8);
                }
                ArrayList arrayList3 = c1516b.f6104h;
                if (arrayList3 != null && (size = arrayList3.size()) > 1) {
                    if (c1516b.f6110n && !c1516b.f6112p) {
                        f16 = c1516b.f6106j;
                    }
                    C1522h c1522h16 = null;
                    float f17 = f11;
                    int i38 = 0;
                    while (i38 < size) {
                        C1522h c1522h17 = (C1522h) arrayList3.get(i38);
                        float[] fArr = c1522h17.f6173k0;
                        C1519e[] c1519eArr9 = c1522h17.f6141P;
                        float f18 = fArr[i11];
                        if (f18 >= f11) {
                            arrayList2 = arrayList3;
                            if (f18 == f11) {
                                c0077e.m237e(c1519eArr9[i13 + 1].f6123i, c1519eArr9[i13].f6123i, 0, 8);
                                size = size;
                                i38 = i38;
                                f12 = f11;
                                f17 = f17;
                            } else {
                                float f19 = f17;
                                if (c1522h16 != null) {
                                    C1519e[] c1519eArr10 = c1522h16.f6141P;
                                    c0083k6 = c1519eArr10[i13].f6123i;
                                    int i39 = i13 + 1;
                                    c0083k7 = c1519eArr10[i39].f6123i;
                                    c0083k8 = c1519eArr9[i13].f6123i;
                                    c0083k9 = c1519eArr9[i39].f6123i;
                                    c0075cM244l = c0077e.m244l();
                                    f13 = f11;
                                    c0075cM244l.f172b = f13;
                                    f12 = f13;
                                    if (f16 != f13 || f19 == f18) {
                                        c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                        c0075cM244l.f174d.m181g(c0083k7, -1.0f);
                                        c0075cM244l.f174d.m181g(c0083k9, 1.0f);
                                        c0075cM244l.f174d.m181g(c0083k8, -1.0f);
                                    } else if (f19 == f12) {
                                        c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                        c0075cM244l.f174d.m181g(c0083k7, -1.0f);
                                    } else if (f18 == f11) {
                                        c0075cM244l.f174d.m181g(c0083k8, 1.0f);
                                        c0075cM244l.f174d.m181g(c0083k9, -1.0f);
                                    } else {
                                        float f21 = (f19 / f16) / (f18 / f16);
                                        c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                        c0075cM244l.f174d.m181g(c0083k7, -1.0f);
                                        c0075cM244l.f174d.m181g(c0083k9, f21);
                                        c0075cM244l.f174d.m181g(c0083k8, -f21);
                                    }
                                    c0077e.m235c(c0075cM244l);
                                } else {
                                    i38 = i38;
                                    f12 = f11;
                                    f18 = f18;
                                }
                                f17 = f18;
                                c1522h16 = c1522h17;
                            }
                        } else {
                            if (c1516b.f6112p) {
                                arrayList2 = arrayList3;
                                c0077e.m237e(c1519eArr9[i13 + 1].f6123i, c1519eArr9[i13].f6123i, 0, 4);
                            } else {
                                f18 = 1.0f;
                                arrayList2 = arrayList3;
                                if (f18 == f11) {
                                    c0077e.m237e(c1519eArr9[i13 + 1].f6123i, c1519eArr9[i13].f6123i, 0, 8);
                                } else {
                                    float f110 = f17;
                                    if (c1522h16 != null) {
                                        C1519e[] c1519eArr11 = c1522h16.f6141P;
                                        c0083k6 = c1519eArr11[i13].f6123i;
                                        int i310 = i13 + 1;
                                        c0083k7 = c1519eArr11[i310].f6123i;
                                        c0083k8 = c1519eArr9[i13].f6123i;
                                        c0083k9 = c1519eArr9[i310].f6123i;
                                        c0075cM244l = c0077e.m244l();
                                        f13 = f11;
                                        c0075cM244l.f172b = f13;
                                        f12 = f13;
                                        if (f16 != f13) {
                                            c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                            c0075cM244l.f174d.m181g(c0083k7, -1.0f);
                                            c0075cM244l.f174d.m181g(c0083k9, 1.0f);
                                            c0075cM244l.f174d.m181g(c0083k8, -1.0f);
                                        } else {
                                            c0075cM244l.f174d.m181g(c0083k6, 1.0f);
                                            c0075cM244l.f174d.m181g(c0083k7, -1.0f);
                                            c0075cM244l.f174d.m181g(c0083k9, 1.0f);
                                            c0075cM244l.f174d.m181g(c0083k8, -1.0f);
                                        }
                                        c0077e.m235c(c0075cM244l);
                                    } else {
                                        i38 = i38;
                                        f12 = f11;
                                        f18 = f18;
                                    }
                                    f17 = f18;
                                    c1522h16 = c1522h17;
                                }
                            }
                            size = size;
                            i38 = i38;
                            f12 = f11;
                            f17 = f17;
                        }
                        i38++;
                        arrayList3 = arrayList2;
                        size = size;
                        f11 = f12;
                    }
                }
                if (c1522h12 == null || !(c1522h12 == c1522h13 || z22)) {
                    c1522h = c1522h13;
                    if (!z12 || c1522h12 == null) {
                        int i41 = 8;
                        if (z9 && c1522h12 != null) {
                            int i42 = c1516b.f6106j;
                            boolean z23 = i42 > 0 && c1516b.f6105i == i42;
                            C1522h c1522h18 = c1522h12;
                            C1522h c1522h19 = c1522h18;
                            while (c1522h19 != null) {
                                C1519e[] c1519eArr12 = c1522h19.f6141P;
                                C1522h c1522h20 = c1522h19.f6177m0[i11];
                                while (c1522h20 != null && c1522h20.f6165g0 == i41) {
                                    c1522h20 = c1522h20.f6177m0[i11];
                                }
                                if (c1522h19 == c1522h12 || c1522h19 == c1522h || c1522h20 == null) {
                                    c1522h18 = c1522h18;
                                } else {
                                    if (c1522h20 == c1522h) {
                                        c1522h20 = null;
                                    }
                                    C1519e c1519e17 = c1519eArr12[i13];
                                    C0083k c0083k11 = c1519e17.f6123i;
                                    int i43 = i13 + 1;
                                    C0083k c0083k12 = c1522h18.f6141P[i43].f6123i;
                                    int iM3359d2 = c1519e17.m3359d();
                                    int iM3359d3 = c1519eArr12[i43].m3359d();
                                    if (c1522h20 != null) {
                                        c1519e = c1522h20.f6141P[i13];
                                        c0083k2 = c1519e.f6123i;
                                        C1519e c1519e18 = c1519e.f6120f;
                                        c0083k = c1519e18 != null ? c1519e18.f6123i : null;
                                    } else {
                                        C1519e c1519e19 = c1522h.f6141P[i13];
                                        C0083k c0083k13 = c1519e19 != null ? c1519e19.f6123i : null;
                                        c0083k = c1519eArr12[i43].f6123i;
                                        c1519e = c1519e19;
                                        c0083k2 = c0083k13;
                                    }
                                    if (c1519e != null) {
                                        iM3359d3 += c1519e.m3359d();
                                    }
                                    int iM3359d4 = iM3359d2 + c1522h18.f6141P[i43].m3359d();
                                    int i44 = z23 ? 8 : 4;
                                    if (c0083k11 != null && c0083k12 != null && c0083k2 != null && c0083k != null) {
                                        c0077e.m234b(c0083k11, c0083k12, iM3359d4, 0.5f, c0083k2, c0083k, iM3359d3, i44);
                                    }
                                    c1522h20 = c1522h20;
                                }
                                if (c1522h19.f6165g0 != 8) {
                                    c1522h18 = c1522h19;
                                }
                                c1522h19 = c1522h20;
                                c1522h18 = c1522h18;
                                i41 = 8;
                            }
                            c0077e2 = c0077e;
                            C1519e c1519e20 = c1522h12.f6141P[i13];
                            C1519e c1519e21 = c1519eArr[i13].f6120f;
                            int i45 = i13 + 1;
                            C1519e c1519e22 = c1522h.f6141P[i45];
                            C1519e c1519e23 = c1522h11.f6141P[i45].f6120f;
                            if (c1519e21 != null) {
                                if (c1522h12 != c1522h) {
                                    c0077e2.m237e(c1519e20.f6123i, c1519e21.f6123i, c1519e20.m3359d(), 5);
                                } else if (c1519e23 != null) {
                                    c0077e2.m234b(c1519e20.f6123i, c1519e21.f6123i, c1519e20.m3359d(), 0.5f, c1519e22.f6123i, c1519e23.f6123i, c1519e22.m3359d(), 5);
                                }
                            }
                            if (c1519e23 != null && c1522h12 != c1522h) {
                                c0077e2.m237e(c1519e22.f6123i, c1519e23.f6123i, -c1519e22.m3359d(), 5);
                            }
                        }
                        if ((z12 || z9) && c1522h12 != null && c1522h12 != c1522h) {
                            c1519eArr2 = c1522h12.f6141P;
                            C1519e c1519e24 = c1519eArr2[i13];
                            if (c1522h == null) {
                                c1522h = c1522h12;
                            }
                            C1519e[] c1519eArr13 = c1522h.f6141P;
                            i18 = i13 + 1;
                            c1519e3 = c1519eArr13[i18];
                            c1519e4 = c1519e24.f6120f;
                            if (c1519e4 != null) {
                                c0083k4 = c1519e4.f6123i;
                            } else {
                                c0083k4 = null;
                            }
                            c1519e5 = c1519e3.f6120f;
                            if (c1519e5 != null) {
                                c0083k5 = c1519e5.f6123i;
                            } else {
                                c0083k5 = null;
                            }
                            if (c1522h11 != c1522h) {
                                C1519e c1519e25 = c1522h11.f6141P[i18].f6120f;
                                c0083k5 = c1519e25 != null ? c1519e25.f6123i : null;
                            }
                            if (c1522h12 == c1522h) {
                                c1519e3 = c1519eArr2[i18];
                            }
                            if (c0083k4 == null && c0083k5 != null) {
                                c0077e2.m234b(c1519e24.f6123i, c0083k4, c1519e24.m3359d(), 0.5f, c0083k5, c1519e3.f6123i, c1519eArr13[i18].m3359d(), 5);
                            }
                        }
                    } else {
                        int i46 = c1516b.f6106j;
                        boolean z24 = i46 > 0 && c1516b.f6105i == i46;
                        C1522h c1522h21 = c1522h12;
                        C1522h c1522h22 = c1522h21;
                        while (c1522h21 != null) {
                            C1519e[] c1519eArr14 = c1522h21.f6141P;
                            C1522h c1522h23 = c1522h21.f6177m0[i11];
                            while (true) {
                                if (c1522h23 == null) {
                                    i16 = 8;
                                    break;
                                }
                                i16 = 8;
                                if (c1522h23.f6165g0 != 8) {
                                    break;
                                } else {
                                    c1522h23 = c1522h23.f6177m0[i11];
                                }
                            }
                            if (c1522h23 != null || c1522h21 == c1522h) {
                                C1519e c1519e26 = c1519eArr14[i13];
                                C0083k c0083k14 = c1519e26.f6123i;
                                C1519e c1519e27 = c1519e26.f6120f;
                                C0083k c0083k15 = c1519e27 != null ? c1519e27.f6123i : null;
                                if (c1522h22 != c1522h21) {
                                    c0083k15 = c1522h22.f6141P[i13 + 1].f6123i;
                                } else if (c1522h21 == c1522h12) {
                                    C1519e c1519e28 = c1519eArr[i13].f6120f;
                                    c0083k15 = c1519e28 != null ? c1519e28.f6123i : null;
                                }
                                int iM3359d5 = c1519e26.m3359d();
                                int i47 = i13 + 1;
                                int iM3359d6 = c1519eArr14[i47].m3359d();
                                if (c1522h23 != null) {
                                    c1519e2 = c1522h23.f6141P[i13];
                                    c0083k3 = c1519e2.f6123i;
                                } else {
                                    c1519e2 = c1522h11.f6141P[i47].f6120f;
                                    c0083k3 = c1519e2 != null ? c1519e2.f6123i : null;
                                }
                                C0083k c0083k16 = c1519eArr14[i47].f6123i;
                                if (c1519e2 != null) {
                                    iM3359d6 += c1519e2.m3359d();
                                }
                                int iM3359d7 = c1522h22.f6141P[i47].m3359d() + iM3359d5;
                                if (c0083k14 == null || c0083k15 == null || c0083k3 == null || c0083k16 == null) {
                                    c1522h2 = c1522h23;
                                    i17 = 8;
                                } else {
                                    if (c1522h21 == c1522h12) {
                                        iM3359d7 = c1522h12.f6141P[i13].m3359d();
                                    }
                                    if (c1522h21 == c1522h) {
                                        iM3359d6 = c1522h.f6141P[i47].m3359d();
                                    }
                                    c1522h2 = c1522h23;
                                    i17 = 8;
                                    c0077e.m234b(c0083k14, c0083k15, iM3359d7, 0.5f, c0083k3, c0083k16, iM3359d6, z24 ? 8 : 5);
                                }
                            } else {
                                c1522h2 = c1522h23;
                                i17 = i16;
                            }
                            if (c1522h21.f6165g0 != i17) {
                                c1522h22 = c1522h21;
                            }
                            c1522h21 = c1522h2;
                            c1522h22 = c1522h22;
                        }
                    }
                } else {
                    C1519e c1519e29 = c1519eArr[i13];
                    int i48 = i13 + 1;
                    C1519e c1519e30 = c1522h11.f6141P[i48];
                    C1519e c1519e31 = c1519e29.f6120f;
                    C0083k c0083k17 = c1519e31 != null ? c1519e31.f6123i : null;
                    C1519e c1519e32 = c1519e30.f6120f;
                    C0083k c0083k18 = c1519e32 != null ? c1519e32.f6123i : null;
                    C1519e c1519e33 = c1522h12.f6141P[i13];
                    if (c1522h13 != null) {
                        c1519e30 = c1522h13.f6141P[i48];
                    }
                    if (c0083k17 == null || c0083k18 == null) {
                        c1522h = c1522h13;
                    } else {
                        float f22 = i11 == 0 ? c1522h14.f6159d0 : c1522h14.f6161e0;
                        int iM3359d8 = c1519e33.m3359d();
                        int iM3359d9 = c1519e30.m3359d();
                        C0083k c0083k19 = c1519e33.f6123i;
                        C0083k c0083k20 = c1519e30.f6123i;
                        C0083k c0083k21 = c0083k17;
                        c1522h = c1522h13;
                        c0077e.m234b(c0083k19, c0083k21, iM3359d8, f22, c0083k18, c0083k20, iM3359d9, 7);
                    }
                }
                c0077e2 = c0077e;
                if (z12) {
                    c1519eArr2 = c1522h12.f6141P;
                    C1519e c1519e210 = c1519eArr2[i13];
                    if (c1522h == null) {
                        c1522h = c1522h12;
                    }
                    C1519e[] c1519eArr15 = c1522h.f6141P;
                    i18 = i13 + 1;
                    c1519e3 = c1519eArr15[i18];
                    c1519e4 = c1519e210.f6120f;
                    if (c1519e4 != null) {
                        c0083k4 = c1519e4.f6123i;
                    } else {
                        c0083k4 = null;
                    }
                    c1519e5 = c1519e3.f6120f;
                    if (c1519e5 != null) {
                        c0083k5 = c1519e5.f6123i;
                    } else {
                        c0083k5 = null;
                    }
                    if (c1522h11 != c1522h) {
                        C1519e c1519e211 = c1522h11.f6141P[i18].f6120f;
                        c0083k5 = c1519e211 != null ? c1519e211.f6123i : null;
                    }
                    if (c1522h12 == c1522h) {
                        c1519e3 = c1519eArr2[i18];
                    }
                    if (c0083k4 == null) {
                    }
                } else {
                    c1519eArr2 = c1522h12.f6141P;
                    C1519e c1519e212 = c1519eArr2[i13];
                    if (c1522h == null) {
                        c1522h = c1522h12;
                    }
                    C1519e[] c1519eArr16 = c1522h.f6141P;
                    i18 = i13 + 1;
                    c1519e3 = c1519eArr16[i18];
                    c1519e4 = c1519e212.f6120f;
                    if (c1519e4 != null) {
                        c0083k4 = c1519e4.f6123i;
                    } else {
                        c0083k4 = null;
                    }
                    c1519e5 = c1519e3.f6120f;
                    if (c1519e5 != null) {
                        c0083k5 = c1519e5.f6123i;
                    } else {
                        c0083k5 = null;
                    }
                    if (c1522h11 != c1522h) {
                        C1519e c1519e213 = c1522h11.f6141P[i18].f6120f;
                        c0083k5 = c1519e213 != null ? c1519e213.f6123i : null;
                    }
                    if (c1522h12 == c1522h) {
                        c1519e3 = c1519eArr2[i18];
                    }
                    if (c0083k4 == null) {
                    }
                }
            } else {
                i15 = i23;
            }
            i24 = i14 + 1;
            c1523i2 = c1523i;
            i23 = i15;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3409b(C1523i c1523i, C0077e c0077e, C1522h c1522h) {
        c1522h.f6180o = -1;
        C1519e c1519e = c1522h.f6137L;
        EnumC1521g[] enumC1521gArr = c1522h.f6144S;
        C1519e c1519e2 = c1522h.f6136K;
        C1519e c1519e3 = c1522h.f6134I;
        C1519e c1519e4 = c1522h.f6135J;
        C1519e c1519e5 = c1522h.f6133H;
        c1522h.f6182p = -1;
        EnumC1521g[] enumC1521gArr2 = c1523i.f6144S;
        EnumC1521g enumC1521g = enumC1521gArr2[0];
        EnumC1521g enumC1521g2 = EnumC1521g.WRAP_CONTENT;
        if (enumC1521g != enumC1521g2 && enumC1521gArr[0] == EnumC1521g.MATCH_PARENT) {
            int i11 = c1519e5.f6121g;
            int iM3390o = c1523i.m3390o() - c1519e4.f6121g;
            c1519e5.f6123i = c0077e.m243k(c1519e5);
            c1519e4.f6123i = c0077e.m243k(c1519e4);
            c0077e.m236d(c1519e5.f6123i, i11);
            c0077e.m236d(c1519e4.f6123i, iM3390o);
            c1522h.f6180o = 2;
            c1522h.f6150Y = i11;
            int i12 = iM3390o - i11;
            c1522h.f6146U = i12;
            int i13 = c1522h.f6155b0;
            if (i12 < i13) {
                c1522h.f6146U = i13;
            }
        }
        if (enumC1521gArr2[1] == enumC1521g2 || enumC1521gArr[1] != EnumC1521g.MATCH_PARENT) {
            return;
        }
        int i14 = c1519e3.f6121g;
        int iM3386i = c1523i.m3386i() - c1519e2.f6121g;
        c1519e3.f6123i = c0077e.m243k(c1519e3);
        c1519e2.f6123i = c0077e.m243k(c1519e2);
        c0077e.m236d(c1519e3.f6123i, i14);
        c0077e.m236d(c1519e2.f6123i, iM3386i);
        if (c1522h.f6153a0 > 0 || c1522h.f6165g0 == 8) {
            C0083k c0083kM243k = c0077e.m243k(c1519e);
            c1519e.f6123i = c0083kM243k;
            c0077e.m236d(c0083kM243k, c1522h.f6153a0 + i14);
        }
        c1522h.f6182p = 2;
        c1522h.f6151Z = i14;
        int i15 = iM3386i - i14;
        c1522h.f6147V = i15;
        int i16 = c1522h.f6157c0;
        if (i15 < i16) {
            c1522h.f6147V = i16;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m3410c(int i11, int i12) {
        return (i11 & i12) == i12;
    }
}
