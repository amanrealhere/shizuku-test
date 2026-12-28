package p488uv;

import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p129ew.C4328o;
import p295lx.AbstractC7022x;
import p295lx.C7021w0;
import p432rv.EnumC9187c;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9225t;
import p432rv.InterfaceC9227u;
import p489uw.C10473f;
import sv.C9541g;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.k0 */
/* JADX INFO: loaded from: classes2.dex */
public class C10444k0 extends AbstractC10461t {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10444k0(InterfaceC9209l interfaceC9209l, C10444k0 c10444k0, InterfaceC9542h interfaceC9542h, C10473f c10473f, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        super(enumC9187c, interfaceC9209l, c10444k0, interfaceC9216o0, interfaceC9542h, c10473f);
        if (interfaceC9209l == null) {
            m19714E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19714E0(1);
            throw null;
        }
        if (c10473f == null) {
            m19714E0(2);
            throw null;
        }
        if (enumC9187c == null) {
            m19714E0(3);
            throw null;
        }
        if (interfaceC9216o0 != null) {
        } else {
            m19714E0(4);
            throw null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19714E0(int i11) {
        String str = (i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 13 || i11 == 18 || i11 == 23 || i11 == 24 || i11 == 29 || i11 == 30) ? 2 : 3];
        switch (i11) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case 9:
            case 28:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 10:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case 11:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i11 == 13 || i11 == 18 || i11 == 23) {
            objArr[1] = ScpmApiContract.Method.INITIALIZE;
        } else if (i11 == 24) {
            objArr[1] = "getOriginal";
        } else if (i11 == 29) {
            objArr[1] = "copy";
        } else if (i11 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i11) {
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                objArr[2] = "create";
                break;
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = ScpmApiContract.Method.INITIALIZE;
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i11 != 13 && i11 != 18 && i11 != 23 && i11 != 24 && i11 != 29 && i11 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: k1 */
    public static C10444k0 m19715k1(AbstractC10425b abstractC10425b, C10473f c10473f, EnumC9187c enumC9187c, InterfaceC9216o0 interfaceC9216o0) {
        if (abstractC10425b == null) {
            m19714E0(5);
            throw null;
        }
        if (c10473f == null) {
            m19714E0(7);
            throw null;
        }
        if (enumC9187c == null) {
            m19714E0(8);
            throw null;
        }
        if (interfaceC9216o0 != null) {
            return new C10444k0(abstractC10425b, null, C9541g.f39176a, c10473f, enumC9187c, interfaceC9216o0);
        }
        m19714E0(9);
        throw null;
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: b1 */
    public AbstractC10461t mo12642b1(EnumC9187c enumC9187c, InterfaceC9209l interfaceC9209l, InterfaceC9227u interfaceC9227u, InterfaceC9216o0 interfaceC9216o0, InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        if (interfaceC9209l == null) {
            m19714E0(25);
            throw null;
        }
        if (enumC9187c == null) {
            m19714E0(26);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19714E0(27);
            throw null;
        }
        C10444k0 c10444k0 = (C10444k0) interfaceC9227u;
        if (c10473f == null) {
            c10473f = getName();
        }
        return new C10444k0(interfaceC9209l, c10444k0, interfaceC9542h, c10473f, enumC9187c, interfaceC9216o0);
    }

    @Override // p488uv.AbstractC10461t, p488uv.AbstractC10449n, p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public final C10444k0 mo16224a() {
        C10444k0 c10444k0 = (C10444k0) super.mo16224a();
        if (c10444k0 != null) {
            return c10444k0;
        }
        m19714E0(24);
        throw null;
    }

    @Override // p488uv.AbstractC10461t
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public final C10444k0 mo19716e1(C10462u c10462u, C10462u c10462u2, List list, List list2, List list3, AbstractC7022x abstractC7022x, EnumC9237z enumC9237z, C4328o c4328o) {
        if (list == null) {
            m19714E0(14);
            throw null;
        }
        if (list2 == null) {
            m19714E0(15);
            throw null;
        }
        if (list3 == null) {
            m19714E0(16);
            throw null;
        }
        if (c4328o != null) {
            return mo12649n1(c10462u, c10462u2, list, list2, list3, abstractC7022x, enumC9237z, c4328o, null);
        }
        m19714E0(17);
        throw null;
    }

    /* JADX INFO: renamed from: n1 */
    public C10444k0 mo12649n1(C10462u c10462u, C10462u c10462u2, List list, List list2, List list3, AbstractC7022x abstractC7022x, EnumC9237z enumC9237z, C4328o c4328o, Map map) {
        if (list == null) {
            m19714E0(19);
            throw null;
        }
        if (list2 == null) {
            m19714E0(20);
            throw null;
        }
        if (list3 == null) {
            m19714E0(21);
            throw null;
        }
        if (c4328o == null) {
            m19714E0(22);
            throw null;
        }
        super.mo19716e1(c10462u, c10462u2, list, list2, list3, abstractC7022x, enumC9237z, c4328o);
        if (map != null && !map.isEmpty()) {
            this.f41851v2 = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // p488uv.AbstractC10461t, p432rv.InterfaceC9227u
    /* JADX INFO: renamed from: v0 */
    public InterfaceC9225t mo16220v0() {
        return m19742f1(C7021w0.f30117b);
    }
}
