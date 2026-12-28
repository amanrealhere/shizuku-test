package com.sec.spac.shaded.google.protobuf;

import com.samsung.android.sdk.cover.ScoverState;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.f2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3449f2 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f19201a;

    /* JADX INFO: renamed from: b */
    public static final Class f19202b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC3445e2 f19203c;

    /* JADX INFO: renamed from: d */
    public static final boolean f19204d;

    /* JADX INFO: renamed from: e */
    public static final boolean f19205e;

    static {
        Unsafe unsafeM10542k = m10542k();
        f19201a = unsafeM10542k;
        f19202b = AbstractC3434c.f19168a;
        boolean zM10541j = m10541j(Long.TYPE);
        boolean zM10541j2 = m10541j(Integer.TYPE);
        AbstractC3445e2 c3441d2 = null;
        if (unsafeM10542k != null) {
            if (!AbstractC3434c.m10446a()) {
                c3441d2 = new C3441d2(unsafeM10542k);
            } else if (zM10541j) {
                c3441d2 = new C3437c2(unsafeM10542k, 1);
            } else if (zM10541j2) {
                c3441d2 = new C3437c2(unsafeM10542k, 0);
            }
        }
        f19203c = c3441d2;
        if (c3441d2 != null) {
            c3441d2.mo10458q();
        }
        f19204d = c3441d2 == null ? false : c3441d2.mo10461p();
        m10538g(byte[].class);
        m10538g(boolean[].class);
        m10539h(boolean[].class);
        m10538g(int[].class);
        m10539h(int[].class);
        m10538g(long[].class);
        m10539h(long[].class);
        m10538g(float[].class);
        m10539h(float[].class);
        m10538g(double[].class);
        m10539h(double[].class);
        m10538g(Object[].class);
        m10539h(Object[].class);
        Field fieldM10540i = m10540i();
        if (fieldM10540i != null && c3441d2 != null) {
            c3441d2.m10520i(fieldM10540i);
        }
        f19205e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m10532a(Throwable th2) {
        Logger.getLogger(AbstractC3449f2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10533b(long j11, Object obj) {
        return ((byte) ((f19203c.m10517f((-4) & j11, obj) >>> ((int) (((~j11) & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10534c(long j11, Object obj) {
        return ((byte) ((f19203c.m10517f((-4) & j11, obj) >>> ((int) ((j11 & 3) << 3))) & ScoverState.TYPE_NFC_SMART_COVER)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static void m10535d(Object obj, long j11, boolean z9) {
        byte b9 = z9 ? (byte) 1 : (byte) 0;
        long j12 = (-4) & j11;
        int iM10517f = f19203c.m10517f(j12, obj);
        int i11 = ((~((int) j11)) & 3) << 3;
        m10543l(obj, j12, ((255 & b9) << i11) | (iM10517f & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: e */
    public static void m10536e(Object obj, long j11, boolean z9) {
        byte b9 = z9 ? (byte) 1 : (byte) 0;
        long j12 = (-4) & j11;
        int i11 = (((int) j11) & 3) << 3;
        m10543l(obj, j12, ((255 & b9) << i11) | (f19203c.m10517f(j12, obj) & (~(ScoverState.TYPE_NFC_SMART_COVER << i11))));
    }

    /* JADX INFO: renamed from: f */
    public static Object m10537f(Class cls) {
        try {
            return f19201a.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m10538g(Class cls) {
        if (f19204d) {
            return f19203c.m10515a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public static void m10539h(Class cls) {
        if (f19204d) {
            f19203c.m10516b(cls);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Field m10540i() {
        Field declaredField;
        Field declaredField2;
        if (AbstractC3434c.m10446a()) {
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

    /* JADX INFO: renamed from: j */
    public static boolean m10541j(Class cls) {
        if (!AbstractC3434c.m10446a()) {
            return false;
        }
        try {
            Class cls2 = f19202b;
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

    /* JADX INFO: renamed from: k */
    public static Unsafe m10542k() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C3433b2());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(AbstractC3449f2.class.getName()).log(Level.WARNING, "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m10543l(Object obj, long j11, int i11) {
        f19203c.m10521m(obj, j11, i11);
    }

    /* JADX INFO: renamed from: m */
    public static void m10544m(Object obj, long j11, long j12) {
        f19203c.m10522n(obj, j11, j12);
    }

    /* JADX INFO: renamed from: n */
    public static void m10545n(long j11, Object obj, Object obj2) {
        f19203c.m10523o(j11, obj, obj2);
    }
}
