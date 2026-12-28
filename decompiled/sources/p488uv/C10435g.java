package p488uv;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p038bx.AbstractC1226e;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6988g;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p358ov.AbstractC8039i;
import p432rv.C9218p0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9224s0;
import p565xw.C12134a;
import p565xw.C12136c;

/* JADX INFO: renamed from: uv.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C10435g extends AbstractC6988g {

    /* JADX INFO: renamed from: c */
    public final C9218p0 f41716c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC10437h f41717d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10435g(AbstractC10437h abstractC10437h, InterfaceC6456p interfaceC6456p, C9218p0 c9218p0) {
        super(interfaceC6456p);
        if (interfaceC6456p == null) {
            m19688l(0);
            throw null;
        }
        this.f41717d = abstractC10437h;
        this.f41716c = c9218p0;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m19688l(int i11) {
        String str = (i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 1 || i11 == 2 || i11 == 3 || i11 == 4 || i11 == 5 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                break;
            case 6:
                objArr[0] = "type";
                break;
            case 7:
                objArr[0] = "supertypes";
                break;
            case 9:
                objArr[0] = "classifier";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i11 == 1) {
            objArr[1] = "computeSupertypes";
        } else if (i11 == 2) {
            objArr[1] = "getParameters";
        } else if (i11 == 3) {
            objArr[1] = "getDeclarationDescriptor";
        } else if (i11 == 4) {
            objArr[1] = "getBuiltIns";
        } else if (i11 == 5) {
            objArr[1] = "getSupertypeLoopChecker";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
        } else {
            objArr[1] = "processSupertypesWithoutCycles";
        }
        switch (i11) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                break;
            case 6:
                objArr[2] = "reportSupertypeLoopError";
                break;
            case 7:
                objArr[2] = "processSupertypesWithoutCycles";
                break;
            case 9:
                objArr[2] = "isSameClassifier";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 1 && i11 != 2 && i11 != 3 && i11 != 4 && i11 != 5 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: b */
    public final Collection mo13433b() {
        List listMo13432a1 = this.f41717d.mo13432a1();
        if (listMo13432a1 != null) {
            return listMo13432a1;
        }
        m19688l(1);
        throw null;
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: c */
    public final AbstractC7022x mo15128c() {
        return C7694l.m16251c(EnumC7693k.CYCLIC_UPPER_BOUNDS, new String[0]);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: d */
    public final C9218p0 mo13434d() {
        C9218p0 c9218p0 = this.f41716c;
        if (c9218p0 != null) {
            return c9218p0;
        }
        m19688l(5);
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo15129e() {
        AbstractC8039i abstractC8039iM2944e = AbstractC1226e.m2944e(this.f41717d);
        if (abstractC8039iM2944e != null) {
            return abstractC8039iM2944e;
        }
        m19688l(4);
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: f */
    public final InterfaceC9203i mo13435f() {
        AbstractC10437h abstractC10437h = this.f41717d;
        if (abstractC10437h != null) {
            return abstractC10437h;
        }
        m19688l(3);
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    public final List getParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19688l(2);
        throw null;
    }

    @Override // p295lx.InterfaceC7001m0
    /* JADX INFO: renamed from: h */
    public final boolean mo13436h() {
        return true;
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: j */
    public final boolean mo15130j(InterfaceC9203i interfaceC9203i) {
        if (!(interfaceC9203i instanceof InterfaceC9224s0)) {
            return false;
        }
        return C12136c.f46072a.m21565d(this.f41717d, (InterfaceC9224s0) interfaceC9203i, true, C12134a.f46069a);
    }

    @Override // p295lx.AbstractC6988g
    /* JADX INFO: renamed from: k */
    public final List mo15195k(List list) {
        List listMo13431Z0 = this.f41717d.mo13431Z0(list);
        if (listMo13431Z0 != null) {
            return listMo13431Z0;
        }
        m19688l(8);
        throw null;
    }

    public final String toString() {
        return this.f41717d.getName().f41892a;
    }
}
