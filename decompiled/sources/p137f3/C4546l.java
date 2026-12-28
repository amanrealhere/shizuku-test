package p137f3;

import java.util.Arrays;

/* JADX INFO: renamed from: f3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4546l {

    /* JADX INFO: renamed from: a */
    public int[] f22305a;

    /* JADX INFO: renamed from: b */
    public int[] f22306b;

    /* JADX INFO: renamed from: c */
    public int f22307c;

    /* JADX INFO: renamed from: d */
    public int[] f22308d;

    /* JADX INFO: renamed from: e */
    public float[] f22309e;

    /* JADX INFO: renamed from: f */
    public int f22310f;

    /* JADX INFO: renamed from: g */
    public int[] f22311g;

    /* JADX INFO: renamed from: h */
    public String[] f22312h;

    /* JADX INFO: renamed from: i */
    public int f22313i;

    /* JADX INFO: renamed from: j */
    public int[] f22314j;

    /* JADX INFO: renamed from: k */
    public boolean[] f22315k;

    /* JADX INFO: renamed from: l */
    public int f22316l;

    /* JADX INFO: renamed from: a */
    public final void m11976a(float f11, int i11) {
        int i12 = this.f22310f;
        int[] iArr = this.f22308d;
        if (i12 >= iArr.length) {
            this.f22308d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f22309e;
            this.f22309e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f22308d;
        int i13 = this.f22310f;
        iArr2[i13] = i11;
        float[] fArr2 = this.f22309e;
        this.f22310f = i13 + 1;
        fArr2[i13] = f11;
    }

    /* JADX INFO: renamed from: b */
    public final void m11977b(int i11, int i12) {
        int i13 = this.f22307c;
        int[] iArr = this.f22305a;
        if (i13 >= iArr.length) {
            this.f22305a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f22306b;
            this.f22306b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f22305a;
        int i14 = this.f22307c;
        iArr3[i14] = i11;
        int[] iArr4 = this.f22306b;
        this.f22307c = i14 + 1;
        iArr4[i14] = i12;
    }

    /* JADX INFO: renamed from: c */
    public final void m11978c(int i11, String str) {
        int i12 = this.f22313i;
        int[] iArr = this.f22311g;
        if (i12 >= iArr.length) {
            this.f22311g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f22312h;
            this.f22312h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f22311g;
        int i13 = this.f22313i;
        iArr2[i13] = i11;
        String[] strArr2 = this.f22312h;
        this.f22313i = i13 + 1;
        strArr2[i13] = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m11979d(int i11, boolean z9) {
        int i12 = this.f22316l;
        int[] iArr = this.f22314j;
        if (i12 >= iArr.length) {
            this.f22314j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f22315k;
            this.f22315k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f22314j;
        int i13 = this.f22316l;
        iArr2[i13] = i11;
        boolean[] zArr2 = this.f22315k;
        this.f22316l = i13 + 1;
        zArr2[i13] = z9;
    }
}
