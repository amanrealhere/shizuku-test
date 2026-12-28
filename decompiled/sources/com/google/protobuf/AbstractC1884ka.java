package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.ka */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1884ka {

    /* JADX INFO: renamed from: a */
    public final Unsafe f7750a;

    public AbstractC1884ka(Unsafe unsafe) {
        this.f7750a = unsafe;
    }

    /* JADX INFO: renamed from: a */
    public final int m4231a(Class cls) {
        return this.f7750a.arrayBaseOffset(cls);
    }

    /* JADX INFO: renamed from: b */
    public final int m4232b(Class cls) {
        return this.f7750a.arrayIndexScale(cls);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo4143c(long j11, byte[] bArr, long j12, long j13);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo4144d(long j11, Object obj);

    /* JADX INFO: renamed from: e */
    public abstract byte mo4145e(long j11);

    /* JADX INFO: renamed from: f */
    public abstract byte mo4146f(long j11, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract double mo4147g(long j11, Object obj);

    /* JADX INFO: renamed from: h */
    public abstract float mo4148h(long j11, Object obj);

    /* JADX INFO: renamed from: i */
    public final int m4233i(long j11, Object obj) {
        return this.f7750a.getInt(obj, j11);
    }

    /* JADX INFO: renamed from: j */
    public final long m4234j(long j11, Object obj) {
        return this.f7750a.getLong(obj, j11);
    }

    /* JADX INFO: renamed from: k */
    public final Object m4235k(long j11, Object obj) {
        return this.f7750a.getObject(obj, j11);
    }

    /* JADX INFO: renamed from: l */
    public final long m4236l(Field field) {
        return this.f7750a.objectFieldOffset(field);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo4149m(Object obj, long j11, boolean z9);

    /* JADX INFO: renamed from: n */
    public abstract void mo4150n(Object obj, long j11, byte b9);

    /* JADX INFO: renamed from: o */
    public abstract void mo4151o(Object obj, long j11, double d11);

    /* JADX INFO: renamed from: p */
    public abstract void mo4152p(Object obj, long j11, float f11);

    /* JADX INFO: renamed from: q */
    public final void m4237q(Object obj, long j11, int i11) {
        this.f7750a.putInt(obj, j11, i11);
    }

    /* JADX INFO: renamed from: r */
    public final void m4238r(Object obj, long j11, long j12) {
        this.f7750a.putLong(obj, j11, j12);
    }

    /* JADX INFO: renamed from: s */
    public final void m4239s(long j11, Object obj, Object obj2) {
        this.f7750a.putObject(obj, j11, obj2);
    }

    /* JADX INFO: renamed from: t */
    public boolean mo4175t() {
        Unsafe unsafe = this.f7750a;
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
            AbstractC1896la.m4285a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract boolean mo4153u();
}
