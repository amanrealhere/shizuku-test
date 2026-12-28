package p154fs;

import kotlin.jvm.internal.AbstractC6405j;
import p077ct.C3540a;
import p077ct.C3548i;
import p619zr.C13177c;

/* JADX INFO: renamed from: fs.v */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4876v {

    /* JADX INFO: renamed from: a */
    public static final C3540a f23284a = new C3540a("ApplicationPluginRegistry");

    /* JADX INFO: renamed from: a */
    public static final Object m12340a(C13177c c13177c) {
        C4841a c4841a = C4856h0.f23235b;
        AbstractC6405j.m14278f(c13177c, "<this>");
        Object objM12341b = m12341b(c13177c, c4841a);
        if (objM12341b != null) {
            return objM12341b;
        }
        throw new IllegalStateException("Plugin " + c4841a + " is not installed. Consider using `install(" + C4856h0.f23236c + ")` in client config first.");
    }

    /* JADX INFO: renamed from: b */
    public static final Object m12341b(C13177c c13177c, InterfaceC4875u plugin) {
        AbstractC6405j.m14278f(c13177c, "<this>");
        AbstractC6405j.m14278f(plugin, "plugin");
        C3548i c3548i = (C3548i) c13177c.f48400L.m10777e(f23284a);
        if (c3548i != null) {
            return c3548i.m10777e(plugin.getKey());
        }
        return null;
    }
}
