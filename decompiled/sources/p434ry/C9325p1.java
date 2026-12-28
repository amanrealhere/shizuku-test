package p434ry;

import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9325p1 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9325p1 f38324a = new C9325p1();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38325b = new C9298g1("kotlin.String", C8352e.f35392j);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return interfaceC8733c.mo17914o();
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38325b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        String value = (String) obj;
        AbstractC6405j.m14278f(value, "value");
        interfaceC8734d.mo17922C(value);
    }
}
