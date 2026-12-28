package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0385o1 extends AbstractC0388p1 {
    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: c */
    public final boolean mo1150c(long j11, Object obj) {
        return this.f1706a.getBoolean(obj, j11);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: d */
    public final double mo1151d(long j11, Object obj) {
        return this.f1706a.getDouble(obj, j11);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: e */
    public final float mo1152e(long j11, Object obj) {
        return this.f1706a.getFloat(obj, j11);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: j */
    public final void mo1153j(Object obj, long j11, boolean z9) {
        this.f1706a.putBoolean(obj, j11, z9);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: k */
    public final void mo1154k(Object obj, long j11, byte b9) {
        this.f1706a.putByte(obj, j11, b9);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: l */
    public final void mo1155l(Object obj, long j11, double d11) {
        this.f1706a.putDouble(obj, j11, d11);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: m */
    public final void mo1156m(Object obj, long j11, float f11) {
        this.f1706a.putFloat(obj, j11, f11);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: q */
    public final boolean mo1161q() {
        if (!super.mo1161q()) {
            return false;
        }
        try {
            Class<?> cls = this.f1706a.getClass();
            Class cls2 = Long.TYPE;
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th2) {
            AbstractC0391q1.m1172a(th2);
            return false;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0388p1
    /* JADX INFO: renamed from: r */
    public final boolean mo1157r() {
        Unsafe unsafe = this.f1706a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC0391q1.m1178g() != null) {
                    try {
                        Class<?> cls3 = this.f1706a.getClass();
                        cls3.getMethod("getByte", cls2);
                        cls3.getMethod("putByte", cls2, Byte.TYPE);
                        cls3.getMethod("getInt", cls2);
                        cls3.getMethod("putInt", cls2, Integer.TYPE);
                        cls3.getMethod("getLong", cls2);
                        cls3.getMethod("putLong", cls2, cls2);
                        cls3.getMethod("copyMemory", cls2, cls2, cls2);
                        cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                        return true;
                    } catch (Throwable th2) {
                        AbstractC0391q1.m1172a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                AbstractC0391q1.m1172a(th3);
            }
        }
        return false;
    }
}
