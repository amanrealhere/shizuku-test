package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9322o1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9322o1 f38317a = new C9322o1();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38318b = new C9298g1("kotlin.Short", C8352e.f35391i);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Short.valueOf(interfaceC8733c.mo17920z());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38318b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17928h(((Number) obj).shortValue());
    }
}
