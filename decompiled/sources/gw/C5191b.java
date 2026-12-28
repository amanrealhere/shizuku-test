package gw;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import kotlin.Pair;
import mu.C7339v;
import p295lx.AbstractC7022x;
import p432rv.EnumC9187c;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p488uv.AbstractC10461t;
import p488uv.C10439i;
import p489uw.C10473f;
import p522w9.AbstractC10970b1;
import p532wv.C11528f;
import p565xw.AbstractC12149p;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: gw.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5191b extends C10439i implements InterfaceC5190a {

    /* JADX INFO: renamed from: x2 */
    public Boolean f24232x2;

    /* JADX INFO: renamed from: y2 */
    public Boolean f24233y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5191b(InterfaceC9196f interfaceC9196f, C5191b c5191b, InterfaceC9542h interfaceC9542h, boolean z9, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC9196f, c5191b, interfaceC9542h, z9, enumC9187c, interfaceC9216o0);
        if (interfaceC9196f == null) {
            m12639E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m12639E0(1);
            throw null;
        }
        if (enumC9187c == null) {
            m12639E0(2);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m12639E0(3);
            throw null;
        }
        this.f24232x2 = null;
        this.f24233y2 = null;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m12639E0(int i11) {
        String str = (i11 == 11 || i11 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 11 || i11 == 18) ? 2 : 3];
        switch (i11) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i11 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i11 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 11 && i11 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: q1 */
    public static C5191b m12640q1(InterfaceC9196f interfaceC9196f, InterfaceC9542h interfaceC9542h, boolean z9, C11528f c11528f) {
        if (interfaceC9196f != null) {
            return new C5191b(interfaceC9196f, null, interfaceC9542h, z9, EnumC9187c.DECLARATION, c11528f);
        }
        m12639E0(4);
        throw null;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: C */
    public final boolean mo12641C() {
        return this.f24233y2.booleanValue();
    }

    @Override // p488uv.C10439i, p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public final /* bridge */ /* synthetic */ AbstractC10461t mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        return m12646r1(interfaceC9209l, interfaceC9227u, enumC9187c, interfaceC9542h, interfaceC9216o0);
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: h1 */
    public final void mo12643h1(boolean z9) {
        this.f24232x2 = Boolean.valueOf(z9);
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: i1 */
    public final void mo12644i1(boolean z9) {
        this.f24233y2 = Boolean.valueOf(z9);
    }

    @Override // p488uv.C10439i
    /* JADX INFO: renamed from: k1 */
    public final /* bridge */ /* synthetic */ C10439i mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        return m12646r1(interfaceC9209l, interfaceC9227u, enumC9187c, interfaceC9542h, interfaceC9216o0);
    }

    /* JADX INFO: renamed from: r1 */
    public final C5191b m12646r1(InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, EnumC9187c enumC9187c, InterfaceC9542h interfaceC9542h, InterfaceC9216o0 interfaceC9216o0) {
        if (interfaceC9209l == null) {
            m12639E0(7);
            throw null;
        }
        if (enumC9187c == null) {
            m12639E0(8);
            throw null;
        }
        if (interfaceC9542h == null) {
            m12639E0(9);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m12639E0(10);
            throw null;
        }
        if (enumC9187c != EnumC9187c.DECLARATION && enumC9187c != EnumC9187c.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC9209l + "\nkind: " + enumC9187c);
        }
        C5191b c5191b = new C5191b((InterfaceC9196f) interfaceC9209l, (C5191b) interfaceC9227u, interfaceC9542h, this.f41756w2, enumC9187c, interfaceC9216o0);
        Boolean bool = this.f24232x2;
        bool.getClass();
        c5191b.f24232x2 = bool;
        Boolean bool2 = this.f24233y2;
        bool2.getClass();
        c5191b.f24233y2 = bool2;
        return c5191b;
    }

    @Override // gw.InterfaceC5190a
    /* JADX INFO: renamed from: w */
    public final InterfaceC5190a mo12638w(AbstractC7022x abstractC7022x, ArrayList arrayList, AbstractC7022x abstractC7022x2, Pair pair) {
        C5191b c5191bM12646r1 = m12646r1(mo14041j(), null, mo16238f(), getAnnotations(), mo13478o());
        c5191bM12646r1.mo19716e1(abstractC7022x == null ? null : AbstractC12149p.m21624k(c5191bM12646r1, abstractC7022x, C9541g.f39176a), this.f41830Q, C7339v.f30921a, getTypeParameters(), AbstractC10970b1.m20336a(arrayList, mo16231Q(), c5191bM12646r1), abstractC7022x2, mo13445g(), getVisibility());
        if (pair != null) {
            c5191bM12646r1.m19743g1((InterfaceC9181a) pair.f28131a, pair.f28132b);
        }
        return c5191bM12646r1;
    }
}
