package p082d3;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import p043c3.C1519e;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.EnumC1521g;

/* JADX INFO: renamed from: d3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C3828c extends AbstractC3845t {

    /* JADX INFO: renamed from: k */
    public final ArrayList f20327k;

    /* JADX INFO: renamed from: l */
    public int f20328l;

    public C3828c(C1522h c1522h, int i11) {
        C1522h c1522h2;
        super(c1522h);
        ArrayList<AbstractC3845t> arrayList = new ArrayList();
        this.f20327k = arrayList;
        this.f20370f = i11;
        C1522h c1522h3 = this.f20366b;
        C1522h c1522hM3388k = c1522h3.m3388k(i11);
        while (true) {
            c1522h2 = c1522h3;
            c1522h3 = c1522hM3388k;
            if (c1522h3 == null) {
                break;
            } else {
                c1522hM3388k = c1522h3.m3388k(this.f20370f);
            }
        }
        this.f20366b = c1522h2;
        int i12 = this.f20370f;
        arrayList.add(i12 == 0 ? c1522h2.f6158d : i12 == 1 ? c1522h2.f6160e : null);
        C1522h c1522hM3387j = c1522h2.m3387j(this.f20370f);
        while (c1522hM3387j != null) {
            int i13 = this.f20370f;
            arrayList.add(i13 == 0 ? c1522hM3387j.f6158d : i13 == 1 ? c1522hM3387j.f6160e : null);
            c1522hM3387j = c1522hM3387j.m3387j(this.f20370f);
        }
        for (AbstractC3845t abstractC3845t : arrayList) {
            int i14 = this.f20370f;
            if (i14 == 0) {
                abstractC3845t.f20366b.f6154b = this;
            } else if (i14 == 1) {
                abstractC3845t.f20366b.f6156c = this;
            }
        }
        if (this.f20370f == 0 && ((C1523i) this.f20366b.f6145T).f6209u0 && arrayList.size() > 1) {
            this.f20366b = ((AbstractC3845t) AbstractC2834b.m8491h(1, arrayList)).f20366b;
        }
        this.f20328l = this.f20370f == 0 ? this.f20366b.f6169i0 : this.f20366b.f6171j0;
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00ea A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e2 A[ADDED_TO_REGION] */
    @Override // p082d3.InterfaceC3829d
    /* JADX INFO: renamed from: a */
    public final void mo11181a(InterfaceC3829d interfaceC3829d) {
        int i11;
        int i12;
        boolean z9;
        float f11;
        float f12;
        int i13;
        int i14;
        int i15;
        int i16;
        float f13;
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        float f14;
        C3832g c3832g = this.f20372h;
        if (c3832g.f20346j) {
            C3832g c3832g2 = this.f20373i;
            if (c3832g2.f20346j) {
                C1522h c1522h = this.f20366b.f6145T;
                boolean z11 = c1522h instanceof C1523i ? ((C1523i) c1522h).f6209u0 : false;
                int i23 = c3832g2.f20343g - c3832g.f20343g;
                ArrayList arrayList = this.f20327k;
                int size = arrayList.size();
                int i24 = 0;
                while (true) {
                    i11 = -1;
                    i12 = 8;
                    if (i24 >= size) {
                        i24 = -1;
                        break;
                    } else if (((AbstractC3845t) arrayList.get(i24)).f20366b.f6165g0 != 8) {
                        break;
                    } else {
                        i24++;
                    }
                }
                int i25 = size - 1;
                for (int i26 = i25; i26 >= 0; i26--) {
                    if (((AbstractC3845t) arrayList.get(i26)).f20366b.f6165g0 != 8) {
                        i11 = i26;
                        break;
                    }
                }
                int i27 = 0;
                while (true) {
                    if (i27 >= 2) {
                        z9 = z11;
                        f11 = 0.0f;
                        f12 = 0.0f;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                        break;
                    }
                    f11 = 0.0f;
                    i14 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    int i31 = 0;
                    f12 = 0.0f;
                    while (i28 < size) {
                        AbstractC3845t abstractC3845t = (AbstractC3845t) arrayList.get(i28);
                        C1522h c1522h2 = abstractC3845t.f20366b;
                        boolean z12 = z11;
                        if (c1522h2.f6165g0 != i12) {
                            i31++;
                            if (i28 > 0 && i28 >= i24) {
                                i14 += abstractC3845t.f20372h.f20342f;
                            }
                            C3833h c3833h = abstractC3845t.f20369e;
                            int i32 = c3833h.f20343g;
                            int i33 = i14;
                            boolean z13 = abstractC3845t.f20368d != EnumC1521g.MATCH_CONSTRAINT;
                            if (z13) {
                                int i34 = this.f20370f;
                                if (i34 == 0 && !c1522h2.f6158d.f20369e.f20346j) {
                                    return;
                                }
                                if (i34 == 1 && !c1522h2.f6160e.f20369e.f20346j) {
                                    return;
                                }
                            } else {
                                if (abstractC3845t.f20365a == 1 && i27 == 0) {
                                    i22 = c3833h.f20349m;
                                    i29++;
                                } else {
                                    if (c3833h.f20346j) {
                                        i22 = i32;
                                    }
                                    if (z13) {
                                        i14 = i33 + i22;
                                    } else {
                                        i29++;
                                        f14 = c1522h2.f6173k0[this.f20370f];
                                        if (f14 >= 0.0f) {
                                            f12 += f14;
                                        }
                                        i14 = i33;
                                    }
                                    if (i28 >= i25 && i28 < i11) {
                                        i14 += -abstractC3845t.f20373i.f20342f;
                                    }
                                }
                                z13 = true;
                                if (z13) {
                                    i29++;
                                    f14 = c1522h2.f6173k0[this.f20370f];
                                    if (f14 >= 0.0f) {
                                        f12 += f14;
                                    }
                                    i14 = i33;
                                } else {
                                    i14 = i33 + i22;
                                }
                                if (i28 >= i25) {
                                }
                            }
                            i22 = i32;
                            if (z13) {
                                i29++;
                                f14 = c1522h2.f6173k0[this.f20370f];
                                if (f14 >= 0.0f) {
                                    f12 += f14;
                                }
                                i14 = i33;
                            } else {
                                i14 = i33 + i22;
                            }
                            if (i28 >= i25) {
                            }
                        }
                        i28++;
                        z11 = z12;
                        i12 = 8;
                    }
                    z9 = z11;
                    if (i14 < i23 || i29 == 0) {
                        i13 = i29;
                        i15 = i31;
                        break;
                    } else {
                        i27++;
                        z11 = z9;
                        i12 = 8;
                    }
                }
                int i35 = c3832g.f20343g;
                if (z9) {
                    i35 = c3832g2.f20343g;
                }
                float f15 = 0.5f;
                if (i14 > i23) {
                    i35 = z9 ? i35 + ((int) (((i14 - i23) / 2.0f) + 0.5f)) : i35 - ((int) (((i14 - i23) / 2.0f) + 0.5f));
                }
                if (i13 > 0) {
                    float f16 = i23 - i14;
                    int i36 = (int) ((f16 / i13) + 0.5f);
                    int i37 = 0;
                    int i38 = 0;
                    while (i37 < size) {
                        float f17 = f15;
                        AbstractC3845t abstractC3845t2 = (AbstractC3845t) arrayList.get(i37);
                        int i39 = i35;
                        C1522h c1522h3 = abstractC3845t2.f20366b;
                        int i41 = i13;
                        C3833h c3833h2 = abstractC3845t2.f20369e;
                        int i42 = i14;
                        float f18 = f16;
                        if (c1522h3.f6165g0 != 8 && abstractC3845t2.f20368d == EnumC1521g.MATCH_CONSTRAINT && !c3833h2.f20346j) {
                            int i43 = f12 > f11 ? (int) (((c1522h3.f6173k0[this.f20370f] * f18) / f12) + f17) : i36;
                            if (this.f20370f == 0) {
                                i19 = c1522h3.f6188v;
                                i21 = c1522h3.f6187u;
                            } else {
                                i19 = c1522h3.f6191y;
                                i21 = c1522h3.f6190x;
                            }
                            int iMax = Math.max(i21, abstractC3845t2.f20365a == 1 ? Math.min(i43, c3833h2.f20349m) : i43);
                            if (i19 > 0) {
                                iMax = Math.min(i19, iMax);
                            }
                            if (iMax != i43) {
                                i38++;
                                i43 = iMax;
                            }
                            c3833h2.mo11198d(i43);
                        }
                        i37++;
                        i35 = i39;
                        f15 = f17;
                        i13 = i41;
                        i14 = i42;
                        f16 = f18;
                        i36 = i36;
                    }
                    i16 = i35;
                    f13 = f15;
                    int i44 = i13;
                    int i45 = i14;
                    if (i38 > 0) {
                        i13 = i44 - i38;
                        i14 = 0;
                        for (int i46 = 0; i46 < size; i46++) {
                            AbstractC3845t abstractC3845t3 = (AbstractC3845t) arrayList.get(i46);
                            if (abstractC3845t3.f20366b.f6165g0 != 8) {
                                if (i46 > 0 && i46 >= i24) {
                                    i14 += abstractC3845t3.f20372h.f20342f;
                                }
                                i14 += abstractC3845t3.f20369e.f20343g;
                                if (i46 < i25 && i46 < i11) {
                                    i14 += -abstractC3845t3.f20373i.f20342f;
                                }
                            }
                        }
                    } else {
                        i13 = i44;
                        i14 = i45;
                    }
                    i18 = 2;
                    if (this.f20328l == 2 && i38 == 0) {
                        i17 = 0;
                        this.f20328l = 0;
                    } else {
                        i17 = 0;
                    }
                } else {
                    i16 = i35;
                    f13 = 0.5f;
                    i17 = 0;
                    i18 = 2;
                }
                if (i14 > i23) {
                    this.f20328l = i18;
                }
                if (i15 > 0 && i13 == 0 && i24 == i11) {
                    this.f20328l = i18;
                }
                int i47 = this.f20328l;
                if (i47 == 1) {
                    int i48 = i15 > 1 ? (i23 - i14) / (i15 - 1) : i15 == 1 ? (i23 - i14) / 2 : i17;
                    if (i13 > 0) {
                        i48 = i17;
                    }
                    int i49 = i16;
                    for (int i51 = i17; i51 < size; i51++) {
                        AbstractC3845t abstractC3845t4 = (AbstractC3845t) arrayList.get(z9 ? size - (i51 + 1) : i51);
                        C1522h c1522h4 = abstractC3845t4.f20366b;
                        C3832g c3832g3 = abstractC3845t4.f20373i;
                        C3832g c3832g4 = abstractC3845t4.f20372h;
                        if (c1522h4.f6165g0 == 8) {
                            c3832g4.mo11198d(i49);
                            c3832g3.mo11198d(i49);
                        } else {
                            if (i51 > 0) {
                                i49 = z9 ? i49 - i48 : i49 + i48;
                            }
                            if (i51 > 0 && i51 >= i24) {
                                i49 = z9 ? i49 - c3832g4.f20342f : i49 + c3832g4.f20342f;
                            }
                            if (z9) {
                                c3832g3.mo11198d(i49);
                            } else {
                                c3832g4.mo11198d(i49);
                            }
                            C3833h c3833h3 = abstractC3845t4.f20369e;
                            int i52 = c3833h3.f20343g;
                            if (abstractC3845t4.f20368d == EnumC1521g.MATCH_CONSTRAINT && abstractC3845t4.f20365a == 1) {
                                i52 = c3833h3.f20349m;
                            }
                            i49 = z9 ? i49 - i52 : i49 + i52;
                            if (z9) {
                                c3832g4.mo11198d(i49);
                            } else {
                                c3832g3.mo11198d(i49);
                            }
                            abstractC3845t4.f20371g = true;
                            if (i51 < i25 && i51 < i11) {
                                i49 = z9 ? i49 - (-c3832g3.f20342f) : i49 + (-c3832g3.f20342f);
                            }
                        }
                    }
                    return;
                }
                if (i47 == 0) {
                    int i53 = (i23 - i14) / (i15 + 1);
                    if (i13 > 0) {
                        i53 = i17;
                    }
                    int i54 = i16;
                    for (int i55 = i17; i55 < size; i55++) {
                        AbstractC3845t abstractC3845t5 = (AbstractC3845t) arrayList.get(z9 ? size - (i55 + 1) : i55);
                        C1522h c1522h5 = abstractC3845t5.f20366b;
                        C3832g c3832g5 = abstractC3845t5.f20373i;
                        C3832g c3832g6 = abstractC3845t5.f20372h;
                        if (c1522h5.f6165g0 == 8) {
                            c3832g6.mo11198d(i54);
                            c3832g5.mo11198d(i54);
                        } else {
                            int i56 = z9 ? i54 - i53 : i54 + i53;
                            if (i55 > 0 && i55 >= i24) {
                                i56 = z9 ? i56 - c3832g6.f20342f : i56 + c3832g6.f20342f;
                            }
                            if (z9) {
                                c3832g5.mo11198d(i56);
                            } else {
                                c3832g6.mo11198d(i56);
                            }
                            C3833h c3833h4 = abstractC3845t5.f20369e;
                            int iMin = c3833h4.f20343g;
                            if (abstractC3845t5.f20368d == EnumC1521g.MATCH_CONSTRAINT && abstractC3845t5.f20365a == 1) {
                                iMin = Math.min(iMin, c3833h4.f20349m);
                            }
                            i54 = z9 ? i56 - iMin : i56 + iMin;
                            if (z9) {
                                c3832g6.mo11198d(i54);
                            } else {
                                c3832g5.mo11198d(i54);
                            }
                            if (i55 < i25 && i55 < i11) {
                                i54 = z9 ? i54 - (-c3832g5.f20342f) : i54 + (-c3832g5.f20342f);
                            }
                        }
                    }
                    return;
                }
                if (i47 == 2) {
                    int i57 = this.f20370f;
                    C1522h c1522h6 = this.f20366b;
                    float f19 = i57 == 0 ? c1522h6.f6159d0 : c1522h6.f6161e0;
                    if (z9) {
                        f19 = 1.0f - f19;
                    }
                    int i58 = (int) (((i23 - i14) * f19) + f13);
                    if (i58 < 0 || i13 > 0) {
                        i58 = i17;
                    }
                    int i59 = z9 ? i16 - i58 : i16 + i58;
                    for (int i60 = i17; i60 < size; i60++) {
                        AbstractC3845t abstractC3845t6 = (AbstractC3845t) arrayList.get(z9 ? size - (i60 + 1) : i60);
                        C1522h c1522h7 = abstractC3845t6.f20366b;
                        C3832g c3832g7 = abstractC3845t6.f20373i;
                        C3832g c3832g8 = abstractC3845t6.f20372h;
                        if (c1522h7.f6165g0 == 8) {
                            c3832g8.mo11198d(i59);
                            c3832g7.mo11198d(i59);
                        } else {
                            if (i60 > 0 && i60 >= i24) {
                                i59 = z9 ? i59 - c3832g8.f20342f : i59 + c3832g8.f20342f;
                            }
                            if (z9) {
                                c3832g7.mo11198d(i59);
                            } else {
                                c3832g8.mo11198d(i59);
                            }
                            C3833h c3833h5 = abstractC3845t6.f20369e;
                            int i61 = c3833h5.f20343g;
                            if (abstractC3845t6.f20368d == EnumC1521g.MATCH_CONSTRAINT && abstractC3845t6.f20365a == 1) {
                                i61 = c3833h5.f20349m;
                            }
                            i59 = z9 ? i59 - i61 : i59 + i61;
                            if (z9) {
                                c3832g8.mo11198d(i59);
                            } else {
                                c3832g7.mo11198d(i59);
                            }
                            if (i60 < i25 && i60 < i11) {
                                i59 = z9 ? i59 - (-c3832g7.f20342f) : i59 + (-c3832g7.f20342f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: d */
    public final void mo11182d() {
        ArrayList arrayList = this.f20327k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC3845t) it.next()).mo11182d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C1522h c1522h = ((AbstractC3845t) arrayList.get(0)).f20366b;
        C1522h c1522h2 = ((AbstractC3845t) arrayList.get(size - 1)).f20366b;
        int i11 = this.f20370f;
        C3832g c3832g = this.f20373i;
        C3832g c3832g2 = this.f20372h;
        if (i11 == 0) {
            C1519e c1519e = c1522h.f6133H;
            C1519e c1519e2 = c1522h2.f6135J;
            C3832g c3832gM11220i = AbstractC3845t.m11220i(c1519e, 0);
            int iM3359d = c1519e.m3359d();
            C1522h c1522hM11187m = m11187m();
            if (c1522hM11187m != null) {
                iM3359d = c1522hM11187m.f6133H.m3359d();
            }
            if (c3832gM11220i != null) {
                AbstractC3845t.m11218b(c3832g2, c3832gM11220i, iM3359d);
            }
            C3832g c3832gM11220i2 = AbstractC3845t.m11220i(c1519e2, 0);
            int iM3359d2 = c1519e2.m3359d();
            C1522h c1522hM11188n = m11188n();
            if (c1522hM11188n != null) {
                iM3359d2 = c1522hM11188n.f6135J.m3359d();
            }
            if (c3832gM11220i2 != null) {
                AbstractC3845t.m11218b(c3832g, c3832gM11220i2, -iM3359d2);
            }
        } else {
            C1519e c1519e3 = c1522h.f6134I;
            C1519e c1519e4 = c1522h2.f6136K;
            C3832g c3832gM11220i3 = AbstractC3845t.m11220i(c1519e3, 1);
            int iM3359d3 = c1519e3.m3359d();
            C1522h c1522hM11187m2 = m11187m();
            if (c1522hM11187m2 != null) {
                iM3359d3 = c1522hM11187m2.f6134I.m3359d();
            }
            if (c3832gM11220i3 != null) {
                AbstractC3845t.m11218b(c3832g2, c3832gM11220i3, iM3359d3);
            }
            C3832g c3832gM11220i4 = AbstractC3845t.m11220i(c1519e4, 1);
            int iM3359d4 = c1519e4.m3359d();
            C1522h c1522hM11188n2 = m11188n();
            if (c1522hM11188n2 != null) {
                iM3359d4 = c1522hM11188n2.f6136K.m3359d();
            }
            if (c3832gM11220i4 != null) {
                AbstractC3845t.m11218b(c3832g, c3832gM11220i4, -iM3359d4);
            }
        }
        c3832g2.f20337a = this;
        c3832g.f20337a = this;
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: e */
    public final void mo11183e() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f20327k;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((AbstractC3845t) arrayList.get(i11)).mo11183e();
            i11++;
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: f */
    public final void mo11184f() {
        this.f20367c = null;
        Iterator it = this.f20327k.iterator();
        while (it.hasNext()) {
            ((AbstractC3845t) it.next()).mo11184f();
        }
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: j */
    public final long mo11185j() {
        ArrayList arrayList = this.f20327k;
        int size = arrayList.size();
        long jMo11185j = 0;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC3845t abstractC3845t = (AbstractC3845t) arrayList.get(i11);
            jMo11185j = ((long) abstractC3845t.f20373i.f20342f) + abstractC3845t.mo11185j() + jMo11185j + ((long) abstractC3845t.f20372h.f20342f);
        }
        return jMo11185j;
    }

    @Override // p082d3.AbstractC3845t
    /* JADX INFO: renamed from: k */
    public final boolean mo11186k() {
        ArrayList arrayList = this.f20327k;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!((AbstractC3845t) arrayList.get(i11)).mo11186k()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final C1522h m11187m() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f20327k;
            if (i11 >= arrayList.size()) {
                return null;
            }
            C1522h c1522h = ((AbstractC3845t) arrayList.get(i11)).f20366b;
            if (c1522h.f6165g0 != 8) {
                return c1522h;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final C1522h m11188n() {
        ArrayList arrayList = this.f20327k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1522h c1522h = ((AbstractC3845t) arrayList.get(size)).f20366b;
            if (c1522h.f6165g0 != 8) {
                return c1522h;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f20370f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC3845t abstractC3845t : this.f20327k) {
            sb2.append("<");
            sb2.append(abstractC3845t);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
