package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p257k3.AbstractC6317a;
import srib.vizinsight.dvs.DVS;
import srib.vizinsight.dvs.DVSConfig;
import srib.vizinsight.dvs.DVSegmenter;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J\u001e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019J\b\u0010\u001b\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010 \u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoClipper;", "", "<init>", "()V", "dvsConfig", "Lsrib/vizinsight/dvs/DVSConfig;", "isAnimatedBitmap", "", "videoData", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "getVideoData", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "setVideoData", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;)V", "isSupportedPoint", "()Z", "setSupportedPoint", "(Z)V", "updateAnimatedBitmapInfo", "", "isAnimated", "updateClippedImageInformation", "bitmap", "Landroid/graphics/Bitmap;", "x", "", "y", "supportVideoClipper", "isDetectedBoxes", "segment", "Lsrib/vizinsight/dvs/DVS;", "abort", "finish", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class VideoClipper {
    public static final String NOT_SUPPORTED_MODEL = "";
    public static final int SELECT_ALL_POSITION = -1;
    public static final String TAG = "VideoClipper";
    private final DVSConfig dvsConfig;
    private boolean isAnimatedBitmap;
    private boolean isSupportedPoint;
    private VideoData videoData;

    public VideoClipper() {
        DVSConfig dVSConfig = new DVSConfig();
        this.dvsConfig = dVSConfig;
        dVSConfig.setDetectThreshold(dVSConfig.getDetectThreshold());
        dVSConfig.setQualityThreshold(dVSConfig.getQualityThreshold());
        dVSConfig.setSegmentThreshold(dVSConfig.getSegmentThreshold());
        dVSConfig.setMaxPass(dVSConfig.getMaxPass());
    }

    private final boolean isDetectedBoxes(DVS segment) {
        Bitmap bitmap;
        VideoData videoData;
        PointF point;
        VideoData videoData2 = this.videoData;
        if (videoData2 == null || (bitmap = videoData2.getBitmap()) == null || (videoData = this.videoData) == null || (point = videoData.getPoint()) == null) {
            return false;
        }
        Log.i("VideoClipper", AbstractC6317a.m14167k("isDetectedBoxes : [", " , ", "]", (int) point.x, (int) point.y));
        return segment.DVSDetectCheck(bitmap, (int) point.x, (int) point.y, bitmap.getWidth(), bitmap.getHeight());
    }

    private final boolean supportVideoClipper() {
        boolean zIsDetectedBoxes = false;
        if (!this.isAnimatedBitmap) {
            Log.w("VideoClipper", "this bitmap is not animated bitmap.");
            return false;
        }
        Rune rune = Rune.INSTANCE;
        if (!rune.getSUPPORT_VIDEO_CLIPPER()) {
            Log.w("VideoClipper", "videoClipper not support native AI feature");
            return false;
        }
        if (!rune.getSUPPORT_DETECT_VIDEO_CLIPPER()) {
            Log.w("VideoClipper", "videoClipper Model is not supported");
            return false;
        }
        boolean zDVSCheckConfig = new DVS().DVSCheckConfig(this.dvsConfig);
        Log.i("VideoClipper", "supportVideoClipper : " + zDVSCheckConfig);
        if (zDVSCheckConfig) {
            DVS segmenter = DVSegmenter.getSegmenter(this.dvsConfig);
            AbstractC6405j.m14275c(segmenter);
            zIsDetectedBoxes = isDetectedBoxes(segmenter);
            DVSegmenter.releaseSegmenter();
        }
        Log.i("VideoClipper", "shouldContainRectArea : " + zIsDetectedBoxes);
        return zIsDetectedBoxes;
    }

    public final void abort() {
        DVSegmenter.abortSegmenter();
    }

    public final void finish() {
        Bitmap bitmap;
        VideoData videoData = this.videoData;
        if (videoData != null && (bitmap = videoData.getBitmap()) != null) {
            bitmap.recycle();
        }
        this.videoData = null;
        this.isAnimatedBitmap = false;
    }

    public final VideoData getVideoData() {
        return this.videoData;
    }

    /* JADX INFO: renamed from: isSupportedPoint, reason: from getter */
    public final boolean getIsSupportedPoint() {
        return this.isSupportedPoint;
    }

    public final void setSupportedPoint(boolean z9) {
        this.isSupportedPoint = z9;
    }

    public final void setVideoData(VideoData videoData) {
        this.videoData = videoData;
    }

    public final void updateAnimatedBitmapInfo(boolean isAnimated) {
        this.isAnimatedBitmap = isAnimated;
    }

    public final void updateClippedImageInformation(Bitmap bitmap, float x2, float y6) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.videoData = new VideoData(bitmap, new PointF(x2, y6));
        this.isSupportedPoint = supportVideoClipper();
    }
}
