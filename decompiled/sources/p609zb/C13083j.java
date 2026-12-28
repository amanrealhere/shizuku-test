package p609zb;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: zb.j */
/* JADX INFO: loaded from: classes.dex */
public final class C13083j {

    /* JADX INFO: renamed from: a */
    public boolean f48262a;

    /* JADX INFO: renamed from: b */
    public long f48263b;

    /* JADX INFO: renamed from: a */
    public final long m22559a() {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        return timeUnit.convert(this.f48262a ? System.nanoTime() - this.f48263b : 0L, timeUnit);
    }

    /* JADX INFO: renamed from: b */
    public final void m22560b() {
        AbstractC12580pf.m22117n("This stopwatch is already running.", !this.f48262a);
        this.f48262a = true;
        this.f48263b = System.nanoTime();
    }

    public final String toString() {
        String str;
        long jNanoTime = this.f48262a ? System.nanoTime() - this.f48263b : 0L;
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jNanoTime, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        double dConvert = jNanoTime / timeUnit2.convert(1L, timeUnit);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(Locale.ROOT, "%.4g", Double.valueOf(dConvert)));
        sb2.append(" ");
        switch (AbstractC13082i.f48261a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb2.append(str);
        return sb2.toString();
    }
}
