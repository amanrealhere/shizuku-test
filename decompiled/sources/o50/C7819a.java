package o50;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.Arrays;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: o50.a */
/* JADX INFO: loaded from: classes2.dex */
public final enum C7819a extends EnumC7827i {
    private static final int CHANNEL_VALUE = 3;

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: f */
    public final Bitmap mo16551f(AbstractC8519b abstractC8519b) {
        abstractC8519b.m17622b();
        int[] iArr = abstractC8519b.f36096b;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        EnumC7827i enumC7827i = EnumC7827i.RGB;
        enumC7827i.m16561e(iArrCopyOf);
        enumC7827i.m16560d("getHeight()");
        enumC7827i.m16561e(iArrCopyOf);
        int i11 = enumC7827i.mo16553h(iArrCopyOf)[1];
        enumC7827i.m16560d("getWidth()");
        enumC7827i.m16561e(iArrCopyOf);
        int i12 = enumC7827i.mo16553h(iArrCopyOf)[2];
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i11, enumC7827i.mo16556k());
        int i13 = i12 * i11;
        int[] iArr2 = new int[i13];
        int[] iArrMo17626j = abstractC8519b.mo17626j();
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int i16 = iArrMo17626j[i14];
            int i17 = i14 + 2;
            int i18 = iArrMo17626j[i14 + 1];
            i14 += 3;
            iArr2[i15] = Color.rgb(i16, i18, iArrMo17626j[i17]);
        }
        bitmapCreateBitmap.setPixels(iArr2, 0, i12, 0, 0, i12, i11);
        return bitmapCreateBitmap;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: g */
    public final int mo16552g() {
        return 3;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: h */
    public final int[] mo16553h(int[] iArr) {
        int length = iArr.length;
        if (length == 3) {
            return EnumC7827i.m16557a(0, iArr);
        }
        if (length == 4) {
            return iArr;
        }
        throw new IllegalArgumentException("The shape of a RGB image should be (h, w, c) or (1, h, w, c), and channels representing R, G, B in order. The provided image shape is " + Arrays.toString(iArr));
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: i */
    public final int mo16554i(int i11, int i12) {
        return i11 * i12 * 3;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: j */
    public final String mo16555j() {
        return "The shape of a RGB image should be (h, w, c) or (1, h, w, c), and channels representing R, G, B in order. ";
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: k */
    public final Bitmap.Config mo16556k() {
        return Bitmap.Config.ARGB_8888;
    }
}
