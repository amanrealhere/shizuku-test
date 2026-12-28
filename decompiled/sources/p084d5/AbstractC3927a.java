package p084d5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import co.AbstractC1708a;
import com.samsung.android.ocr.AbstractC2834b;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;
import p609zb.InterfaceC13079f;

/* JADX INFO: renamed from: d5.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3927a {

    /* JADX INFO: renamed from: a */
    public static final Object f20516a = new Object();

    /* JADX INFO: renamed from: a */
    public static String m11350a(String str, Throwable th2) {
        String strReplace;
        if (th2 != null) {
            synchronized (f20516a) {
                Throwable cause = th2;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
        } else {
            strReplace = null;
        }
        if (TextUtils.isEmpty(strReplace)) {
            return str;
        }
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, "\n  ");
        sbM8500q.append(strReplace.replace("\n", "\n  "));
        sbM8500q.append('\n');
        return sbM8500q.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m11351b(String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m11352c(boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m11353d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m11354e(boolean z9) {
        if (!z9) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m11355f(String str, String str2) {
        synchronized (f20516a) {
            Log.e(str, m11350a(str2, null));
        }
    }

    /* JADX INFO: renamed from: g */
    public static C0231q m11356g(InterfaceC13079f interfaceC13079f, List list) {
        C0216b c0216b = AbstractC0220f.f671b;
        AbstractC1708a.m3538b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i11 = 0;
        int i12 = 0;
        while (i11 < list.size()) {
            Bundle bundle = (Bundle) list.get(i11);
            bundle.getClass();
            Object objApply = interfaceC13079f.apply(bundle);
            objApply.getClass();
            int i13 = i12 + 1;
            int iM512d = C0218d.m512d(objArrCopyOf.length, i13);
            if (iM512d > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
            }
            objArrCopyOf[i12] = objApply;
            i11++;
            i12 = i13;
        }
        return AbstractC0220f.m520q(i12, objArrCopyOf);
    }

    /* JADX INFO: renamed from: h */
    public static void m11357h(Exception exc, String str, String str2) {
        synchronized (f20516a) {
            Log.w(str, m11350a(str2, exc));
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m11358i(String str, String str2) {
        synchronized (f20516a) {
            Log.w(str, m11350a(str2, null));
        }
    }
}
