package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9296g implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9296g f38281a = new C9296g();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38282b = new C9298g1("kotlin.Boolean", C8352e.f35384b);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Boolean.valueOf(interfaceC8733c.mo17910f());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38282b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17932l(((Boolean) obj).booleanValue());
    }
}
