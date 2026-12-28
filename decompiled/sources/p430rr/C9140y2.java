package p430rr;

import io.grpc.ManagedChannel;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: rr.y2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9140y2 extends AbstractC8988c1 {

    /* JADX INFO: renamed from: l */
    public static final ReferenceQueue f37983l = new ReferenceQueue();

    /* JADX INFO: renamed from: m */
    public static final ConcurrentHashMap f37984m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n */
    public static final Logger f37985n = Logger.getLogger(C9140y2.class.getName());

    /* JADX INFO: renamed from: k */
    public final C9134x2 f37986k;

    public C9140y2(C9122v2 c9122v2) {
        super(c9122v2);
        this.f37986k = new C9134x2(this, c9122v2, f37983l, f37984m);
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: U */
    public final ManagedChannel mo13222U() {
        C9134x2 c9134x2 = this.f37986k;
        if (!c9134x2.f37971e.getAndSet(true)) {
            c9134x2.clear();
        }
        C9122v2 c9122v2 = this.f37355j;
        c9122v2.m18431e0();
        return c9122v2;
    }

    @Override // io.grpc.ManagedChannel
    /* JADX INFO: renamed from: V */
    public final ManagedChannel mo13223V() {
        C9134x2 c9134x2 = this.f37986k;
        if (!c9134x2.f37971e.getAndSet(true)) {
            c9134x2.clear();
        }
        C9122v2 c9122v2 = this.f37355j;
        c9122v2.mo13223V();
        return c9122v2;
    }
}
