package p488uv;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mx.C7398f;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p130ex.C4359t;
import p130ex.InterfaceC4354o;
import p271kx.C6452l;
import p271kx.C6455o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7013s0;
import p295lx.AbstractC7022x;
import p295lx.AbstractC7027z0;
import p295lx.C6990h;
import p295lx.C6993i0;
import p295lx.C6994j;
import p295lx.C7021w0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p360ox.InterfaceC8063e;
import p432rv.AbstractC9226t0;
import p432rv.C9185b0;
import p432rv.C9229v;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p489uw.C10473f;
import p565xw.AbstractC12138e;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C10465x extends AbstractC10466y {

    /* JADX INFO: renamed from: a */
    public final AbstractC10466y f41863a;

    /* JADX INFO: renamed from: b */
    public final C7021w0 f41864b;

    /* JADX INFO: renamed from: c */
    public C7021w0 f41865c;

    /* JADX INFO: renamed from: d */
    public ArrayList f41866d;

    /* JADX INFO: renamed from: e */
    public ArrayList f41867e;

    /* JADX INFO: renamed from: f */
    public C6994j f41868f;

    public C10465x(AbstractC10466y abstractC10466y, C7021w0 c7021w0) {
        this.f41863a = abstractC10466y;
        this.f41864b = c7021w0;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005b  */
    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m19750I(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10 || i11 == 13 || i11 == 23) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10 || i11 == 13 || i11 == 23) ? 3 : 2];
        if (i11 == 2) {
            objArr[0] = "typeArguments";
        } else if (i11 == 3) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i11 == 5) {
            objArr[0] = "typeSubstitution";
        } else if (i11 == 6) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i11 == 8) {
            objArr[0] = "typeArguments";
        } else if (i11 == 10) {
            objArr[0] = "typeSubstitution";
        } else if (i11 == 13) {
            objArr[0] = "kotlinTypeRefiner";
        } else if (i11 != 23) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
        } else {
            objArr[0] = "substitutor";
        }
        switch (i11) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 10:
            case 13:
            case 23:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            case 4:
            case 7:
            case 9:
            case 11:
                objArr[1] = "getMemberScope";
                break;
            case 12:
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getDefaultType";
                break;
            case 17:
                objArr[1] = "getContextReceivers";
                break;
            case 18:
                objArr[1] = "getConstructors";
                break;
            case 19:
                objArr[1] = "getAnnotations";
                break;
            case 20:
                objArr[1] = "getName";
                break;
            case 21:
                objArr[1] = "getOriginal";
                break;
            case 22:
                objArr[1] = "getContainingDeclaration";
                break;
            case 24:
                objArr[1] = "substitute";
                break;
            case 25:
                objArr[1] = "getKind";
                break;
            case 26:
                objArr[1] = "getModality";
                break;
            case 27:
                objArr[1] = "getVisibility";
                break;
            case 28:
                objArr[1] = "getUnsubstitutedInnerClassesScope";
                break;
            case 29:
                objArr[1] = "getSource";
                break;
            case 30:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 31:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "getTypeConstructor";
                break;
        }
        if (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6 || i11 == 8 || i11 == 10) {
            objArr[2] = "getMemberScope";
        } else if (i11 == 13) {
            objArr[2] = "getUnsubstitutedMemberScope";
        } else if (i11 == 23) {
            objArr[2] = "substitute";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6 && i11 != 8 && i11 != 10 && i11 != 13 && i11 != 23) {
            throw new IllegalStateException(str2);
        }
        throw new IllegalArgumentException(str2);
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: B0 */
    public final boolean mo13438B0() {
        return this.f41863a.mo13438B0();
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return this.f41863a.mo13439D();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: D0 */
    public final C10462u mo18460D0() {
        throw new UnsupportedOperationException();
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return this.f41863a.mo13440F();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final C10439i mo13441K() {
        return this.f41863a.mo13441K();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final InterfaceC4354o mo13442L() {
        InterfaceC4354o interfaceC4354oMo13442L = this.f41863a.mo13442L();
        if (interfaceC4354oMo13442L != null) {
            return interfaceC4354oMo13442L;
        }
        m19750I(15);
        throw null;
    }

    /* JADX INFO: renamed from: P */
    public final C7021w0 m19751P() {
        if (this.f41865c == null) {
            C7021w0 c7021w0 = this.f41864b;
            if (c7021w0.f30118a.mo15198e()) {
                this.f41865c = c7021w0;
            } else {
                List parameters = this.f41863a.mo13451s().getParameters();
                this.f41866d = new ArrayList(parameters.size());
                this.f41865c = AbstractC6979c.m15132A(parameters, c7021w0.m15220f(), this, this.f41866d);
                ArrayList arrayList = this.f41866d;
                AbstractC6405j.m14278f(arrayList, "<this>");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!((InterfaceC9224s0) obj).mo18459e0()) {
                        arrayList2.add(obj);
                    }
                }
                this.f41867e = arrayList2;
            }
        }
        return this.f41865c;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: V */
    public final InterfaceC4354o mo18461V(AbstractC7013s0 abstractC7013s0) {
        AbstractC1226e.m2948i(AbstractC12138e.m21569d(this));
        return mo16215l(abstractC7013s0, C7398f.f31018a);
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo45o(this, obj);
    }

    @Override // p488uv.AbstractC10466y, p432rv.InterfaceC9196f, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9196f mo16224a() {
        InterfaceC9196f interfaceC9196fMo16224a = this.f41863a.mo16224a();
        if (interfaceC9196fMo16224a != null) {
            return interfaceC9196fMo16224a;
        }
        m19750I(21);
        throw null;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9211m mo14054d(C7021w0 c7021w0) {
        if (c7021w0 != null) {
            return c7021w0.f30118a.mo15198e() ? this : new C10465x(this, C7021w0.m15218e(c7021w0.m15220f(), m19751P().m15220f()));
        }
        m19750I(23);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        EnumC9199g enumC9199gMo13444f = this.f41863a.mo13444f();
        if (enumC9199gMo13444f != null) {
            return enumC9199gMo13444f;
        }
        m19750I(25);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        EnumC9237z enumC9237zMo13445g = this.f41863a.mo13445g();
        if (enumC9237zMo13445g != null) {
            return enumC9237zMo13445g;
        }
        m19750I(26);
        throw null;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        InterfaceC9542h annotations = this.f41863a.getAnnotations();
        if (annotations != null) {
            return annotations;
        }
        m19750I(19);
        throw null;
    }

    @Override // p432rv.InterfaceC9209l
    public final C10473f getName() {
        C10473f name = this.f41863a.getName();
        if (name != null) {
            return name;
        }
        m19750I(20);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o visibility = this.f41863a.getVisibility();
        if (visibility != null) {
            return visibility;
        }
        m19750I(27);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: h */
    public final boolean mo13446h() {
        return this.f41863a.mo13446h();
    }

    @Override // p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return this.f41863a.isExternal();
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        return this.f41863a.isInline();
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        InterfaceC9209l interfaceC9209lMo14041j = this.f41863a.mo14041j();
        if (interfaceC9209lMo14041j != null) {
            return interfaceC9209lMo14041j;
        }
        m19750I(22);
        throw null;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: l */
    public final InterfaceC4354o mo16215l(AbstractC7013s0 abstractC7013s0, C7398f c7398f) {
        InterfaceC4354o interfaceC4354oMo16215l = this.f41863a.mo16215l(abstractC7013s0, c7398f);
        if (!this.f41864b.f30118a.mo15198e()) {
            return new C4359t(interfaceC4354oMo16215l, m19751P());
        }
        if (interfaceC4354oMo16215l != null) {
            return interfaceC4354oMo16215l;
        }
        m19750I(7);
        throw null;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        InterfaceC4354o interfaceC4354oMo13447m = this.f41863a.mo13447m(c7398f);
        if (!this.f41864b.f30118a.mo15198e()) {
            return new C4359t(interfaceC4354oMo13447m, m19751P());
        }
        if (interfaceC4354oMo13447m != null) {
            return interfaceC4354oMo13447m;
        }
        m19750I(14);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 mo14055n() {
        C6993i0 c6993i0M14342m;
        List listM15229d = AbstractC7027z0.m15229d(mo13451s().getParameters());
        InterfaceC9542h annotations = getAnnotations();
        if (annotations.isEmpty()) {
            C6993i0.f30074b.getClass();
            c6993i0M14342m = C6993i0.f30075c;
        } else {
            C6455o c6455o = C6993i0.f30074b;
            List listM15779i = AbstractC7333p.m15779i(new C6990h(annotations));
            c6455o.getClass();
            c6993i0M14342m = C6455o.m14342m(listM15779i);
        }
        return AbstractC6979c.m15160v(mo13454w0(), listM15229d, c6993i0M14342m, mo13451s(), false);
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        return InterfaceC9216o0.f38079L0;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        m19751P();
        ArrayList arrayList = this.f41867e;
        if (arrayList != null) {
            return arrayList;
        }
        m19750I(30);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: q0 */
    public final InterfaceC4354o mo13449q0() {
        InterfaceC4354o interfaceC4354oMo13449q0 = this.f41863a.mo13449q0();
        if (interfaceC4354oMo13449q0 != null) {
            return interfaceC4354oMo13449q0;
        }
        m19750I(28);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        AbstractC9226t0 abstractC9226t0Mo13450r0 = this.f41863a.mo13450r0();
        if (abstractC9226t0Mo13450r0 == null) {
            return null;
        }
        boolean z9 = abstractC9226t0Mo13450r0 instanceof C9229v;
        C7021w0 c7021w0 = this.f41864b;
        if (z9) {
            C9229v c9229v = (C9229v) abstractC9226t0Mo13450r0;
            C10473f c10473f = c9229v.f38105a;
            AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) c9229v.f38106b;
            if (abstractC6977b0 != null && !c7021w0.f30118a.mo15198e()) {
                abstractC6977b0 = (AbstractC6977b0) m19751P().m15222i(abstractC6977b0, EnumC6981c1.INVARIANT);
            }
            return new C9229v(c10473f, abstractC6977b0);
        }
        if (!(abstractC9226t0Mo13450r0 instanceof C9185b0)) {
            throw new C0436e0(7);
        }
        ArrayList<Pair> arrayList = ((C9185b0) abstractC9226t0Mo13450r0).f38054a;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        for (Pair pair : arrayList) {
            C10473f c10473f2 = (C10473f) pair.f28131a;
            AbstractC6977b0 abstractC6977b1 = (AbstractC6977b0) ((InterfaceC8063e) pair.f28132b);
            if (abstractC6977b1 != null && !c7021w0.f30118a.mo15198e()) {
                abstractC6977b1 = (AbstractC6977b0) m19751P().m15222i(abstractC6977b1, EnumC6981c1.INVARIANT);
            }
            arrayList2.add(new Pair(c10473f2, abstractC6977b1));
        }
        return new C9185b0(arrayList2);
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        InterfaceC7001m0 interfaceC7001m0Mo13451s = this.f41863a.mo13451s();
        if (this.f41864b.f30118a.mo15198e()) {
            if (interfaceC7001m0Mo13451s != null) {
                return interfaceC7001m0Mo13451s;
            }
            m19750I(0);
            throw null;
        }
        if (this.f41868f == null) {
            C7021w0 c7021w0M19751P = m19751P();
            Collection collectionMo15193g = interfaceC7001m0Mo13451s.mo15193g();
            ArrayList arrayList = new ArrayList(collectionMo15193g.size());
            Iterator it = collectionMo15193g.iterator();
            while (it.hasNext()) {
                arrayList.add(c7021w0M19751P.m15222i((AbstractC7022x) it.next(), EnumC6981c1.INVARIANT));
            }
            this.f41868f = new C6994j(this, this.f41866d, arrayList, C6452l.f28237e);
        }
        C6994j c6994j = this.f41868f;
        if (c6994j != null) {
            return c6994j;
        }
        m19750I(1);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return this.f41863a.mo13452t();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        Collection<C10439i> collectionMo13453v = this.f41863a.mo13453v();
        ArrayList arrayList = new ArrayList(collectionMo13453v.size());
        for (C10439i c10439i : collectionMo13453v) {
            C10439i c10439i2 = c10439i;
            c10439i2.getClass();
            C10459s c10459sM19742f1 = c10439i2.m19742f1(C7021w0.f30117b);
            c10459sM19742f1.f41814e = c10439i.mo19684Y0();
            c10459sM19742f1.mo11639w(c10439i2.mo13445g());
            c10459sM19742f1.mo11630j(c10439i2.getVisibility());
            c10459sM19742f1.mo11620b(c10439i2.mo16238f());
            c10459sM19742f1.f41808Y = false;
            arrayList.add(((C10439i) c10459sM19742f1.f41824p2.mo17373c1(c10459sM19742f1)).mo14054d(m19751P()));
        }
        return arrayList;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: w0 */
    public final InterfaceC4354o mo13454w0() {
        AbstractC1226e.m2948i(AbstractC12138e.m21569d(this.f41863a));
        return mo13447m(C7398f.f31018a);
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return this.f41863a.mo13455x0();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: y0 */
    public final List mo14042y0() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19750I(17);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: z */
    public final boolean mo13456z() {
        return this.f41863a.mo13456z();
    }
}
