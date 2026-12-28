package p430rr;

import java.io.OutputStream;
import java.net.ProxySelector;
import java.time.Instant;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p403qr.AbstractC8631h0;
import p403qr.InterfaceC8616c1;
import p403qr.InterfaceC8679x0;
import p578y9.AbstractC12580pf;
import p609zb.C13083j;
import p609zb.InterfaceC13084k;

/* JADX INFO: renamed from: rr.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9035j implements InterfaceC8987c0, InterfaceC9083p5, InterfaceC9041j5, InterfaceC13084k, InterfaceC8679x0, InterfaceC8616c1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37487a;

    /* JADX INFO: renamed from: d */
    public static C9126w0 m18357d() {
        C9126w0 c9126w0 = new C9126w0();
        c9126w0.f37888a = new Random();
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        c9126w0.f37889b = TimeUnit.MINUTES.toNanos(2L);
        c9126w0.f37890c = 1.6d;
        c9126w0.f37891d = 0.2d;
        c9126w0.f37892e = nanos;
        return c9126w0;
    }

    @Override // p403qr.InterfaceC8616c1
    /* JADX INFO: renamed from: a */
    public byte[] mo17688a(Object obj) {
        switch (this.f37487a) {
            case 10:
                return (byte[]) obj;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // p430rr.InterfaceC8987c0
    /* JADX INFO: renamed from: b */
    public int mo18283b(AbstractC8993d abstractC8993d, int i11, Object obj, int i12) {
        switch (this.f37487a) {
            case 1:
                return abstractC8993d.mo18292r();
            case 2:
                abstractC8993d.mo18294t(i11);
                return 0;
            case 3:
                abstractC8993d.mo18290j(i12, i11, (byte[]) obj);
                return i12 + i11;
            default:
                abstractC8993d.mo18291l((OutputStream) obj, i11);
                return 0;
        }
    }

    @Override // p430rr.InterfaceC9083p5
    /* JADX INFO: renamed from: c */
    public long mo18358c() {
        switch (this.f37487a) {
            case 5:
                return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
            default:
                Instant instantNow = Instant.now();
                long nanos = TimeUnit.SECONDS.toNanos(instantNow.getEpochSecond());
                long nano = instantNow.getNano();
                long j11 = nanos + nano;
                return (((nano ^ nanos) > 0L ? 1 : ((nano ^ nanos) == 0L ? 0 : -1)) < 0) | ((nanos ^ j11) >= 0) ? j11 : ((j11 >>> 63) ^ 1) + Long.MAX_VALUE;
        }
    }

    @Override // p430rr.InterfaceC9041j5
    public Object create() {
        switch (this.f37487a) {
            case 7:
                return Executors.newCachedThreadPool(AbstractC9023h1.m18317d("grpc-default-executor-%d"));
            default:
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, AbstractC9023h1.m18317d("grpc-timer-%d"));
                try {
                    scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
                    break;
                } catch (NoSuchMethodException unused) {
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
                return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    @Override // p430rr.InterfaceC9041j5
    /* JADX INFO: renamed from: e */
    public void mo15596e(Object obj) {
        switch (this.f37487a) {
            case 7:
                ((ExecutorService) ((Executor) obj)).shutdown();
                break;
            default:
                ((ScheduledExecutorService) obj).shutdown();
                break;
        }
    }

    @Override // p403qr.InterfaceC8679x0
    /* JADX INFO: renamed from: g */
    public Object mo17772g(String str) {
        AbstractC12580pf.m22108e(str.length() > 0, "empty timeout");
        AbstractC12580pf.m22108e(str.length() <= 9, "bad timeout format");
        long j11 = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j11));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j11));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j11));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j11));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j11));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j11);
        }
        throw new IllegalArgumentException("Invalid timeout unit: " + cCharAt);
    }

    @Override // p609zb.InterfaceC13084k, androidx.core.util.Supplier
    public Object get() {
        switch (this.f37487a) {
            case 9:
                return new C13083j();
            default:
                return ProxySelector.getDefault();
        }
    }

    @Override // p403qr.InterfaceC8616c1
    /* JADX INFO: renamed from: j */
    public Object mo17689j(byte[] bArr) {
        switch (this.f37487a) {
            case 10:
                return bArr;
            default:
                if (bArr.length < 3) {
                    throw new NumberFormatException("Malformed status code ".concat(new String(bArr, AbstractC8631h0.f36367a)));
                }
                return Integer.valueOf((bArr[2] - 48) + ((bArr[1] - 48) * 10) + ((bArr[0] - 48) * 100));
        }
    }

    public String toString() {
        switch (this.f37487a) {
            case 7:
                return "grpc-default-executor";
            default:
                return super.toString();
        }
    }

    public C9035j(C9042k c9042k) {
        this.f37487a = 0;
    }

    @Override // p403qr.InterfaceC8679x0
    /* JADX INFO: renamed from: a */
    public String mo17767a(Object obj) {
        long jMax = Math.max(1L, ((Long) obj).longValue());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (jMax < 100000000) {
            return jMax + "n";
        }
        if (jMax < 100000000000L) {
            return timeUnit.toMicros(jMax) + "u";
        }
        if (jMax < 100000000000000L) {
            return timeUnit.toMillis(jMax) + "m";
        }
        if (jMax < 100000000000000000L) {
            return timeUnit.toSeconds(jMax) + "S";
        }
        if (jMax < 6000000000000000000L) {
            return timeUnit.toMinutes(jMax) + "M";
        }
        return timeUnit.toHours(jMax) + "H";
    }
}
