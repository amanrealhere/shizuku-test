package com.samsung.android.vexfwk.sdk.imagecaption;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionProcessParam;", "", "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "Builder", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageCaptionProcessParam {
    private final Bitmap bitmap;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionProcessParam$Builder;", "", "<init>", "()V", "bitmap", "Landroid/graphics/Bitmap;", "setBitmap", "value", "build", "Lcom/samsung/android/vexfwk/sdk/imagecaption/VexFwkImageCaptionProcessParam;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Builder {
        private Bitmap bitmap;

        public final VexFwkImageCaptionProcessParam build() {
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                return new VexFwkImageCaptionProcessParam(bitmap, null);
            }
            throw new IllegalArgumentException("bitmap is required");
        }

        public final Builder setBitmap(Bitmap value) {
            AbstractC6405j.m14278f(value, "value");
            this.bitmap = value;
            return this;
        }
    }

    public /* synthetic */ VexFwkImageCaptionProcessParam(Bitmap bitmap, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    private VexFwkImageCaptionProcessParam(Bitmap bitmap) {
        this.bitmap = bitmap;
    }
}
