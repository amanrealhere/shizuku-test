package p312n1;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p299m1.AbstractC7044d0;

/* JADX INFO: renamed from: n1.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7455r extends AbstractC7440c {

    /* JADX INFO: renamed from: r */
    public static final C7441d f31189r = new C7441d(2);

    /* JADX INFO: renamed from: d */
    public final C7457t f31190d;

    /* JADX INFO: renamed from: e */
    public final float f31191e;

    /* JADX INFO: renamed from: f */
    public final float f31192f;

    /* JADX INFO: renamed from: g */
    public final C7456s f31193g;

    /* JADX INFO: renamed from: h */
    public final float[] f31194h;

    /* JADX INFO: renamed from: i */
    public final float[] f31195i;

    /* JADX INFO: renamed from: j */
    public final float[] f31196j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC7447j f31197k;

    /* JADX INFO: renamed from: l */
    public final C7454q f31198l;

    /* JADX INFO: renamed from: m */
    public final C7451n f31199m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC7447j f31200n;

    /* JADX INFO: renamed from: o */
    public final C7454q f31201o;

    /* JADX INFO: renamed from: p */
    public final C7451n f31202p;

    /* JADX INFO: renamed from: q */
    public final boolean f31203q;

    public C7455r(String str, float[] fArr, C7457t c7457t, final C7456s c7456s, int i11) {
        InterfaceC7447j interfaceC7447j;
        InterfaceC7447j interfaceC7447j2;
        double d11 = c7456s.f31209f;
        double d12 = c7456s.f31210g;
        if (d11 == 0.0d && d12 == 0.0d) {
            final int i12 = 0;
            interfaceC7447j = new InterfaceC7447j() { // from class: n1.p
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d13) {
                    switch (i12) {
                        case 0:
                            C7456s c7456s2 = c7456s;
                            double d14 = c7456s2.f31205b;
                            double d15 = c7456s2.f31206c;
                            double d16 = c7456s2.f31207d;
                            return d13 >= c7456s2.f31208e * d16 ? (Math.pow(d13, 1.0d / c7456s2.f31204a) - d15) / d14 : d13 / d16;
                        case 1:
                            C7456s c7456s3 = c7456s;
                            double d17 = c7456s3.f31205b;
                            double d18 = c7456s3.f31206c;
                            double d19 = c7456s3.f31207d;
                            return d13 >= c7456s3.f31208e * d19 ? (Math.pow(d13 - c7456s3.f31209f, 1.0d / c7456s3.f31204a) - d18) / d17 : (d13 - c7456s3.f31210g) / d19;
                        case 2:
                            C7456s c7456s4 = c7456s;
                            double d21 = c7456s4.f31205b;
                            return d13 >= c7456s4.f31208e ? Math.pow((d21 * d13) + c7456s4.f31206c, c7456s4.f31204a) : c7456s4.f31207d * d13;
                        default:
                            C7456s c7456s5 = c7456s;
                            double d22 = c7456s5.f31205b;
                            double d23 = c7456s5.f31206c;
                            double d24 = c7456s5.f31207d;
                            return d13 >= c7456s5.f31208e ? Math.pow((d22 * d13) + d23, c7456s5.f31204a) + c7456s5.f31209f : (d24 * d13) + c7456s5.f31210g;
                    }
                }
            };
        } else {
            final int i13 = 1;
            interfaceC7447j = new InterfaceC7447j() { // from class: n1.p
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d13) {
                    switch (i13) {
                        case 0:
                            C7456s c7456s2 = c7456s;
                            double d14 = c7456s2.f31205b;
                            double d15 = c7456s2.f31206c;
                            double d16 = c7456s2.f31207d;
                            return d13 >= c7456s2.f31208e * d16 ? (Math.pow(d13, 1.0d / c7456s2.f31204a) - d15) / d14 : d13 / d16;
                        case 1:
                            C7456s c7456s3 = c7456s;
                            double d17 = c7456s3.f31205b;
                            double d18 = c7456s3.f31206c;
                            double d19 = c7456s3.f31207d;
                            return d13 >= c7456s3.f31208e * d19 ? (Math.pow(d13 - c7456s3.f31209f, 1.0d / c7456s3.f31204a) - d18) / d17 : (d13 - c7456s3.f31210g) / d19;
                        case 2:
                            C7456s c7456s4 = c7456s;
                            double d21 = c7456s4.f31205b;
                            return d13 >= c7456s4.f31208e ? Math.pow((d21 * d13) + c7456s4.f31206c, c7456s4.f31204a) : c7456s4.f31207d * d13;
                        default:
                            C7456s c7456s5 = c7456s;
                            double d22 = c7456s5.f31205b;
                            double d23 = c7456s5.f31206c;
                            double d24 = c7456s5.f31207d;
                            return d13 >= c7456s5.f31208e ? Math.pow((d22 * d13) + d23, c7456s5.f31204a) + c7456s5.f31209f : (d24 * d13) + c7456s5.f31210g;
                    }
                }
            };
        }
        if (d11 == 0.0d && d12 == 0.0d) {
            final int i14 = 2;
            interfaceC7447j2 = new InterfaceC7447j() { // from class: n1.p
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d13) {
                    switch (i14) {
                        case 0:
                            C7456s c7456s2 = c7456s;
                            double d14 = c7456s2.f31205b;
                            double d15 = c7456s2.f31206c;
                            double d16 = c7456s2.f31207d;
                            return d13 >= c7456s2.f31208e * d16 ? (Math.pow(d13, 1.0d / c7456s2.f31204a) - d15) / d14 : d13 / d16;
                        case 1:
                            C7456s c7456s3 = c7456s;
                            double d17 = c7456s3.f31205b;
                            double d18 = c7456s3.f31206c;
                            double d19 = c7456s3.f31207d;
                            return d13 >= c7456s3.f31208e * d19 ? (Math.pow(d13 - c7456s3.f31209f, 1.0d / c7456s3.f31204a) - d18) / d17 : (d13 - c7456s3.f31210g) / d19;
                        case 2:
                            C7456s c7456s4 = c7456s;
                            double d21 = c7456s4.f31205b;
                            return d13 >= c7456s4.f31208e ? Math.pow((d21 * d13) + c7456s4.f31206c, c7456s4.f31204a) : c7456s4.f31207d * d13;
                        default:
                            C7456s c7456s5 = c7456s;
                            double d22 = c7456s5.f31205b;
                            double d23 = c7456s5.f31206c;
                            double d24 = c7456s5.f31207d;
                            return d13 >= c7456s5.f31208e ? Math.pow((d22 * d13) + d23, c7456s5.f31204a) + c7456s5.f31209f : (d24 * d13) + c7456s5.f31210g;
                    }
                }
            };
        } else {
            final int i15 = 3;
            interfaceC7447j2 = new InterfaceC7447j() { // from class: n1.p
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d13) {
                    switch (i15) {
                        case 0:
                            C7456s c7456s2 = c7456s;
                            double d14 = c7456s2.f31205b;
                            double d15 = c7456s2.f31206c;
                            double d16 = c7456s2.f31207d;
                            return d13 >= c7456s2.f31208e * d16 ? (Math.pow(d13, 1.0d / c7456s2.f31204a) - d15) / d14 : d13 / d16;
                        case 1:
                            C7456s c7456s3 = c7456s;
                            double d17 = c7456s3.f31205b;
                            double d18 = c7456s3.f31206c;
                            double d19 = c7456s3.f31207d;
                            return d13 >= c7456s3.f31208e * d19 ? (Math.pow(d13 - c7456s3.f31209f, 1.0d / c7456s3.f31204a) - d18) / d17 : (d13 - c7456s3.f31210g) / d19;
                        case 2:
                            C7456s c7456s4 = c7456s;
                            double d21 = c7456s4.f31205b;
                            return d13 >= c7456s4.f31208e ? Math.pow((d21 * d13) + c7456s4.f31206c, c7456s4.f31204a) : c7456s4.f31207d * d13;
                        default:
                            C7456s c7456s5 = c7456s;
                            double d22 = c7456s5.f31205b;
                            double d23 = c7456s5.f31206c;
                            double d24 = c7456s5.f31207d;
                            return d13 >= c7456s5.f31208e ? Math.pow((d22 * d13) + d23, c7456s5.f31204a) + c7456s5.f31209f : (d24 * d13) + c7456s5.f31210g;
                    }
                }
            };
        }
        this(str, fArr, c7457t, null, interfaceC7447j, interfaceC7447j2, 0.0f, 1.0f, c7456s, i11);
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: a */
    public final float mo15966a(int i11) {
        return this.f31192f;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: b */
    public final float mo15967b(int i11) {
        return this.f31191e;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: c */
    public final boolean mo15968c() {
        return this.f31203q;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: d */
    public final long mo15969d(float f11, float f12, float f13) {
        double d11 = f11;
        C7451n c7451n = this.f31202p;
        float fMo15314g = (float) c7451n.mo15314g(d11);
        float fMo15314g2 = (float) c7451n.mo15314g(f12);
        float fMo15314g3 = (float) c7451n.mo15314g(f13);
        float[] fArr = this.f31195i;
        return (((long) Float.floatToRawIntBits((fArr[6] * fMo15314g3) + ((fArr[3] * fMo15314g2) + (fArr[0] * fMo15314g)))) << 32) | (SeslTokenColorPrimitives.basic_token_gray_white & ((long) Float.floatToRawIntBits((fArr[7] * fMo15314g3) + (fArr[4] * fMo15314g2) + (fArr[1] * fMo15314g))));
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: e */
    public final float mo15970e(float f11, float f12, float f13) {
        double d11 = f11;
        C7451n c7451n = this.f31202p;
        float fMo15314g = (float) c7451n.mo15314g(d11);
        float fMo15314g2 = (float) c7451n.mo15314g(f12);
        float fMo15314g3 = (float) c7451n.mo15314g(f13);
        float[] fArr = this.f31195i;
        return (fArr[8] * fMo15314g3) + (fArr[5] * fMo15314g2) + (fArr[2] * fMo15314g);
    }

    @Override // p312n1.AbstractC7440c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7455r.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C7455r c7455r = (C7455r) obj;
        C7456s c7456s = c7455r.f31193g;
        if (Float.compare(c7455r.f31191e, this.f31191e) != 0 || Float.compare(c7455r.f31192f, this.f31192f) != 0 || !AbstractC6405j.m14274b(this.f31190d, c7455r.f31190d) || !Arrays.equals(this.f31194h, c7455r.f31194h)) {
            return false;
        }
        C7456s c7456s2 = this.f31193g;
        if (c7456s2 != null) {
            return AbstractC6405j.m14274b(c7456s2, c7456s);
        }
        if (c7456s == null) {
            return true;
        }
        if (AbstractC6405j.m14274b(this.f31197k, c7455r.f31197k)) {
            return AbstractC6405j.m14274b(this.f31200n, c7455r.f31200n);
        }
        return false;
    }

    @Override // p312n1.AbstractC7440c
    /* JADX INFO: renamed from: f */
    public final long mo15971f(float f11, float f12, float f13, float f14, AbstractC7440c abstractC7440c) {
        float[] fArr = this.f31196j;
        float f15 = (fArr[6] * f13) + (fArr[3] * f12) + (fArr[0] * f11);
        float f16 = (fArr[7] * f13) + (fArr[4] * f12) + (fArr[1] * f11);
        float f17 = (fArr[8] * f13) + (fArr[5] * f12) + (fArr[2] * f11);
        C7451n c7451n = this.f31199m;
        return AbstractC7044d0.m15262a((float) c7451n.mo15314g(f15), (float) c7451n.mo15314g(f16), (float) c7451n.mo15314g(f17), f14, abstractC7440c);
    }

    @Override // p312n1.AbstractC7440c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f31194h) + ((this.f31190d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f11 = this.f31191e;
        int iFloatToIntBits = (iHashCode + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        float f12 = this.f31192f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f12 == 0.0f ? 0 : Float.floatToIntBits(f12))) * 31;
        C7456s c7456s = this.f31193g;
        int iHashCode2 = iFloatToIntBits2 + (c7456s != null ? c7456s.hashCode() : 0);
        if (c7456s != null) {
            return iHashCode2;
        }
        return this.f31200n.hashCode() + ((this.f31197k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0210  */
    /* JADX WARN: Code duplicated, block: B:45:0x0215  */
    /* JADX WARN: Code duplicated, block: B:47:0x0219  */
    /* JADX WARN: Code duplicated, block: B:53:0x0237  */
    /* JADX WARN: Code duplicated, block: B:56:0x0240  */
    /* JADX WARN: Code duplicated, block: B:63:0x0254  */
    /* JADX WARN: Code duplicated, block: B:65:0x026c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0286 A[EDGE_INSN: B:68:0x0286->B:69:0x0288 BREAK  A[LOOP:1: B:61:0x024e->B:67:0x027f]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0286 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public C7455r(String str, float[] fArr, C7457t c7457t, float[] fArr2, InterfaceC7447j interfaceC7447j, InterfaceC7447j interfaceC7447j2, float f11, float f12, C7456s c7456s, int i11) {
        int i12;
        float f13;
        float f14;
        float[] fArr3;
        C7455r c7455r;
        double d11;
        int i13;
        super(i11, AbstractC7439b.f31133a, str);
        this.f31190d = c7457t;
        this.f31191e = f11;
        this.f31192f = f12;
        this.f31193g = c7456s;
        this.f31197k = interfaceC7447j;
        boolean z9 = 1;
        z9 = 1;
        this.f31198l = new C7454q(this, z9 ? 1 : 0);
        int i14 = 0;
        this.f31199m = new C7451n(this, i14);
        this.f31200n = interfaceC7447j2;
        this.f31201o = new C7454q(this, i14);
        this.f31202p = new C7451n(this, z9 ? 1 : 0);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f11 < f12) {
            float[] fArr4 = new float[6];
            if (fArr.length == 9) {
                float f15 = fArr[0];
                float f16 = fArr[1];
                float f17 = f15 + f16 + fArr[2];
                fArr4[0] = f15 / f17;
                fArr4[1] = f16 / f17;
                float f18 = fArr[3];
                float f19 = fArr[4];
                float f21 = f18 + f19 + fArr[5];
                fArr4[2] = f18 / f21;
                fArr4[3] = f19 / f21;
                float f22 = fArr[6];
                float f23 = fArr[7];
                float f24 = f22 + f23 + fArr[8];
                fArr4[4] = f22 / f24;
                fArr4[5] = f23 / f24;
            } else {
                System.arraycopy(fArr, 0, fArr4, 0, 6);
            }
            this.f31194h = fArr4;
            if (fArr2 == null) {
                float f25 = fArr4[0];
                float f26 = fArr4[1];
                float f27 = fArr4[2];
                float f28 = fArr4[3];
                float f29 = fArr4[4];
                float f31 = fArr4[5];
                f13 = 1.0f;
                float f32 = c7457t.f31211a;
                i12 = 0;
                float f33 = c7457t.f31212b;
                float f34 = 1;
                float f35 = (f34 - f25) / f26;
                float f36 = (f34 - f27) / f28;
                float f37 = (f34 - f29) / f31;
                float f38 = (f34 - f32) / f33;
                float f39 = f25 / f26;
                float f41 = (f27 / f28) - f39;
                float f42 = (f32 / f33) - f39;
                float f43 = f36 - f35;
                float f44 = (f29 / f31) - f39;
                float f45 = (((f38 - f35) * f41) - (f42 * f43)) / (((f37 - f35) * f41) - (f43 * f44));
                float f46 = (f42 - (f44 * f45)) / f41;
                float f47 = (1.0f - f46) - f45;
                float f48 = f47 / f26;
                float f49 = f46 / f28;
                float f51 = f45 / f31;
                this.f31195i = new float[]{f48 * f25, f47, ((1.0f - f25) - f26) * f48, f49 * f27, f46, ((1.0f - f27) - f28) * f49, f51 * f29, f45, ((1.0f - f29) - f31) * f51};
            } else {
                i12 = 0;
                f13 = 1.0f;
                if (fArr2.length == 9) {
                    this.f31195i = fArr2;
                } else {
                    throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
                }
            }
            this.f31196j = AbstractC7448k.m15983g(this.f31195i);
            float fM15978b = AbstractC7448k.m15978b(fArr4);
            float[] fArr5 = C7442e.f31142a;
            if (fM15978b / AbstractC7448k.m15978b(C7442e.f31143b) > 0.9f) {
                float[] fArr6 = C7442e.f31142a;
                float f52 = fArr4[i12];
                float f53 = fArr6[i12];
                float f54 = fArr4[1];
                float f55 = fArr6[1];
                float f56 = fArr4[2] - fArr6[2];
                float f57 = fArr4[3] - fArr6[3];
                float f58 = fArr4[4];
                float f59 = fArr6[4];
                float f60 = fArr4[5];
                float f61 = fArr6[5];
                f14 = 0.0f;
                float[] fArr7 = new float[6];
                fArr7[i12] = f52 - f53;
                fArr7[1] = f54 - f55;
                fArr7[2] = f56;
                fArr7[3] = f57;
                fArr7[4] = f58 - f59;
                fArr7[5] = f60 - f61;
                if (AbstractC7448k.m15982f(fArr7[i12], fArr7[1], f53 - f59, f55 - f61) < 0.0f || AbstractC7448k.m15982f(fArr6[i12] - fArr6[2], fArr6[1] - fArr6[3], fArr7[i12], fArr7[1]) < 0.0f || AbstractC7448k.m15982f(fArr7[2], fArr7[3], fArr6[2] - fArr6[i12], fArr6[3] - fArr6[1]) < 0.0f || AbstractC7448k.m15982f(fArr6[2] - fArr6[4], fArr6[3] - fArr6[5], fArr7[2], fArr7[3]) < 0.0f || AbstractC7448k.m15982f(fArr7[4], fArr7[5], fArr6[4] - fArr6[2], fArr6[5] - fArr6[3]) < 0.0f || AbstractC7448k.m15982f(fArr6[4] - fArr6[i12], fArr6[5] - fArr6[1], fArr7[4], fArr7[5]) < 0.0f) {
                }
                if (i11 != 0) {
                    fArr3 = C7442e.f31142a;
                    if (fArr4 == fArr3) {
                        i13 = i12;
                        while (true) {
                            if (i13 < 6) {
                                if (Float.compare(fArr4[i13], fArr3[i13]) != 0 || Math.abs(fArr4[i13] - fArr3[i13]) <= 0.001f) {
                                    i13++;
                                }
                            } else {
                                if (AbstractC7448k.m15980d(c7457t, AbstractC7448k.f31174d)) {
                                    break;
                                }
                                float[] fArr8 = C7442e.f31142a;
                                c7455r = C7442e.f31144c;
                                while (d11 <= 1.0d) {
                                    if (Math.abs(interfaceC7447j.mo15314g(d11) - c7455r.f31197k.mo15314g(d11)) <= 0.001d) {
                                    }
                                }
                            }
                            z9 = i12;
                            break;
                        }
                    }
                    if (AbstractC7448k.m15980d(c7457t, AbstractC7448k.f31174d) || f11 != f14 || f12 != f13) {
                        z9 = i12;
                        break;
                    }
                    float[] fArr9 = C7442e.f31142a;
                    c7455r = C7442e.f31144c;
                    for (d11 = 0.0d; d11 <= 1.0d; d11 += 0.00392156862745098d) {
                        if (Math.abs(interfaceC7447j.mo15314g(d11) - c7455r.f31197k.mo15314g(d11)) <= 0.001d || Math.abs(interfaceC7447j2.mo15314g(d11) - c7455r.f31200n.mo15314g(d11)) > 0.001d) {
                            z9 = i12;
                            break;
                        }
                    }
                }
                this.f31203q = z9;
                return;
            }
            f14 = 0.0f;
            int i15 = (f11 > f14 ? 1 : (f11 == f14 ? 0 : -1));
            if (i11 != 0) {
                fArr3 = C7442e.f31142a;
                if (fArr4 == fArr3) {
                    i13 = i12;
                    while (true) {
                        if (i13 < 6) {
                            if (Float.compare(fArr4[i13], fArr3[i13]) != 0) {
                            }
                            i13++;
                        } else {
                            if (AbstractC7448k.m15980d(c7457t, AbstractC7448k.f31174d)) {
                                break;
                            }
                            float[] fArr10 = C7442e.f31142a;
                            c7455r = C7442e.f31144c;
                            while (d11 <= 1.0d) {
                                if (Math.abs(interfaceC7447j.mo15314g(d11) - c7455r.f31197k.mo15314g(d11)) <= 0.001d) {
                                }
                            }
                        }
                        z9 = i12;
                        break;
                    }
                }
                if (AbstractC7448k.m15980d(c7457t, AbstractC7448k.f31174d)) {
                    z9 = i12;
                    break;
                }
                float[] fArr11 = C7442e.f31142a;
                c7455r = C7442e.f31144c;
                while (d11 <= 1.0d) {
                    if (Math.abs(interfaceC7447j.mo15314g(d11) - c7455r.f31197k.mo15314g(d11)) <= 0.001d) {
                    }
                    z9 = i12;
                }
            }
            this.f31203q = z9;
            return;
        }
        throw new IllegalArgumentException("Invalid range: min=" + f11 + ", max=" + f12 + "; min must be strictly < max");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7455r(String str, float[] fArr, C7457t c7457t, final double d11, float f11, float f12, int i11) {
        InterfaceC7447j interfaceC7447j;
        InterfaceC7447j interfaceC7447j2 = f31189r;
        if (d11 == 1.0d) {
            interfaceC7447j = interfaceC7447j2;
        } else {
            final int i12 = 0;
            interfaceC7447j = new InterfaceC7447j() { // from class: n1.o
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d12) {
                    switch (i12) {
                        case 0:
                            if (d12 < 0.0d) {
                                d12 = 0.0d;
                            }
                            return Math.pow(d12, 1.0d / d11);
                        default:
                            if (d12 < 0.0d) {
                                d12 = 0.0d;
                            }
                            return Math.pow(d12, d11);
                    }
                }
            };
        }
        if (d11 != 1.0d) {
            final int i13 = 1;
            interfaceC7447j2 = new InterfaceC7447j() { // from class: n1.o
                @Override // p312n1.InterfaceC7447j
                /* JADX INFO: renamed from: g */
                public final double mo15314g(double d12) {
                    switch (i13) {
                        case 0:
                            if (d12 < 0.0d) {
                                d12 = 0.0d;
                            }
                            return Math.pow(d12, 1.0d / d11);
                        default:
                            if (d12 < 0.0d) {
                                d12 = 0.0d;
                            }
                            return Math.pow(d12, d11);
                    }
                }
            };
        }
        this(str, fArr, c7457t, null, interfaceC7447j, interfaceC7447j2, f11, f12, new C7456s(d11, 1.0d, 0.0d, 0.0d, 0.0d), i11);
    }
}
