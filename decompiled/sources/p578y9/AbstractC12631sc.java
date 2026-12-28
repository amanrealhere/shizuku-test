package p578y9;

import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.C7339v;
import p028b5.C1004a0;
import p274l1.C6518c;
import p517w1.AbstractC10914s;
import p517w1.C10898c;
import p517w1.C10909n;
import p539x1.C11599a;
import p592yp.C12820a;

/* JADX INFO: renamed from: y9.sc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12631sc {
    /* JADX INFO: renamed from: a */
    public static final void m22157a(C12820a c12820a, C10909n c10909n) {
        C1004a0 c1004a0 = (C1004a0) c12820a.f47410d;
        C1004a0 c1004a1 = (C1004a0) c12820a.f47409c;
        boolean zM20301a = AbstractC10914s.m20301a(c10909n);
        long j11 = c10909n.f43471b;
        if (zM20301a) {
            C11599a[] c11599aArr = (C11599a[]) c1004a1.f4179d;
            AbstractC7329l.m15700q(0, c11599aArr.length, null, c11599aArr);
            c1004a1.f4177b = 0;
            C11599a[] c11599aArr2 = (C11599a[]) c1004a0.f4179d;
            AbstractC7329l.m15700q(0, c11599aArr2.length, null, c11599aArr2);
            c1004a0.f4177b = 0;
            c12820a.f47408b = 0L;
        }
        if (!AbstractC10914s.m20302b(c10909n)) {
            List list = c10909n.f43480k;
            if (list == null) {
                list = C7339v.f30921a;
            }
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                C10898c c10898c = (C10898c) list.get(i11);
                long j12 = c10898c.f43447a;
                long j13 = c10898c.f43449c;
                c1004a1.m2574a(j12, C6518c.m14522d(j13));
                c1004a0.m2574a(j12, C6518c.m14523e(j13));
            }
            long j14 = c10909n.f43481l;
            c1004a1.m2574a(j11, C6518c.m14522d(j14));
            c1004a0.m2574a(j11, C6518c.m14523e(j14));
        }
        if (AbstractC10914s.m20302b(c10909n) && j11 - c12820a.f47408b > 40) {
            C11599a[] c11599aArr3 = (C11599a[]) c1004a1.f4179d;
            AbstractC7329l.m15700q(0, c11599aArr3.length, null, c11599aArr3);
            c1004a1.f4177b = 0;
            C11599a[] c11599aArr4 = (C11599a[]) c1004a0.f4179d;
            AbstractC7329l.m15700q(0, c11599aArr4.length, null, c11599aArr4);
            c1004a0.f4177b = 0;
            c12820a.f47408b = 0L;
        }
        c12820a.f47408b = j11;
    }

    /* JADX INFO: renamed from: b */
    public static final float m22158b(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f11 = 0.0f;
        for (int i11 = 0; i11 < length; i11++) {
            f11 += fArr[i11] * fArr2[i11];
        }
        return f11;
    }

    /* JADX INFO: renamed from: c */
    public static final void m22159c(float[] fArr, float[] fArr2, int i11, float[] fArr3) {
        if (i11 == 0) {
            AbstractC12687ve.m22202a("At least one point must be provided");
            throw null;
        }
        int i12 = 2 >= i11 ? i11 - 1 : 2;
        int i13 = i12 + 1;
        float[][] fArr4 = new float[i13][];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr4[i14] = new float[i11];
        }
        for (int i15 = 0; i15 < i11; i15++) {
            fArr4[0][i15] = 1.0f;
            for (int i16 = 1; i16 < i13; i16++) {
                fArr4[i16][i15] = fArr4[i16 - 1][i15] * fArr[i15];
            }
        }
        float[][] fArr5 = new float[i13][];
        for (int i17 = 0; i17 < i13; i17++) {
            fArr5[i17] = new float[i11];
        }
        float[][] fArr6 = new float[i13][];
        for (int i18 = 0; i18 < i13; i18++) {
            fArr6[i18] = new float[i13];
        }
        int i19 = 0;
        while (i19 < i13) {
            float[] destination = fArr5[i19];
            float[] fArr7 = fArr4[i19];
            AbstractC6405j.m14278f(fArr7, "<this>");
            AbstractC6405j.m14278f(destination, "destination");
            System.arraycopy(fArr7, 0, destination, 0, i11);
            for (int i21 = 0; i21 < i19; i21++) {
                float[] fArr8 = fArr5[i21];
                float fM22158b = m22158b(destination, fArr8);
                for (int i22 = 0; i22 < i11; i22++) {
                    destination[i22] = destination[i22] - (fArr8[i22] * fM22158b);
                }
            }
            float fSqrt = (float) Math.sqrt(m22158b(destination, destination));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f11 = 1.0f / fSqrt;
            for (int i23 = 0; i23 < i11; i23++) {
                destination[i23] = destination[i23] * f11;
            }
            float[] fArr9 = fArr6[i19];
            int i24 = 0;
            while (i24 < i13) {
                fArr9[i24] = i24 < i19 ? 0.0f : m22158b(destination, fArr4[i24]);
                i24++;
            }
            i19++;
        }
        for (int i25 = i12; -1 < i25; i25--) {
            float fM22158b2 = m22158b(fArr5[i25], fArr2);
            float[] fArr10 = fArr6[i25];
            int i26 = i25 + 1;
            if (i26 <= i12) {
                int i27 = i12;
                while (true) {
                    fM22158b2 -= fArr10[i27] * fArr3[i27];
                    if (i27 != i26) {
                        i27--;
                    }
                }
            }
            fArr3[i25] = fM22158b2 / fArr10[i25];
        }
    }
}
