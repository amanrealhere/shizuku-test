package p513vy;

import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.AbstractC6405j;
import p535wy.AbstractC11571b;
import p598yy.C12900b;
import p598yy.C12901c;
import p624zy.C13226k;
import r00.C8818a;

/* JADX INFO: renamed from: vy.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10869j {

    /* JADX INFO: renamed from: a */
    public final C8818a f43284a;

    public C10869j(long j11, TimeUnit timeUnit) {
        AbstractC6405j.m14278f(timeUnit, "timeUnit");
        this.f43284a = new C8818a(C12901c.f47675h, j11, timeUnit);
    }

    /* JADX INFO: renamed from: a */
    public final void m20249a() {
        Socket socket;
        C8818a c8818a = this.f43284a;
        Iterator it = ((ConcurrentLinkedQueue) c8818a.f36771d).iterator();
        AbstractC6405j.m14277e(it, "connections.iterator()");
        while (it.hasNext()) {
            C13226k connection = (C13226k) it.next();
            AbstractC6405j.m14277e(connection, "connection");
            synchronized (connection) {
                if (connection.f48512p.isEmpty()) {
                    it.remove();
                    connection.f48506j = true;
                    socket = connection.f48500d;
                    AbstractC6405j.m14275c(socket);
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                AbstractC11571b.m20825e(socket);
            }
        }
        if (((ConcurrentLinkedQueue) c8818a.f36771d).isEmpty()) {
            ((C12900b) c8818a.f36769b).m22384a();
        }
    }
}
