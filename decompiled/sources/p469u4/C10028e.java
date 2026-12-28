package p469u4;

import p023b0.C0962f;
import p578y9.AbstractC12619s0;
import p600z.C12939g;

/* JADX INFO: renamed from: u4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C10028e {

    /* JADX INFO: renamed from: a */
    public final long f41037a;

    /* JADX INFO: renamed from: b */
    public final long f41038b;

    /* JADX INFO: renamed from: c */
    public final long f41039c;

    /* JADX INFO: renamed from: d */
    public final long f41040d;

    /* JADX INFO: renamed from: e */
    public final long f41041e;

    /* JADX INFO: renamed from: f */
    public final float f41042f;

    /* JADX INFO: renamed from: g */
    public final float f41043g;

    /* JADX INFO: renamed from: h */
    public final float f41044h;

    /* JADX INFO: renamed from: i */
    public long f41045i;

    public C10028e(long j11, long j12, long j13, C0962f c0962f) {
        this.f41037a = j11;
        this.f41038b = j12;
        this.f41039c = j13;
        long jM22150f = AbstractC12619s0.m22150f(j11, j12);
        long jM22150f2 = AbstractC12619s0.m22150f(j13, j12);
        float fM22147c = AbstractC12619s0.m22147c(jM22150f);
        float fM22147c2 = AbstractC12619s0.m22147c(jM22150f2);
        if (fM22147c <= 0.0f || fM22147c2 <= 0.0f) {
            this.f41040d = C12939g.m22436a(0.0f, 0.0f);
            this.f41041e = C12939g.m22436a(0.0f, 0.0f);
            this.f41042f = 0.0f;
            this.f41043g = 0.0f;
            this.f41044h = 0.0f;
        } else {
            long jM22145a = AbstractC12619s0.m22145a(jM22150f, fM22147c);
            this.f41040d = jM22145a;
            long jM22145a2 = AbstractC12619s0.m22145a(jM22150f2, fM22147c2);
            this.f41041e = jM22145a2;
            float f11 = c0962f.f4039a;
            this.f41042f = f11;
            this.f41043g = c0962f.f4040b;
            float fM22146b = AbstractC12619s0.m22146b(jM22145a, jM22145a2);
            float f12 = 1;
            float f13 = AbstractC10030g.f41050b;
            float fSqrt = (float) Math.sqrt(f12 - (fM22146b * fM22146b));
            this.f41044h = ((double) fSqrt) > 0.001d ? ((fM22146b + f12) * f11) / fSqrt : 0.0f;
        }
        this.f41045i = C12939g.m22436a(0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x009d  */
    /* JADX INFO: renamed from: b */
    public static C10024a m19301b(float f11, float f12, long j11, long j12, long j13, long j14, long j15, float f13) {
        C12939g c12939g;
        long jM22150f = AbstractC12619s0.m22150f(j12, j11);
        float fM22147c = AbstractC12619s0.m22147c(jM22150f);
        if (fM22147c <= 0.0f) {
            throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
        }
        long jM22145a = AbstractC12619s0.m22145a(jM22150f, fM22147c);
        long jM22151g = AbstractC12619s0.m22151g(j11, AbstractC12619s0.m22152h(AbstractC12619s0.m22152h(jM22145a, f11), 1 + f12));
        long jM22145a2 = AbstractC12619s0.m22145a(AbstractC12619s0.m22151g(j13, j14), 2.0f);
        long jM22436a = C12939g.m22436a(AbstractC10030g.m19305b(AbstractC12619s0.m22148d(j13), AbstractC12619s0.m22148d(jM22145a2), f12), AbstractC10030g.m19305b(AbstractC12619s0.m22149e(j13), AbstractC12619s0.m22149e(jM22145a2), f12));
        long jM22151g2 = AbstractC12619s0.m22151g(j15, AbstractC12619s0.m22152h(AbstractC10030g.m19304a(AbstractC12619s0.m22148d(jM22436a) - AbstractC12619s0.m22148d(j15), AbstractC12619s0.m22149e(jM22436a) - AbstractC12619s0.m22149e(j15)), f13));
        long jM22150f2 = AbstractC12619s0.m22150f(jM22151g2, j15);
        long jM22436a2 = C12939g.m22436a(-AbstractC12619s0.m22149e(jM22150f2), AbstractC12619s0.m22148d(jM22150f2));
        long jM22436a3 = C12939g.m22436a(-AbstractC12619s0.m22149e(jM22436a2), AbstractC12619s0.m22148d(jM22436a2));
        float fM22146b = AbstractC12619s0.m22146b(jM22145a, jM22436a3);
        if (Math.abs(fM22146b) < 1.0E-4f) {
            c12939g = null;
        } else {
            float fM22146b2 = AbstractC12619s0.m22146b(AbstractC12619s0.m22150f(jM22151g2, j12), jM22436a3);
            if (Math.abs(fM22146b) < Math.abs(fM22146b2) * 1.0E-4f) {
                c12939g = null;
            } else {
                c12939g = new C12939g(AbstractC12619s0.m22151g(j12, AbstractC12619s0.m22152h(jM22145a, fM22146b2 / fM22146b)));
            }
        }
        long j16 = c12939g != null ? c12939g.f47859a : j13;
        long jM22145a3 = AbstractC12619s0.m22145a(AbstractC12619s0.m22151g(jM22151g, AbstractC12619s0.m22152h(j16, 2.0f)), 3.0f);
        return new C10024a(new float[]{AbstractC12619s0.m22148d(jM22151g), AbstractC12619s0.m22149e(jM22151g), AbstractC12619s0.m22148d(jM22145a3), AbstractC12619s0.m22149e(jM22145a3), AbstractC12619s0.m22148d(j16), AbstractC12619s0.m22149e(j16), AbstractC12619s0.m22148d(jM22151g2), AbstractC12619s0.m22149e(jM22151g2)});
    }

    /* JADX INFO: renamed from: a */
    public final float m19302a(float f11) {
        float fM19303c = m19303c();
        float f12 = this.f41043g;
        if (f11 > fM19303c) {
            return f12;
        }
        float f13 = this.f41044h;
        if (f11 > f13) {
            return ((f11 - f13) * f12) / (m19303c() - f13);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m19303c() {
        return (1 + this.f41043g) * this.f41044h;
    }
}
