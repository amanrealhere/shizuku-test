package p488uv;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p038bx.AbstractC1226e;
import p129ew.C4328o;
import p295lx.AbstractC7022x;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9210l0;
import p432rv.InterfaceC9212m0;
import p432rv.InterfaceC9213n;
import p432rv.InterfaceC9216o0;
import p489uw.AbstractC10475h;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10442j0 extends AbstractC10434f0 implements InterfaceC9210l0 {

    /* JADX INFO: renamed from: V1 */
    public final C10442j0 f41761V1;

    /* JADX INFO: renamed from: Z */
    public C10458r0 f41762Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10442j0(InterfaceC9212m0 interfaceC9212m0, InterfaceC9542h interfaceC9542h, EnumC9237z enumC9237z, C4328o c4328o, boolean z9, boolean z11, boolean z12, EnumC9187c enumC9187c, C10442j0 c10442j0, InterfaceC9216o0 interfaceC9216o0) {
        super(enumC9237z, c4328o, interfaceC9212m0, interfaceC9542h, C10473f.m19775g("<set-" + interfaceC9212m0.getName() + ">"), z9, z11, z12, enumC9187c, interfaceC9216o0);
        if (interfaceC9542h == null) {
            m19709E0(1);
            throw null;
        }
        if (enumC9237z == null) {
            m19709E0(2);
            throw null;
        }
        if (c4328o == null) {
            m19709E0(3);
            throw null;
        }
        if (enumC9187c == null) {
            m19709E0(4);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19709E0(5);
            throw null;
        }
        this.f41761V1 = c10442j0 != null ? c10442j0 : this;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19709E0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
            case 9:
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
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i11) {
            case 10:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 11:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i11) {
            case 6:
                objArr[2] = ScpmApiContract.Method.INITIALIZE;
                break;
            case 7:
            case 8:
            case 9:
                objArr[2] = "createSetterParameter";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 10:
            case 11:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public static C10458r0 m19710b1(C10442j0 c10442j0, AbstractC7022x abstractC7022x, InterfaceC9542h interfaceC9542h) {
        if (abstractC7022x == null) {
            m19709E0(8);
            throw null;
        }
        if (interfaceC9542h != null) {
            return new C10458r0(c10442j0, null, 0, interfaceC9542h, AbstractC10475h.f41902g, abstractC7022x, false, false, false, null, InterfaceC9216o0.f38079L0);
        }
        m19709E0(9);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: Q */
    public final List mo16231Q() {
        C10458r0 c10458r0 = this.f41762Z;
        if (c10458r0 == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(c10458r0);
        if (listSingletonList != null) {
            return listSingletonList;
        }
        m19709E0(11);
        throw null;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo18C(this, obj);
    }

    @Override // p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public final C10442j0 mo16224a() {
        C10442j0 c10442j0 = this.f41761V1;
        if (c10442j0 != null) {
            return c10442j0;
        }
        m19709E0(13);
        throw null;
    }

    @Override // p432rv.InterfaceC9184b
    public final AbstractC7022x getReturnType() {
        return AbstractC1226e.m2944e(this).m17100w();
    }

    @Override // p432rv.InterfaceC9190d, p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: k */
    public final Collection mo16242k() {
        return m19687a1(false);
    }
}
