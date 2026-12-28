package p486ut;

import java.util.logging.Level;
import java.util.logging.Logger;
import p403qr.C8657q;
import p545x9.AbstractC11924w6;
import r50.C8886s;

/* JADX INFO: renamed from: ut.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10419a {

    /* JADX INFO: renamed from: a */
    public static final Logger f41679a = Logger.getLogger(AbstractC10419a.class.getName());

    /* JADX INFO: renamed from: b */
    public static final C10420b f41680b;

    static {
        C10420b c10420b;
        try {
            c10420b = (C10420b) AbstractC11924w6.m21311a(Class.forName("io.opentelemetry.opencensusshim.OpenTelemetryContextManager", true, C10420b.class.getClassLoader()), C10420b.class);
        } catch (ClassNotFoundException e2) {
            f41679a.log(Level.FINE, "Couldn't load full implementation for OpenTelemetry context manager, now loading original implementation.", (Throwable) e2);
            c10420b = new C10420b();
        }
        f41680b = c10420b;
    }

    /* JADX INFO: renamed from: a */
    public static C8886s m19679a() {
        f41680b.getClass();
        return new C8886s(C8657q.m17821b());
    }
}
