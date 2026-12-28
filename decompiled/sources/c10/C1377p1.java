package c10;

import i10.AbstractC5603e;
import i10.C5601c;
import i10.C5602d;

/* JADX INFO: renamed from: c10.p1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1377p1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5591a;

    /* JADX INFO: renamed from: b */
    public int f5592b;

    /* JADX INFO: renamed from: c */
    public int f5593c;

    /* JADX INFO: renamed from: d */
    public int f5594d;

    /* JADX INFO: renamed from: e */
    public int f5595e;

    /* JADX INFO: renamed from: f */
    public int f5596f;

    /* JADX INFO: renamed from: a */
    public boolean m3051a() {
        int i11;
        int i12;
        int i13;
        int i14 = this.f5592b;
        int i15 = 2;
        if ((i14 & 7) != 0) {
            int i16 = this.f5595e;
            int i17 = this.f5593c;
            if (i16 > i17) {
                i13 = 1;
            } else {
                i13 = i16 == i17 ? 2 : 4;
            }
            if ((i13 & i14) == 0) {
                return false;
            }
        }
        if ((i14 & 112) != 0) {
            int i18 = this.f5595e;
            int i19 = this.f5594d;
            if (i18 > i19) {
                i12 = 1;
            } else {
                i12 = i18 == i19 ? 2 : 4;
            }
            if (((i12 << 4) & i14) == 0) {
                return false;
            }
        }
        if ((i14 & 1792) != 0) {
            int i21 = this.f5596f;
            int i22 = this.f5593c;
            if (i21 > i22) {
                i11 = 1;
            } else {
                i11 = i21 == i22 ? 2 : 4;
            }
            if (((i11 << 8) & i14) == 0) {
                return false;
            }
        }
        if ((i14 & 28672) != 0) {
            int i23 = this.f5596f;
            int i24 = this.f5594d;
            if (i23 > i24) {
                i15 = 1;
            } else if (i23 != i24) {
                i15 = 4;
            }
            if (((i15 << 12) & i14) == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC5603e m3052b() {
        switch (this.f5591a) {
            case 0:
                return new C5601c(this.f5592b, this.f5593c, this.f5594d, this.f5595e, this.f5596f);
            default:
                return new C5602d(this.f5592b, this.f5593c, this.f5594d, this.f5595e, this.f5596f);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m3053c() {
        switch (this.f5591a) {
            case 0:
                break;
        }
        return this.f5592b;
    }

    public /* synthetic */ C1377p1(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f5591a = i16;
        this.f5592b = i11;
        this.f5593c = i12;
        this.f5594d = i13;
        this.f5595e = i14;
        this.f5596f = i15;
    }
}
