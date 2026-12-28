package sy;

import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.C9290e0;
import p434ry.C9325p1;
import p545x9.AbstractC11747h9;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C9588z implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9588z f39313a = new C9588z();

    /* JADX INFO: renamed from: b */
    public static final C9587y f39314b = C9587y.f39310b;

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        AbstractC11747h9.m21056b(interfaceC8733c);
        C9325p1 c9325p1 = C9325p1.f38324a;
        C9577o c9577o = C9577o.f39299a;
        return new C9586x((Map) new C9290e0(C9325p1.f38324a, C9577o.f39299a, 1).m18502e(interfaceC8733c));
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39314b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        C9586x value = (C9586x) obj;
        AbstractC6405j.m14278f(value, "value");
        AbstractC11747h9.m21055a(interfaceC8734d);
        C9325p1 c9325p1 = C9325p1.f38324a;
        C9577o c9577o = C9577o.f39299a;
        new C9290e0(C9325p1.f38324a, C9577o.f39299a, 1).serialize(interfaceC8734d, value);
    }
}
