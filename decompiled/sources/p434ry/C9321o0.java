package p434ry;

import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.C8352e;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9321o0 implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9321o0 f38315a = new C9321o0();

    /* JADX INFO: renamed from: b */
    public static final C9298g1 f38316b = new C9298g1("kotlin.Long", C8352e.f35390h);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return Long.valueOf(interfaceC8733c.mo17915p());
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f38316b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        interfaceC8734d.mo17921A(((Number) obj).longValue());
    }
}
