package cz;

import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p535wy.AbstractC11571b;
import p598yy.AbstractC12899a;
import p598yy.C12900b;
import p624zy.C13226k;
import r00.C8818a;

/* JADX INFO: renamed from: cz.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C3608q extends AbstractC12899a {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19497e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f19498f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3608q(int i11, Object obj, String str) {
        super(str, true);
        this.f19497e = i11;
        this.f19498f = obj;
    }

    @Override // p598yy.AbstractC12899a
    /* JADX INFO: renamed from: a */
    public final long mo10841a() {
        switch (this.f19497e) {
            case 0:
                C3610s c3610s = (C3610s) this.f19498f;
                c3610s.getClass();
                try {
                    c3610s.f19524o2.m10818l(2, 0, false);
                    return -1L;
                } catch (IOException e2) {
                    c3610s.m10843d(e2);
                    return -1L;
                }
            case 1:
                ((Function0) this.f19498f).invoke();
                return -1L;
            default:
                C8818a c8818a = (C8818a) this.f19498f;
                long jNanoTime = System.nanoTime();
                int i11 = 0;
                long j11 = Long.MIN_VALUE;
                C13226k c13226k = null;
                int i12 = 0;
                for (C13226k connection : (ConcurrentLinkedQueue) c8818a.f36771d) {
                    AbstractC6405j.m14277e(connection, "connection");
                    synchronized (connection) {
                        if (c8818a.m18065d(connection, jNanoTime) > 0) {
                            i12++;
                        } else {
                            i11++;
                            long j12 = jNanoTime - connection.f48513q;
                            if (j12 > j11) {
                                c13226k = connection;
                                j11 = j12;
                            }
                        }
                    }
                }
                long j13 = c8818a.f36768a;
                if (j11 < j13 && i11 <= 5) {
                    if (i11 > 0) {
                        return j13 - j11;
                    }
                    if (i12 > 0) {
                        return j13;
                    }
                    return -1L;
                }
                AbstractC6405j.m14275c(c13226k);
                synchronized (c13226k) {
                    if (!c13226k.f48512p.isEmpty()) {
                        return 0L;
                    }
                    if (c13226k.f48513q + j11 != jNanoTime) {
                        return 0L;
                    }
                    c13226k.f48506j = true;
                    ((ConcurrentLinkedQueue) c8818a.f36771d).remove(c13226k);
                    Socket socket = c13226k.f48500d;
                    AbstractC6405j.m14275c(socket);
                    AbstractC11571b.m20825e(socket);
                    if (!((ConcurrentLinkedQueue) c8818a.f36771d).isEmpty()) {
                        return 0L;
                    }
                    ((C12900b) c8818a.f36769b).m22384a();
                    return 0L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3608q(C8818a c8818a, String str) {
        super(str, true);
        this.f19497e = 2;
        this.f19498f = c8818a;
    }
}
