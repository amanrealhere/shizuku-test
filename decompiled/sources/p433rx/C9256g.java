package p433rx;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mx.InterfaceC7396d;
import p038bx.AbstractC1226e;
import p159fx.C4907c;
import p159fx.InterfaceC4908d;
import p251jx.C6228u;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7022x;
import p358ov.AbstractC8039i;
import p358ov.AbstractC8046p;
import p358ov.EnumC8042l;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9222r0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10447m;
import p488uv.C10458r0;
import p488uv.C10462u;
import p489uw.C10469b;
import p489uw.C10473f;
import p533ww.C11539k;
import p545x9.AbstractC11732g6;
import p565xw.AbstractC12142i;

/* JADX INFO: renamed from: rx.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9256g implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38189a;

    /* JADX INFO: renamed from: b */
    public static final C9256g f38183b = new C9256g(0);

    /* JADX INFO: renamed from: c */
    public static final C9256g f38184c = new C9256g(1);

    /* JADX INFO: renamed from: d */
    public static final C9256g f38185d = new C9256g(2);

    /* JADX INFO: renamed from: e */
    public static final C9256g f38186e = new C9256g(3);

    /* JADX INFO: renamed from: f */
    public static final C9256g f38187f = new C9256g(4);

    /* JADX INFO: renamed from: s */
    public static final C9256g f38188s = new C9256g(5);

    /* JADX INFO: renamed from: H */
    public static final C9256g f38180H = new C9256g(6);

    /* JADX INFO: renamed from: L */
    public static final C9256g f38181L = new C9256g(7);

    /* JADX INFO: renamed from: M */
    public static final C9256g f38182M = new C9256g(8);

    public /* synthetic */ C9256g(int i11) {
        this.f38189a = i11;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC6977b0 abstractC6977b0Mo14055n;
        AbstractC6978b1 abstractC6978b1M21032j;
        AbstractC7022x returnType;
        C10469b c10469bM2945f;
        AbstractC7022x returnType2;
        boolean zM15938b;
        boolean z9 = true;
        switch (this.f38189a) {
            case 0:
                AbstractC6405j.m14278f((InterfaceC9227u) obj, "<this>");
                return null;
            case 1:
                AbstractC6405j.m14278f((InterfaceC9227u) obj, "<this>");
                return null;
            case 2:
                AbstractC6405j.m14278f((InterfaceC9227u) obj, "<this>");
                return null;
            case 3:
                InterfaceC9227u Checks = (InterfaceC9227u) obj;
                List list = AbstractC9265p.f38207a;
                AbstractC6405j.m14278f(Checks, "$this$Checks");
                List listMo16231Q = Checks.mo16231Q();
                AbstractC6405j.m14277e(listMo16231Q, "getValueParameters(...)");
                C10458r0 c10458r0 = (C10458r0) AbstractC7332o.m15730R(listMo16231Q);
                if (c10458r0 == null || AbstractC1226e.m2940a(c10458r0) || c10458r0.f41799Q != null) {
                    return "last parameter should not have a default value or be a vararg";
                }
                return null;
            case 4:
                InterfaceC9227u Checks2 = (InterfaceC9227u) obj;
                List list2 = AbstractC9265p.f38207a;
                AbstractC6405j.m14278f(Checks2, "$this$Checks");
                InterfaceC9209l interfaceC9209lMo14041j = Checks2.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j, "getContainingDeclaration(...)");
                if (interfaceC9209lMo14041j instanceof InterfaceC9196f) {
                    C10473f c10473f = AbstractC8039i.f34015e;
                    if (AbstractC8039i.m17076b((InterfaceC9196f) interfaceC9209lMo14041j, AbstractC8046p.f34055a)) {
                        return null;
                    }
                }
                Collection collectionMo16242k = Checks2.mo16242k();
                AbstractC6405j.m14277e(collectionMo16242k, "getOverriddenDescriptors(...)");
                Collection collection = collectionMo16242k;
                if (!collection.isEmpty()) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        InterfaceC9209l interfaceC9209lMo14041j2 = ((InterfaceC9227u) it.next()).mo14041j();
                        AbstractC6405j.m14277e(interfaceC9209lMo14041j2, "getContainingDeclaration(...)");
                        if (interfaceC9209lMo14041j2 instanceof InterfaceC9196f) {
                            C10473f c10473f2 = AbstractC8039i.f34015e;
                            if (AbstractC8039i.m17076b((InterfaceC9196f) interfaceC9209lMo14041j2, AbstractC8046p.f34055a)) {
                                return null;
                            }
                        }
                    }
                }
                InterfaceC9209l interfaceC9209lMo14041j3 = Checks2.mo14041j();
                InterfaceC9196f interfaceC9196f = interfaceC9209lMo14041j3 instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9209lMo14041j3 : null;
                if (interfaceC9196f != null) {
                    if (!AbstractC12142i.m21589e(interfaceC9196f)) {
                        interfaceC9196f = null;
                    }
                    if (interfaceC9196f != null && (abstractC6977b0Mo14055n = interfaceC9196f.mo14055n()) != null && (abstractC6978b1M21032j = AbstractC11732g6.m21032j(abstractC6977b0Mo14055n)) != null && (returnType = Checks2.getReturnType()) != null && AbstractC6405j.m14274b(((AbstractC10447m) Checks2).getName(), AbstractC9266q.f38211d)) {
                        C10473f c10473f3 = AbstractC8039i.f34015e;
                        if ((AbstractC8039i.m17067B(returnType, AbstractC8046p.f34069h) || AbstractC8039i.m17070E(returnType)) && Checks2.mo16231Q().size() == 1) {
                            AbstractC7022x type = ((C10458r0) Checks2.mo16231Q().get(0)).getType();
                            AbstractC6405j.m14277e(type, "getType(...)");
                            if (AbstractC6405j.m14274b(AbstractC11732g6.m21032j(type), abstractC6978b1M21032j) && Checks2.mo16240h0().isEmpty() && Checks2.mo16236c0() == null) {
                                return null;
                            }
                        }
                    }
                }
                StringBuilder sb2 = new StringBuilder("must override ''equals()'' in Any");
                InterfaceC9209l interfaceC9209lMo14041j4 = Checks2.mo14041j();
                AbstractC6405j.m14277e(interfaceC9209lMo14041j4, "getContainingDeclaration(...)");
                if (AbstractC12142i.m21589e(interfaceC9209lMo14041j4)) {
                    C11539k c11539k = C11539k.f44596d;
                    InterfaceC9209l interfaceC9209lMo14041j5 = Checks2.mo14041j();
                    AbstractC6405j.m14276d(interfaceC9209lMo14041j5, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    AbstractC6977b0 abstractC6977b0Mo14055n2 = ((InterfaceC9196f) interfaceC9209lMo14041j5).mo14055n();
                    AbstractC6405j.m14277e(abstractC6977b0Mo14055n2, "getDefaultType(...)");
                    sb2.append(" or define ''equals(other: " + c11539k.m20766X(AbstractC11732g6.m21032j(abstractC6977b0Mo14055n2)) + "): Boolean''");
                }
                return sb2.toString();
            case 5:
                InterfaceC9227u Checks3 = (InterfaceC9227u) obj;
                List list3 = AbstractC9265p.f38207a;
                AbstractC6405j.m14278f(Checks3, "$this$Checks");
                C10462u c10462uMo16232X = Checks3.mo16232X();
                if (c10462uMo16232X == null) {
                    c10462uMo16232X = Checks3.mo16236c0();
                }
                if (c10462uMo16232X == null) {
                    z9 = false;
                } else {
                    AbstractC7022x returnType3 = Checks3.getReturnType();
                    if (!(returnType3 != null ? InterfaceC7396d.f31016a.m15938b(returnType3, c10462uMo16232X.getType()) : false)) {
                        InterfaceC4908d interfaceC4908dM19748Z0 = c10462uMo16232X.m19748Z0();
                        AbstractC6405j.m14277e(interfaceC4908dM19748Z0, "getValue(...)");
                        if (interfaceC4908dM19748Z0 instanceof C4907c) {
                            InterfaceC9196f interfaceC9196f2 = ((C4907c) interfaceC4908dM19748Z0).f23357a;
                            if (interfaceC9196f2.mo13439D() && (c10469bM2945f = AbstractC1226e.m2945f(interfaceC9196f2)) != null) {
                                InterfaceC9203i interfaceC9203iM18478e = AbstractC9231w.m18478e(AbstractC1226e.m2949j(interfaceC9196f2), c10469bM2945f);
                                InterfaceC9222r0 interfaceC9222r0 = interfaceC9203iM18478e instanceof InterfaceC9222r0 ? (InterfaceC9222r0) interfaceC9203iM18478e : null;
                                if (interfaceC9222r0 == null || (returnType2 = Checks3.getReturnType()) == null) {
                                    zM15938b = false;
                                } else {
                                    zM15938b = InterfaceC7396d.f31016a.m15938b(returnType2, ((C6228u) interfaceC9222r0).m14051a1());
                                }
                            } else {
                                zM15938b = false;
                            }
                        } else {
                            zM15938b = false;
                        }
                        if (!zM15938b) {
                            z9 = false;
                        }
                    }
                }
                if (z9) {
                    return null;
                }
                return "receiver must be a supertype of the return type";
            case 6:
                AbstractC8039i abstractC8039i = (AbstractC8039i) obj;
                C9267r c9267r = C9267r.f38228c;
                AbstractC6405j.m14278f(abstractC8039i, "<this>");
                return abstractC8039i.m17097s(EnumC8042l.BOOLEAN);
            case 7:
                AbstractC8039i abstractC8039i2 = (AbstractC8039i) obj;
                C9268s c9268s = C9268s.f38229c;
                AbstractC6405j.m14278f(abstractC8039i2, "<this>");
                return abstractC8039i2.m17097s(EnumC8042l.INT);
            default:
                AbstractC8039i abstractC8039i3 = (AbstractC8039i) obj;
                C9269t c9269t = C9269t.f38230c;
                AbstractC6405j.m14278f(abstractC8039i3, "<this>");
                return abstractC8039i3.m17100w();
        }
    }
}
