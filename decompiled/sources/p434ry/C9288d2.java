package p434ry;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: ry.d2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9288d2 implements InterfaceC7696a {

    /* JADX INFO: renamed from: b */
    public static final C9288d2 f38267b = new C9288d2();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9348x0 f38268a = new C9348x0();

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        this.f38268a.deserialize(interfaceC8733c);
        return Unit.f28134a;
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return this.f38268a.getDescriptor();
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        Unit value = (Unit) obj;
        AbstractC6405j.m14278f(value, "value");
        this.f38268a.serialize(interfaceC8734d, value);
    }
}
