package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.data;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J=\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/data/ImageInfo;", "", "bitmap", "Landroid/graphics/Bitmap;", "bitmapRectInScreen", "Landroid/graphics/RectF;", "imageHeight", "", "imageWidth", "imageRatio", "", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;IIF)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "getBitmapRectInScreen", "()Landroid/graphics/RectF;", "setBitmapRectInScreen", "(Landroid/graphics/RectF;)V", "getImageHeight", "()I", "setImageHeight", "(I)V", "getImageWidth", "setImageWidth", "getImageRatio", "()F", "setImageRatio", "(F)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ImageInfo {
    private Bitmap bitmap;
    private RectF bitmapRectInScreen;
    private int imageHeight;
    private float imageRatio;
    private int imageWidth;

    public ImageInfo() {
        this(null, null, 0, 0, 0.0f, 31, null);
    }

    public static /* synthetic */ ImageInfo copy$default(ImageInfo imageInfo, Bitmap bitmap, RectF rectF, int i11, int i12, float f11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            bitmap = imageInfo.bitmap;
        }
        if ((i13 & 2) != 0) {
            rectF = imageInfo.bitmapRectInScreen;
        }
        if ((i13 & 4) != 0) {
            i11 = imageInfo.imageHeight;
        }
        if ((i13 & 8) != 0) {
            i12 = imageInfo.imageWidth;
        }
        if ((i13 & 16) != 0) {
            f11 = imageInfo.imageRatio;
        }
        float f12 = f11;
        int i14 = i11;
        return imageInfo.copy(bitmap, rectF, i14, i12, f12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RectF getBitmapRectInScreen() {
        return this.bitmapRectInScreen;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getImageHeight() {
        return this.imageHeight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getImageWidth() {
        return this.imageWidth;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final ImageInfo copy(Bitmap bitmap, RectF bitmapRectInScreen, int imageHeight, int imageWidth, float imageRatio) {
        AbstractC6405j.m14278f(bitmapRectInScreen, "bitmapRectInScreen");
        return new ImageInfo(bitmap, bitmapRectInScreen, imageHeight, imageWidth, imageRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) other;
        return AbstractC6405j.m14274b(this.bitmap, imageInfo.bitmap) && AbstractC6405j.m14274b(this.bitmapRectInScreen, imageInfo.bitmapRectInScreen) && this.imageHeight == imageInfo.imageHeight && this.imageWidth == imageInfo.imageWidth && Float.compare(this.imageRatio, imageInfo.imageRatio) == 0;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final RectF getBitmapRectInScreen() {
        return this.bitmapRectInScreen;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public int hashCode() {
        Bitmap bitmap = this.bitmap;
        return Float.hashCode(this.imageRatio) + AbstractC2834b.m8485b(this.imageWidth, AbstractC2834b.m8485b(this.imageHeight, (this.bitmapRectInScreen.hashCode() + ((bitmap == null ? 0 : bitmap.hashCode()) * 31)) * 31, 31), 31);
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setBitmapRectInScreen(RectF rectF) {
        AbstractC6405j.m14278f(rectF, "<set-?>");
        this.bitmapRectInScreen = rectF;
    }

    public final void setImageHeight(int i11) {
        this.imageHeight = i11;
    }

    public final void setImageRatio(float f11) {
        this.imageRatio = f11;
    }

    public final void setImageWidth(int i11) {
        this.imageWidth = i11;
    }

    public String toString() {
        Bitmap bitmap = this.bitmap;
        RectF rectF = this.bitmapRectInScreen;
        int i11 = this.imageHeight;
        int i12 = this.imageWidth;
        float f11 = this.imageRatio;
        StringBuilder sb2 = new StringBuilder("ImageInfo(bitmap=");
        sb2.append(bitmap);
        sb2.append(", bitmapRectInScreen=");
        sb2.append(rectF);
        sb2.append(", imageHeight=");
        AbstractC6317a.m14178v(sb2, i11, ", imageWidth=", i12, ", imageRatio=");
        sb2.append(f11);
        sb2.append(")");
        return sb2.toString();
    }

    public ImageInfo(Bitmap bitmap, RectF bitmapRectInScreen, int i11, int i12, float f11) {
        AbstractC6405j.m14278f(bitmapRectInScreen, "bitmapRectInScreen");
        this.bitmap = bitmap;
        this.bitmapRectInScreen = bitmapRectInScreen;
        this.imageHeight = i11;
        this.imageWidth = i12;
        this.imageRatio = f11;
    }

    public /* synthetic */ ImageInfo(Bitmap bitmap, RectF rectF, int i11, int i12, float f11, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : bitmap, (i13 & 2) != 0 ? new RectF() : rectF, (i13 & 4) != 0 ? -1 : i11, (i13 & 8) != 0 ? -1 : i12, (i13 & 16) != 0 ? 1.0f : f11);
    }
}
