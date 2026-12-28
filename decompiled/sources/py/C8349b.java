package py;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KClass;
import p545x9.AbstractC11768j6;

/* JADX INFO: renamed from: py.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8349b implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public final C8355h f35379a;

    /* JADX INFO: renamed from: b */
    public final KClass f35380b;

    /* JADX INFO: renamed from: c */
    public final String f35381c;

    public C8349b(C8355h c8355h, KClass kClass) {
        AbstractC6405j.m14278f(kClass, "kClass");
        this.f35379a = c8355h;
        this.f35380b = kClass;
        this.f35381c = c8355h.f35393a + '<' + kClass.mo14268k() + '>';
    }

    public final boolean equals(Object obj) {
        C8349b c8349b = obj instanceof C8349b ? (C8349b) obj : null;
        return c8349b != null && this.f35379a.equals(c8349b.f35379a) && AbstractC6405j.m14274b(c8349b.f35380b, this.f35380b);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return this.f35379a.f35394b;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f35381c;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return this.f35379a.f35396d;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    public final int hashCode() {
        return this.f35381c.hashCode() + (this.f35380b.hashCode() * 31);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        return this.f35379a.mo17475i(name);
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return this.f35379a.f35395c;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return this.f35379a.f35398f[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        return this.f35379a.f35400h[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return this.f35379a.f35399g[i11];
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        return this.f35379a.f35401i[i11];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f35380b + ", original: " + this.f35379a + ')';
    }
}
