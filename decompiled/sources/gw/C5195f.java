package gw;

import ax.C0865b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p129ew.C4328o;
import p201hw.C5482c;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p433rx.AbstractC9265p;
import p433rx.C9255f;
import p433rx.C9257h;
import p433rx.InterfaceC9254e;
import p488uv.AbstractC10461t;
import p488uv.C10444k0;
import p488uv.C10459s;
import p488uv.C10462u;
import p489uw.C10473f;
import p522w9.AbstractC10970b1;
import p532wv.C11528f;
import p565xw.AbstractC12149p;
import p566xx.C12163m;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: gw.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5195f extends C10444k0 implements InterfaceC5190a {

    /* JADX INFO: renamed from: y2 */
    public static final C0865b f24234y2 = new C0865b();

    /* JADX INFO: renamed from: z2 */
    public static final C0865b f24235z2 = new C0865b();

    /* JADX INFO: renamed from: w2 */
    public EnumC5194e f24236w2;

    /* JADX INFO: renamed from: x2 */
    public final boolean f24237x2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5195f(InterfaceC9209l interfaceC9209l, C10444k0 c10444k0, InterfaceC9542h interfaceC9542h, C10473f c10473f, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0, boolean z9) {
        super(interfaceC9209l, c10444k0, interfaceC9542h, c10473f, enumC9187c, interfaceC9216o0);
        if (interfaceC9209l == null) {
            m12647E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m12647E0(1);
            throw null;
        }
        if (c10473f == null) {
            m12647E0(2);
            throw null;
        }
        if (enumC9187c == null) {
            m12647E0(3);
            throw null;
        }
        this.f24236w2 = null;
        this.f24237x2 = z9;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m12647E0(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 21) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 13) {
            objArr[1] = ScpmApiContract.Method.INITIALIZE;
        } else if (i11 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = ScpmApiContract.Method.INITIALIZE;
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: o1 */
    public static C5195f m12648o1(InterfaceC9209l interfaceC9209l, C5482c c5482c, C10473f c10473f, C11528f c11528f, boolean z9) {
        if (interfaceC9209l == null) {
            m12647E0(5);
            throw null;
        }
        if (c10473f != null) {
            return new C5195f(interfaceC9209l, null, c5482c, c10473f, EnumC9187c.DECLARATION, c11528f, z9);
        }
        m12647E0(7);
        throw null;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: C */
    public final boolean mo12641C() {
        return this.f24236w2.isSynthesized;
    }

    @Override // p488uv.C10444k0, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final AbstractC10461t mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        if (interfaceC9209l == null) {
            m12647E0(14);
            throw null;
        }
        if (enumC9187c == null) {
            m12647E0(15);
            throw null;
        }
        if (interfaceC9542h == null) {
            m12647E0(16);
            throw null;
        }
        C10444k0 c10444k0 = (C10444k0) interfaceC9227u;
        if (c10473f == null) {
            c10473f = getName();
        }
        C5195f c5195f = new C5195f(interfaceC9209l, c10444k0, interfaceC9542h, c10473f, enumC9187c, interfaceC9216o0, this.f24237x2);
        EnumC5194e enumC5194e = this.f24236w2;
        c5195f.m12650p1(enumC5194e.isStable, enumC5194e.isSynthesized);
        return c5195f;
    }

    @Override // p488uv.C10444k0
    /* JADX INFO: renamed from: n1 */
    public final C10444k0 mo12649n1(C10462u c10462u, C10462u c10462u2, List list, List list2, List list3, AbstractC7022x abstractC7022x, EnumC9237z enumC9237z, C4328o c4328o, Map map) {
        C9255f c9255f;
        if (list == null) {
            m12647E0(9);
            throw null;
        }
        if (list2 == null) {
            m12647E0(10);
            throw null;
        }
        if (list3 == null) {
            m12647E0(11);
            throw null;
        }
        if (c4328o == null) {
            m12647E0(12);
            throw null;
        }
        super.mo12649n1(c10462u, c10462u2, list, list2, list3, abstractC7022x, enumC9237z, c4328o, map);
        for (C9257h c9257h : AbstractC9265p.f38207a) {
            C12163m c12163m = c9257h.f38191b;
            C10473f c10473f = c9257h.f38190a;
            if (c10473f == null || AbstractC6405j.m14274b(getName(), c10473f)) {
                if (c12163m != null) {
                    String strM19776b = getName().m19776b();
                    AbstractC6405j.m14277e(strM19776b, "asString(...)");
                    if (!c12163m.m21642d(strM19776b)) {
                        continue;
                    }
                }
                Collection collection = c9257h.f38192c;
                if (collection == null || collection.contains(getName())) {
                    for (InterfaceC9254e interfaceC9254e : c9257h.f38194e) {
                        if (interfaceC9254e.mo18495a(this) != null) {
                            c9255f = new C9255f(false);
                            this.f41834Z = c9255f.f36196a;
                            return this;
                        }
                    }
                    c9255f = ((String) c9257h.f38193d.invoke(this)) != null ? new C9255f(false) : C9255f.f38179c;
                    this.f41834Z = c9255f.f36196a;
                    return this;
                }
            }
        }
        c9255f = C9255f.f38178b;
        this.f41834Z = c9255f.f36196a;
        return this;
    }

    /* JADX INFO: renamed from: p1 */
    public final void m12650p1(boolean z9, boolean z11) {
        EnumC5194e enumC5194e;
        if (z9) {
            enumC5194e = z11 ? EnumC5194e.STABLE_SYNTHESIZED : EnumC5194e.STABLE_DECLARED;
        } else {
            enumC5194e = z11 ? EnumC5194e.NON_STABLE_SYNTHESIZED : EnumC5194e.NON_STABLE_DECLARED;
        }
        if (enumC5194e == null) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus.get must not return null");
        }
        this.f24236w2 = enumC5194e;
    }

    @Override // gw.InterfaceC5190a
    /* JADX INFO: renamed from: w */
    public final InterfaceC5190a mo12638w(AbstractC7022x abstractC7022x, ArrayList arrayList, AbstractC7022x abstractC7022x2, Pair pair) {
        ArrayList arrayListM20336a = AbstractC10970b1.m20336a(arrayList, mo16231Q(), this);
        C10462u c10462uM21624k = abstractC7022x == null ? null : AbstractC12149p.m21624k(this, abstractC7022x, C9541g.f39176a);
        C10459s c10459sM19742f1 = m19742f1(C7021w0.f30117b);
        c10459sM19742f1.f41825s = arrayListM20336a;
        c10459sM19742f1.f41805Q = abstractC7022x2;
        c10459sM19742f1.f41803L = c10462uM21624k;
        c10459sM19742f1.f41816h2 = true;
        c10459sM19742f1.f41806V1 = true;
        C5195f c5195f = (C5195f) c10459sM19742f1.f41824p2.mo17373c1(c10459sM19742f1);
        if (pair != null) {
            c5195f.m19743g1((InterfaceC9181a) pair.f28131a, pair.f28132b);
        }
        if (c5195f != null) {
            return c5195f;
        }
        m12647E0(21);
        throw null;
    }
}
