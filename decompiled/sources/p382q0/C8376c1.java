package p382q0;

import a30.C0088e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import mu.AbstractC7333p;
import mu.C7340w;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0027f1;
import p003a2.InterfaceC0032h0;
import p024b1.C0972b;
import p163g0.C4970m0;
import p163g0.InterfaceC4996z0;
import p412r0.C8816f;
import p450t0.C9663o;
import p494v2.C10640a;
import p494v2.EnumC10649j;
import p578y9.AbstractC12324ba;

/* JADX INFO: renamed from: q0.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C8376c1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f35476H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f35477L;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35478b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35479c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Function3 f35480d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f35481e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f35482f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f35483s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8376c1(int i11, Function2 function2, Function3 function3, Function2 function4, Function2 function5, C8816f c8816f, Function2 function6) {
        super(2);
        this.f35479c = i11;
        this.f35481e = function2;
        this.f35480d = function3;
        this.f35482f = function4;
        this.f35483s = function5;
        this.f35477L = c8816f;
        this.f35476H = function6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        Integer num;
        Object obj3;
        Object obj4;
        Object obj5;
        int i11;
        ArrayList arrayList;
        C0088e c0088e;
        Object obj6;
        Integer numValueOf;
        int i12;
        int iIntValue;
        int iMo119T;
        int iMo12377d;
        Object obj7;
        Object obj8;
        int i13;
        int iMo119T2;
        int iMo119T3;
        switch (this.f35478b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    AbstractC8393g1.m17500b(this.f35479c, (Function2) this.f35481e, this.f35480d, (Function2) this.f35482f, (Function2) this.f35483s, (C8816f) this.f35477L, (Function2) this.f35476H, c9663o, 0);
                }
                return Unit.f28134a;
            case 1:
                C9663o c9663o2 = (C9663o) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                InterfaceC0027f1 interfaceC0027f1 = (InterfaceC0027f1) this.f35482f;
                if ((iIntValue2 & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                } else {
                    InterfaceC4996z0 interfaceC4996z0 = (InterfaceC4996z0) this.f35481e;
                    float fMo115D = ((ArrayList) this.f35483s).isEmpty() ? interfaceC0027f1.mo115D(interfaceC4996z0.mo12376c(interfaceC0027f1)) : interfaceC0027f1.mo115D(this.f35479c);
                    float fMo115D2 = (((ArrayList) this.f35476H).isEmpty() || (num = (Integer) this.f35477L) == null) ? interfaceC0027f1.mo115D(interfaceC4996z0.mo12377d(interfaceC0027f1)) : interfaceC0027f1.mo115D(num.intValue());
                    EnumC10649j layoutDirection = interfaceC0027f1.getLayoutDirection();
                    EnumC10649j enumC10649j = EnumC10649j.Ltr;
                    float fMo115D3 = layoutDirection == enumC10649j ? interfaceC0027f1.mo115D(interfaceC4996z0.mo12374a(interfaceC0027f1, layoutDirection)) : interfaceC0027f1.mo115D(interfaceC4996z0.mo12375b(interfaceC0027f1, layoutDirection));
                    EnumC10649j layoutDirection2 = interfaceC0027f1.getLayoutDirection();
                    this.f35480d.invoke(new C4970m0(fMo115D3, fMo115D, layoutDirection2 == enumC10649j ? interfaceC0027f1.mo115D(interfaceC4996z0.mo12375b(interfaceC0027f1, layoutDirection2)) : interfaceC0027f1.mo115D(interfaceC4996z0.mo12374a(interfaceC0027f1, layoutDirection2)), fMo115D2), c9663o2, 0);
                }
                return Unit.f28134a;
            default:
                InterfaceC0027f1 interfaceC0027f2 = (InterfaceC0027f1) obj;
                long j11 = ((C10640a) obj2).f42514a;
                InterfaceC4996z0 interfaceC4996z1 = (InterfaceC4996z0) this.f35477L;
                int iM19965h = C10640a.m19965h(j11);
                int iM19964g = C10640a.m19964g(j11);
                long jM19958a = C10640a.m19958a(j11, 0, 0, 0, 0, 10);
                List listMo82h = interfaceC0027f2.mo82h(EnumC8397h1.TopBar, (Function2) this.f35481e);
                ArrayList arrayList2 = new ArrayList(listMo82h.size());
                int size = listMo82h.size();
                for (int i14 = 0; i14 < size; i14++) {
                    arrayList2.add(((InterfaceC0032h0) listMo82h.get(i14)).mo94z(jM19958a));
                }
                if (arrayList2.isEmpty()) {
                    obj3 = null;
                } else {
                    obj3 = arrayList2.get(0);
                    int i15 = ((AbstractC0055s0) obj3).f105b;
                    int iM15778h = AbstractC7333p.m15778h(arrayList2);
                    if (1 <= iM15778h) {
                        int i16 = 1;
                        while (true) {
                            Object obj9 = arrayList2.get(i16);
                            int i17 = ((AbstractC0055s0) obj9).f105b;
                            if (i15 < i17) {
                                i15 = i17;
                                obj3 = obj9;
                            }
                            if (i16 != iM15778h) {
                                i16++;
                            }
                        }
                    }
                }
                AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) obj3;
                int i18 = abstractC0055s0 != null ? abstractC0055s0.f105b : 0;
                List listMo82h2 = interfaceC0027f2.mo82h(EnumC8397h1.Snackbar, (Function2) this.f35482f);
                ArrayList arrayList3 = new ArrayList(listMo82h2.size());
                int size2 = listMo82h2.size();
                int i19 = 0;
                while (i19 < size2) {
                    arrayList3.add(((InterfaceC0032h0) listMo82h2.get(i19)).mo94z(AbstractC12324ba.m21855j((-interfaceC4996z1.mo12374a(interfaceC0027f2, interfaceC0027f2.getLayoutDirection())) - interfaceC4996z1.mo12375b(interfaceC0027f2, interfaceC0027f2.getLayoutDirection()), jM19958a, -interfaceC4996z1.mo12377d(interfaceC0027f2))));
                    i19++;
                    listMo82h2 = listMo82h2;
                }
                if (arrayList3.isEmpty()) {
                    obj4 = null;
                } else {
                    obj4 = arrayList3.get(0);
                    int i21 = ((AbstractC0055s0) obj4).f105b;
                    int iM15778h2 = AbstractC7333p.m15778h(arrayList3);
                    if (1 <= iM15778h2) {
                        Object obj10 = obj4;
                        int i22 = i21;
                        int i23 = 1;
                        while (true) {
                            Object obj11 = arrayList3.get(i23);
                            int i24 = ((AbstractC0055s0) obj11).f105b;
                            if (i22 < i24) {
                                obj10 = obj11;
                                i22 = i24;
                            }
                            if (i23 != iM15778h2) {
                                i23++;
                            } else {
                                obj4 = obj10;
                            }
                        }
                    }
                }
                AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) obj4;
                int i25 = abstractC0055s1 != null ? abstractC0055s1.f105b : 0;
                if (arrayList3.isEmpty()) {
                    i11 = i25;
                    obj5 = null;
                } else {
                    obj5 = arrayList3.get(0);
                    int i26 = ((AbstractC0055s0) obj5).f104a;
                    int iM15778h3 = AbstractC7333p.m15778h(arrayList3);
                    if (1 <= iM15778h3) {
                        Object obj12 = obj5;
                        int i27 = i26;
                        int i28 = 1;
                        while (true) {
                            Object obj13 = arrayList3.get(i28);
                            i11 = i25;
                            int i29 = ((AbstractC0055s0) obj13).f104a;
                            if (i27 < i29) {
                                i27 = i29;
                                obj12 = obj13;
                            }
                            if (i28 != iM15778h3) {
                                i28++;
                                i25 = i11;
                            } else {
                                obj5 = obj12;
                            }
                        }
                    } else {
                        i11 = i25;
                    }
                }
                AbstractC0055s0 abstractC0055s2 = (AbstractC0055s0) obj5;
                int i31 = abstractC0055s2 != null ? abstractC0055s2.f104a : 0;
                List listMo82h3 = interfaceC0027f2.mo82h(EnumC8397h1.Fab, (Function2) this.f35483s);
                ArrayList arrayList4 = new ArrayList(listMo82h3.size());
                int size3 = listMo82h3.size();
                int i32 = 0;
                while (i32 < size3) {
                    List list = listMo82h3;
                    ArrayList arrayList5 = arrayList3;
                    AbstractC0055s0 abstractC0055s0Mo94z = ((InterfaceC0032h0) listMo82h3.get(i32)).mo94z(AbstractC12324ba.m21855j((-interfaceC4996z1.mo12374a(interfaceC0027f2, interfaceC0027f2.getLayoutDirection())) - interfaceC4996z1.mo12375b(interfaceC0027f2, interfaceC0027f2.getLayoutDirection()), jM19958a, -interfaceC4996z1.mo12377d(interfaceC0027f2)));
                    if (abstractC0055s0Mo94z.f105b == 0 || abstractC0055s0Mo94z.f104a == 0) {
                        abstractC0055s0Mo94z = null;
                    }
                    if (abstractC0055s0Mo94z != null) {
                        arrayList4.add(abstractC0055s0Mo94z);
                    }
                    i32++;
                    listMo82h3 = list;
                    arrayList3 = arrayList5;
                }
                ArrayList arrayList6 = arrayList3;
                boolean zIsEmpty = arrayList4.isEmpty();
                int i33 = this.f35479c;
                if (zIsEmpty) {
                    arrayList = arrayList2;
                    c0088e = null;
                } else {
                    if (arrayList4.isEmpty()) {
                        arrayList = arrayList2;
                        obj7 = null;
                    } else {
                        obj7 = arrayList4.get(0);
                        int i34 = ((AbstractC0055s0) obj7).f104a;
                        int iM15778h4 = AbstractC7333p.m15778h(arrayList4);
                        if (1 <= iM15778h4) {
                            int i35 = i34;
                            int i36 = 1;
                            while (true) {
                                Object obj14 = arrayList4.get(i36);
                                arrayList = arrayList2;
                                int i37 = ((AbstractC0055s0) obj14).f104a;
                                if (i35 < i37) {
                                    i35 = i37;
                                    obj7 = obj14;
                                }
                                if (i36 != iM15778h4) {
                                    i36++;
                                    arrayList2 = arrayList;
                                }
                            }
                        } else {
                            arrayList = arrayList2;
                        }
                    }
                    AbstractC6405j.m14275c(obj7);
                    int i38 = ((AbstractC0055s0) obj7).f104a;
                    if (arrayList4.isEmpty()) {
                        i13 = i38;
                        obj8 = null;
                    } else {
                        obj8 = arrayList4.get(0);
                        int i39 = ((AbstractC0055s0) obj8).f105b;
                        int iM15778h5 = AbstractC7333p.m15778h(arrayList4);
                        if (1 <= iM15778h5) {
                            Object obj15 = obj8;
                            int i41 = i39;
                            int i42 = 1;
                            while (true) {
                                Object obj16 = arrayList4.get(i42);
                                i13 = i38;
                                int i43 = ((AbstractC0055s0) obj16).f105b;
                                if (i41 < i43) {
                                    i41 = i43;
                                    obj15 = obj16;
                                }
                                if (i42 != iM15778h5) {
                                    i42++;
                                    i38 = i13;
                                } else {
                                    obj8 = obj15;
                                }
                            }
                        } else {
                            i13 = i38;
                        }
                    }
                    AbstractC6405j.m14275c(obj8);
                    int i44 = ((AbstractC0055s0) obj8).f105b;
                    if (i33 == 0) {
                        if (interfaceC0027f2.getLayoutDirection() == EnumC10649j.Ltr) {
                            iMo119T2 = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a);
                        } else {
                            iMo119T3 = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a);
                            iMo119T2 = (iM19965h - iMo119T3) - i13;
                        }
                    } else if (i33 != 2 && i33 != 3) {
                        iMo119T2 = (iM19965h - i13) / 2;
                    } else if (interfaceC0027f2.getLayoutDirection() == EnumC10649j.Ltr) {
                        iMo119T3 = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a);
                        iMo119T2 = (iM19965h - iMo119T3) - i13;
                    } else {
                        iMo119T2 = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a);
                    }
                    c0088e = new C0088e(iMo119T2, i44);
                }
                int i45 = i18;
                List listMo82h4 = interfaceC0027f2.mo82h(EnumC8397h1.BottomBar, new C0972b(new C8369b((Function2) this.f35476H, 2), -2146438447, true));
                ArrayList arrayList7 = new ArrayList(listMo82h4.size());
                int size4 = listMo82h4.size();
                for (int i46 = 0; i46 < size4; i46++) {
                    arrayList7.add(((InterfaceC0032h0) listMo82h4.get(i46)).mo94z(jM19958a));
                }
                if (arrayList7.isEmpty()) {
                    obj6 = null;
                } else {
                    obj6 = arrayList7.get(0);
                    int i47 = ((AbstractC0055s0) obj6).f105b;
                    int iM15778h6 = AbstractC7333p.m15778h(arrayList7);
                    if (1 <= iM15778h6) {
                        int i48 = 1;
                        while (true) {
                            Object obj17 = arrayList7.get(i48);
                            Object obj18 = obj6;
                            int i49 = ((AbstractC0055s0) obj17).f105b;
                            if (i47 < i49) {
                                i47 = i49;
                                obj6 = obj17;
                            } else {
                                obj6 = obj18;
                            }
                            if (i48 != iM15778h6) {
                                i48++;
                            }
                        }
                    }
                }
                AbstractC0055s0 abstractC0055s3 = (AbstractC0055s0) obj6;
                Integer numValueOf2 = abstractC0055s3 != null ? Integer.valueOf(abstractC0055s3.f105b) : null;
                if (c0088e != null) {
                    int i51 = c0088e.f233b;
                    if (numValueOf2 == null || i33 == 3) {
                        iMo119T = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a) + i51;
                        iMo12377d = interfaceC4996z1.mo12377d(interfaceC0027f2);
                    } else {
                        iMo119T = numValueOf2.intValue() + i51;
                        iMo12377d = interfaceC0027f2.mo119T(AbstractC8393g1.f35584a);
                    }
                    numValueOf = Integer.valueOf(iMo12377d + iMo119T);
                } else {
                    numValueOf = null;
                }
                if (i11 != 0) {
                    iIntValue = i11 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : interfaceC4996z1.mo12377d(interfaceC0027f2));
                    i12 = iM19965h;
                } else {
                    i12 = iM19965h;
                    iIntValue = 0;
                }
                C0088e c0088e2 = c0088e;
                int i52 = i12;
                ArrayList arrayList8 = arrayList;
                List listMo82h5 = interfaceC0027f2.mo82h(EnumC8397h1.MainContent, new C0972b(new C8376c1((InterfaceC4996z0) this.f35477L, interfaceC0027f2, arrayList8, i45, arrayList7, numValueOf2, this.f35480d), -1213360416, true));
                ArrayList arrayList9 = new ArrayList(listMo82h5.size());
                int size5 = listMo82h5.size();
                for (int i53 = 0; i53 < size5; i53++) {
                    arrayList9.add(((InterfaceC0032h0) listMo82h5.get(i53)).mo94z(jM19958a));
                }
                return interfaceC0027f2.mo109U(i52, iM19964g, C7340w.f30922a, new C8385e1(arrayList9, arrayList8, arrayList6, arrayList7, c0088e2, i52, i31, (InterfaceC4996z0) this.f35477L, interfaceC0027f2, iM19964g, iIntValue, numValueOf2, arrayList4, numValueOf));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8376c1(InterfaceC4996z0 interfaceC4996z0, InterfaceC0027f1 interfaceC0027f1, ArrayList arrayList, int i11, ArrayList arrayList2, Integer num, Function3 function3) {
        super(2);
        this.f35481e = interfaceC4996z0;
        this.f35482f = interfaceC0027f1;
        this.f35483s = arrayList;
        this.f35479c = i11;
        this.f35476H = arrayList2;
        this.f35477L = num;
        this.f35480d = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8376c1(Function2 function2, Function2 function3, Function2 function4, int i11, InterfaceC4996z0 interfaceC4996z0, Function2 function5, Function3 function6) {
        super(2);
        this.f35481e = function2;
        this.f35482f = function3;
        this.f35483s = function4;
        this.f35479c = i11;
        this.f35477L = interfaceC4996z0;
        this.f35476H = function5;
        this.f35480d = function6;
    }
}
