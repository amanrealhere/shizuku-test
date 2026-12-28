package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import p271kx.InterfaceC6456p;
import p295lx.EnumC6981c1;
import p432rv.C9218p0;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10427c extends AbstractC10437h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10427c(InterfaceC6456p interfaceC6456p, InterfaceC9209l interfaceC9209l, InterfaceC9542h interfaceC9542h, C10473f c10473f, EnumC6981c1 enumC6981c1, boolean z9, int i11, C9218p0 c9218p0) {
        super(interfaceC6456p, interfaceC9209l, interfaceC9542h, c10473f, enumC6981c1, z9, i11, c9218p0);
        if (interfaceC6456p == null) {
            m19683E0(0);
            throw null;
        }
        if (interfaceC9209l == null) {
            m19683E0(1);
            throw null;
        }
        if (enumC6981c1 == null) {
            m19683E0(4);
            throw null;
        }
        if (c9218p0 != null) {
        } else {
            m19683E0(6);
            throw null;
        }
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19683E0(int i11) {
        Object[] objArr = new Object[3];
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
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public final String toString() {
        String str = "";
        String str2 = this.f41734s ? "reified " : "";
        if (mo18457G() != EnumC6981c1.INVARIANT) {
            str = mo18457G() + " ";
        }
        return str2 + str + getName();
    }
}
