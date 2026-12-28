package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C9338u implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9338u f38346a = new C9338u();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38347b = new C9298g1("kotlin.Double", C8352e.f35387e);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Double.valueOf(interfaceC8733c.mo17908C());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38347b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17927g(((Number) obj).doubleValue());
    }
}
