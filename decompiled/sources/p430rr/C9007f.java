package p430rr;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: rr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9007f {

    /* JADX INFO: renamed from: c */
    public static final Logger f37393c = Logger.getLogger(C9007f.class.getName());

    /* JADX INFO: renamed from: a */
    public final String f37394a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f37395b;

    public C9007f(long j11) {
        AtomicLong atomicLong = new AtomicLong();
        this.f37395b = atomicLong;
        AbstractC12580pf.m22108e(j11 > 0, "value must be positive");
        this.f37394a = "keepalive time nanos";
        atomicLong.set(j11);
    }
}
