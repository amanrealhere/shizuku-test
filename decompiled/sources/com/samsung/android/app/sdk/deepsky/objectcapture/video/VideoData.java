package com.samsung.android.app.sdk.deepsky.objectcapture.video;

import android.graphics.Bitmap;
import android.graphics.PointF;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoData;", "", "bitmap", "Landroid/graphics/Bitmap;", "point", "Landroid/graphics/PointF;", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/PointF;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getPoint", "()Landroid/graphics/PointF;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class VideoData {
    private final Bitmap bitmap;
    private final PointF point;

    public VideoData(Bitmap bitmap, PointF point) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(point, "point");
        this.bitmap = bitmap;
        this.point = point;
    }

    public static /* synthetic */ VideoData copy$default(VideoData videoData, Bitmap bitmap, PointF pointF, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bitmap = videoData.bitmap;
        }
        if ((i11 & 2) != 0) {
            pointF = videoData.point;
        }
        return videoData.copy(bitmap, pointF);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PointF getPoint() {
        return this.point;
    }

    public final VideoData copy(Bitmap bitmap, PointF point) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(point, "point");
        return new VideoData(bitmap, point);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoData)) {
            return false;
        }
        VideoData videoData = (VideoData) other;
        return AbstractC6405j.m14274b(this.bitmap, videoData.bitmap) && AbstractC6405j.m14274b(this.point, videoData.point);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final PointF getPoint() {
        return this.point;
    }

    public int hashCode() {
        return this.point.hashCode() + (this.bitmap.hashCode() * 31);
    }

    public String toString() {
        return "VideoData(bitmap=" + this.bitmap + ", point=" + this.point + ")";
    }
}
