package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9306j0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9306j0 f38297a = new C9306j0();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38298b = new C9298g1("kotlin.Int", C8352e.f35389g);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Integer.valueOf(interfaceC8733c.mo17913n());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38298b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17936y(((Number) obj).intValue());
    }
}
