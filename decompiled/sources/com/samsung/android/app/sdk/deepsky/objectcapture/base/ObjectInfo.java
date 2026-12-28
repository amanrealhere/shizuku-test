package com.samsung.android.app.sdk.deepsky.objectcapture.base;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectInfo;", "", "objBitmap", "Landroid/graphics/Bitmap;", "boundRect", "Landroid/graphics/Rect;", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Rect;)V", "getObjBitmap", "()Landroid/graphics/Bitmap;", "getBoundRect", "()Landroid/graphics/Rect;", "isNotEmptyPixelOrNull", "", "touchPoint", "Landroid/graphics/Point;", "isNotEmptyPixelOrNull$deepsky_sdk_objectcapture_9_5_9_release", "(Landroid/graphics/Point;)Ljava/lang/Boolean;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class ObjectInfo {
    private final Rect boundRect;
    private final Bitmap objBitmap;

    public ObjectInfo(Bitmap objBitmap, Rect boundRect) {
        AbstractC6405j.m14278f(objBitmap, "objBitmap");
        AbstractC6405j.m14278f(boundRect, "boundRect");
        this.objBitmap = objBitmap;
        this.boundRect = boundRect;
    }

    public static /* synthetic */ ObjectInfo copy$default(ObjectInfo objectInfo, Bitmap bitmap, Rect rect, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bitmap = objectInfo.objBitmap;
        }
        if ((i11 & 2) != 0) {
            rect = objectInfo.boundRect;
        }
        return objectInfo.copy(bitmap, rect);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getObjBitmap() {
        return this.objBitmap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rect getBoundRect() {
        return this.boundRect;
    }

    public final ObjectInfo copy(Bitmap objBitmap, Rect boundRect) {
        AbstractC6405j.m14278f(objBitmap, "objBitmap");
        AbstractC6405j.m14278f(boundRect, "boundRect");
        return new ObjectInfo(objBitmap, boundRect);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ObjectInfo)) {
            return false;
        }
        ObjectInfo objectInfo = (ObjectInfo) other;
        return AbstractC6405j.m14274b(this.objBitmap, objectInfo.objBitmap) && AbstractC6405j.m14274b(this.boundRect, objectInfo.boundRect);
    }

    public final Rect getBoundRect() {
        return this.boundRect;
    }

    public final Bitmap getObjBitmap() {
        return this.objBitmap;
    }

    public int hashCode() {
        return this.boundRect.hashCode() + (this.objBitmap.hashCode() * 31);
    }

    public final Boolean isNotEmptyPixelOrNull$deepsky_sdk_objectcapture_9_5_9_release(Point touchPoint) {
        AbstractC6405j.m14278f(touchPoint, "touchPoint");
        if (!this.boundRect.contains(touchPoint.x, touchPoint.y)) {
            return null;
        }
        Point point = new Point(touchPoint);
        Rect rect = this.boundRect;
        point.offset(-rect.left, -rect.top);
        return Boolean.valueOf(this.objBitmap.getPixel(point.x, point.y) != 0);
    }

    public String toString() {
        return "ObjectInfo(objBitmap=" + this.objBitmap + ", boundRect=" + this.boundRect + ")";
    }
}
