package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0388p1 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f1706a;

    public AbstractC0388p1(Unsafe unsafe) {
        this.f1706a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m1163a(Class cls) {
        return this.f1706a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m1164b(Class cls) {
        return this.f1706a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1150c(long j11, Object obj);

    /* JADX INFO: renamed from: d */
    public abstract double mo1151d(long j11, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract float mo1152e(long j11, Object obj);

    /* JADX INFO: renamed from: f */
    public final int m1165f(long j11, Object obj) {
        return this.f1706a.getInt(obj, j11);
    }

    /* JADX INFO: renamed from: g */
    public final long m1166g(long j11, Object obj) {
        return this.f1706a.getLong(obj, j11);
    }

    /* JADX INFO: renamed from: h */
    public final Object m1167h(long j11, Object obj) {
        return this.f1706a.getObject(obj, j11);
    }

    /* JADX INFO: renamed from: i */
    public final long m1168i(Field field) {
        return this.f1706a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo1153j(Object obj, long j11, boolean z9);

    /* JADX INFO: renamed from: k */
    public abstract void mo1154k(Object obj, long j11, byte b9);

    /* JADX INFO: renamed from: l */
    public abstract void mo1155l(Object obj, long j11, double d11);

    /* JADX INFO: renamed from: m */
    public abstract void mo1156m(Object obj, long j11, float f11);

    /* JADX INFO: renamed from: n */
    public final void m1169n(Object obj, long j11, int i11) {
        this.f1706a.putInt(obj, j11, i11);
    }

    /* JADX INFO: renamed from: o */
    public final void m1170o(Object obj, long j11, long j12) {
        this.f1706a.putLong(obj, j11, j12);
    }

    /* JADX INFO: renamed from: p */
    public final void m1171p(long j11, Object obj, Object obj2) {
        this.f1706a.putObject(obj, j11, obj2);
    }

    /* JADX INFO: renamed from: q */
    public boolean mo1161q() {
        Unsafe unsafe = this.f1706a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th2) {
            AbstractC0391q1.m1172a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: r */
    public abstract boolean mo1157r();
}
