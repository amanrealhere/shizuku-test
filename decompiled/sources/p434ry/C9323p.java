package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C9323p implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9323p f38319a = new C9323p();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38320b = new C9298g1("kotlin.Char", C8352e.f35386d);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Character.valueOf(interfaceC8733c.mo17911h());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38320b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17935q(((Character) obj).charValue());
    }
}
