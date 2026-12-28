package p434ry;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11768j6;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.j1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9307j1 implements InterfaceC8354g, InterfaceC9311l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8354g f38299a;

    /* JADX INFO: renamed from: b */
    public final String f38300b;

    /* JADX INFO: renamed from: c */
    public final Set f38301c;

    public C9307j1(InterfaceC8354g original) {
        AbstractC6405j.m14278f(original, "original");
        this.f38299a = original;
        this.f38300b = original.mo17473g() + '?';
        this.f38301c = AbstractC9354z0.m18515b(original);
    }

    @Override // p434ry.InterfaceC9311l
    /* JADX INFO: renamed from: a */
    public final Set mo17481a() {
        return this.f38301c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9307j1) {
            return AbstractC6405j.m14274b(this.f38299a, ((C9307j1) obj).f38299a);
        }
        return false;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return this.f38299a.mo17472f();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return this.f38300b;
    }

    @Override // py.InterfaceC8354g
    public final List getAnnotations() {
        return this.f38299a.getAnnotations();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: h */
    public final boolean mo17474h() {
        return true;
    }

    public final int hashCode() {
        return this.f38299a.hashCode() * 31;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        return this.f38299a.mo17475i(name);
    }

    @Override // py.InterfaceC8354g
    public final boolean isInline() {
        return this.f38299a.isInline();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: j */
    public final int mo17476j() {
        return this.f38299a.mo17476j();
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: k */
    public final String mo17477k(int i11) {
        return this.f38299a.mo17477k(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        return this.f38299a.mo17478l(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        return this.f38299a.mo17479m(i11);
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        return this.f38299a.mo17480n(i11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38299a);
        sb2.append('?');
        return sb2.toString();
    }
}
