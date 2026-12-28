package p028b5;

import android.os.Bundle;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1053w {

    /* JADX INFO: renamed from: f */
    public static final C1053w f4746f = new C1053w(new C1051v());

    /* JADX INFO: renamed from: g */
    public static final String f4747g;

    /* JADX INFO: renamed from: h */
    public static final String f4748h;

    /* JADX INFO: renamed from: i */
    public static final String f4749i;

    /* JADX INFO: renamed from: j */
    public static final String f4750j;

    /* JADX INFO: renamed from: k */
    public static final String f4751k;

    /* JADX INFO: renamed from: a */
    public final long f4752a;

    /* JADX INFO: renamed from: b */
    public final long f4753b;

    /* JADX INFO: renamed from: c */
    public final long f4754c;

    /* JADX INFO: renamed from: d */
    public final float f4755d;

    /* JADX INFO: renamed from: e */
    public final float f4756e;

    static {
        int i11 = AbstractC3933g.f20530a;
        f4747g = Integer.toString(0, 36);
        f4748h = Integer.toString(1, 36);
        f4749i = Integer.toString(2, 36);
        f4750j = Integer.toString(3, 36);
        f4751k = Integer.toString(4, 36);
    }

    public C1053w(C1051v c1051v) {
        long j11 = c1051v.f4710a;
        long j12 = c1051v.f4711b;
        long j13 = c1051v.f4712c;
        float f11 = c1051v.f4713d;
        float f12 = c1051v.f4714e;
        this.f4752a = j11;
        this.f4753b = j12;
        this.f4754c = j13;
        this.f4755d = f11;
        this.f4756e = f12;
    }

    /* JADX INFO: renamed from: a */
    public static C1053w m2599a(Bundle bundle) {
        C1051v c1051v = new C1051v();
        C1053w c1053w = f4746f;
        c1051v.f4710a = bundle.getLong(f4747g, c1053w.f4752a);
        c1051v.f4711b = bundle.getLong(f4748h, c1053w.f4753b);
        c1051v.f4712c = bundle.getLong(f4749i, c1053w.f4754c);
        c1051v.f4713d = bundle.getFloat(f4750j, c1053w.f4755d);
        c1051v.f4714e = bundle.getFloat(f4751k, c1053w.f4756e);
        return new C1053w(c1051v);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1053w)) {
            return false;
        }
        C1053w c1053w = (C1053w) obj;
        return this.f4752a == c1053w.f4752a && this.f4753b == c1053w.f4753b && this.f4754c == c1053w.f4754c && this.f4755d == c1053w.f4755d && this.f4756e == c1053w.f4756e;
    }

    public final int hashCode() {
        long j11 = this.f4752a;
        long j12 = this.f4753b;
        int i11 = ((((int) (j11 ^ (j11 >>> 32))) * 31) + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f4754c;
        int i12 = (i11 + ((int) ((j13 >>> 32) ^ j13))) * 31;
        float f11 = this.f4755d;
        int iFloatToIntBits = (i12 + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0)) * 31;
        float f12 = this.f4756e;
        return iFloatToIntBits + (f12 != 0.0f ? Float.floatToIntBits(f12) : 0);
    }
}
