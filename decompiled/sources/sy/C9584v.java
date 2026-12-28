package sy;

import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p463ty.C9910i;
import p545x9.AbstractC11747h9;
import p545x9.AbstractC11756i6;
import py.C8355h;
import py.C8357j;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C9584v implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9584v f39307a = new C9584v();

    /* JADX INFO: renamed from: b */
    public static final C8355h f39308b = AbstractC11756i6.m21069c("kotlinx.serialization.json.JsonNull", C8357j.f35406b, new InterfaceC8354g[0]);

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        AbstractC11747h9.m21056b(interfaceC8733c);
        if (interfaceC8733c.mo17916q()) {
            throw new C9910i("Expected 'null' literal");
        }
        return C9583u.INSTANCE;
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39308b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        C9583u value = (C9583u) obj;
        AbstractC6405j.m14278f(value, "value");
        AbstractC11747h9.m21055a(interfaceC8734d);
        interfaceC8734d.mo17925e();
    }
}
