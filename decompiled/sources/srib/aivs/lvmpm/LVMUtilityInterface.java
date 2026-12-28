package srib.aivs.lvmpm;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class LVMUtilityInterface {
    static {
        System.loadLibrary("SRIBLVMUtilityInterface");
    }

    private native void bitmapPatching(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, int i11);

    private native boolean dumpfacelandmarks(byte[] bArr, int i11, int i12);

    private native boolean facefilter(byte[] bArr, byte[] bArr2, int i11, int i12, float f11, float f12, float f13, float f14, int i13, String str);

    private native boolean facefilteraidraw(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, float f11, float f12);

    private native int[] getFaceCrops(Bitmap bitmap);

    private native boolean humansegfacefilter(byte[] bArr, byte[] bArr2, int i11, int i12);

    private native boolean inpaintingfilter(byte[] bArr, byte[] bArr2, int i11, int i12);

    private native boolean ishumanseg(byte[] bArr, int i11, int i12);

    private native boolean onlyfacefilter(byte[] bArr, byte[] bArr2, int i11, int i12, float f11, float f12, float f13, int i13);

    private native void padImageBackground(Bitmap bitmap, Bitmap bitmap2, int i11, int i12, int i13, int i14, int i15, int i16);

    private native byte[] patching(byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, int i12, int i13);

    private native boolean posthumanfacefilter(byte[] bArr, byte[] bArr2, int i11, int i12);

    private native void superResolution(Bitmap bitmap, Bitmap bitmap2, int i11);

    /* JADX INFO: renamed from: a */
    public final void m18670a(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Bitmap bitmap4, int i11) {
        bitmapPatching(bitmap, bitmap2, bitmap3, bitmap4, i11);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m18671b(Bitmap bitmap, Bitmap bitmap2, int i11, int i12) {
        return facefilteraidraw(bitmap, bitmap2, i11, i12, 0.5f, 0.45f);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18672c(byte[] bArr, byte[] bArr2, int i11, int i12) {
        return humansegfacefilter(bArr, bArr2, i11, i12);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18673d(int i11, int i12, byte[] bArr) {
        return ishumanseg(bArr, i11, i12);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18674e(byte[] bArr, byte[] bArr2, int i11, int i12) {
        return onlyfacefilter(bArr, bArr2, i11, i12, 0.75f, 0.23f, 3.0f, 40);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m18675f(byte[] bArr, byte[] bArr2, int i11, int i12) {
        return posthumanfacefilter(bArr, bArr2, i11, i12);
    }
}
