package p434ry;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p545x9.AbstractC11768j6;
import py.AbstractC8353f;
import py.InterfaceC8354g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ry.g1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9298g1 implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public final String f38284a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8353f f38285b;

    public C9298g1(String str, AbstractC8353f kind) {
        AbstractC6405j.m14278f(kind, "kind");
        this.f38284a = str;
        this.f38285b = kind;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9298g1)) {
            return false;
        }
        C9298g1 c9298g1 = (C9298g1) obj;
        return AbstractC6405j.m14274b(this.f38284a, c9298g1.f38284a) && AbstractC6405j.m14274b(this.f38285b, c9298g1.f38285b);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return this.f38285b;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f38284a;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return C7339v.f30921a;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return false;
    }

    public final int hashCode() {
        return (this.f38285b.hashCode() * 31) + this.f38284a.hashCode();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return 0;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return AbstractC8471a.m17550k(new StringBuilder("PrimitiveDescriptor("), this.f38284a, ')');
    }
}
