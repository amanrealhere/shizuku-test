package p488uv;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import mx.C7398f;
import p129ew.C4328o;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p271kx.InterfaceC6456p;
import p295lx.C6994j;
import p295lx.InterfaceC7001m0;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9226t0;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.k */
/* JADX INFO: loaded from: classes2.dex */
public class C10443k extends AbstractC10441j {

    /* JADX INFO: renamed from: H */
    public final EnumC9199g f41763H;

    /* JADX INFO: renamed from: L */
    public final C6994j f41764L;

    /* JADX INFO: renamed from: M */
    public InterfaceC4354o f41765M;

    /* JADX INFO: renamed from: Q */
    public Set f41766Q;

    /* JADX INFO: renamed from: X */
    public C10439i f41767X;

    /* JADX INFO: renamed from: s */
    public final EnumC9237z f41768s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10443k(InterfaceC9209l interfaceC9209l, C10473f c10473f, EnumC9237z enumC9237z, EnumC9199g enumC9199g, List list, InterfaceC6456p interfaceC6456p) {
        super(interfaceC6456p, interfaceC9209l, c10473f, InterfaceC9216o0.f38079L0);
        if (interfaceC9209l == null) {
            m19712I(0);
            throw null;
        }
        if (c10473f == null) {
            m19712I(1);
            throw null;
        }
        if (enumC9237z == null) {
            m19712I(2);
            throw null;
        }
        if (enumC9199g == null) {
            m19712I(3);
            throw null;
        }
        if (interfaceC6456p == null) {
            m19712I(6);
            throw null;
        }
        this.f41768s = enumC9237z;
        this.f41763H = enumC9199g;
        this.f41764L = new C6994j(this, Collections.EMPTY_LIST, list, interfaceC6456p);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m19712I(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                i12 = 2;
                break;
            case 12:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "supertypes";
                break;
            case 5:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 8:
                objArr[0] = "constructors";
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 12:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 9:
                objArr[1] = "getAnnotations";
                break;
            case 10:
                objArr[1] = "getTypeConstructor";
                break;
            case 11:
                objArr[1] = "getConstructors";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 14:
                objArr[1] = "getStaticScope";
                break;
            case 15:
                objArr[1] = "getKind";
                break;
            case 16:
                objArr[1] = "getModality";
                break;
            case 17:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 19:
                objArr[1] = "getSealedSubclasses";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
                objArr[2] = ScpmApiContract.Method.INITIALIZE;
                break;
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 12:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: B0 */
    public final boolean mo13438B0() {
        return false;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return false;
    }

    @Override // p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: F */
    public final boolean mo13440F() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: K */
    public final C10439i mo13441K() {
        return this.f41767X;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final InterfaceC4354o mo13442L() {
        return C4353n.f21720b;
    }

    /* JADX INFO: renamed from: R */
    public final void m19713R(InterfaceC4354o interfaceC4354o, Set set, C10439i c10439i) {
        this.f41765M = interfaceC4354o;
        this.f41766Q = set;
        this.f41767X = c10439i;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        EnumC9199g enumC9199g = this.f41763H;
        if (enumC9199g != null) {
            return enumC9199g;
        }
        m19712I(15);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        EnumC9237z enumC9237z = this.f41768s;
        if (enumC9237z != null) {
            return enumC9237z;
        }
        m19712I(16);
        throw null;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        return C9541g.f39176a;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = AbstractC9217p.f38084e;
        if (c4328o != null) {
            return c4328o;
        }
        m19712I(17);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: h */
    public final boolean mo13446h() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    public final boolean isInline() {
        return false;
    }

    @Override // p488uv.AbstractC10466y
    /* JADX INFO: renamed from: m */
    public final InterfaceC4354o mo13447m(C7398f c7398f) {
        InterfaceC4354o interfaceC4354o = this.f41765M;
        if (interfaceC4354o != null) {
            return interfaceC4354o;
        }
        m19712I(13);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19712I(18);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: r0 */
    public final AbstractC9226t0 mo13450r0() {
        return null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        C6994j c6994j = this.f41764L;
        if (c6994j != null) {
            return c6994j;
        }
        m19712I(10);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return false;
    }

    public String toString() {
        return "class " + getName();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        Set set = this.f41766Q;
        if (set != null) {
            return set;
        }
        m19712I(11);
        throw null;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: z */
    public final boolean mo13456z() {
        return false;
    }
}
