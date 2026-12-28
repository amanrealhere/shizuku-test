package p434ry;

import lu.C6870s;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.w1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9346w1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9346w1 f38363a = new C9346w1();

    /* JADX INFO: renamed from: b */
    public static final C9294f0 f38364b = AbstractC9354z0.m18514a("kotlin.UInt", C9306j0.f38297a);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return new C6870s(interfaceC8733c.mo17918v(f38364b).mo17913n());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38364b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17933n(f38364b).mo17936y(((C6870s) obj).f29843a);
    }
}
