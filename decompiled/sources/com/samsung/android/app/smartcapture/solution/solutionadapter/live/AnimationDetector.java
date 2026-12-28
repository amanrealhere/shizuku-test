package com.samsung.android.app.smartcapture.solution.solutionadapter.live;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.Keep;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001:\u0001'J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0005\u0010\u0004J*\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u000b\u0010\fJh\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\rH\u0082 ¢\u0006\u0004\b\u001e\u0010\u001fJ(\u0010 \u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0082 ¢\u0006\u0004\b \u0010!J2\u0010#\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020\tH\u0082 ¢\u0006\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/live/AnimationDetector;", "", "", "nativeInit", "()V", "nativeRelease", "Landroid/graphics/Bitmap;", "image1", "image2", "", "offset", "nativeGetImageDiffMap", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;", "Landroid/graphics/Rect;", "rectToCompare", "resultRectOfImage1", "resultRectOfImage2", "minOverlappedAreaHeight", "", "imgMatchTolerance", "", "enableEarlyStop", "shouldPixelMatchOnly", "expectedTravelPx", "expectedTravelSlackPx", "nativeFindOverlappedArea", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Rect;IFZZII)I", "imgBeforeScroll", "imgAfterScroll", "approxScrollRect", "nativeDetectScrolledArea", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Landroid/graphics/Rect;", "nativeCompareImage", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Rect;)Z", "pixelDiffThreshold", "nativeGetImageDiffRect", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Rect;I)Landroid/graphics/Rect;", "useOldPath", "Z", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AnimationDetector {

    @Keep
    public final boolean useOldPath;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/live/AnimationDetector$Companion;", "", "<init>", "()V", "TAG", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        try {
            System.loadLibrary("JniScrollCapture");
        } catch (UnsatisfiedLinkError e2) {
            Log.m6502b("AnimationDetector", e2.getMessage());
        }
    }

    public AnimationDetector(boolean z9) {
        this.useOldPath = z9;
    }

    private final native boolean nativeCompareImage(Bitmap image1, Bitmap image2, Rect rectToCompare);

    private final native Rect nativeDetectScrolledArea(Bitmap imgBeforeScroll, Bitmap imgAfterScroll, Rect approxScrollRect);

    private final native int nativeFindOverlappedArea(Bitmap image1, Bitmap image2, Rect rectToCompare, Rect resultRectOfImage1, Rect resultRectOfImage2, int minOverlappedAreaHeight, float imgMatchTolerance, boolean enableEarlyStop, boolean shouldPixelMatchOnly, int expectedTravelPx, int expectedTravelSlackPx);

    private final native Bitmap nativeGetImageDiffMap(Bitmap image1, Bitmap image2, int offset);

    private final native Rect nativeGetImageDiffRect(Bitmap image1, Bitmap image2, Rect rectToCompare, int pixelDiffThreshold);

    private final native void nativeInit();

    private final native void nativeRelease();

    /* JADX INFO: renamed from: a */
    public final int m8099a(Bitmap image1, Bitmap bitmap, Rect rect, Rect resultRectOfImage1, Rect resultRectOfImage2, int i11, float f11, boolean z9, boolean z11, int i12, int i13) {
        AbstractC6405j.m14278f(image1, "image1");
        AbstractC6405j.m14278f(resultRectOfImage1, "resultRectOfImage1");
        AbstractC6405j.m14278f(resultRectOfImage2, "resultRectOfImage2");
        return nativeFindOverlappedArea(image1, bitmap, rect, resultRectOfImage1, resultRectOfImage2, i11, f11, z9, z11, i12, i13);
    }

    /* JADX INFO: renamed from: b */
    public final Rect m8100b(Bitmap image1, Bitmap bitmap, Rect rect) {
        AbstractC6405j.m14278f(image1, "image1");
        Rect rectNativeGetImageDiffRect = nativeGetImageDiffRect(image1, bitmap, rect, 0);
        Log.m6504d("AnimationDetector", "rect result from lib : " + rectNativeGetImageDiffRect);
        return rectNativeGetImageDiffRect;
    }
}
