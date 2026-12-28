package p311n0;

import f10.C4522a;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import mu.C7339v;
import p010a9.C0179d;
import p042c2.AbstractC1426f;
import p080d1.C3705k;
import p256k2.C6285c;
import p256k2.C6286c0;
import p256k2.C6296j;
import p256k2.C6297k;
import p256k2.C6311y;
import p256k2.C6312z;
import p274l1.C6519d;
import p275l2.C6544u;
import p299m1.C7064p;
import p334o2.InterfaceC7773d;
import p413r2.C8827d;
import p494v2.C10640a;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p522w9.AbstractC11247pd;
import p578y9.AbstractC12324ba;
import p578y9.AbstractC12396fa;

/* JADX INFO: renamed from: n0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C7434f extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f31103b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7435g f31104c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7434f(C7435g c7435g, int i11) {
        super(1);
        this.f31103b = i11;
        this.f31104c = c7435g;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00c9  */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Object, java.util.List] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC10641b interfaceC10641b;
        C6312z c6312z;
        int i11;
        int iM19964g;
        C6312z c6312z2;
        switch (this.f31103b) {
            case 0:
                List list = (List) obj;
                C7435g c7435g = this.f31104c;
                C7432d c7432dM15959v0 = c7435g.m15959v0();
                C6286c0 c6286c0M14127d = C6286c0.m14127d(c7435g.f31105V1, C7064p.f30210g, 0L, 0L, 0, 0L, 16777214);
                EnumC10649j enumC10649j = c7432dM15959v0.f31095o;
                if (enumC10649j == null || (interfaceC10641b = c7432dM15959v0.f31089i) == null) {
                    c6312z = null;
                } else {
                    C6285c c6285c = new C6285c(c7432dM15959v0.f31081a, null, null, null);
                    if (c7432dM15959v0.f31090j == null || c7432dM15959v0.f31094n == null) {
                        c6312z = null;
                    } else {
                        long jM19958a = C10640a.m19958a(c7432dM15959v0.f31096p, 0, 0, 0, 0, 10);
                        int i12 = c7432dM15959v0.f31086f;
                        boolean z9 = c7432dM15959v0.f31085e;
                        int i13 = c7432dM15959v0.f31084d;
                        InterfaceC7773d interfaceC7773d = c7432dM15959v0.f31083c;
                        C7339v c7339v = C7339v.f30921a;
                        C6311y c6311y = new C6311y(c6285c, c6286c0M14127d, c7339v, i12, z9, i13, interfaceC10641b, enumC10649j, interfaceC7773d, jM19958a);
                        C0179d c0179d = new C0179d(c6285c, c6286c0M14127d, c7339v, interfaceC10641b, interfaceC7773d);
                        int i14 = c7432dM15959v0.f31086f;
                        boolean z11 = c7432dM15959v0.f31084d == 2;
                        C3705k c3705k = new C3705k();
                        c3705k.f19837c = c0179d;
                        c3705k.f19835a = i14;
                        if (C10640a.m19967j(jM19958a) != 0 || C10640a.m19966i(jM19958a) != 0) {
                            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
                        }
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = (ArrayList) c0179d.f527f;
                        int size = arrayList2.size();
                        int i15 = 0;
                        float f11 = 0.0f;
                        int i16 = 0;
                        while (true) {
                            if (i15 < size) {
                                C6297k c6297k = (C6297k) arrayList2.get(i15);
                                C8827d c8827d = c6297k.f27801a;
                                int iM19965h = C10640a.m19965h(jM19958a);
                                if (C10640a.m19960c(jM19958a)) {
                                    iM19964g = C10640a.m19964g(jM19958a) - ((int) Math.ceil(f11));
                                    if (iM19964g < 0) {
                                        iM19964g = 0;
                                    }
                                } else {
                                    iM19964g = C10640a.m19964g(jM19958a);
                                }
                                C4522a c4522a = new C4522a(c8827d, c3705k.f19835a - i16, z11, AbstractC12324ba.m21847b(iM19965h, iM19964g, 5));
                                C6544u c6544u = (C6544u) c4522a.f22185d;
                                float fM11941e = c4522a.m11941e() + f11;
                                int i17 = i16 + c6544u.f28657e;
                                i11 = i17;
                                arrayList.add(new C6296j(c4522a, c6297k.f27802b, c6297k.f27803c, i16, i17, f11, fM11941e));
                                if (!c6544u.f28655c && (i11 != c3705k.f19835a || i15 == AbstractC7333p.m15778h((ArrayList) ((C0179d) c3705k.f19837c).f527f))) {
                                    i15++;
                                    i16 = i11;
                                    f11 = fM11941e;
                                }
                            } else {
                                i11 = i16;
                            }
                        }
                        c3705k.f19836b = i11;
                        c3705k.f19839e = arrayList;
                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                        int size2 = arrayList.size();
                        int i18 = 0;
                        while (i18 < size2) {
                            C6296j c6296j = (C6296j) arrayList.get(i18);
                            ?? r12 = c6296j.f27794a.f22187f;
                            ArrayList arrayList4 = new ArrayList(r12.size());
                            int size3 = r12.size();
                            int i19 = 0;
                            while (i19 < size3) {
                                C6519d c6519d = (C6519d) r12.get(i19);
                                arrayList4.add(c6519d != null ? c6519d.m14533e(AbstractC11247pd.m20526a(0.0f, c6296j.f27799f)) : null);
                                i19++;
                                size2 = size2;
                                arrayList = arrayList;
                                i18 = i18;
                            }
                            AbstractC7337t.m15788r(arrayList3, arrayList4);
                            i18++;
                            size2 = size2;
                        }
                        if (arrayList3.size() < ((List) ((C0179d) c3705k.f19837c).f524c).size()) {
                            int size4 = ((List) ((C0179d) c3705k.f19837c).f524c).size() - arrayList3.size();
                            ArrayList arrayList5 = new ArrayList(size4);
                            for (int i21 = 0; i21 < size4; i21++) {
                                arrayList5.add(null);
                            }
                            arrayList3 = AbstractC7332o.m15744f0(arrayList3, arrayList5);
                        }
                        c3705k.f19838d = arrayList3;
                        c6312z = new C6312z(c6311y, c3705k, c7432dM15959v0.f31092l);
                    }
                }
                if (c6312z != null) {
                    list.add(c6312z);
                    c6312z2 = c6312z;
                } else {
                    c6312z2 = null;
                }
                return Boolean.valueOf(c6312z2 != null);
            case 1:
                String str = ((C6285c) obj).f27776a;
                C7435g c7435g2 = this.f31104c;
                C7433e c7433e = c7435g2.f31115p2;
                if (c7433e == null) {
                    C7433e c7433e2 = new C7433e(c7435g2.f31106Z, str);
                    C7432d c7432d = new C7432d(str, c7435g2.f31105V1, c7435g2.f31107h2, c7435g2.f31108i2, c7435g2.f31109j2, c7435g2.f31110k2, c7435g2.f31111l2);
                    c7432d.m15957c(c7435g2.m15959v0().f31089i);
                    c7433e2.f31102d = c7432d;
                    c7435g2.f31115p2 = c7433e2;
                } else if (!AbstractC6405j.m14274b(str, c7433e.f31100b)) {
                    c7433e.f31100b = str;
                    C7432d c7432d2 = c7433e.f31102d;
                    if (c7432d2 != null) {
                        C6286c0 c6286c0 = c7435g2.f31105V1;
                        InterfaceC7773d interfaceC7773d2 = c7435g2.f31107h2;
                        int i22 = c7435g2.f31108i2;
                        boolean z12 = c7435g2.f31109j2;
                        int i23 = c7435g2.f31110k2;
                        int i24 = c7435g2.f31111l2;
                        c7432d2.f31081a = str;
                        c7432d2.f31082b = c6286c0;
                        c7432d2.f31083c = interfaceC7773d2;
                        c7432d2.f31084d = i22;
                        c7432d2.f31085e = z12;
                        c7432d2.f31086f = i23;
                        c7432d2.f31087g = i24;
                        c7432d2.f31090j = null;
                        c7432d2.f31094n = null;
                        c7432d2.f31095o = null;
                        c7432d2.f31097q = -1;
                        c7432d2.f31098r = -1;
                        c7432d2.f31096p = AbstractC12324ba.m21854i(0, 0, 0, 0);
                        c7432d2.f31092l = AbstractC12396fa.m21909a(0, 0);
                        c7432d2.f31091k = false;
                    }
                }
                AbstractC1426f.m3131p(c7435g2);
                AbstractC1426f.m3130o(c7435g2);
                AbstractC1426f.m3129n(c7435g2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C7435g c7435g3 = this.f31104c;
                C7433e c7433e3 = c7435g3.f31115p2;
                if (c7433e3 == null) {
                    return Boolean.FALSE;
                }
                c7433e3.f31101c = zBooleanValue;
                AbstractC1426f.m3131p(c7435g3);
                AbstractC1426f.m3130o(c7435g3);
                AbstractC1426f.m3129n(c7435g3);
                return Boolean.TRUE;
        }
    }
}
