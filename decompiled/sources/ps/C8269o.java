package ps;

import at.C0776a;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import p355os.C7997u;
import p522w9.AbstractC11210ne;
import p566xx.AbstractC12151a;

/* JADX INFO: renamed from: ps.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8269o {

    /* JADX INFO: renamed from: a */
    public final C6845c f34837a = new C6845c();

    /* JADX INFO: renamed from: a */
    public final void m17368a(String name, String value) {
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(value, "value");
        C6845c c6845c = this.f34837a;
        c6845c.m15028e(name);
        c6845c.m15028e(": ");
        c6845c.m15028e(value);
        c6845c.m15035x((byte) 13);
        c6845c.m15035x((byte) 10);
    }

    /* JADX INFO: renamed from: b */
    public final void m17369b(C7997u method, String uri, String version) throws C0776a {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(uri, "uri");
        AbstractC6405j.m14278f(version, "version");
        String str = method.f33906a;
        C6845c c6845c = this.f34837a;
        AbstractC11210ne.m20509e(c6845c, str, 0, str.length(), AbstractC12151a.f46090a);
        c6845c.m15035x((byte) 32);
        AbstractC11210ne.m20509e(c6845c, uri, 0, uri.length(), AbstractC12151a.f46090a);
        c6845c.m15035x((byte) 32);
        AbstractC11210ne.m20509e(c6845c, version, 0, version.length(), AbstractC12151a.f46090a);
        c6845c.m15035x((byte) 13);
        c6845c.m15035x((byte) 10);
    }
}
