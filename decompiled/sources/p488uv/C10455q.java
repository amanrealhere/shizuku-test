package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import mx.C7398f;
import p129ew.C4328o;
import p130ex.C4353n;
import p130ex.InterfaceC4354o;
import p271kx.C6449i;
import p271kx.InterfaceC6453m;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.C6994j;
import p295lx.InterfaceC7001m0;
import p432rv.AbstractC9217p;
import p432rv.AbstractC9226t0;
import p432rv.EnumC9199g;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C10455q extends AbstractC10441j {

    /* JADX INFO: renamed from: H */
    public final C10453p f41791H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC6453m f41792L;

    /* JADX INFO: renamed from: M */
    public final InterfaceC9542h f41793M;

    /* JADX INFO: renamed from: s */
    public final C6994j f41794s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10455q(InterfaceC6456p interfaceC6456p, InterfaceC9196f interfaceC9196f, AbstractC6977b0 abstractC6977b0, C10473f c10473f, InterfaceC6453m interfaceC6453m, InterfaceC9542h interfaceC9542h, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC6456p, interfaceC9196f, c10473f, interfaceC9216o0);
        if (interfaceC6456p == null) {
            m19731I(6);
            throw null;
        }
        if (interfaceC9196f == null) {
            m19731I(7);
            throw null;
        }
        if (abstractC6977b0 == null) {
            m19731I(8);
            throw null;
        }
        if (c10473f == null) {
            m19731I(9);
            throw null;
        }
        if (interfaceC6453m == null) {
            m19731I(10);
            throw null;
        }
        this.f41793M = interfaceC9542h;
        this.f41794s = new C6994j(this, Collections.EMPTY_LIST, Collections.singleton(abstractC6977b0), interfaceC6456p);
        this.f41791H = new C10453p(this, interfaceC6456p);
        this.f41792L = interfaceC6453m;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m19731I(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "enumClass";
                break;
            case 2:
            case 9:
                objArr[0] = "name";
                break;
            case 3:
            case 10:
                objArr[0] = "enumMemberNames";
                break;
            case 4:
            case 11:
                objArr[0] = "annotations";
                break;
            case 5:
            case 12:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
            default:
                objArr[0] = "storageManager";
                break;
            case 7:
                objArr[0] = "containingClass";
                break;
            case 8:
                objArr[0] = "supertype";
                break;
            case 13:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 14:
                objArr[1] = "getUnsubstitutedMemberScope";
                break;
            case 15:
                objArr[1] = "getStaticScope";
                break;
            case 16:
                objArr[1] = "getConstructors";
                break;
            case 17:
                objArr[1] = "getTypeConstructor";
                break;
            case 18:
                objArr[1] = "getKind";
                break;
            case 19:
                objArr[1] = "getModality";
                break;
            case 20:
                objArr[1] = "getVisibility";
                break;
            case 21:
                objArr[1] = "getAnnotations";
                break;
            case 22:
                objArr[1] = "getDeclaredTypeParameters";
                break;
            case 23:
                objArr[1] = "getSealedSubclasses";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                break;
        }
        switch (i11) {
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "<init>";
                break;
            case 13:
                objArr[2] = "getUnsubstitutedMemberScope";
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                break;
            default:
                objArr[2] = "create";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: R */
    public static C10455q m19732R(InterfaceC6456p interfaceC6456p, InterfaceC9196f interfaceC9196f, C10473f c10473f, C6449i c6449i, InterfaceC9542h interfaceC9542h, InterfaceC9216o0 interfaceC9216o0) {
        if (interfaceC6456p == null) {
            m19731I(0);
            throw null;
        }
        if (interfaceC9196f == null) {
            m19731I(1);
            throw null;
        }
        if (c10473f == null) {
            m19731I(2);
            throw null;
        }
        if (c6449i != null) {
            return new C10455q(interfaceC6456p, interfaceC9196f, interfaceC9196f.mo14055n(), c10473f, c6449i, interfaceC9542h, interfaceC9216o0);
        }
        m19731I(3);
        throw null;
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
        return null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: L */
    public final InterfaceC4354o mo13442L() {
        return C4353n.f21720b;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: f */
    public final EnumC9199g mo13444f() {
        EnumC9199g enumC9199g = EnumC9199g.ENUM_ENTRY;
        if (enumC9199g != null) {
            return enumC9199g;
        }
        m19731I(18);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        EnumC9237z enumC9237z = EnumC9237z.FINAL;
        if (enumC9237z != null) {
            return enumC9237z;
        }
        m19731I(19);
        throw null;
    }

    @Override // sv.InterfaceC9535a
    public final InterfaceC9542h getAnnotations() {
        InterfaceC9542h interfaceC9542h = this.f41793M;
        if (interfaceC9542h != null) {
            return interfaceC9542h;
        }
        m19731I(21);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9233x, p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = AbstractC9217p.f38084e;
        if (c4328o != null) {
            return c4328o;
        }
        m19731I(20);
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
        C10453p c10453p = this.f41791H;
        if (c10453p != null) {
            return c10453p;
        }
        m19731I(14);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f, p432rv.InterfaceC9205j
    /* JADX INFO: renamed from: p */
    public final List mo13448p() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19731I(22);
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
        C6994j c6994j = this.f41794s;
        if (c6994j != null) {
            return c6994j;
        }
        m19731I(17);
        throw null;
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: t */
    public final boolean mo13452t() {
        return false;
    }

    public final String toString() {
        return "enum entry " + getName();
    }

    @Override // p432rv.InterfaceC9196f
    /* JADX INFO: renamed from: v */
    public final Collection mo13453v() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19731I(16);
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
