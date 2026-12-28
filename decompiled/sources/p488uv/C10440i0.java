package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p129ew.C4328o;
import p295lx.AbstractC7022x;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.i0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10440i0 extends AbstractC10434f0 implements InterfaceC9210l0 {

    /* JADX INFO: renamed from: V1 */
    public final C10440i0 f41757V1;

    /* JADX INFO: renamed from: Z */
    public AbstractC7022x f41758Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10440i0(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, boolean z11, boolean z12, EnumC9187c enumC9187c, C10440i0 c10440i0, InterfaceC9216o0 interfaceC9216o0) {
        super(enumC9237z, c4328o, interfaceC9212m0, interfaceC9542h, C10473f.m19775g("<get-" + interfaceC9212m0.getName() + ">"), z9, z11, z12, enumC9187c, interfaceC9216o0);
        if (interfaceC9542h == null) {
            m19705E0(1);
            throw null;
        }
        if (enumC9237z == null) {
            m19705E0(2);
            throw null;
        }
        if (c4328o == null) {
            m19705E0(3);
            throw null;
        }
        if (enumC9187c == null) {
            m19705E0(4);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19705E0(5);
            throw null;
        }
        this.f41757V1 = c10440i0 != null ? c10440i0 : this;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19705E0(int i11) {
        String str = (i11 == 6 || i11 == 7 || i11 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 6 || i11 == 7 || i11 == 8) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i11 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i11 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i11 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 6 && i11 != 7 && i11 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: Q */
    public final List mo16231Q() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19705E0(7);
        throw null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo40j(this, obj);
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
    public final C10440i0 mo16224a() {
        C10440i0 c10440i0 = this.f41757V1;
        if (c10440i0 != null) {
            return c10440i0;
        }
        m19705E0(8);
        throw null;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m19707c1(AbstractC7022x abstractC7022x) {
        if (abstractC7022x == null) {
            abstractC7022x = m19686Z0().getType();
        }
        this.f41758Z = abstractC7022x;
    }

    @Override // p432rv.InterfaceC9184b
    public final AbstractC7022x getReturnType() {
        return this.f41758Z;
    }

    @Override // p432rv.InterfaceC9190d, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        return m19687a1(true);
    }
}
