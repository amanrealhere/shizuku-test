package sv;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.util.Map;
import p038bx.AbstractC1226e;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p329nx.C7694l;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9216o0;
import p489uw.C10470c;
import p533ww.C11539k;

/* JADX INFO: renamed from: sv.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9537c implements InterfaceC9536b {

    /* JADX INFO: renamed from: a */
    public final AbstractC7022x f39168a;

    /* JADX INFO: renamed from: b */
    public final Map f39169b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9216o0 f39170c;

    public C9537c(AbstractC6977b0 abstractC6977b0, Map map, InterfaceC9216o0 interfaceC9216o0) {
        if (abstractC6977b0 == null) {
            m18696c(0);
            throw null;
        }
        if (map == null) {
            m18696c(1);
            throw null;
        }
        this.f39168a = abstractC6977b0;
        this.f39169b = map;
        this.f39170c = interfaceC9216o0;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m18696c(int i11) {
        String str = (i11 == 3 || i11 == 4 || i11 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 3 || i11 == 4 || i11 == 5) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "valueArguments";
        } else if (i11 == 2) {
            objArr[0] = TextConst.KEY_PARAM_SOURCE;
        } else if (i11 == 3 || i11 == 4 || i11 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[0] = "annotationType";
        }
        if (i11 == 3) {
            objArr[1] = "getType";
        } else if (i11 == 4) {
            objArr[1] = "getAllValueArguments";
        } else if (i11 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: a */
    public final C10470c mo12356a() {
        InterfaceC9196f interfaceC9196fM2943d = AbstractC1226e.m2943d(this);
        if (interfaceC9196fM2943d != null) {
            if (C7694l.m16254f(interfaceC9196fM2943d)) {
                interfaceC9196fM2943d = null;
            }
            if (interfaceC9196fM2943d != null) {
                return AbstractC1226e.m2942c(interfaceC9196fM2943d);
            }
        }
        return null;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: b */
    public final Map mo12357b() {
        Map map = this.f39169b;
        if (map != null) {
            return map;
        }
        m18696c(4);
        throw null;
    }

    @Override // sv.InterfaceC9536b
    public final AbstractC7022x getType() {
        AbstractC7022x abstractC7022x = this.f39168a;
        if (abstractC7022x != null) {
            return abstractC7022x;
        }
        m18696c(3);
        throw null;
    }

    @Override // sv.InterfaceC9536b
    /* JADX INFO: renamed from: o */
    public final InterfaceC9216o0 mo12358o() {
        InterfaceC9216o0 interfaceC9216o0 = this.f39170c;
        if (interfaceC9216o0 != null) {
            return interfaceC9216o0;
        }
        m18696c(5);
        throw null;
    }

    public final String toString() {
        return C11539k.f44595c.m20798x(this, null);
    }
}
