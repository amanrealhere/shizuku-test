package p299m1;

import android.graphics.BlendModeColorFilter;

/* JADX INFO: renamed from: m1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C7059l {

    /* JADX INFO: renamed from: a */
    public static final C7059l f30202a = new C7059l();

    /* JADX INFO: renamed from: a */
    public final BlendModeColorFilter m15300a(long j11, int i11) {
        return new BlendModeColorFilter(AbstractC7044d0.m15280t(j11), AbstractC7044d0.m15277q(i11));
    }

    /* JADX INFO: renamed from: b */
    public final C7057k m15301b(BlendModeColorFilter blendModeColorFilter) {
        int i11;
        long jM15263b = AbstractC7044d0.m15263b(blendModeColorFilter.getColor());
        switch (AbstractC7037a.f30149a[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i11 = 0;
                break;
            case 2:
                i11 = 1;
                break;
            case 3:
                i11 = 2;
                break;
            case 4:
            default:
                i11 = 3;
                break;
            case 5:
                i11 = 4;
                break;
            case 6:
                i11 = 5;
                break;
            case 7:
                i11 = 6;
                break;
            case 8:
                i11 = 7;
                break;
            case 9:
                i11 = 8;
                break;
            case 10:
                i11 = 9;
                break;
            case 11:
                i11 = 10;
                break;
            case 12:
                i11 = 11;
                break;
            case 13:
                i11 = 12;
                break;
            case 14:
                i11 = 13;
                break;
            case 15:
                i11 = 14;
                break;
            case 16:
                i11 = 15;
                break;
            case 17:
                i11 = 16;
                break;
            case 18:
                i11 = 17;
                break;
            case 19:
                i11 = 18;
                break;
            case 20:
                i11 = 19;
                break;
            case 21:
                i11 = 20;
                break;
            case 22:
                i11 = 21;
                break;
            case 23:
                i11 = 22;
                break;
            case 24:
                i11 = 23;
                break;
            case 25:
                i11 = 24;
                break;
            case 26:
                i11 = 25;
                break;
            case 27:
                i11 = 26;
                break;
            case 28:
                i11 = 27;
                break;
            case 29:
                i11 = 28;
                break;
        }
        return new C7057k(jM15263b, i11, blendModeColorFilter);
    }
}
