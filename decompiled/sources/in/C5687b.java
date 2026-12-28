package in;

import java.io.Serializable;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: in.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5687b implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    public final double[][] f25838a;

    /* JADX INFO: renamed from: b */
    public final int f25839b;

    /* JADX INFO: renamed from: c */
    public final int f25840c;

    public C5687b(int i11, int i12) {
        this.f25839b = i11;
        this.f25840c = i12;
        this.f25838a = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    public final double m13204a(int i11, int i12) {
        return this.f25838a[i11][i12];
    }

    public final Object clone() {
        int i11 = this.f25839b;
        int i12 = this.f25840c;
        C5687b c5687b = new C5687b(i11, i12);
        for (int i13 = 0; i13 < i11; i13++) {
            for (int i14 = 0; i14 < i12; i14++) {
                c5687b.f25838a[i13][i14] = this.f25838a[i13][i14];
            }
        }
        return c5687b;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < this.f25839b; i11++) {
            for (int i12 = 0; i12 < this.f25840c; i12++) {
                stringBuffer.append(m13204a(i11, i12));
                stringBuffer.append(" ");
            }
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    public C5687b(double[][] dArr) {
        this.f25839b = dArr.length;
        this.f25840c = dArr[0].length;
        for (int i11 = 0; i11 < this.f25839b; i11++) {
            if (dArr[i11].length != this.f25840c) {
                throw new IllegalArgumentException("All rows must have the same length.");
            }
        }
        this.f25838a = dArr;
    }
}
