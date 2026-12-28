package p185h5;

import com.google.protobuf.EnumC1814f0;

/* JADX INFO: renamed from: h5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C5317a {

    /* JADX INFO: renamed from: a */
    public final int f24663a;

    /* JADX INFO: renamed from: b */
    public int f24664b;

    /* JADX INFO: renamed from: c */
    public int f24665c;

    /* JADX INFO: renamed from: d */
    public int f24666d;

    /* JADX INFO: renamed from: e */
    public int f24667e;

    /* JADX INFO: renamed from: f */
    public int f24668f;

    /* JADX INFO: renamed from: g */
    public int f24669g;

    /* JADX INFO: renamed from: h */
    public int f24670h;

    /* JADX INFO: renamed from: i */
    public int f24671i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C5318b f24672j;

    public C5317a(C5318b c5318b, int i11, int i12) {
        this.f24672j = c5318b;
        this.f24663a = i11;
        this.f24664b = i12;
        m12788a();
    }

    /* JADX INFO: renamed from: a */
    public final void m12788a() {
        C5318b c5318b = this.f24672j;
        int[] iArr = c5318b.f24674a;
        int[] iArr2 = c5318b.f24675b;
        int i11 = EnumC1814f0.EDITION_MAX_VALUE;
        int i12 = Integer.MIN_VALUE;
        int i13 = Integer.MIN_VALUE;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = Integer.MAX_VALUE;
        int i17 = Integer.MIN_VALUE;
        for (int i18 = this.f24663a; i18 <= this.f24664b; i18++) {
            int i19 = iArr[i18];
            i14 += iArr2[i19];
            int i21 = (i19 >> 10) & 31;
            int i22 = (i19 >> 5) & 31;
            int i23 = i19 & 31;
            if (i21 > i17) {
                i17 = i21;
            }
            if (i21 < i11) {
                i11 = i21;
            }
            if (i22 > i12) {
                i12 = i22;
            }
            if (i22 < i15) {
                i15 = i22;
            }
            if (i23 > i13) {
                i13 = i23;
            }
            if (i23 < i16) {
                i16 = i23;
            }
        }
        this.f24666d = i11;
        this.f24667e = i17;
        this.f24668f = i15;
        this.f24669g = i12;
        this.f24670h = i16;
        this.f24671i = i13;
        this.f24665c = i14;
    }

    /* JADX INFO: renamed from: b */
    public final int m12789b() {
        return ((this.f24671i - this.f24670h) + 1) * ((this.f24669g - this.f24668f) + 1) * ((this.f24667e - this.f24666d) + 1);
    }
}
