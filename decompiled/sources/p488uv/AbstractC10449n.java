package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9211m;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10449n extends AbstractC10447m implements InterfaceC9211m {

    /* JADX INFO: renamed from: d */
    public final InterfaceC9209l f41774d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9216o0 f41775e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10449n(InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, C10473f c10473f, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC9542h, c10473f);
        if (interfaceC9209l == null) {
            m19721E0(0);
            throw null;
        }
        if (interfaceC9542h == null) {
            m19721E0(1);
            throw null;
        }
        if (c10473f == null) {
            m19721E0(2);
            throw null;
        }
        if (interfaceC9216o0 == null) {
            m19721E0(3);
            throw null;
        }
        this.f41774d = interfaceC9209l;
        this.f41775e = interfaceC9216o0;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19721E0(int i11) {
        String str = (i11 == 4 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5 || i11 == 6) ? 2 : 3];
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
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i11 == 4) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p488uv.AbstractC10447m, p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Y0 */
    public InterfaceC9211m mo16224a() {
        return this;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC9209l mo14041j() {
        InterfaceC9209l interfaceC9209l = this.f41774d;
        if (interfaceC9209l != null) {
            return interfaceC9209l;
        }
        m19721E0(5);
        throw null;
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC9216o0 mo13478o() {
        InterfaceC9216o0 interfaceC9216o0 = this.f41775e;
        if (interfaceC9216o0 != null) {
            return interfaceC9216o0;
        }
        m19721E0(6);
        throw null;
    }
}
