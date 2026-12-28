package p252jy;

import java.util.concurrent.TimeUnit;
import p203hy.AbstractC5516a;
import p203hy.AbstractC5534s;

/* JADX INFO: renamed from: jy.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6243l {

    /* JADX INFO: renamed from: a */
    public static final String f27676a;

    /* JADX INFO: renamed from: b */
    public static final long f27677b;

    /* JADX INFO: renamed from: c */
    public static final int f27678c;

    /* JADX INFO: renamed from: d */
    public static final int f27679d;

    /* JADX INFO: renamed from: e */
    public static final long f27680e;

    /* JADX INFO: renamed from: f */
    public static final C6239h f27681f;

    static {
        String property;
        int i11 = AbstractC5534s.f25398a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f27676a = property;
        f27677b = AbstractC5516a.m13051i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i12 = AbstractC5534s.f25398a;
        if (i12 < 2) {
            i12 = 2;
        }
        f27678c = AbstractC5516a.m13052j(i12, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f27679d = AbstractC5516a.m13052j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f27680e = TimeUnit.SECONDS.toNanos(AbstractC5516a.m13051i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f27681f = C6239h.f27671a;
    }
}
