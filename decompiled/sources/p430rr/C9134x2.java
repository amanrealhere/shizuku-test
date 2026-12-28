package p430rr;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: renamed from: rr.x2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9134x2 extends WeakReference {

    /* JADX INFO: renamed from: f */
    public static final boolean f37965f = Boolean.parseBoolean(System.getProperty("io.grpc.ManagedChannel.enableAllocationTracking", "true"));

    /* JADX INFO: renamed from: g */
    public static final RuntimeException f37966g;

    /* JADX INFO: renamed from: a */
    public final ReferenceQueue f37967a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f37968b;

    /* JADX INFO: renamed from: c */
    public final String f37969c;

    /* JADX INFO: renamed from: d */
    public final SoftReference f37970d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f37971e;

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        f37966g = runtimeException;
    }

    public C9134x2(C9140y2 c9140y2, C9122v2 c9122v2, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(c9140y2, referenceQueue);
        this.f37971e = new AtomicBoolean();
        this.f37970d = new SoftReference(f37965f ? new RuntimeException("ManagedChannel allocation site") : f37966g);
        this.f37969c = c9122v2.toString();
        this.f37967a = referenceQueue;
        this.f37968b = concurrentMap;
        concurrentMap.put(this, this);
        m18447a(referenceQueue);
    }

    /* JADX INFO: renamed from: a */
    public static void m18447a(ReferenceQueue referenceQueue) {
        while (true) {
            C9134x2 c9134x2 = (C9134x2) referenceQueue.poll();
            if (c9134x2 == null) {
                return;
            }
            SoftReference softReference = c9134x2.f37970d;
            RuntimeException runtimeException = (RuntimeException) softReference.get();
            boolean z9 = c9134x2.f37971e.get();
            super.clear();
            c9134x2.f37968b.remove(c9134x2);
            softReference.clear();
            if (!z9) {
                Level level = Level.SEVERE;
                Logger logger = C9140y2.f37985n;
                if (logger.isLoggable(level)) {
                    LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                    logRecord.setLoggerName(logger.getName());
                    logRecord.setParameters(new Object[]{c9134x2.f37969c});
                    logRecord.setThrown(runtimeException);
                    logger.log(logRecord);
                }
            }
        }
    }

    @Override // java.lang.ref.Reference
    public final void clear() {
        super.clear();
        this.f37968b.remove(this);
        this.f37970d.clear();
        m18447a(this.f37967a);
    }
}
