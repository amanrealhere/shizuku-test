package com.sec.spac.shaded.google.protobuf;

import java.lang.reflect.Field;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.d2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3441d2 extends AbstractC3445e2 {
    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: c */
    public final boolean mo10452c(long j11, Object obj) {
        return this.f19194a.getBoolean(obj, j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: d */
    public final double mo10453d(long j11, Object obj) {
        return this.f19194a.getDouble(obj, j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: e */
    public final float mo10454e(long j11, Object obj) {
        return this.f19194a.getFloat(obj, j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: j */
    public final void mo10455j(Object obj, long j11, boolean z9) {
        this.f19194a.putBoolean(obj, j11, z9);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: k */
    public final void mo10456k(Object obj, long j11, double d11) {
        this.f19194a.putDouble(obj, j11, d11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: l */
    public final void mo10457l(Object obj, long j11, float f11) {
        this.f19194a.putFloat(obj, j11, f11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: p */
    public final boolean mo10461p() {
        if (!super.mo10461p()) {
            return false;
        }
        try {
            Class<?> cls = this.f19194a.getClass();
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
            AbstractC3449f2.m10532a(th2);
            return false;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3445e2
    /* JADX INFO: renamed from: q */
    public final boolean mo10458q() {
        Unsafe unsafe = this.f19194a;
        if (unsafe != null) {
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getLong", Object.class, cls2);
                if (AbstractC3449f2.m10540i() != null) {
                    try {
                        Class<?> cls3 = this.f19194a.getClass();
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
                        AbstractC3449f2.m10532a(th2);
                        return false;
                    }
                }
            } catch (Throwable th3) {
                AbstractC3449f2.m10532a(th3);
            }
        }
        return false;
    }
}
