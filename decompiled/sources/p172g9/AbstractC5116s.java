package p172g9;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.samsung.android.ocr.AbstractC2834b;

/* JADX INFO: renamed from: g9.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5116s {

    /* JADX INFO: renamed from: a */
    public static final Object f24035a = new Object();

    /* JADX INFO: renamed from: b */
    public static boolean f24036b;

    /* JADX INFO: renamed from: c */
    public static int f24037c;

    /* JADX INFO: renamed from: a */
    public static void m12591a(String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12592b(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            throw new IllegalStateException(AbstractC2834b.m8494k("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper", "."));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m12593c(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m12594d(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m12595e(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m12596f(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m12597g(String str, boolean z9) {
        if (!z9) {
            throw new IllegalStateException(str);
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m12598h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
