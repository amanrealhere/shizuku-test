package androidx.datastore.preferences.protobuf;

import com.samsung.android.sdk.cover.ScoverState;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0391q1 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f1711a;

    /* JADX INFO: renamed from: b */
    public static final Class f1712b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC0388p1 f1713c;

    /* JADX INFO: renamed from: d */
    public static final boolean f1714d;

    /* JADX INFO: renamed from: e */
    public static final boolean f1715e;

    /* JADX INFO: renamed from: f */
    public static final long f1716f;

    /* JADX INFO: renamed from: g */
    public static final boolean f1717g;

    static {
        Unsafe unsafeM1180i = m1180i();
        f1711a = unsafeM1180i;
        f1712b = AbstractC0347c.f1618a;
        boolean zM1179h = m1179h(Long.TYPE);
        boolean zM1179h2 = m1179h(Integer.TYPE);
        AbstractC0388p1 c0385o1 = null;
        if (unsafeM1180i != null) {
            if (!AbstractC0347c.m901a()) {
                c0385o1 = new C0385o1(unsafeM1180i);
            } else if (zM1179h) {
                c0385o1 = new C0382n1(unsafeM1180i, 1);
            } else if (zM1179h2) {
                c0385o1 = new C0382n1(unsafeM1180i, 0);
            }
        }
        f1713c = c0385o1;
        f1714d = c0385o1 == null ? false : c0385o1.mo1157r();
        f1715e = c0385o1 == null ? false : c0385o1.mo1161q();
        f1716f = m1176e(byte[].class);
        m1176e(boolean[].class);
        m1177f(boolean[].class);
        m1176e(int[].class);
        m1177f(int[].class);
        m1176e(long[].class);
        m1177f(long[].class);
        m1176e(float[].class);
        m1177f(float[].class);
        m1176e(double[].class);
        m1177f(double[].class);
        m1176e(Object[].class);
        m1177f(Object[].class);
        Field fieldM1178g = m1178g();
        if (fieldM1178g != null && c0385o1 != null) {
            c0385o1.m1168i(fieldM1178g);
        }
        f1717g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m1172a(Throwable th2) {
        Logger.getLogger(AbstractC0391q1.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m1173b(long j11, Object obj) {
        return ((byte) ((f1713c.m1165f((-4) & j11, obj) >>> ((int) (((~j11) & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1174c(long j11, Object obj) {
        return ((byte) ((f1713c.m1165f((-4) & j11, obj) >>> ((int) ((j11 & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static Object m1175d(Class cls) {
        try {
            return f1711a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m1176e(Class cls) {
        if (f1715e) {
            return f1713c.m1163a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m1177f(Class cls) {
        if (f1715e) {
            f1713c.m1164b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m1178g() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC0347c.m901a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m1179h(Class cls) {
        if (!AbstractC0347c.m901a()) {
            return false;
        }
        try {
            Class cls2 = f1712b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static Unsafe m1180i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C0379m1());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m1181j(byte[] bArr, long j11, byte b9) {
        f1713c.mo1154k(bArr, f1716f + j11, b9);
    }

    /* JADX INFO: renamed from: k */
    public static void m1182k(Object obj, long j11, byte b9) {
        long j12 = (-4) & j11;
        int iM1165f = f1713c.m1165f(j12, obj);
        int i11 = ((~((int) j11)) & 3) << 3;
        m1184m(obj, j12, ((255 & b9) << i11) | (iM1165f & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: l */
    public static void m1183l(Object obj, long j11, byte b9) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m1184m(obj, j12, ((255 & b9) << i11) | (f1713c.m1165f(j12, obj) & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: m */
    public static void m1184m(Object obj, long j11, int i11) {
        f1713c.m1169n(obj, j11, i11);
    }

    /* JADX INFO: renamed from: n */
    public static void m1185n(Object obj, long j11, long j12) {
        f1713c.m1170o(obj, j11, j12);
    }

    /* JADX INFO: renamed from: o */
    public static void m1186o(long j11, Object obj, Object obj2) {
        f1713c.m1171p(j11, obj, obj2);
    }
}
