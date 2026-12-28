package sy;

import g10.C5031p;
import kotlin.jvm.internal.AbstractC6405j;
import p191hb.C5374f;
import p330ny.InterfaceC7696a;
import p359ow.C8055d;
import p463ty.C9923v;
import p463ty.EnumC9902a0;
import uy.AbstractC10489a;

/* JADX INFO: renamed from: sy.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9564c {

    /* JADX INFO: renamed from: d */
    public static final C9562b f39263d = new C9562b(new C9572j(false, false, false, false, true, "    ", "type", false, true, false, EnumC9560a.POLYMORPHIC), AbstractC10489a.f41945a);

    /* JADX INFO: renamed from: a */
    public final C9572j f39264a;

    /* JADX INFO: renamed from: b */
    public final C5374f f39265b;

    /* JADX INFO: renamed from: c */
    public final C8055d f39266c = new C8055d(13);

    public AbstractC9564c(C9572j c9572j, C5374f c5374f) {
        this.f39264a = c9572j;
        this.f39265b = c5374f;
    }

    /* JADX INFO: renamed from: a */
    public final Object m18712a(String string, InterfaceC7696a deserializer) {
        AbstractC6405j.m14278f(deserializer, "deserializer");
        AbstractC6405j.m14278f(string, "string");
        C5031p c5031p = new C5031p(string);
        Object objMo17917r = new C9923v(this, EnumC9902a0.OBJ, c5031p, deserializer.getDescriptor(), null).mo17917r(deserializer);
        if (c5031p.m12503o() == 10) {
            return objMo17917r;
        }
        C5031p.m12479z(c5031p, "Expected EOF after parsing, but had " + string.charAt(c5031p.f23746b - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC9575m m18713b(String string) {
        AbstractC6405j.m14278f(string, "string");
        return (AbstractC9575m) m18712a(string, C9577o.f39299a);
    }
}
