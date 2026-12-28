package p469u4;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p578y9.AbstractC12601r0;
import p578y9.AbstractC12619s0;
import p600z.C12939g;

/* JADX INFO: renamed from: u4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10029f {

    /* JADX INFO: renamed from: a */
    public final ArrayList f41046a;

    /* JADX INFO: renamed from: b */
    public final long f41047b;

    /* JADX INFO: renamed from: c */
    public final C7654d f41048c;

    /* JADX WARN: Multi-variable type inference failed */
    public C10029f(ArrayList arrayList, long j11) {
        char c11;
        char c12;
        ArrayList arrayListM15782l;
        ArrayList arrayListM15782l2;
        char c13;
        char c14;
        float f11;
        C10024a c10024a;
        List list;
        char c15;
        this.f41046a = arrayList;
        this.f41047b = j11;
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        char c16 = 3;
        char c17 = 2;
        C10024a c10024a2 = null;
        if (arrayList.size() <= 0 || ((AbstractC10027d) arrayList.get(0)).f41036a.size() != 3) {
            c11 = 4;
            c12 = 5;
            arrayListM15782l = null;
            arrayListM15782l2 = null;
        } else {
            C10024a c10024a3 = (C10024a) ((AbstractC10027d) arrayList.get(0)).f41036a.get(1);
            float f12 = 1 - 0.5f;
            float[] fArr = c10024a3.f41034a;
            float f13 = f12 * f12;
            float f14 = f13 * f12;
            c12 = 5;
            float f15 = 3 * 0.5f;
            float f16 = f15 * f12 * f12;
            float f17 = f15 * 0.5f * f12;
            long jM22436a = C12939g.m22436a((c10024a3.m19299a() * 0.125f) + (fArr[4] * f17) + (fArr[2] * f16) + (fArr[0] * f14), (c10024a3.m19300b() * 0.125f) + (fArr[5] * f17) + (fArr[3] * f16) + (fArr[1] * f14));
            float f18 = fArr[0];
            float f19 = fArr[1];
            float f21 = fArr[2];
            float f22 = fArr[3];
            c11 = 4;
            float f23 = 2 * f12 * 0.5f;
            C10024a c10024aM22134a = AbstractC12601r0.m22134a(f18, f19, (f21 * 0.5f) + (f18 * f12), (f22 * 0.5f) + (f19 * f12), (fArr[4] * 0.25f) + (f21 * f23) + (f18 * f13), (fArr[5] * 0.25f) + (f22 * f23) + (f19 * f13), AbstractC12619s0.m22148d(jM22436a), AbstractC12619s0.m22149e(jM22436a));
            C10024a c10024aM22134a2 = AbstractC12601r0.m22134a(AbstractC12619s0.m22148d(jM22436a), AbstractC12619s0.m22149e(jM22436a), (c10024a3.m19299a() * 0.25f) + (fArr[4] * f23) + (fArr[2] * f13), (c10024a3.m19300b() * 0.25f) + (fArr[5] * f23) + (fArr[3] * f13), (c10024a3.m19299a() * 0.5f) + (fArr[4] * f12), (c10024a3.m19300b() * 0.5f) + (fArr[5] * f12), c10024a3.m19299a(), c10024a3.m19300b());
            arrayListM15782l2 = AbstractC7333p.m15782l(((AbstractC10027d) arrayList.get(0)).f41036a.get(0), c10024aM22134a);
            arrayListM15782l = AbstractC7333p.m15782l(c10024aM22134a2, ((AbstractC10027d) arrayList.get(0)).f41036a.get(2));
        }
        int size = arrayList.size();
        if (size >= 0) {
            int i11 = 0;
            C10024a c10024a4 = null;
            while (true) {
                if (i11 == 0 && arrayListM15782l != null) {
                    list = arrayListM15782l;
                } else if (i11 != this.f41046a.size()) {
                    list = ((AbstractC10027d) this.f41046a.get(i11)).f41036a;
                } else {
                    if (arrayListM15782l2 == null) {
                        c13 = c16;
                        c14 = c17;
                        c10024a = c10024a2;
                        c10024a2 = c10024a4;
                        f11 = 1.0E-4f;
                        break;
                    }
                    list = arrayListM15782l2;
                }
                int size2 = list.size();
                int i12 = 0;
                while (i12 < size2) {
                    C10024a c10024a5 = (C10024a) list.get(i12);
                    char c18 = c16;
                    float[] fArr2 = c10024a5.f41034a;
                    if (Math.abs(fArr2[0] - c10024a5.m19299a()) >= 1.0E-4f || Math.abs(fArr2[1] - c10024a5.m19300b()) >= 1.0E-4f) {
                        c15 = c17;
                        if (c10024a4 != null) {
                            c7654dM15775e.add(c10024a4);
                        }
                        if (c10024a2 == null) {
                            c10024a2 = c10024a5;
                            c10024a4 = c10024a2;
                        } else {
                            c10024a4 = c10024a5;
                        }
                    } else if (c10024a4 != null) {
                        float[] fArr3 = c10024a4.f41034a;
                        c15 = c17;
                        float[] fArrCopyOf = Arrays.copyOf(fArr3, fArr3.length);
                        AbstractC6405j.m14277e(fArrCopyOf, "copyOf(...)");
                        C10024a c10024a6 = new C10024a(fArrCopyOf);
                        fArrCopyOf[6] = c10024a5.m19299a();
                        fArrCopyOf[7] = c10024a5.m19300b();
                        c10024a4 = c10024a6;
                    } else {
                        c15 = c17;
                    }
                    i12++;
                    c16 = c18;
                    c17 = c15;
                }
                c13 = c16;
                c14 = c17;
                f11 = 1.0E-4f;
                if (i11 == size) {
                    c10024a = c10024a2;
                    c10024a2 = c10024a4;
                    break;
                } else {
                    i11++;
                    c16 = c13;
                    c17 = c14;
                }
            }
        } else {
            c13 = 3;
            c14 = 2;
            f11 = 1.0E-4f;
            c10024a = null;
        }
        if (c10024a2 == null || c10024a == null) {
            c7654dM15775e.add(AbstractC12601r0.m22134a(AbstractC12619s0.m22148d(this.f41047b), AbstractC12619s0.m22149e(this.f41047b), AbstractC12619s0.m22148d(this.f41047b), AbstractC12619s0.m22149e(this.f41047b), AbstractC12619s0.m22148d(this.f41047b), AbstractC12619s0.m22149e(this.f41047b), AbstractC12619s0.m22148d(this.f41047b), AbstractC12619s0.m22149e(this.f41047b)));
        } else {
            float[] fArr4 = c10024a2.f41034a;
            float f24 = fArr4[0];
            float f25 = fArr4[1];
            float f26 = fArr4[c14];
            float f27 = fArr4[c13];
            float f28 = fArr4[c11];
            float f29 = fArr4[c12];
            float[] fArr5 = c10024a.f41034a;
            c7654dM15775e.add(AbstractC12601r0.m22134a(f24, f25, f26, f27, f28, f29, fArr5[0], fArr5[1]));
        }
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        this.f41048c = c7654dM15773c;
        Object obj = c7654dM15773c.get(c7654dM15773c.mo15650e() - 1);
        int iMo15650e = c7654dM15773c.mo15650e();
        int i13 = 0;
        while (i13 < iMo15650e) {
            C10024a c10024a7 = (C10024a) this.f41048c.get(i13);
            C10024a c10024a8 = (C10024a) obj;
            if (Math.abs(c10024a7.f41034a[0] - c10024a8.m19299a()) > f11 || Math.abs(c10024a7.f41034a[1] - c10024a8.m19300b()) > f11) {
                throw new IllegalArgumentException("RoundedPolygon must be contiguous, with the anchor points of all curves matching the anchor points of the preceding and succeeding cubics");
            }
            i13++;
            obj = c10024a7;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10029f)) {
            return false;
        }
        return this.f41046a.equals(((C10029f) obj).f41046a);
    }

    public final int hashCode() {
        return this.f41046a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[RoundedPolygon. Cubics = ");
        sb2.append(AbstractC7332o.m15727O(this.f41048c, null, null, null, null, 63));
        sb2.append(" || Features = ");
        sb2.append(AbstractC7332o.m15727O(this.f41046a, null, null, null, null, 63));
        sb2.append(" || Center = (");
        long j11 = this.f41047b;
        sb2.append(AbstractC12619s0.m22148d(j11));
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(AbstractC12619s0.m22149e(j11));
        sb2.append(")]");
        return sb2.toString();
    }
}
