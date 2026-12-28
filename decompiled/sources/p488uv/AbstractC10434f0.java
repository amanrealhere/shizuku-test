package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p129ew.C4328o;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9181a;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9227u;
import p489uw.C10473f;
import sv.InterfaceC9535a;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.f0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10434f0 extends AbstractC10449n implements InterfaceC9210l0 {

    /* JADX INFO: renamed from: H */
    public final EnumC9237z f41708H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC9212m0 f41709L;

    /* JADX INFO: renamed from: M */
    public final boolean f41710M;

    /* JADX INFO: renamed from: Q */
    public final EnumC9187c f41711Q;

    /* JADX INFO: renamed from: X */
    public C4328o f41712X;

    /* JADX INFO: renamed from: Y */
    public InterfaceC9227u f41713Y;

    /* JADX INFO: renamed from: f */
    public boolean f41714f;

    /* JADX INFO: renamed from: s */
    public final boolean f41715s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10434f0(EnumC9237z enumC9237z, C4328o c4328o, InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, C10473f c10473f, boolean z9, boolean z11, boolean z12, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC9212m0.mo14041j(), interfaceC9542h, c10473f, interfaceC9216o0);
        if (enumC9237z == null) {
            m19685E0(0);
            throw null;
        }
        if (c4328o == null) {
            m19685E0(1);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19685E0(3);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19685E0(5);
            throw null;
        }
        this.f41713Y = null;
        this.f41708H = enumC9237z;
        this.f41712X = c4328o;
        this.f41709L = interfaceC9212m0;
        this.f41714f = z9;
        this.f41715s = z11;
        this.f41710M = z12;
        this.f41711Q = enumC9187c;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19685E0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 7:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i12 = 2;
                break;
            case 7:
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "visibility";
                break;
            case 2:
                objArr[0] = "correspondingProperty";
                break;
            case 3:
                objArr[0] = "annotations";
                break;
            case 4:
                objArr[0] = "name";
                break;
            case 5:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 7:
                objArr[0] = "substitutor";
                break;
            case 16:
                objArr[0] = "overriddenDescriptors";
                break;
            default:
                objArr[0] = "modality";
                break;
        }
        switch (i11) {
            case 6:
                objArr[1] = "getKind";
                break;
            case 7:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            case 8:
                objArr[1] = "substitute";
                break;
            case 9:
                objArr[1] = "getTypeParameters";
                break;
            case 10:
                objArr[1] = "getModality";
                break;
            case 11:
                objArr[1] = "getVisibility";
                break;
            case 12:
                objArr[1] = "getCorrespondingVariable";
                break;
            case 13:
                objArr[1] = "getCorrespondingProperty";
                break;
            case 14:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 15:
                objArr[1] = "getOverriddenDescriptors";
                break;
        }
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                break;
            case 7:
                objArr[2] = "substitute";
                break;
            case 16:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                throw new IllegalStateException(str2);
            case 7:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: C */
    public final boolean mo12641C() {
        return false;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: D */
    public final boolean mo13439D() {
        return false;
    }

    @Override // p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: J */
    public final boolean mo14024J() {
        return false;
    }

    @Override // p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: W */
    public final InterfaceC9227u mo18471W() {
        return this.f41713Y;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: X */
    public final C10462u mo16232X() {
        return m19686Z0().mo16232X();
    }

    /* JADX INFO: renamed from: Z0 */
    public final InterfaceC9212m0 m19686Z0() {
        InterfaceC9212m0 interfaceC9212m0 = this.f41709L;
        if (interfaceC9212m0 != null) {
            return interfaceC9212m0;
        }
        m19685E0(13);
        throw null;
    }

    /* JADX INFO: renamed from: a1 */
    public final ArrayList m19687a1(boolean z9) {
        ArrayList arrayList = new ArrayList(0);
        for (InterfaceC9212m0 interfaceC9212m0 : m19686Z0().mo16242k()) {
            InterfaceC9535a interfaceC9535aMo16233b = z9 ? interfaceC9212m0.mo16233b() : interfaceC9212m0.mo16235c();
            if (interfaceC9535aMo16233b != null) {
                arrayList.add(interfaceC9535aMo16233b);
            }
        }
        return arrayList;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: c0 */
    public final C10462u mo16236c0() {
        return m19686Z0().mo16236c0();
    }

    @Override // p432rv.InterfaceC9227u, p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final InterfaceC9227u mo14054d(C7021w0 c7021w0) {
        if (c7021w0 != null) {
            return this;
        }
        m19685E0(7);
        throw null;
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: f */
    public final EnumC9187c mo16238f() {
        EnumC9187c enumC9187c = this.f41711Q;
        if (enumC9187c != null) {
            return enumC9187c;
        }
        m19685E0(6);
        throw null;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: g */
    public final EnumC9237z mo13445g() {
        EnumC9237z enumC9237z = this.f41708H;
        if (enumC9237z != null) {
            return enumC9237z;
        }
        m19685E0(10);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    public final List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19685E0(9);
        throw null;
    }

    @Override // p432rv.InterfaceC9215o
    public final C4328o getVisibility() {
        C4328o c4328o = this.f41712X;
        if (c4328o != null) {
            return c4328o;
        }
        m19685E0(11);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: h0 */
    public final List mo16240h0() {
        List listMo16240h0 = m19686Z0().mo16240h0();
        if (listMo16240h0 != null) {
            return listMo16240h0;
        }
        m19685E0(14);
        throw null;
    }

    @Override // p432rv.InterfaceC9233x
    public final boolean isExternal() {
        return this.f41715s;
    }

    @Override // p432rv.InterfaceC9227u
    public final boolean isInfix() {
        return false;
    }

    @Override // p432rv.InterfaceC9227u
    public final boolean isInline() {
        return this.f41710M;
    }

    @Override // p432rv.InterfaceC9227u
    public final boolean isOperator() {
        return false;
    }

    @Override // p432rv.InterfaceC9227u
    public final boolean isSuspend() {
        return false;
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: m0 */
    public final InterfaceC9190d mo16218m0(InterfaceC9196f interfaceC9196f, EnumC9237z enumC9237z, C4328o c4328o, EnumC9187c enumC9187c) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }

    @Override // p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: o0 */
    public final boolean mo18472o0() {
        return false;
    }

    @Override // p432rv.InterfaceC9190d
    /* JADX INFO: renamed from: p0 */
    public final void mo16219p0(Collection collection) {
        if (collection != null) {
            return;
        }
        m19685E0(16);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: r */
    public final Object mo12655r(InterfaceC9181a interfaceC9181a) {
        return null;
    }

    @Override // p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: t0 */
    public final boolean mo18473t0() {
        return false;
    }

    @Override // p432rv.InterfaceC9233x
    /* JADX INFO: renamed from: x0 */
    public final boolean mo13455x0() {
        return false;
    }

    @Override // p432rv.InterfaceC9220q0
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ InterfaceC9211m mo14054d(C7021w0 c7021w0) {
        mo14054d(c7021w0);
        return this;
    }
}
