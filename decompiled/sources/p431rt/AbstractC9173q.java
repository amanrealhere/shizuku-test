package p431rt;

import java.util.logging.Level;
import java.util.logging.Logger;
import p545x9.AbstractC11924w6;

/* JADX INFO: renamed from: rt.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9173q {

    /* JADX INFO: renamed from: a */
    public static final C9168l f38042a;

    static {
        C9168l c9168l;
        Logger logger = Logger.getLogger(AbstractC9173q.class.getName());
        ClassLoader classLoader = C9168l.class.getClassLoader();
        try {
            c9168l = (C9168l) AbstractC11924w6.m21311a(Class.forName("io.opentelemetry.opencensusshim.OpenTelemetryTraceComponentImpl", true, classLoader), C9168l.class);
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Couldn't load full implementation for OpenTelemetry TraceComponent, now trying to load original implementation.", (Throwable) e2);
            try {
                c9168l = (C9168l) AbstractC11924w6.m21311a(Class.forName("io.opencensus.impl.trace.TraceComponentImpl", true, classLoader), C9168l.class);
            } catch (ClassNotFoundException e11) {
                logger.log(Level.FINE, "Couldn't load full implementation for TraceComponent, now trying to load lite implementation.", (Throwable) e11);
                try {
                    c9168l = (C9168l) AbstractC11924w6.m21311a(Class.forName("io.opencensus.impllite.trace.TraceComponentImplLite", true, classLoader), C9168l.class);
                } catch (ClassNotFoundException e12) {
                    logger.log(Level.FINE, "Couldn't load lite implementation for TraceComponent, now using default implementation for TraceComponent.", (Throwable) e12);
                    c9168l = new C9168l();
                }
            }
        }
        f38042a = c9168l;
    }
}
