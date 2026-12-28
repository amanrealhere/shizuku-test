package p488uv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import p271kx.InterfaceC6456p;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9216o0;
import p489uw.C10473f;

/* JADX INFO: renamed from: uv.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10441j extends AbstractC10425b {

    /* JADX INFO: renamed from: e */
    public final InterfaceC9209l f41759e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC9216o0 f41760f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC10441j(InterfaceC6456p interfaceC6456p, InterfaceC9209l interfaceC9209l, C10473f c10473f, InterfaceC9216o0 interfaceC9216o0) {
        super(interfaceC6456p, c10473f);
        if (interfaceC6456p == null) {
            m19708I(0);
            throw null;
        }
        if (interfaceC9209l == null) {
            m19708I(1);
            throw null;
        }
        if (c10473f == null) {
            m19708I(2);
            throw null;
        }
        this.f41759e = interfaceC9209l;
        this.f41760f = interfaceC9216o0;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m19708I(int i11) {
        String str = (i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i11 == 2) {
            objArr[0] = "name";
        } else if (i11 == 3) {
            objArr[0] = TextConst.KEY_PARAM_SOURCE;
        } else if (i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public boolean isExternal() {
        return false;
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final InterfaceC9209l mo14041j() {
        InterfaceC9209l interfaceC9209l = this.f41759e;
        if (interfaceC9209l != null) {
            return interfaceC9209l;
        }
        m19708I(4);
        throw null;
    }

    @Override // p432rv.InterfaceC9211m
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo13478o() {
        InterfaceC9216o0 interfaceC9216o0 = this.f41760f;
        if (interfaceC9216o0 != null) {
            return interfaceC9216o0;
        }
        m19708I(5);
        throw null;
    }
}
