package p403qr;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: qr.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C8660r implements Comparable {

    /* JADX INFO: renamed from: d */
    public static final C8633i f36427d = new C8633i(3);

    /* JADX INFO: renamed from: e */
    public static final long f36428e;

    /* JADX INFO: renamed from: f */
    public static final long f36429f;

    /* JADX INFO: renamed from: s */
    public static final long f36430s;

    /* JADX INFO: renamed from: a */
    public final C8633i f36431a;

    /* JADX INFO: renamed from: b */
    public final long f36432b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f36433c;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        f36428e = nanos;
        f36429f = -nanos;
        f36430s = TimeUnit.SECONDS.toNanos(1L);
    }

    public C8660r(long j11) {
        C8633i c8633i = f36427d;
        long jNanoTime = System.nanoTime();
        this.f36431a = c8633i;
        long jMin = Math.min(f36428e, Math.max(f36429f, j11));
        this.f36432b = jNanoTime + jMin;
        this.f36433c = jMin <= 0;
    }

    /* JADX INFO: renamed from: a */
    public static C8660r m17824a(long j11, TimeUnit timeUnit) {
        Objects.requireNonNull(timeUnit, "units");
        return new C8660r(timeUnit.toNanos(j11));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m17825b() {
        if (!this.f36433c) {
            long j11 = this.f36432b;
            this.f36431a.getClass();
            if (j11 - System.nanoTime() > 0) {
                return false;
            }
            this.f36433c = true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final long m17826c() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        this.f36431a.getClass();
        long jNanoTime = System.nanoTime();
        if (!this.f36433c && this.f36432b - jNanoTime <= 0) {
            this.f36433c = true;
        }
        return timeUnit.convert(this.f36432b - jNanoTime, timeUnit);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C8660r c8660r = (C8660r) obj;
        C8633i c8633i = c8660r.f36431a;
        C8633i c8633i2 = this.f36431a;
        if (c8633i2 == c8633i) {
            return Long.compare(this.f36432b, c8660r.f36432b);
        }
        throw new AssertionError("Tickers (" + c8633i2 + " and " + c8660r.f36431a + ") don't match. Custom Ticker should only be used in tests!");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8660r)) {
            return false;
        }
        C8660r c8660r = (C8660r) obj;
        C8633i c8633i = c8660r.f36431a;
        C8633i c8633i2 = this.f36431a;
        if (c8633i2 != null ? c8633i2 == c8633i : c8633i == null) {
            return this.f36432b == c8660r.f36432b;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f36431a, Long.valueOf(this.f36432b));
    }

    public final String toString() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jM17826c = m17826c();
        long jAbs = Math.abs(jM17826c);
        long j11 = f36430s;
        long j12 = jAbs / j11;
        long jAbs2 = Math.abs(jM17826c) % j11;
        StringBuilder sb2 = new StringBuilder();
        if (jM17826c < 0) {
            sb2.append('-');
        }
        sb2.append(j12);
        if (jAbs2 > 0) {
            sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb2.append("s from now");
        C8633i c8633i = f36427d;
        C8633i c8633i2 = this.f36431a;
        if (c8633i2 != c8633i) {
            sb2.append(" (ticker=" + c8633i2 + ")");
        }
        return sb2.toString();
    }
}
