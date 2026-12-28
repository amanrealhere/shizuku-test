package srib.aivs.lvmpm;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class LVMInterface {

    /* JADX INFO: renamed from: a */
    public long f39106a;

    static {
        System.loadLibrary("SRIBLVMInterface");
    }

    public native void cancel(long j11);

    public native String getPackageVersion();

    public native long initialize(int i11, String str);

    public native void release(long j11);

    public native void runInoutpainting(long j11, Bitmap bitmap, Bitmap bitmap2);

    public native byte[] runInoutpaintingBuf(long j11, byte[] bArr, byte[] bArr2, int i11, int i12, int i13);

    public native void runWallpaper(long j11, Bitmap bitmap, int i11, int i12, Bitmap bitmap2, Bitmap bitmap3);

    public native void runWallpaperAsync(long j11, Bitmap bitmap, int i11, int i12, Bitmap bitmap2, Bitmap bitmap3);

    public native void runWallpaperMaskAsync(long j11, Bitmap bitmap, Bitmap bitmap2, int i11, int i12, Bitmap bitmap3, Bitmap bitmap4);

    public native void runWallpaperMix(long j11, Bitmap bitmap, Bitmap bitmap2, int i11, int i12, Bitmap bitmap3);
}
