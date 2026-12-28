package o50;

import android.graphics.Bitmap;
import java.util.Arrays;
import org.tensorflow.lite.EnumC7962a;
import q50.AbstractC8519b;

/* JADX INFO: renamed from: o50.b */
/* JADX INFO: loaded from: classes2.dex */
public final enum C7820b extends EnumC7827i {
    private static final int CHANNEL_VALUE = 1;

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: f */
    public final Bitmap mo16551f(AbstractC8519b abstractC8519b) {
        EnumC7962a enumC7962aMo17624h = abstractC8519b.mo17624h();
        EnumC7962a enumC7962a = EnumC7962a.UINT8;
        if (enumC7962aMo17624h != enumC7962a) {
            abstractC8519b = AbstractC8519b.m17620g(abstractC8519b, enumC7962a);
        }
        abstractC8519b.m17622b();
        int[] iArr = abstractC8519b.f36096b;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        EnumC7827i enumC7827i = EnumC7827i.GRAYSCALE;
        enumC7827i.m16561e(iArrCopyOf);
        enumC7827i.m16560d("getWidth()");
        enumC7827i.m16561e(iArrCopyOf);
        int i11 = enumC7827i.mo16553h(iArrCopyOf)[2];
        enumC7827i.m16560d("getHeight()");
        enumC7827i.m16561e(iArrCopyOf);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, enumC7827i.mo16553h(iArrCopyOf)[1], enumC7827i.mo16556k());
        abstractC8519b.f36095a.rewind();
        bitmapCreateBitmap.copyPixelsFromBuffer(abstractC8519b.f36095a);
        return bitmapCreateBitmap;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: g */
    public final int mo16552g() {
        return 1;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: h */
    public final int[] mo16553h(int[] iArr) {
        int length = iArr.length;
        if (length == 2) {
            return EnumC7827i.m16557a(3, EnumC7827i.m16557a(0, iArr));
        }
        if (length == 4) {
            return iArr;
        }
        throw new IllegalArgumentException("The shape of a grayscale image should be (h, w) or (1, h, w, 1). The provided image shape is " + Arrays.toString(iArr));
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: i */
    public final int mo16554i(int i11, int i12) {
        return i11 * i12;
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: j */
    public final String mo16555j() {
        return "The shape of a grayscale image should be (h, w) or (1, h, w, 1). ";
    }

    @Override // o50.EnumC7827i
    /* JADX INFO: renamed from: k */
    public final Bitmap.Config mo16556k() {
        return Bitmap.Config.ALPHA_8;
    }
}
