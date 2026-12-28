package p434ry;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p545x9.AbstractC11768j6;
import py.C8358k;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9339u0 implements InterfaceC8354g {

    /* JADX INFO: renamed from: a */
    public static final C9339u0 f38348a = new C9339u0();

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: f */
    public final AbstractC11768j6 mo17472f() {
        return C8358k.f35410e;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: g */
    public final String mo17473g() {
        return "kotlin.Nothing";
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
        return (C8358k.f35410e.hashCode() * 31) - 1818355776;
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: i */
    public final int mo17475i(String name) {
        AbstractC6405j.m14278f(name, "name");
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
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
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: l */
    public final List mo17478l(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: m */
    public final InterfaceC8354g mo17479m(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    @Override // py.InterfaceC8354g
    /* JADX INFO: renamed from: n */
    public final boolean mo17480n(int i11) {
        throw new IllegalStateException("Descriptor for type `kotlin.Nothing` does not have elements");
    }

    public final String toString() {
        return "NothingSerialDescriptor";
    }
}
