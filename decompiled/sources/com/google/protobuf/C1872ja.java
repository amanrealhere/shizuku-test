package com.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.ja */
/* JADX INFO: loaded from: classes.dex */
public final class C1872ja extends AbstractC1884ka {
    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: c */
    public final void mo4143c(long j11, byte[] bArr, long j12, long j13) {
        this.f7750a.copyMemory((Object) null, j11, bArr, AbstractC1896la.f7809f + j12, j13);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: d */
    public final boolean mo4144d(long j11, Object obj) {
        return this.f7750a.getBoolean(obj, j11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: e */
    public final byte mo4145e(long j11) {
        return this.f7750a.getByte(j11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: f */
    public final byte mo4146f(long j11, Object obj) {
        return this.f7750a.getByte(obj, j11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: g */
    public final double mo4147g(long j11, Object obj) {
        return this.f7750a.getDouble(obj, j11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: h */
    public final float mo4148h(long j11, Object obj) {
        return this.f7750a.getFloat(obj, j11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: m */
    public final void mo4149m(Object obj, long j11, boolean z9) {
        this.f7750a.putBoolean(obj, j11, z9);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: n */
    public final void mo4150n(Object obj, long j11, byte b9) {
        this.f7750a.putByte(obj, j11, b9);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: o */
    public final void mo4151o(Object obj, long j11, double d11) {
        this.f7750a.putDouble(obj, j11, d11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: p */
    public final void mo4152p(Object obj, long j11, float f11) {
        this.f7750a.putFloat(obj, j11, f11);
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: t */
    public final boolean mo4175t() {
        if (!super.mo4175t()) {
            return false;
        }
        try {
            Class<?> cls = this.f7750a.getClass();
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
            AbstractC1896la.m4285a(th2);
            return false;
        }
    }

    @Override // com.google.protobuf.AbstractC1884ka
    /* JADX INFO: renamed from: u */
    public final boolean mo4153u() {
        Unsafe unsafe = this.f7750a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC1896la.m4289e() != null) {
                    try {
                        Class<?> cls3 = this.f7750a.getClass();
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
                        AbstractC1896la.m4285a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                AbstractC1896la.m4285a(th3);
            }
        }
        return false;
    }
}
