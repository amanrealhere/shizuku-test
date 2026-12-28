package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.List;
import p038bx.AbstractC1226e;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6979c;
import p295lx.EnumC6981c1;
import p432rv.C9218p0;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;
import p565xw.AbstractC12138e;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10452o0 extends AbstractC10437h {

    /* JADX INFO: renamed from: X */
    public final ArrayList f41783X;

    /* JADX INFO: renamed from: Y */
    public boolean f41784Y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C10452o0(InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, boolean z9, EnumC6981c1 enumC6981c1, C10473f c10473f, int i11, InterfaceC6456p interfaceC6456p) {
        C9218p0 c9218p0 = C9218p0.f38096c;
        if (interfaceC9209l == null) {
            m19724E0(19);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19724E0(20);
            throw null;
        }
        if (enumC6981c1 == null) {
            m19724E0(21);
            throw null;
        }
        if (c10473f == null) {
            m19724E0(22);
            throw null;
        }
        if (interfaceC6456p == null) {
            m19724E0(25);
            throw null;
        }
        super(interfaceC6456p, interfaceC9209l, interfaceC9542h, c10473f, enumC6981c1, z9, i11, c9218p0);
        this.f41783X = new ArrayList(1);
        this.f41784Y = false;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19724E0(int i11) {
        String str = (i11 == 5 || i11 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 5 || i11 == 28) ? 2 : 3];
        switch (i11) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case 9:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case 11:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 16:
            case 23:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i11 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i11 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i11) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 5 && i11 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b1 */
    public static C10452o0 m19725b1(InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, boolean z9, EnumC6981c1 enumC6981c1, C10473f c10473f, int i11, InterfaceC6456p interfaceC6456p) {
        if (interfaceC9209l == null) {
            m19724E0(6);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19724E0(7);
            throw null;
        }
        if (enumC6981c1 == null) {
            m19724E0(8);
            throw null;
        }
        if (c10473f == null) {
            m19724E0(9);
            throw null;
        }
        if (interfaceC6456p != null) {
            return new C10452o0(interfaceC9209l, interfaceC9542h, z9, enumC6981c1, c10473f, i11, interfaceC6456p);
        }
        m19724E0(11);
        throw null;
    }

    /* JADX INFO: renamed from: c1 */
    public static C10452o0 m19726c1(AbstractC10425b abstractC10425b, EnumC6981c1 enumC6981c1, C10473f c10473f, int i11, InterfaceC6456p interfaceC6456p) {
        if (enumC6981c1 == null) {
            m19724E0(2);
            throw null;
        }
        if (interfaceC6456p == null) {
            m19724E0(4);
            throw null;
        }
        C10452o0 c10452o0M19725b1 = m19725b1(abstractC10425b, C9541g.f39176a, false, enumC6981c1, c10473f, i11, interfaceC6456p);
        AbstractC6977b0 abstractC6977b0M17094o = AbstractC1226e.m2944e(abstractC10425b).m17094o();
        if (c10452o0M19725b1.f41784Y) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + c10452o0M19725b1.m19727d1());
        }
        if (!AbstractC6979c.m15149k(abstractC6977b0M17094o)) {
            c10452o0M19725b1.f41783X.add(abstractC6977b0M17094o);
        }
        if (!c10452o0M19725b1.f41784Y) {
            c10452o0M19725b1.f41784Y = true;
            return c10452o0M19725b1;
        }
        throw new IllegalStateException("Type parameter descriptor is already initialized: " + c10452o0M19725b1.m19727d1());
    }

    @Override // p488uv.AbstractC10437h
    /* JADX INFO: renamed from: a1 */
    public final List mo13432a1() {
        if (!this.f41784Y) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + m19727d1());
        }
        ArrayList arrayList = this.f41783X;
        if (arrayList != null) {
            return arrayList;
        }
        m19724E0(28);
        throw null;
    }

    /* JADX INFO: renamed from: d1 */
    public final String m19727d1() {
        return getName() + " declared in " + AbstractC12138e.m21572g(mo14041j());
    }
}
