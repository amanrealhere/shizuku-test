package p474u9;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC6405j;
import p410qz.C8783q;
import p453t3.EnumC9711a;
import p476uc.C10368c;
import p522w9.C11158l0;
import p522w9.EnumC11196n0;
import p545x9.C11653a;
import p578y9.C12314b0;
import p578y9.EnumC12350d0;
import t00.C9699a;
import v30.C10663d;
import v30.C10664e;

/* JADX INFO: renamed from: u9.l0 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10177l0 {
    /* JADX INFO: renamed from: A */
    public static void m19433A(int i11, String str, String str2, HashMap map) {
        map.put(str2, new C10664e(i11, str));
    }

    /* JADX INFO: renamed from: B */
    public static int m19434B(int i11, int i12, int i13, int i14) {
        return (i11 * i12) + i13 + i14;
    }

    /* JADX INFO: renamed from: a */
    public static int m19435a(int i11, int i12, int i13, int i14) {
        return ((i11 - i12) / i13) + i14;
    }

    /* JADX INFO: renamed from: b */
    public static Rect m19436b(RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return rect;
    }

    /* JADX INFO: renamed from: c */
    public static Object m19437c(ValueAnimator valueAnimator, String str, String str2) {
        AbstractC6405j.m14278f(valueAnimator, str);
        Object animatedValue = valueAnimator.getAnimatedValue();
        AbstractC6405j.m14276d(animatedValue, str2);
        return animatedValue;
    }

    /* JADX INFO: renamed from: d */
    public static String m19438d(long j11, String str, String str2) {
        return str + j11 + str2;
    }

    /* JADX INFO: renamed from: e */
    public static String m19439e(Context context, int i11, String str) {
        String string = context.getResources().getString(i11);
        AbstractC6405j.m14277e(string, str);
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static String m19440f(Exception exc, String str) {
        return str + exc;
    }

    /* JADX INFO: renamed from: g */
    public static String m19441g(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: h */
    public static String m19442h(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: i */
    public static String m19443i(String str, String str2, String str3, String str4, String str5) {
        Pattern patternCompile = Pattern.compile(str);
        AbstractC6405j.m14277e(patternCompile, str2);
        String strReplaceAll = patternCompile.matcher(str3).replaceAll(str4);
        AbstractC6405j.m14277e(strReplaceAll, str5);
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: j */
    public static StringBuilder m19444j(int i11, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i11);
        sb2.append(str2);
        return sb2;
    }

    /* JADX INFO: renamed from: k */
    public static StringBuilder m19445k(String str, String str2, String str3, long j11) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(j11);
        return sb2;
    }

    /* JADX INFO: renamed from: l */
    public static StringBuilder m19446l(EnumC9711a enumC9711a, StringBuilder sb2, String str, String str2) {
        sb2.append(enumC9711a.m18994b());
        sb2.append(str);
        return new StringBuilder(str2);
    }

    /* JADX INFO: renamed from: m */
    public static StringBuilder m19447m(EnumC9711a enumC9711a, StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(enumC9711a.m18994b());
        sb2.append(str);
        StringBuilder sb3 = new StringBuilder(str2);
        sb3.append(str3);
        return sb3;
    }

    /* JADX INFO: renamed from: n */
    public static HashMap m19448n(Class cls, C11158l0 c11158l0) {
        HashMap map = new HashMap();
        map.put(cls, c11158l0);
        return map;
    }

    /* JADX INFO: renamed from: o */
    public static HashMap m19449o(Class cls, C11653a c11653a) {
        HashMap map = new HashMap();
        map.put(cls, c11653a);
        return map;
    }

    /* JADX INFO: renamed from: p */
    public static HashMap m19450p(Class cls, C12314b0 c12314b0) {
        HashMap map = new HashMap();
        map.put(cls, c12314b0);
        return map;
    }

    /* JADX INFO: renamed from: q */
    public static C8783q m19451q(String str) {
        return new C8783q(str).m18020G();
    }

    /* JADX INFO: renamed from: r */
    public static C10368c m19452r(int i11, EnumC11196n0 enumC11196n0, C9699a c9699a) {
        c9699a.m18984L0(new C11158l0(i11, enumC11196n0));
        return c9699a.m18989y0();
    }

    /* JADX INFO: renamed from: s */
    public static C10368c m19453s(int i11, EnumC12350d0 enumC12350d0, C9699a c9699a) {
        c9699a.m18984L0(new C12314b0(i11, enumC12350d0));
        return c9699a.m18989y0();
    }

    /* JADX INFO: renamed from: t */
    public static void m19454t(int i11, String str, String str2) {
        Log.d(str2, str + i11);
    }

    /* JADX INFO: renamed from: u */
    public static void m19455u(int i11, String str, String str2, HashMap map) {
        map.put(str2, new C10663d(i11, str));
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m19456v(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            throw new IllegalArgumentException();
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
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

    /* JADX INFO: renamed from: w */
    public static void m19457w(String str, String str2, Throwable th2) {
        Log.e(str2, str + th2);
    }

    /* JADX INFO: renamed from: x */
    public static void m19458x(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
    }

    /* JADX INFO: renamed from: y */
    public static void m19459y(HashMap map) {
        Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: z */
    public static int m19460z(int i11, int i12, int i13, int i14) {
        return i11 + i12 + i13 + i14;
    }
}
