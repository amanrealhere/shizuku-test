package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.data;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/data/SelectableObject;", "", "index", "", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(ILandroid/graphics/Rect;Landroid/graphics/Bitmap;)V", "getIndex", "()I", "setIndex", "(I)V", "getRect", "()Landroid/graphics/Rect;", "setRect", "(Landroid/graphics/Rect;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "setBitmap", "(Landroid/graphics/Bitmap;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final /* data */ class SelectableObject {
    private Bitmap bitmap;
    private int index;
    private Rect rect;

    public SelectableObject(int i11, Rect rect, Bitmap bitmap) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        this.index = i11;
        this.rect = rect;
        this.bitmap = bitmap;
    }

    public static /* synthetic */ SelectableObject copy$default(SelectableObject selectableObject, int i11, Rect rect, Bitmap bitmap, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = selectableObject.index;
        }
        if ((i12 & 2) != 0) {
            rect = selectableObject.rect;
        }
        if ((i12 & 4) != 0) {
            bitmap = selectableObject.bitmap;
        }
        return selectableObject.copy(i11, rect, bitmap);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Rect getRect() {
        return this.rect;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final SelectableObject copy(int index, Rect rect, Bitmap bitmap) {
        AbstractC6405j.m14278f(rect, "rect");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        return new SelectableObject(index, rect, bitmap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectableObject)) {
            return false;
        }
        SelectableObject selectableObject = (SelectableObject) other;
        return this.index == selectableObject.index && AbstractC6405j.m14274b(this.rect, selectableObject.rect) && AbstractC6405j.m14274b(this.bitmap, selectableObject.bitmap);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final int getIndex() {
        return this.index;
    }

    public final Rect getRect() {
        return this.rect;
    }

    public int hashCode() {
        return this.bitmap.hashCode() + ((this.rect.hashCode() + (Integer.hashCode(this.index) * 31)) * 31);
    }

    public final void setBitmap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "<set-?>");
        this.bitmap = bitmap;
    }

    public final void setIndex(int i11) {
        this.index = i11;
    }

    public final void setRect(Rect rect) {
        AbstractC6405j.m14278f(rect, "<set-?>");
        this.rect = rect;
    }

    public String toString() {
        return "SelectableObject(index=" + this.index + ", rect=" + this.rect + ", bitmap=" + this.bitmap + ")";
    }
}
