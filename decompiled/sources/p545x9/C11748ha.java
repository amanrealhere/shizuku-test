package p545x9;

import android.os.SystemClock;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: x9.ha */
/* JADX INFO: loaded from: classes.dex */
public class C11748ha implements Closeable {

    /* JADX INFO: renamed from: f */
    public static final HashMap f45325f = new HashMap();

    /* JADX INFO: renamed from: a */
    public int f45326a;

    /* JADX INFO: renamed from: b */
    public long f45327b;

    /* JADX INFO: renamed from: c */
    public long f45328c;

    /* JADX INFO: renamed from: d */
    public long f45329d = 2147483647L;

    /* JADX INFO: renamed from: e */
    public long f45330e = -2147483648L;

    public C11748ha(String str) {
    }

    /* JADX INFO: renamed from: a */
    public void mo21035a() {
        this.f45327b = SystemClock.elapsedRealtimeNanos() / 1000;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j11 = this.f45327b;
        if (j11 == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        mo21037e(j11);
    }

    /* JADX INFO: renamed from: d */
    public void mo21036d(long j11) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j12 = this.f45328c;
        if (j12 != 0 && jElapsedRealtimeNanos - j12 >= 1000000) {
            this.f45326a = 0;
            this.f45327b = 0L;
            this.f45329d = 2147483647L;
            this.f45330e = -2147483648L;
        }
        this.f45328c = jElapsedRealtimeNanos;
        this.f45326a++;
        this.f45329d = Math.min(this.f45329d, j11);
        this.f45330e = Math.max(this.f45330e, j11);
        if (this.f45326a % 50 == 0) {
            Locale locale = Locale.US;
            C11844pa.m21164b();
        }
        if (this.f45326a % 500 == 0) {
            this.f45326a = 0;
            this.f45327b = 0L;
            this.f45329d = 2147483647L;
            this.f45330e = -2147483648L;
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo21037e(long j11) {
        mo21036d((SystemClock.elapsedRealtimeNanos() / 1000) - j11);
    }
}
