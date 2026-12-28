package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b%\b\u0080\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010)R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010&\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010)R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010&\u001a\u0004\b1\u0010\u0017\"\u0004\b2\u0010)R\"\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010&\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010)R\"\u0010\r\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010,\u001a\u0004\b<\u0010.\"\u0004\b=\u00100¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/ImageInfo;", "", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/RectF;", "imageRect", "", "imageWidth", "imageHeight", "", "imageRatio", "barcodeImageWidth", "barcodeImageHeight", "barcodeImageRatio", "Landroid/graphics/Point;", "centerOffset", ImageConst.ImageUpscaleConst.KEY_SCALE_FACTOR, "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/RectF;IIFIIFLandroid/graphics/Point;F)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/RectF;", "getImageRect", "()Landroid/graphics/RectF;", "setImageRect", "(Landroid/graphics/RectF;)V", "I", "getImageWidth", "setImageWidth", "(I)V", "getImageHeight", "setImageHeight", "F", "getImageRatio", "()F", "setImageRatio", "(F)V", "getBarcodeImageWidth", "setBarcodeImageWidth", "getBarcodeImageHeight", "setBarcodeImageHeight", "getBarcodeImageRatio", "setBarcodeImageRatio", "Landroid/graphics/Point;", "getCenterOffset", "()Landroid/graphics/Point;", "setCenterOffset", "(Landroid/graphics/Point;)V", "getScaleFactor", "setScaleFactor", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ImageInfo {
    private int barcodeImageHeight;
    private float barcodeImageRatio;
    private int barcodeImageWidth;
    private Bitmap bitmap;
    private Point centerOffset;
    private int imageHeight;
    private float imageRatio;
    private RectF imageRect;
    private int imageWidth;
    private float scaleFactor;

    public ImageInfo(Bitmap bitmap, RectF imageRect, int i11, int i12, float f11, int i13, int i14, float f12, Point centerOffset, float f13) {
        AbstractC6405j.m14278f(imageRect, "imageRect");
        AbstractC6405j.m14278f(centerOffset, "centerOffset");
        this.bitmap = bitmap;
        this.imageRect = imageRect;
        this.imageWidth = i11;
        this.imageHeight = i12;
        this.imageRatio = f11;
        this.barcodeImageWidth = i13;
        this.barcodeImageHeight = i14;
        this.barcodeImageRatio = f12;
        this.centerOffset = centerOffset;
        this.scaleFactor = f13;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageInfo)) {
            return false;
        }
        ImageInfo imageInfo = (ImageInfo) other;
        return AbstractC6405j.m14274b(this.bitmap, imageInfo.bitmap) && AbstractC6405j.m14274b(this.imageRect, imageInfo.imageRect) && this.imageWidth == imageInfo.imageWidth && this.imageHeight == imageInfo.imageHeight && Float.compare(this.imageRatio, imageInfo.imageRatio) == 0 && this.barcodeImageWidth == imageInfo.barcodeImageWidth && this.barcodeImageHeight == imageInfo.barcodeImageHeight && Float.compare(this.barcodeImageRatio, imageInfo.barcodeImageRatio) == 0 && AbstractC6405j.m14274b(this.centerOffset, imageInfo.centerOffset) && Float.compare(this.scaleFactor, imageInfo.scaleFactor) == 0;
    }

    public final int getBarcodeImageHeight() {
        return this.barcodeImageHeight;
    }

    public final float getBarcodeImageRatio() {
        return this.barcodeImageRatio;
    }

    public final int getBarcodeImageWidth() {
        return this.barcodeImageWidth;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final Point getCenterOffset() {
        return this.centerOffset;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final float getImageRatio() {
        return this.imageRatio;
    }

    public final RectF getImageRect() {
        return this.imageRect;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final float getScaleFactor() {
        return this.scaleFactor;
    }

    public int hashCode() {
        Bitmap bitmap = this.bitmap;
        return Float.hashCode(this.scaleFactor) + ((this.centerOffset.hashCode() + AbstractC0073a.m149a(this.barcodeImageRatio, AbstractC2834b.m8485b(this.barcodeImageHeight, AbstractC2834b.m8485b(this.barcodeImageWidth, AbstractC0073a.m149a(this.imageRatio, AbstractC2834b.m8485b(this.imageHeight, AbstractC2834b.m8485b(this.imageWidth, (this.imageRect.hashCode() + ((bitmap == null ? 0 : bitmap.hashCode()) * 31)) * 31, 31), 31), 31), 31), 31), 31)) * 31);
    }

    public final void setBarcodeImageHeight(int i11) {
        this.barcodeImageHeight = i11;
    }

    public final void setBarcodeImageRatio(float f11) {
        this.barcodeImageRatio = f11;
    }

    public final void setBarcodeImageWidth(int i11) {
        this.barcodeImageWidth = i11;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final void setCenterOffset(Point point) {
        AbstractC6405j.m14278f(point, "<set-?>");
        this.centerOffset = point;
    }

    public final void setImageHeight(int i11) {
        this.imageHeight = i11;
    }

    public final void setImageRatio(float f11) {
        this.imageRatio = f11;
    }

    public final void setImageRect(RectF rectF) {
        AbstractC6405j.m14278f(rectF, "<set-?>");
        this.imageRect = rectF;
    }

    public final void setImageWidth(int i11) {
        this.imageWidth = i11;
    }

    public final void setScaleFactor(float f11) {
        this.scaleFactor = f11;
    }

    public String toString() {
        Bitmap bitmap = this.bitmap;
        RectF rectF = this.imageRect;
        int i11 = this.imageWidth;
        int i12 = this.imageHeight;
        float f11 = this.imageRatio;
        int i13 = this.barcodeImageWidth;
        int i14 = this.barcodeImageHeight;
        float f12 = this.barcodeImageRatio;
        Point point = this.centerOffset;
        float f13 = this.scaleFactor;
        StringBuilder sb2 = new StringBuilder("ImageInfo(bitmap=");
        sb2.append(bitmap);
        sb2.append(", imageRect=");
        sb2.append(rectF);
        sb2.append(", imageWidth=");
        AbstractC6317a.m14178v(sb2, i11, ", imageHeight=", i12, ", imageRatio=");
        sb2.append(f11);
        sb2.append(", barcodeImageWidth=");
        sb2.append(i13);
        sb2.append(", barcodeImageHeight=");
        sb2.append(i14);
        sb2.append(", barcodeImageRatio=");
        sb2.append(f12);
        sb2.append(", centerOffset=");
        sb2.append(point);
        sb2.append(", scaleFactor=");
        sb2.append(f13);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ ImageInfo(Bitmap bitmap, RectF rectF, int i11, int i12, float f11, int i13, int i14, float f12, Point point, float f13, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : bitmap, (i15 & 2) != 0 ? new RectF() : rectF, (i15 & 4) != 0 ? -1 : i11, (i15 & 8) != 0 ? -1 : i12, (i15 & 16) != 0 ? 1.0f : f11, (i15 & 32) != 0 ? -1 : i13, (i15 & 64) != 0 ? -1 : i14, (i15 & 128) != 0 ? 1.0f : f12, (i15 & 256) != 0 ? new Point() : point, (i15 & 512) != 0 ? 1.0f : f13);
    }
}
