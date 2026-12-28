package sy;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p409qy.InterfaceC8732b;
import p409qy.InterfaceC8733c;
import p409qy.InterfaceC8734d;
import p434ry.C9281c;
import p434ry.C9285d;
import p545x9.AbstractC11747h9;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: sy.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C9569g implements InterfaceC7696a {

    /* JADX INFO: renamed from: a */
    public static final C9569g f39273a = new C9569g();

    /* JADX INFO: renamed from: b */
    public static final C9568f f39274b = C9568f.f39270b;

    @Override // p330ny.InterfaceC7696a
    public final Object deserialize(InterfaceC8733c interfaceC8733c) {
        AbstractC11747h9.m21056b(interfaceC8733c);
        return new C9567e((List) new C9285d(C9577o.f39299a, 0).m18502e(interfaceC8733c));
    }

    @Override // p330ny.InterfaceC7696a
    public final InterfaceC8354g getDescriptor() {
        return f39274b;
    }

    @Override // p330ny.InterfaceC7696a
    public final void serialize(InterfaceC8734d interfaceC8734d, Object obj) {
        C9567e value = (C9567e) obj;
        AbstractC6405j.m14278f(value, "value");
        AbstractC11747h9.m21055a(interfaceC8734d);
        C9577o c9577o = C9577o.f39299a;
        InterfaceC8354g elementDesc = c9577o.getDescriptor();
        AbstractC6405j.m14278f(elementDesc, "elementDesc");
        C9281c c9281c = new C9281c(elementDesc, 1);
        int size = value.size();
        InterfaceC8732b interfaceC8732bMo17930j = interfaceC8734d.mo17930j(c9281c, size);
        Iterator<AbstractC9575m> it = value.iterator();
        for (int i11 = 0; i11 < size; i11++) {
            interfaceC8732bMo17930j.mo17899r(c9281c, i11, c9577o, it.next());
        }
        interfaceC8732bMo17930j.mo17895c(c9281c);
    }
}
