package p488uv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p159fx.C4905a;
import p159fx.C4906b;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p432rv.AbstractC9217p;
import p432rv.C9218p0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import p490ux.AbstractC10488k;
import p490ux.C10485h;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10436g0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC9209l f41718a;

    /* JADX INFO: renamed from: b */
    public EnumC9237z f41719b;

    /* JADX INFO: renamed from: c */
    public C4328o f41720c;

    /* JADX INFO: renamed from: e */
    public EnumC9187c f41722e;

    /* JADX INFO: renamed from: h */
    public final C10462u f41725h;

    /* JADX INFO: renamed from: i */
    public final C10473f f41726i;

    /* JADX INFO: renamed from: j */
    public final AbstractC7022x f41727j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C10438h0 f41728k;

    /* JADX INFO: renamed from: d */
    public InterfaceC9212m0 f41721d = null;

    /* JADX INFO: renamed from: f */
    public AbstractC7013s0 f41723f = AbstractC7013s0.f30105a;

    /* JADX INFO: renamed from: g */
    public boolean f41724g = true;

    public C10436g0(C10438h0 c10438h0) {
        this.f41728k = c10438h0;
        this.f41718a = c10438h0.mo14041j();
        this.f41719b = c10438h0.mo13445g();
        this.f41720c = c10438h0.getVisibility();
        this.f41722e = c10438h0.mo16238f();
        this.f41725h = c10438h0.f41748m2;
        this.f41726i = c10438h0.getName();
        this.f41727j = c10438h0.getType();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m19689a(int i11) {
        String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 9 || i11 == 11 || i11 == 19 || i11 == 13 || i11 == 14 || i11 == 16 || i11 == 17) ? 2 : 3];
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                break;
            case 4:
                objArr[0] = "type";
                break;
            case 6:
                objArr[0] = "modality";
                break;
            case 8:
                objArr[0] = "visibility";
                break;
            case 10:
                objArr[0] = "kind";
                break;
            case 12:
                objArr[0] = "typeParameters";
                break;
            case 15:
                objArr[0] = "substitution";
                break;
            case 18:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "owner";
                break;
        }
        if (i11 == 1) {
            objArr[1] = "setOwner";
        } else if (i11 == 2) {
            objArr[1] = "setOriginal";
        } else if (i11 == 3) {
            objArr[1] = "setPreserveSourceElement";
        } else if (i11 == 5) {
            objArr[1] = "setReturnType";
        } else if (i11 == 7) {
            objArr[1] = "setModality";
        } else if (i11 == 9) {
            objArr[1] = "setVisibility";
        } else if (i11 == 11) {
            objArr[1] = "setKind";
        } else if (i11 == 19) {
            objArr[1] = "setName";
        } else if (i11 == 13) {
            objArr[1] = "setTypeParameters";
        } else if (i11 == 14) {
            objArr[1] = "setDispatchReceiverParameter";
        } else if (i11 == 16) {
            objArr[1] = "setSubstitution";
        } else if (i11 != 17) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
        } else {
            objArr[1] = "setCopyOverrides";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 7:
            case 9:
            case 11:
            case 13:
            case 14:
            case 16:
            case 17:
            case 19:
                break;
            case 4:
                objArr[2] = "setReturnType";
                break;
            case 6:
                objArr[2] = "setModality";
                break;
            case 8:
                objArr[2] = "setVisibility";
                break;
            case 10:
                objArr[2] = "setKind";
                break;
            case 12:
                objArr[2] = "setTypeParameters";
                break;
            case 15:
                objArr[2] = "setSubstitution";
                break;
            case 18:
                objArr[2] = "setName";
                break;
            default:
                objArr[2] = "setOwner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 5 && i11 != 7 && i11 != 9 && i11 != 11 && i11 != 19 && i11 != 13 && i11 != 14 && i11 != 16 && i11 != 17) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public final C10438h0 m19690b() {
        C10462u c10462u;
        C10462u c10462u2;
        C10440i0 c10440i0;
        C10442j0 c10442j0;
        C7021w0 c7021w0;
        Function0 function0;
        C10462u c10462u3;
        C10462u c10462u4;
        InterfaceC9209l interfaceC9209l = this.f41718a;
        EnumC9237z enumC9237z = this.f41719b;
        C4328o c4328o = this.f41720c;
        InterfaceC9212m0 interfaceC9212m0 = this.f41721d;
        EnumC9187c enumC9187c = this.f41722e;
        C10473f c10473f = this.f41726i;
        C10438h0 c10438h0 = this.f41728k;
        C10438h0 c10438h0Mo12653b1 = c10438h0.mo12653b1(interfaceC9209l, enumC9237z, c4328o, interfaceC9212m0, enumC9187c, c10473f);
        List typeParameters = c10438h0.getTypeParameters();
        ArrayList arrayList = new ArrayList(((ArrayList) typeParameters).size());
        C7021w0 c7021w0M15132A = AbstractC6979c.m15132A(typeParameters, this.f41723f, c10438h0Mo12653b1, arrayList);
        EnumC6981c1 enumC6981c1 = EnumC6981c1.OUT_VARIANCE;
        AbstractC7022x abstractC7022x = this.f41727j;
        AbstractC7022x abstractC7022xM15222i = c7021w0M15132A.m15222i(abstractC7022x, enumC6981c1);
        if (abstractC7022xM15222i != null) {
            EnumC6981c1 enumC6981c2 = EnumC6981c1.IN_VARIANCE;
            AbstractC7022x abstractC7022xM15222i2 = c7021w0M15132A.m15222i(abstractC7022x, enumC6981c2);
            if (abstractC7022xM15222i2 != null) {
                c10438h0Mo12653b1.mo12654f1(abstractC7022xM15222i2);
            }
            C10462u c10462u5 = this.f41725h;
            if (c10462u5 != null) {
                C10462u c10462uMo14054d = c10462u5.mo14054d(c7021w0M15132A);
                c10462u = c10462uMo14054d != null ? c10462uMo14054d : null;
            }
            C10462u c10462u6 = c10438h0.f41749n2;
            if (c10462u6 != null) {
                AbstractC7022x abstractC7022xM15222i3 = c7021w0M15132A.m15222i(c10462u6.getType(), enumC6981c2);
                if (abstractC7022xM15222i3 == null) {
                    c10462u4 = null;
                } else {
                    c10462u6.m19748Z0();
                    c10462u4 = new C10462u(c10438h0Mo12653b1, new C4906b(c10438h0Mo12653b1, abstractC7022xM15222i3), c10462u6.getAnnotations());
                }
                c10462u2 = c10462u4;
            } else {
                c10462u2 = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (C10462u c10462u7 : c10438h0.f41747l2) {
                AbstractC7022x abstractC7022xM15222i4 = c7021w0M15132A.m15222i(c10462u7.getType(), EnumC6981c1.IN_VARIANCE);
                if (abstractC7022xM15222i4 == null) {
                    c10462u3 = null;
                } else {
                    C10473f c10473fM12362X0 = ((C4905a) c10462u7.m19748Z0()).m12362X0();
                    c10462u7.m19748Z0();
                    c10462u3 = new C10462u(c10438h0Mo12653b1, new C4905a(c10438h0Mo12653b1, abstractC7022xM15222i4, c10473fM12362X0), c10462u7.getAnnotations());
                }
                if (c10462u3 != null) {
                    arrayList2.add(c10462u3);
                }
            }
            c10438h0Mo12653b1.m19698g1(abstractC7022xM15222i, arrayList, c10462u, c10462u2, arrayList2);
            C10440i0 c10440i1 = c10438h0.f41751p2;
            C9218p0 c9218p0 = InterfaceC9216o0.f38079L0;
            if (c10440i1 == null) {
                c10440i0 = null;
            } else {
                InterfaceC9542h annotations = c10440i1.getAnnotations();
                EnumC9237z enumC9237z2 = this.f41719b;
                C4328o visibility = c10438h0.f41751p2.getVisibility();
                if (this.f41722e == EnumC9187c.FAKE_OVERRIDE && AbstractC9217p.m18469e(AbstractC9217p.m18470f(visibility.f21621a.mo16354t()))) {
                    visibility = AbstractC9217p.f38087h;
                }
                C4328o c4328o2 = visibility;
                C10440i0 c10440i2 = c10438h0.f41751p2;
                boolean z9 = c10440i2.f41714f;
                boolean z11 = c10440i2.f41715s;
                boolean z12 = c10440i2.f41710M;
                EnumC9187c enumC9187c2 = this.f41722e;
                InterfaceC9212m0 interfaceC9212m1 = this.f41721d;
                c10440i0 = new C10440i0(c10438h0Mo12653b1, annotations, enumC9237z2, c4328o2, z9, z11, z12, enumC9187c2, interfaceC9212m1 == null ? null : interfaceC9212m1.mo16233b(), c9218p0);
            }
            if (c10440i0 != null) {
                C10440i0 c10440i3 = c10438h0.f41751p2;
                AbstractC7022x abstractC7022x2 = c10440i3.f41758Z;
                c10440i0.f41713Y = C10438h0.m19694c1(c7021w0M15132A, c10440i3);
                c10440i0.m19707c1(abstractC7022x2 != null ? c7021w0M15132A.m15222i(abstractC7022x2, EnumC6981c1.OUT_VARIANCE) : null);
            }
            C10442j0 c10442j1 = c10438h0.f41752q2;
            if (c10442j1 == null) {
                c10442j0 = null;
            } else {
                InterfaceC9542h annotations2 = c10442j1.getAnnotations();
                EnumC9237z enumC9237z3 = this.f41719b;
                C4328o visibility2 = c10438h0.f41752q2.getVisibility();
                if (this.f41722e == EnumC9187c.FAKE_OVERRIDE && AbstractC9217p.m18469e(AbstractC9217p.m18470f(visibility2.f21621a.mo16354t()))) {
                    visibility2 = AbstractC9217p.f38087h;
                }
                C4328o c4328o3 = visibility2;
                C10442j0 c10442j2 = c10438h0.f41752q2;
                boolean z13 = c10442j2.f41714f;
                boolean z14 = c10442j2.f41715s;
                boolean z15 = c10442j2.f41710M;
                EnumC9187c enumC9187c3 = this.f41722e;
                InterfaceC9212m0 interfaceC9212m2 = this.f41721d;
                c10442j0 = new C10442j0(c10438h0Mo12653b1, annotations2, enumC9237z3, c4328o3, z13, z14, z15, enumC9187c3, interfaceC9212m2 == null ? null : interfaceC9212m2.mo16235c(), c9218p0);
            }
            if (c10442j0 != null) {
                c7021w0 = c7021w0M15132A;
                List listM19740d1 = AbstractC10461t.m19740d1(c10442j0, c10438h0.f41752q2.mo16231Q(), c7021w0, false, false, null);
                if (listM19740d1 == null) {
                    listM19740d1 = Collections.singletonList(C10442j0.m19710b1(c10442j0, AbstractC1226e.m2944e(this.f41718a).m17093n(), ((C10458r0) c10438h0.f41752q2.mo16231Q().get(0)).getAnnotations()));
                }
                if (listM19740d1.size() != 1) {
                    throw new IllegalStateException();
                }
                c10442j0.f41713Y = C10438h0.m19694c1(c7021w0, c10438h0.f41752q2);
                C10458r0 c10458r0 = (C10458r0) listM19740d1.get(0);
                if (c10458r0 == null) {
                    C10442j0.m19709E0(6);
                    throw null;
                }
                c10442j0.f41762Z = c10458r0;
            } else {
                c7021w0 = c7021w0M15132A;
            }
            C10457r c10457r = c10438h0.f41753r2;
            C10457r c10457r2 = c10457r == null ? null : new C10457r(c10457r.getAnnotations(), c10438h0Mo12653b1);
            C10457r c10457r3 = c10438h0.f41755s2;
            c10438h0Mo12653b1.m19696d1(c10440i0, c10442j0, c10457r2, c10457r3 != null ? new C10457r(c10457r3.getAnnotations(), c10438h0Mo12653b1) : null);
            if (this.f41724g) {
                int i11 = C10485h.f41940c;
                C10485h c10485hM19784e = AbstractC10488k.m19784e();
                Iterator it = c10438h0.mo16242k().iterator();
                while (it.hasNext()) {
                    c10485hM19784e.add(((InterfaceC9212m0) it.next()).mo14054d(c7021w0));
                }
                c10438h0Mo12653b1.f41740X = c10485hM19784e;
            }
            if (c10438h0.mo12656u() && (function0 = c10438h0.f41736L) != null) {
                c10438h0Mo12653b1.m19697e1(c10438h0.f41735H, function0);
            }
            return c10438h0Mo12653b1;
        }
        return null;
    }
}
