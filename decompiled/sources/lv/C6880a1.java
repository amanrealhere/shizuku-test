package lv;

import androidx.fragment.app.C0436e0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6410o;
import kotlin.jvm.internal.C6417v;
import kotlin.reflect.KProperty;
import mu.AbstractC7332o;
import p038bx.AbstractC1226e;
import p224iv.EnumC5849m;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5848l;
import p224iv.InterfaceC5850n;
import p257k3.AbstractC6317a;
import p295lx.AbstractC7022x;
import p432rv.InterfaceC9208k0;
import p488uv.C10458r0;
import p489uw.C10473f;
import p522w9.AbstractC11170lc;
import p522w9.AbstractC11377we;
import p522w9.AbstractC11395xe;
import p578y9.AbstractC12577pc;

/* JADX INFO: renamed from: lv.a1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6880a1 implements InterfaceC5850n {

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ KProperty[] f29866e;

    /* JADX INFO: renamed from: a */
    public final AbstractC6949u f29867a;

    /* JADX INFO: renamed from: b */
    public final int f29868b;

    /* JADX INFO: renamed from: c */
    public final EnumC5849m f29869c;

    /* JADX INFO: renamed from: d */
    public final C6889c2 f29870d;

    static {
        C6410o c6410o = new C6410o(C6880a1.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        C6417v c6417v = AbstractC6416u.f28156a;
        f29866e = new KProperty[]{c6417v.mo14292g(c6410o), AbstractC6317a.m14161e(C6880a1.class, "annotations", "getAnnotations()Ljava/util/List;", 0, c6417v)};
    }

    public C6880a1(AbstractC6949u abstractC6949u, int i11, EnumC5849m kind, Function0 function0) {
        AbstractC6405j.m14278f(kind, "kind");
        this.f29867a = abstractC6949u;
        this.f29868b = i11;
        this.f29869c = kind;
        this.f29870d = AbstractC11377we.m20634a(null, function0);
        AbstractC11377we.m20634a(null, new C6962y0(this, 0));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6880a1)) {
            return false;
        }
        C6880a1 c6880a1 = (C6880a1) obj;
        return AbstractC6405j.m14274b(this.f29867a, c6880a1.f29867a) && this.f29868b == c6880a1.f29868b;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC9208k0 m15053f() {
        KProperty kProperty = f29866e[0];
        Object objInvoke = this.f29870d.invoke();
        AbstractC6405j.m14277e(objInvoke, "getValue(...)");
        return (InterfaceC9208k0) objInvoke;
    }

    /* JADX INFO: renamed from: g */
    public final C6960x1 m15054g() {
        AbstractC7022x type = m15053f().getType();
        AbstractC6405j.m14277e(type, "getType(...)");
        return new C6960x1(type, new C6962y0(this, 1));
    }

    public final String getName() {
        InterfaceC9208k0 interfaceC9208k0M15053f = m15053f();
        C10458r0 c10458r0 = interfaceC9208k0M15053f instanceof C10458r0 ? (C10458r0) interfaceC9208k0M15053f : null;
        if (c10458r0 != null && !c10458r0.mo14041j().mo12641C()) {
            C10473f name = c10458r0.getName();
            AbstractC6405j.m14277e(name, "getName(...)");
            if (!name.f41893b) {
                return name.m19776b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f29868b) + (this.f29867a.hashCode() * 31);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m15055m() {
        InterfaceC9208k0 interfaceC9208k0M15053f = m15053f();
        C10458r0 c10458r0 = interfaceC9208k0M15053f instanceof C10458r0 ? (C10458r0) interfaceC9208k0M15053f : null;
        if (c10458r0 != null) {
            return AbstractC1226e.m2940a(c10458r0);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m15056o() {
        InterfaceC9208k0 interfaceC9208k0M15053f = m15053f();
        return (interfaceC9208k0M15053f instanceof C10458r0) && ((C10458r0) interfaceC9208k0M15053f).f41799Q != null;
    }

    public final String toString() throws IOException {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i11 = AbstractC6905g2.f29916a[this.f29869c.ordinal()];
        if (i11 == 1) {
            sb2.append("instance parameter");
        } else if (i11 == 2) {
            sb2.append("context parameter " + getName());
        } else if (i11 == 3) {
            sb2.append("extension receiver parameter");
        } else {
            if (i11 != 4) {
                throw new C0436e0(7);
            }
            sb2.append("parameter #" + this.f29868b + ' ' + getName());
        }
        sb2.append(" of ");
        Object obj = this.f29867a;
        if (obj instanceof KProperty) {
            KProperty kProperty = (KProperty) obj;
            StringBuilder sb3 = new StringBuilder();
            AbstractC11395xe.m20662a(sb3, kProperty);
            sb3.append(kProperty instanceof InterfaceC5848l ? "var " : "val ");
            AbstractC11395xe.m20663b(sb3, kProperty);
            sb3.append(AbstractC12577pc.m22093a(C10473f.m19773e(kProperty.getName())));
            sb3.append(": ");
            sb3.append(AbstractC11395xe.m20665d(kProperty.getReturnType()));
            string = sb3.toString();
        } else {
            if (!(obj instanceof InterfaceC5840f)) {
                throw new IllegalStateException(("Illegal callable: " + obj).toString());
            }
            InterfaceC5840f interfaceC5840f = (InterfaceC5840f) obj;
            StringBuilder sb4 = new StringBuilder();
            AbstractC11395xe.m20662a(sb4, interfaceC5840f);
            sb4.append("fun ");
            AbstractC11395xe.m20663b(sb4, interfaceC5840f);
            sb4.append(AbstractC12577pc.m22093a(C10473f.m19773e(interfaceC5840f.getName())));
            AbstractC7332o.m15726N(AbstractC11170lc.m20469a(interfaceC5840f), sb4, ArcCommonLog.TAG_COMMA, "(", ")", C6886c.f29881X, 48);
            sb4.append(": ");
            sb4.append(AbstractC11395xe.m20665d(interfaceC5840f.getReturnType()));
            string = sb4.toString();
        }
        sb2.append(string);
        return sb2.toString();
    }
}
