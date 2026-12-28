package com.sec.spac.shaded.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.e2 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3445e2 {

    /* JADX INFO: renamed from: a */
    public final Unsafe f19194a;

    public AbstractC3445e2(Unsafe unsafe) {
        this.f19194a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m10515a(Class cls) {
        return this.f19194a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m10516b(Class cls) {
        return this.f19194a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo10452c(long j11, Object obj);

    /* JADX INFO: renamed from: d */
    public abstract double mo10453d(long j11, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract float mo10454e(long j11, Object obj);

    /* JADX INFO: renamed from: f */
    public final int m10517f(long j11, Object obj) {
        return this.f19194a.getInt(obj, j11);
    }

    /* JADX INFO: renamed from: g */
    public final long m10518g(long j11, Object obj) {
        return this.f19194a.getLong(obj, j11);
    }

    /* JADX INFO: renamed from: h */
    public final Object m10519h(long j11, Object obj) {
        return this.f19194a.getObject(obj, j11);
    }

    /* JADX INFO: renamed from: i */
    public final long m10520i(Field field) {
        return this.f19194a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo10455j(Object obj, long j11, boolean z9);

    /* JADX INFO: renamed from: k */
    public abstract void mo10456k(Object obj, long j11, double d11);

    /* JADX INFO: renamed from: l */
    public abstract void mo10457l(Object obj, long j11, float f11);

    /* JADX INFO: renamed from: m */
    public final void m10521m(Object obj, long j11, int i11) {
        this.f19194a.putInt(obj, j11, i11);
    }

    /* JADX INFO: renamed from: n */
    public final void m10522n(Object obj, long j11, long j12) {
        this.f19194a.putLong(obj, j11, j12);
    }

    /* JADX INFO: renamed from: o */
    public final void m10523o(long j11, Object obj, Object obj2) {
        this.f19194a.putObject(obj, j11, obj2);
    }

    /* JADX INFO: renamed from: p */
    public boolean mo10461p() {
        Unsafe unsafe = this.f19194a;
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
            AbstractC3449f2.m10532a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public abstract boolean mo10458q();
}
