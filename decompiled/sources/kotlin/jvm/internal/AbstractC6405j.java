package kotlin.jvm.internal;

import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Arrays;
import p083d4.C3905q0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: kotlin.jvm.internal.j */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6405j {
    /* JADX INFO: renamed from: a */
    public static boolean m14273a(Float f11, float f12) {
        return f11 != null && f11.floatValue() == f12;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m14274b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static void m14275c(Object obj) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        m14282j(nullPointerException, AbstractC6405j.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: d */
    public static void m14276d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str);
        m14282j(nullPointerException, AbstractC6405j.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: e */
    public static void m14277e(Object obj, String str) {
        if (obj != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        m14282j(nullPointerException, AbstractC6405j.class.getName());
        throw nullPointerException;
    }

    /* JADX INFO: renamed from: f */
    public static void m14278f(Object obj, String str) {
        if (obj == null) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC6405j.class.getName();
            int i11 = 0;
            while (!stackTrace[i11].getClassName().equals(name)) {
                i11++;
            }
            while (stackTrace[i11].getClassName().equals(name)) {
                i11++;
            }
            StackTraceElement stackTraceElement = stackTrace[i11];
            StringBuilder sbM17555p = AbstractC8471a.m17555p("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            sbM17555p.append(str);
            NullPointerException nullPointerException = new NullPointerException(sbM17555p.toString());
            m14282j(nullPointerException, AbstractC6405j.class.getName());
            throw nullPointerException;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m14279g(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i11 == i12 ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    public static final C3905q0 m14280h(Object[] array) {
        m14278f(array, "array");
        return new C3905q0(array);
    }

    /* JADX INFO: renamed from: i */
    public static void m14281i() {
        throw new UnsupportedOperationException("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: j */
    public static void m14282j(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            if (str.equals(stackTrace[i12].getClassName())) {
                i11 = i12;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i11 + 1, length));
    }

    /* JADX INFO: renamed from: k */
    public static void m14283k(String str) {
        C0436e0 c0436e0 = new C0436e0(AbstractC2834b.m8493j("lateinit property ", str, " has not been initialized"), 8);
        m14282j(c0436e0, AbstractC6405j.class.getName());
        throw c0436e0;
    }
}
