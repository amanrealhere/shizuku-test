package p606z6;

import android.util.Log;

/* JADX INFO: renamed from: z6.y */
/* JADX INFO: loaded from: classes.dex */
public final class C13066y {

    /* JADX INFO: renamed from: b */
    public static final Object f48230b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C13066y f48231c;

    /* JADX INFO: renamed from: a */
    public final int f48232a;

    public C13066y(int i11) {
        this.f48232a = i11;
    }

    /* JADX INFO: renamed from: e */
    public static C13066y m22547e() {
        C13066y c13066y;
        synchronized (f48230b) {
            try {
                if (f48231c == null) {
                    f48231c = new C13066y(3);
                }
                c13066y = f48231c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c13066y;
    }

    /* JADX INFO: renamed from: g */
    public static String m22548g(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        if (length >= 20) {
            sb2.append(str.substring(0, 20));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final void m22549a(String str, String str2) {
        if (this.f48232a <= 3) {
            Log.d(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m22550b(String str, String str2, Throwable th2) {
        if (this.f48232a <= 3) {
            Log.d(str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m22551c(String str, String str2) {
        if (this.f48232a <= 6) {
            Log.e(str, str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m22552d(String str, String str2, Throwable th2) {
        if (this.f48232a <= 6) {
            Log.e(str, str2, th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m22553f(String str, String str2) {
        if (this.f48232a <= 4) {
            Log.i(str, str2);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m22554h(String str, String str2) {
        if (this.f48232a <= 5) {
            Log.w(str, str2);
        }
    }
}
