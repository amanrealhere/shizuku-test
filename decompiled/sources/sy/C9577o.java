package sy;

import androidx.fragment.app.C0436e0;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p426rm.C8956d;
import p545x9.AbstractC11747h9;
import p545x9.AbstractC11756i6;
import py.C8350c;
import py.C8355h;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9577o implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9577o f39299a = new C9577o();

    /* JADX INFO: renamed from: b */
    public static final C8355h f39300b = AbstractC11756i6.m21068b("kotlinx.serialization.json.JsonElement", C8350c.f35383c, new InterfaceC8354g[0], new C8956d(10));

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        return AbstractC11747h9.m21056b(interfaceC8733c).mo18714m();
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39300b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        AbstractC9575m value = (AbstractC9575m) obj;
        AbstractC6405j.m14278f(value, "value");
        AbstractC11747h9.m21055a(interfaceC8734d);
        if (value instanceof AbstractC9563b0) {
            interfaceC8734d.mo17926f(C9565c0.f39267a, value);
        } else if (value instanceof C9586x) {
            interfaceC8734d.mo17926f(C9588z.f39313a, value);
        } else {
            if (!(value instanceof C9567e)) {
                throw new C0436e0(7);
            }
            interfaceC8734d.mo17926f(C9569g.f39273a, value);
        }
    }
}
