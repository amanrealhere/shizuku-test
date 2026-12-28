package p028b5;

import androidx.fragment.app.C0436e0;
import java.io.Serializable;
import p539x1.AbstractC11601c;
import p539x1.C11599a;
import p539x1.EnumC11600b;
import p578y9.AbstractC12631sc;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: b5.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1004a0 {

    /* JADX INFO: renamed from: a */
    public int f4176a;

    /* JADX INFO: renamed from: b */
    public int f4177b;

    /* JADX INFO: renamed from: c */
    public Comparable f4178c;

    /* JADX INFO: renamed from: d */
    public Serializable f4179d;

    /* JADX INFO: renamed from: e */
    public Serializable f4180e;

    /* JADX INFO: renamed from: f */
    public Serializable f4181f;

    /* JADX INFO: renamed from: g */
    public Serializable f4182g;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, x1.a[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [float[], java.io.Serializable] */
    public C1004a0(EnumC11600b enumC11600b) {
        this.f4178c = enumC11600b;
        int i11 = AbstractC11601c.f44917a[enumC11600b.ordinal()];
        int i12 = 2;
        if (i11 != 1) {
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            i12 = 3;
        }
        this.f4176a = i12;
        this.f4179d = new C11599a[20];
        this.f4180e = new float[20];
        this.f4181f = new float[20];
        this.f4182g = new float[3];
    }

    /* JADX INFO: renamed from: a */
    public void m2574a(long j11, float f11) {
        int i11 = (this.f4177b + 1) % 20;
        this.f4177b = i11;
        C11599a[] c11599aArr = (C11599a[]) this.f4179d;
        C11599a c11599a = c11599aArr[i11];
        if (c11599a != null) {
            c11599a.f44915a = j11;
            c11599a.f44916b = f11;
        } else {
            C11599a c11599a2 = new C11599a();
            c11599a2.f44915a = j11;
            c11599a2.f44916b = f11;
            c11599aArr[i11] = c11599a2;
        }
    }

    /* JADX INFO: renamed from: b */
    public float m2575b(float f11) {
        float f12;
        EnumC11600b enumC11600b;
        int i11;
        float f13;
        float fSignum;
        float f14 = 0.0f;
        if (f11 <= 0.0f) {
            AbstractC12687ve.m22203b("maximumVelocity should be a positive value. You specified=" + f11);
            throw null;
        }
        EnumC11600b enumC11600b2 = (EnumC11600b) this.f4178c;
        float[] fArr = (float[]) this.f4180e;
        float[] fArr2 = (float[]) this.f4181f;
        int i12 = this.f4177b;
        C11599a[] c11599aArr = (C11599a[]) this.f4179d;
        C11599a c11599a = c11599aArr[i12];
        if (c11599a == null) {
            f13 = 0.0f;
            f12 = 0.0f;
        } else {
            int i13 = 0;
            C11599a c11599a2 = c11599a;
            while (true) {
                C11599a c11599a3 = c11599aArr[i12];
                if (c11599a3 == null) {
                    f12 = f14;
                    enumC11600b = enumC11600b2;
                    i11 = 1;
                    break;
                }
                long j11 = c11599a.f44915a;
                long j12 = c11599a3.f44915a;
                float f15 = f14;
                EnumC11600b enumC11600b3 = enumC11600b2;
                float f16 = j11 - j12;
                f12 = f15;
                i11 = 1;
                float fAbs = Math.abs(j12 - c11599a2.f44915a);
                enumC11600b = enumC11600b3;
                C11599a c11599a4 = enumC11600b != EnumC11600b.Lsq2 ? c11599a : c11599a3;
                if (f16 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i13] = c11599a3.f44916b;
                fArr2[i13] = -f16;
                if (i12 == 0) {
                    i12 = 20;
                }
                i12--;
                i13++;
                if (i13 >= 20) {
                    break;
                }
                c11599a2 = c11599a4;
                enumC11600b2 = enumC11600b;
                f14 = f12;
            }
            if (i13 >= this.f4176a) {
                int i14 = AbstractC11601c.f44917a[enumC11600b.ordinal()];
                int i15 = i11;
                if (i14 == i15) {
                    int i16 = i13 - i15;
                    float f17 = fArr2[i16];
                    int i17 = i16;
                    float fAbs2 = f12;
                    while (i17 > 0) {
                        int i18 = i17 - 1;
                        float f18 = fArr2[i18];
                        if (f17 != f18) {
                            float f19 = (fArr[i17] - fArr[i18]) / (f17 - f18);
                            fAbs2 += Math.abs(f19) * (f19 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i17 == i16) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i17--;
                        f17 = f18;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                } else {
                    if (i14 != 2) {
                        throw new C0436e0(7);
                    }
                    try {
                        float[] fArr3 = (float[]) this.f4182g;
                        AbstractC12631sc.m22159c(fArr2, fArr, i13, fArr3);
                        fSignum = fArr3[i15];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f12;
                    }
                }
                f13 = fSignum * 1000;
            } else {
                f13 = f12;
            }
        }
        if (f13 == f12 || Float.isNaN(f13)) {
            return f12;
        }
        if (f13 <= f12) {
            float f21 = -f11;
            if (f13 < f21) {
                return f21;
            }
        } else if (f13 > f11) {
            f13 = f11;
        }
        return f13;
    }
}
