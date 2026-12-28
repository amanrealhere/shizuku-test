package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Collections;
import java.util.List;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p432rv.InterfaceC9230v0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.s0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10460s0 extends AbstractC10449n implements InterfaceC9230v0 {

    /* JADX INFO: renamed from: f */
    public AbstractC7022x f41826f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10460s0(InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, C10473f c10473f, AbstractC7022x abstractC7022x, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC9209l, interfaceC9542h, c10473f, interfaceC9216o0);
        if (interfaceC9209l == null) {
            m19738E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19738E0(1);
            throw null;
        }
        if (c10473f == null) {
            m19738E0(2);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19738E0(3);
            throw null;
        }
        this.f41826f = abstractC7022x;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19738E0(int i11) {
        String str;
        int i12;
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i12 = 2;
                break;
            default:
                i12 = 3;
                break;
        }
        Object[] objArr = new Object[i12];
        switch (i11) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = TextConst.KEY_PARAM_SOURCE;
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i11) {
            case 4:
                objArr[1] = "getType";
                break;
            case 5:
                objArr[1] = "getOriginal";
                break;
            case 6:
                objArr[1] = "getValueParameters";
                break;
            case 7:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 8:
                objArr[1] = "getTypeParameters";
                break;
            case 9:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 10:
                objArr[1] = "getReturnType";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                break;
        }
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i11) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: C */
    public boolean mo12641C() {
        return false;
    }

    @Override // p432rv.InterfaceC9184b
    /* JADX INFO: renamed from: Q */
    public final List mo16231Q() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19738E0(6);
        throw null;
    }

    /* JADX INFO: renamed from: X */
    public C10462u mo16232X() {
        return null;
    }

    /* JADX INFO: renamed from: c0 */
    public C10462u mo16236c0() {
        return null;
    }

    public AbstractC7022x getReturnType() {
        AbstractC7022x type = getType();
        if (type != null) {
            return type;
        }
        m19738E0(10);
        throw null;
    }

    @Override // p031b8.AbstractC1084g, p159fx.InterfaceC4908d
    public final AbstractC7022x getType() {
        AbstractC7022x abstractC7022x = this.f41826f;
        if (abstractC7022x != null) {
            return abstractC7022x;
        }
        m19738E0(4);
        throw null;
    }

    public List getTypeParameters() {
        List list = Collections.EMPTY_LIST;
        if (list != null) {
            return list;
        }
        m19738E0(8);
        throw null;
    }
}
