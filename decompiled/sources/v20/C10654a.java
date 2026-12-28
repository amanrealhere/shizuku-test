package v20;

import b50.AbstractC1064d;
import p578y9.AbstractC12467ja;

/* JADX INFO: renamed from: v20.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10654a {

    /* JADX INFO: renamed from: a */
    public int f42535a;

    /* JADX INFO: renamed from: b */
    public int f42536b;

    /* JADX INFO: renamed from: c */
    public int f42537c;

    /* JADX INFO: renamed from: d */
    public int f42538d;

    /* JADX INFO: renamed from: e */
    public int f42539e;

    /* JADX INFO: renamed from: f */
    public int f42540f;

    /* JADX INFO: renamed from: g */
    public int f42541g;

    /* JADX INFO: renamed from: h */
    public C10658e f42542h;

    /* JADX INFO: renamed from: i */
    public boolean f42543i;

    /* JADX INFO: renamed from: j */
    public boolean f42544j;

    /* JADX INFO: renamed from: b */
    public static void m19991b(int i11, byte[] bArr, long[] jArr) {
        int i12 = i11 & (-8);
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i14 < i12) {
            jArr[i15] = AbstractC1064d.m2625M(i14, bArr);
            i14 += 8;
            i15++;
        }
        if (i14 < i11) {
            long j11 = 0;
            while (i14 < i11) {
                j11 |= (((long) bArr[i14]) & 255) << i13;
                i13 += 8;
                i14++;
            }
            jArr[i15] = j11;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m19992c(int i11, byte[] bArr, long[] jArr) {
        int i12 = i11 & (-8);
        int i13 = 0;
        int i14 = 0;
        while (i13 < i12) {
            AbstractC12467ja.m21983a(jArr[i14], i13, bArr);
            i13 += 8;
            i14++;
        }
        if (i13 < i11) {
            long j11 = jArr[i14];
            while (i13 < i11) {
                bArr[i13] = (byte) j11;
                j11 >>>= 8;
                i13++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m19993a() {
        int i11 = this.f42539e;
        return this.f42543i ? ((this.f42535a / 8) - ((i11 - 1) / 8)) * i11 : (i11 * this.f42540f) / 8;
    }
}
