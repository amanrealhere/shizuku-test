package p488uv;

import com.samsung.android.sdk.scs.base.utils.Log;
import p031b8.AbstractC1084g;
import p432rv.InterfaceC9209l;
import p489uw.C10473f;
import p533ww.C11539k;
import sv.InterfaceC9542h;

/* JADX INFO: renamed from: uv.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10447m extends AbstractC1084g implements InterfaceC9209l {

    /* JADX INFO: renamed from: c */
    public final C10473f f41773c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10447m(InterfaceC9542h interfaceC9542h, C10473f c10473f) {
        super(interfaceC9542h);
        if (interfaceC9542h == null) {
            m19719E0(0);
            throw null;
        }
        if (c10473f == null) {
            m19719E0(1);
            throw null;
        }
        this.f41773c = c10473f;
    }

    /* JADX INFO: renamed from: E0 */
    public static /* synthetic */ void m19719E0(int i11) {
        String str = (i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3 || i11 == 5 || i11 == 6) ? 2 : 3];
        switch (i11) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i11 == 2) {
            objArr[1] = "getName";
        } else if (i11 == 3) {
            objArr[1] = "getOriginal";
        } else if (i11 == 5 || i11 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i11 != 2 && i11 != 3) {
            if (i11 == 4) {
                objArr[2] = "toString";
            } else if (i11 != 5 && i11 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3 && i11 != 5 && i11 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: X0 */
    public static String m19720X0(InterfaceC9209l interfaceC9209l) {
        try {
            String str = C11539k.f44597e.m20797w(interfaceC9209l) + "[" + interfaceC9209l.getClass().getSimpleName() + Log.TAG_SEPARATOR + Integer.toHexString(System.identityHashCode(interfaceC9209l)) + "]";
            if (str != null) {
                return str;
            }
            m19719E0(5);
            throw null;
        } catch (Throwable unused) {
            String str2 = interfaceC9209l.getClass().getSimpleName() + " " + interfaceC9209l.getName();
            if (str2 != null) {
                return str2;
            }
            m19719E0(6);
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC9209l mo16224a() {
        return this;
    }

    @Override // p432rv.InterfaceC9209l
    public final C10473f getName() {
        C10473f c10473f = this.f41773c;
        if (c10473f != null) {
            return c10473f;
        }
        m19719E0(2);
        throw null;
    }

    @Override // p031b8.AbstractC1084g
    public String toString() {
        return m19720X0(this);
    }
}
