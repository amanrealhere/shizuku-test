package p315n4;

import p023b0.C0962f;

/* JADX INFO: renamed from: n4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7476g {

    /* JADX INFO: renamed from: a */
    public double f31280a;

    /* JADX INFO: renamed from: b */
    public double f31281b;

    /* JADX INFO: renamed from: c */
    public boolean f31282c;

    /* JADX INFO: renamed from: d */
    public double f31283d;

    /* JADX INFO: renamed from: e */
    public double f31284e;

    /* JADX INFO: renamed from: f */
    public double f31285f;

    /* JADX INFO: renamed from: g */
    public double f31286g;

    /* JADX INFO: renamed from: h */
    public double f31287h;

    /* JADX INFO: renamed from: i */
    public double f31288i;

    /* JADX INFO: renamed from: j */
    public final C0962f f31289j;

    public C7476g() {
        this.f31280a = Math.sqrt(1500.0d);
        this.f31281b = 0.5d;
        this.f31282c = false;
        this.f31288i = Double.MAX_VALUE;
        this.f31289j = new C0962f();
    }

    /* JADX INFO: renamed from: a */
    public final void m16001a(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f31281b = f11;
        this.f31282c = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m16002b(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f31280a = Math.sqrt(f11);
        this.f31282c = false;
    }

    /* JADX INFO: renamed from: c */
    public final C0962f m16003c(double d11, double d12, long j11) {
        double dSin;
        double dCos;
        if (!this.f31282c) {
            if (this.f31288i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d13 = this.f31281b;
            if (d13 > 1.0d) {
                double d14 = this.f31280a;
                this.f31285f = (Math.sqrt((d13 * d13) - 1.0d) * d14) + ((-d13) * d14);
                double d15 = this.f31281b;
                double d16 = this.f31280a;
                this.f31286g = ((-d15) * d16) - (Math.sqrt((d15 * d15) - 1.0d) * d16);
            } else if (d13 >= 0.0d && d13 < 1.0d) {
                this.f31287h = Math.sqrt(1.0d - (d13 * d13)) * this.f31280a;
            }
            this.f31282c = true;
        }
        double d17 = j11 / 1000.0d;
        double d18 = d11 - this.f31288i;
        double d19 = this.f31281b;
        if (d19 > 1.0d) {
            double d21 = this.f31286g;
            double d22 = ((d21 * d18) - d12) / (d21 - this.f31285f);
            double d23 = d18 - d22;
            dSin = (Math.pow(2.718281828459045d, this.f31285f * d17) * d22) + (Math.pow(2.718281828459045d, d21 * d17) * d23);
            double d24 = this.f31286g;
            double dPow = Math.pow(2.718281828459045d, d24 * d17) * d23 * d24;
            double d25 = this.f31285f;
            dCos = (Math.pow(2.718281828459045d, d25 * d17) * d22 * d25) + dPow;
        } else if (d19 == 1.0d) {
            double d26 = this.f31280a;
            double d27 = (d26 * d18) + d12;
            double d28 = (d27 * d17) + d18;
            double dPow2 = Math.pow(2.718281828459045d, (-d26) * d17) * d28;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f31280a) * d17) * d28;
            double d29 = -this.f31280a;
            dCos = (Math.pow(2.718281828459045d, d29 * d17) * d27) + (dPow3 * d29);
            dSin = dPow2;
        } else {
            double d31 = 1.0d / this.f31287h;
            double d32 = this.f31280a;
            double d33 = ((d19 * d32 * d18) + d12) * d31;
            dSin = ((Math.sin(this.f31287h * d17) * d33) + (Math.cos(this.f31287h * d17) * d18)) * Math.pow(2.718281828459045d, (-d19) * d32 * d17);
            double d34 = this.f31280a;
            double d35 = this.f31281b;
            double d36 = (-d34) * dSin * d35;
            double dPow4 = Math.pow(2.718281828459045d, (-d35) * d34 * d17);
            double d37 = this.f31287h;
            double dSin2 = Math.sin(d37 * d17) * (-d37) * d18;
            double d38 = this.f31287h;
            dCos = (((Math.cos(d38 * d17) * d33 * d38) + dSin2) * dPow4) + d36;
        }
        float f11 = (float) (dSin + this.f31288i);
        C0962f c0962f = this.f31289j;
        c0962f.f4039a = f11;
        c0962f.f4040b = (float) dCos;
        return c0962f;
    }

    public C7476g(float f11) {
        this.f31280a = Math.sqrt(1500.0d);
        this.f31281b = 0.5d;
        this.f31282c = false;
        this.f31289j = new C0962f();
        this.f31288i = f11;
    }
}
