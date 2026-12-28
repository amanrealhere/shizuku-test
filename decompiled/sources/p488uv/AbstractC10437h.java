package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import cz.C3604m;
import java.util.List;
import p251jx.C6222o;
import p271kx.C6449i;
import p271kx.C6452l;
import p271kx.InterfaceC6456p;
import p295lx.AbstractC6977b0;
import p295lx.EnumC6981c1;
import p295lx.InterfaceC7001m0;
import p432rv.C9218p0;
import p432rv.InterfaceC9203i;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9224s0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10437h extends AbstractC10449n implements InterfaceC9224s0 {

    /* JADX INFO: renamed from: H */
    public final int f41729H;

    /* JADX INFO: renamed from: L */
    public final C6449i f41730L;

    /* JADX INFO: renamed from: M */
    public final C6449i f41731M;

    /* JADX INFO: renamed from: Q */
    public final C6452l f41732Q;

    /* JADX INFO: renamed from: f */
    public final EnumC6981c1 f41733f;

    /* JADX INFO: renamed from: s */
    public final boolean f41734s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10437h(InterfaceC6456p interfaceC6456p, InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, C10473f c10473f, EnumC6981c1 enumC6981c1, boolean z9, int i11, C9218p0 c9218p0) {
        super(interfaceC9209l, interfaceC9542h, c10473f, InterfaceC9216o0.f38079L0);
        if (interfaceC6456p == null) {
            m19691E0(0);
            throw null;
        }
        if (interfaceC9209l == null) {
            m19691E0(1);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19691E0(2);
            throw null;
        }
        if (c10473f == null) {
            m19691E0(3);
            throw null;
        }
        if (enumC6981c1 == null) {
            m19691E0(4);
            throw null;
        }
        if (c9218p0 == null) {
            m19691E0(6);
            throw null;
        }
        this.f41733f = enumC6981c1;
        this.f41734s = z9;
        this.f41729H = i11;
        C6222o c6222o = new C6222o(this, interfaceC6456p, c9218p0);
        C6452l c6452l = (C6452l) interfaceC6456p;
        this.f41730L = new C6449i(c6452l, c6222o);
        this.f41731M = new C6449i(c6452l, new C3604m(18, this, c10473f));
        this.f41732Q = c6452l;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19691E0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 12:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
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
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 12:
                objArr[0] = "bounds";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        switch (i11) {
            case 7:
                objArr[1] = "getVariance";
                break;
            case 8:
                objArr[1] = "getUpperBounds";
                break;
            case 9:
                objArr[1] = "getTypeConstructor";
                break;
            case 10:
                objArr[1] = "getDefaultType";
                break;
            case 11:
                objArr[1] = "getOriginal";
                break;
            case 12:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            case 13:
                objArr[1] = "processBoundsWithoutCycles";
                break;
            case 14:
                objArr[1] = "getStorageManager";
                break;
        }
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                break;
            case 12:
                objArr[2] = "processBoundsWithoutCycles";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
                throw new IllegalStateException(str2);
            case 12:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: B */
    public final boolean mo18456B() {
        return this.f41734s;
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: G */
    public final EnumC6981c1 mo18457G() {
        EnumC6981c1 enumC6981c1 = this.f41733f;
        if (enumC6981c1 != null) {
            return enumC6981c1;
        }
        m19691E0(7);
        throw null;
    }

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: Y */
    public final InterfaceC6456p mo18458Y() {
        C6452l c6452l = this.f41732Q;
        if (c6452l != null) {
            return c6452l;
        }
        m19691E0(14);
        throw null;
    }

    @Override // p488uv.AbstractC10449n
    /* JADX INFO: renamed from: Y0 */
    public final InterfaceC9211m mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo38h(this, obj);
    }

    /* JADX INFO: renamed from: Z0 */
    public List mo13431Z0(List list) {
        return list;
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9203i mo16224a() {
        return this;
    }

    /* JADX INFO: renamed from: a1 */
    public abstract List mo13432a1();

    @Override // p432rv.InterfaceC9224s0
    /* JADX INFO: renamed from: e0 */
    public final boolean mo18459e0() {
        return false;
    }

    @Override // p432rv.InterfaceC9224s0
    public final int getIndex() {
        return this.f41729H;
    }

    @Override // p432rv.InterfaceC9224s0
    public final List getUpperBounds() {
        List listMo15193g = ((C10435g) mo13451s()).mo15193g();
        if (listMo15193g != null) {
            return listMo15193g;
        }
        m19691E0(8);
        throw null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: n */
    public final AbstractC6977b0 mo14055n() {
        AbstractC6977b0 abstractC6977b0 = (AbstractC6977b0) this.f41731M.invoke();
        if (abstractC6977b0 != null) {
            return abstractC6977b0;
        }
        m19691E0(10);
        throw null;
    }

    @Override // p432rv.InterfaceC9203i
    /* JADX INFO: renamed from: s */
    public final InterfaceC7001m0 mo13451s() {
        InterfaceC7001m0 interfaceC7001m0 = (InterfaceC7001m0) this.f41730L.invoke();
        if (interfaceC7001m0 != null) {
            return interfaceC7001m0;
        }
        m19691E0(9);
        throw null;
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9209l mo16224a() {
        return this;
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: a */
    public final InterfaceC9224s0 mo16224a() {
        return this;
    }
}
