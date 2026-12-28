package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9305j implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9305j f38295a = new C9305j();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38296b = new C9298g1("kotlin.Byte", C8352e.f35385c);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Byte.valueOf(interfaceC8733c.mo17919w());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38296b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17931k(((Number) obj).byteValue());
    }
}
