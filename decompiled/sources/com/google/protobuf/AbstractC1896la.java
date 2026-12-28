package com.google.protobuf;

import com.samsung.android.sdk.cover.ScoverState;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.la */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1896la {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f7804a;

    /* JADX INFO: renamed from: b */
    public static final Class f7805b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1884ka f7806c;

    /* JADX INFO: renamed from: d */
    public static final boolean f7807d;

    /* JADX INFO: renamed from: e */
    public static final boolean f7808e;

    /* JADX INFO: renamed from: f */
    public static final long f7809f;

    /* JADX INFO: renamed from: g */
    public static final long f7810g;

    /* JADX INFO: renamed from: h */
    public static final boolean f7811h;

    static {
        Unsafe unsafeM4294j = m4294j();
        f7804a = unsafeM4294j;
        f7805b = AbstractC1837h.f7598a;
        boolean zM4290f = m4290f(Long.TYPE);
        boolean zM4290f2 = m4290f(Integer.TYPE);
        AbstractC1884ka c1872ja = null;
        if (unsafeM4294j != null) {
            if (!AbstractC1837h.m4065a()) {
                c1872ja = new C1872ja(unsafeM4294j);
            } else if (zM4290f) {
                c1872ja = new C1860ia(unsafeM4294j, 1);
            } else if (zM4290f2) {
                c1872ja = new C1860ia(unsafeM4294j, 0);
            }
        }
        f7806c = c1872ja;
        f7807d = c1872ja == null ? false : c1872ja.mo4153u();
        f7808e = c1872ja == null ? false : c1872ja.mo4175t();
        f7809f = m4287c(byte[].class);
        m4287c(boolean[].class);
        m4288d(boolean[].class);
        m4287c(int[].class);
        m4288d(int[].class);
        m4287c(long[].class);
        m4288d(long[].class);
        m4287c(float[].class);
        m4288d(float[].class);
        m4287c(double[].class);
        m4288d(double[].class);
        m4287c(Object[].class);
        m4288d(Object[].class);
        Field fieldM4289e = m4289e();
        f7810g = (fieldM4289e == null || c1872ja == null) ? -1L : c1872ja.m4236l(fieldM4289e);
        f7811h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m4285a(Throwable th2) {
        Logger.getLogger(AbstractC1896la.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static Object m4286b(Class cls) {
        try {
            return f7804a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m4287c(Class cls) {
        if (f7808e) {
            return f7806c.m4231a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static void m4288d(Class cls) {
        if (f7808e) {
            f7806c.m4232b(cls);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Field m4289e() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC1837h.m4065a()) {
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

    /* JADX INFO: renamed from: f */
    public static boolean m4290f(Class cls) {
        if (!AbstractC1837h.m4065a()) {
            return false;
        }
        try {
            Class cls2 = f7805b;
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

    /* JADX INFO: renamed from: g */
    public static byte m4291g(long j11, byte[] bArr) {
        return f7806c.mo4146f(f7809f + j11, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static byte m4292h(long j11, Object obj) {
        return (byte) ((f7806c.m4233i((-4) & j11, obj) >>> ((int) (((~j11) & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: i */
    public static byte m4293i(long j11, Object obj) {
        return (byte) ((f7806c.m4233i((-4) & j11, obj) >>> ((int) ((j11 & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: j */
    public static Unsafe m4294j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C1848ha());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m4295k(byte[] bArr, long j11, byte b9) {
        f7806c.mo4150n(bArr, f7809f + j11, b9);
    }

    /* JADX INFO: renamed from: l */
    public static void m4296l(Object obj, long j11, byte b9) {
        long j12 = (-4) & j11;
        int iM4233i = f7806c.m4233i(j12, obj);
        int i11 = ((~((int) j11)) & 3) << 3;
        m4298n(obj, j12, ((255 & b9) << i11) | (iM4233i & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: m */
    public static void m4297m(Object obj, long j11, byte b9) {
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m4298n(obj, j12, ((255 & b9) << i11) | (f7806c.m4233i(j12, obj) & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: n */
    public static void m4298n(Object obj, long j11, int i11) {
        f7806c.m4237q(obj, j11, i11);
    }

    /* JADX INFO: renamed from: o */
    public static void m4299o(Object obj, long j11, long j12) {
        f7806c.m4238r(obj, j11, j12);
    }

    /* JADX INFO: renamed from: p */
    public static void m4300p(long j11, Object obj, Object obj2) {
        f7806c.m4239s(j11, obj, obj2);
    }
}
