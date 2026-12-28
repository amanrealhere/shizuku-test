package p403qr;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: qr.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8619d0 {

    /* JADX INFO: renamed from: d */
    public static final Logger f36344d = Logger.getLogger(C8619d0.class.getName());

    /* JADX INFO: renamed from: e */
    public static final C8619d0 f36345e = new C8619d0();

    /* JADX INFO: renamed from: a */
    public final ConcurrentSkipListMap f36346a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f36347b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f36348c;

    public C8619d0() {
        new ConcurrentSkipListMap();
        this.f36346a = new ConcurrentSkipListMap();
        this.f36347b = new ConcurrentHashMap();
        this.f36348c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
