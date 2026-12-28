package p004a3;

import android.util.Log;
import androidx.fragment.app.Fragment;
import bw.C1218h;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import p042c2.C1432h;
import p410qz.C8783q;
import p450t0.C9663o;

/* JADX INFO: renamed from: a3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0073a {
    /* JADX INFO: renamed from: A */
    public static void m145A(String str, String str2, String str3) {
        Log.d(str3, str + str2);
    }

    /* JADX INFO: renamed from: B */
    public static void m146B(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    /* JADX INFO: renamed from: C */
    public static void m147C(HashSet hashSet, C8783q c8783q, C8783q c8783q2, C8783q c8783q3, C8783q c8783q4) {
        hashSet.add(c8783q);
        hashSet.add(c8783q2);
        hashSet.add(c8783q3);
        hashSet.add(c8783q4);
    }

    /* JADX INFO: renamed from: D */
    public static void m148D(String str, String str2, String str3) {
        com.samsung.android.app.smartcapture.baseutil.log.Log.m6504d(str3, str + str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m149a(float f11, int i11, int i12) {
        return (Float.hashCode(f11) + i11) * i12;
    }

    /* JADX INFO: renamed from: b */
    public static int m150b(int i11, int i12, int i13, int i14) {
        return ((i11 / i12) * i13) + i14;
    }

    /* JADX INFO: renamed from: c */
    public static int m151c(int i11, int i12, boolean z9) {
        return (Boolean.hashCode(z9) + i11) * i12;
    }

    /* JADX INFO: renamed from: d */
    public static int m152d(int i11, int i12, byte[] bArr) {
        return (Arrays.hashCode(bArr) + i11) * i12;
    }

    /* JADX INFO: renamed from: e */
    public static int m153e(int i11, long j11, int i12) {
        return (Long.hashCode(j11) + i11) * i12;
    }

    /* JADX INFO: renamed from: f */
    public static ClassCastException m154f(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: g */
    public static String m155g(char c11, String str, String str2) {
        return str + str2 + c11;
    }

    /* JADX INFO: renamed from: h */
    public static String m156h(int i11, int i12, String str, StringBuilder sb2) {
        sb2.append(i11);
        sb2.append(str);
        sb2.append(i12);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m157i(long j11, String str, StringBuilder sb2) {
        sb2.append(j11);
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public static String m158j(Object obj, String str) {
        return str + obj;
    }

    /* JADX INFO: renamed from: k */
    public static String m159k(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    /* JADX INFO: renamed from: l */
    public static String m160l(String str, C1218h c1218h, String str2) {
        return str + c1218h + str2;
    }

    /* JADX INFO: renamed from: m */
    public static String m161m(String str, Class cls, String str2) {
        return str + cls + str2;
    }

    /* JADX INFO: renamed from: n */
    public static String m162n(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* JADX INFO: renamed from: o */
    public static String m163o(String str, Throwable th2) {
        return str + th2;
    }

    /* JADX INFO: renamed from: p */
    public static String m164p(String str, boolean z9) {
        return str + z9;
    }

    /* JADX INFO: renamed from: q */
    public static String m165q(StringBuilder sb2, float f11, char c11) {
        sb2.append(f11);
        sb2.append(c11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: r */
    public static String m166r(StringBuilder sb2, int i11, char c11) {
        sb2.append(i11);
        sb2.append(c11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: s */
    public static String m167s(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: t */
    public static String m168t(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public static StringBuilder m169u(long j11, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(j11);
        sb2.append(str2);
        return sb2;
    }

    /* JADX INFO: renamed from: v */
    public static StringBuilder m170v(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    /* JADX INFO: renamed from: w */
    public static StringBuilder m171w(String str, int i11, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(i11);
        sb2.append(str4);
        return sb2;
    }

    /* JADX INFO: renamed from: x */
    public static StringBuilder m172x(String str, String str2, String str3, float f11, float f12) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(f11);
        sb2.append(str2);
        sb2.append(f12);
        sb2.append(str3);
        return sb2;
    }

    /* JADX INFO: renamed from: y */
    public static void m173y(int i11, C9663o c9663o, int i12, C1432h c1432h) {
        c9663o.m18852Z(Integer.valueOf(i11));
        c9663o.m18855b(Integer.valueOf(i12), c1432h);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m174z(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z9 = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z9) {
                    executorService.shutdownNow();
                    z9 = true;
                }
            }
        }
        if (z9) {
            Thread.currentThread().interrupt();
        }
    }
}
