package p488uv;

import bd.C1106b;
import ca.C1603a;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7332o;
import mu.C7339v;
import mu.C7340w;
import mu.C7341x;
import p010a9.C0178c;
import p106dy.C4075x;
import p271kx.C6445e;
import p271kx.C6452l;
import p358ov.AbstractC8039i;
import p358ov.C8043m;
import p432rv.AbstractC9231w;
import p432rv.InterfaceC9182a0;
import p432rv.InterfaceC9204i0;
import p432rv.InterfaceC9206j0;
import p432rv.InterfaceC9209l;
import p432rv.InterfaceC9213n;
import p489uw.C10470c;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import sv.C9541g;

/* JADX INFO: renamed from: uv.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C10467z extends AbstractC10447m implements InterfaceC9182a0 {

    /* JADX INFO: renamed from: H */
    public C0178c f41869H;

    /* JADX INFO: renamed from: L */
    public InterfaceC9204i0 f41870L;

    /* JADX INFO: renamed from: M */
    public final boolean f41871M;

    /* JADX INFO: renamed from: Q */
    public final C6445e f41872Q;

    /* JADX INFO: renamed from: X */
    public final C6866o f41873X;

    /* JADX INFO: renamed from: d */
    public final C6452l f41874d;

    /* JADX INFO: renamed from: e */
    public final AbstractC8039i f41875e;

    /* JADX INFO: renamed from: f */
    public final Map f41876f;

    /* JADX INFO: renamed from: s */
    public final InterfaceC10432e0 f41877s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10467z(C10473f moduleName, C6452l c6452l, AbstractC8039i abstractC8039i, int i11) {
        super(C9541g.f39176a, moduleName);
        AbstractC6405j.m14278f(moduleName, "moduleName");
        this.f41874d = c6452l;
        this.f41875e = abstractC8039i;
        if (!moduleName.f41893b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f41876f = C7340w.f30922a;
        InterfaceC10432e0.f41702a.getClass();
        InterfaceC10432e0 interfaceC10432e0 = (InterfaceC10432e0) mo16222T(C10428c0.f41699b);
        this.f41877s = interfaceC10432e0 == null ? C10430d0.f41700b : interfaceC10432e0;
        this.f41871M = true;
        this.f41872Q = c6452l.m14338b(new C4075x(23, this));
        this.f41873X = AbstractC11248pe.m20529b(new C8043m(this, 2));
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: E */
    public final InterfaceC9206j0 mo16221E(C10470c fqName) {
        AbstractC6405j.m14278f(fqName, "fqName");
        m19752Y0();
        return (InterfaceC9206j0) this.f41872Q.invoke(fqName);
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: T */
    public final Object mo16222T(C1106b capability) {
        AbstractC6405j.m14278f(capability, "capability");
        Object obj = this.f41876f.get(capability);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m19752Y0() {
        if (this.f41871M) {
            return;
        }
        if (mo16222T(AbstractC9231w.f38107a) != null) {
            throw new ClassCastException();
        }
        String message = "Accessing invalid module descriptor " + this;
        AbstractC6405j.m14278f(message, "message");
        throw new C1603a(message, 6);
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: Z */
    public final Object mo16223Z(InterfaceC9213n interfaceC9213n, Object obj) {
        return interfaceC9213n.mo42l(obj, this);
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: e */
    public final AbstractC8039i mo16225e() {
        return this.f41875e;
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: f0 */
    public final boolean mo16226f0(InterfaceC9182a0 targetModule) {
        AbstractC6405j.m14278f(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        AbstractC6405j.m14275c(this.f41869H);
        if (AbstractC7332o.m15710A(C7341x.f30923a, targetModule)) {
            return true;
        }
        mo16228l0();
        return targetModule.mo16228l0().contains(this);
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: i */
    public final Collection mo16227i(C10470c fqName, Function1 function1) {
        AbstractC6405j.m14278f(fqName, "fqName");
        m19752Y0();
        m19752Y0();
        return ((C10445l) this.f41873X.getValue()).mo13023i(fqName, function1);
    }

    @Override // p432rv.InterfaceC9209l
    /* JADX INFO: renamed from: j */
    public final /* bridge */ InterfaceC9209l mo14041j() {
        return null;
    }

    @Override // p432rv.InterfaceC9182a0
    /* JADX INFO: renamed from: l0 */
    public final List mo16228l0() {
        if (this.f41869H != null) {
            return C7339v.f30921a;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f41892a;
        AbstractC6405j.m14277e(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }

    @Override // p488uv.AbstractC10447m, p031b8.AbstractC1084g
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC10447m.m19720X0(this));
        if (!this.f41871M) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        InterfaceC9204i0 interfaceC9204i0 = this.f41870L;
        sb2.append(interfaceC9204i0 != null ? interfaceC9204i0.getClass().getSimpleName() : null);
        return sb2.toString();
    }
}
