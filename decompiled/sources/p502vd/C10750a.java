package p502vd;

import android.os.SystemClock;
import android.util.Log;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import p009a8.C0175j;
import p172g9.AbstractC5116s;
import p477ud.C10373a;

/* JADX INFO: renamed from: vd.a */
/* JADX INFO: loaded from: classes.dex */
public final class C10750a {

    /* JADX INFO: renamed from: c */
    public static final C0175j f42894c = new C0175j("StreamingFormatChecker", "", 1);

    /* JADX INFO: renamed from: a */
    public final LinkedList f42895a = new LinkedList();

    /* JADX INFO: renamed from: b */
    public long f42896b = -1;

    /* JADX INFO: renamed from: a */
    public final void m20081a(C10373a c10373a) {
        if (c10373a.f41547d != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long lValueOf = Long.valueOf(jElapsedRealtime);
        LinkedList linkedList = this.f42895a;
        linkedList.add(lValueOf);
        if (linkedList.size() > 5) {
            linkedList.removeFirst();
        }
        if (linkedList.size() == 5) {
            Long l11 = (Long) linkedList.peekFirst();
            AbstractC5116s.m12595e(l11);
            if (jElapsedRealtime - l11.longValue() < 5000) {
                long j11 = this.f42896b;
                if (j11 == -1 || jElapsedRealtime - j11 >= TimeUnit.SECONDS.toMillis(5L)) {
                    this.f42896b = jElapsedRealtime;
                    C0175j c0175j = f42894c;
                    if (Log.isLoggable(c0175j.f505b, 5)) {
                        Log.w("StreamingFormatChecker", c0175j.m408a("ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit."));
                    }
                }
            }
        }
    }
}
