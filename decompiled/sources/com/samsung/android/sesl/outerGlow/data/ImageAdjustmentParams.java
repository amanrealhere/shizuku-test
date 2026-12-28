package com.samsung.android.sesl.outerGlow.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/ImageAdjustmentParams;", "", "saturation", "", "brightness", "contrast", "(FFF)V", "getBrightness", "()F", "getContrast", "getSaturation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class ImageAdjustmentParams {
    private final float brightness;
    private final float contrast;
    private final float saturation;

    public ImageAdjustmentParams() {
        this(0.0f, 0.0f, 0.0f, 7, null);
    }

    public static /* synthetic */ ImageAdjustmentParams copy$default(ImageAdjustmentParams imageAdjustmentParams, float f11, float f12, float f13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = imageAdjustmentParams.saturation;
        }
        if ((i11 & 2) != 0) {
            f12 = imageAdjustmentParams.brightness;
        }
        if ((i11 & 4) != 0) {
            f13 = imageAdjustmentParams.contrast;
        }
        return imageAdjustmentParams.copy(f11, f12, f13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSaturation() {
        return this.saturation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getBrightness() {
        return this.brightness;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getContrast() {
        return this.contrast;
    }

    public final ImageAdjustmentParams copy(float saturation, float brightness, float contrast) {
        return new ImageAdjustmentParams(saturation, brightness, contrast);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageAdjustmentParams)) {
            return false;
        }
        ImageAdjustmentParams imageAdjustmentParams = (ImageAdjustmentParams) other;
        return Float.compare(this.saturation, imageAdjustmentParams.saturation) == 0 && Float.compare(this.brightness, imageAdjustmentParams.brightness) == 0 && Float.compare(this.contrast, imageAdjustmentParams.contrast) == 0;
    }

    public final float getBrightness() {
        return this.brightness;
    }

    public final float getContrast() {
        return this.contrast;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public int hashCode() {
        return Float.hashCode(this.contrast) + AbstractC0073a.m149a(this.brightness, Float.hashCode(this.saturation) * 31, 31);
    }

    public String toString() {
        float f11 = this.saturation;
        float f12 = this.brightness;
        float f13 = this.contrast;
        StringBuilder sbM172x = AbstractC0073a.m172x("ImageAdjustmentParams(saturation=", ", brightness=", ", contrast=", f11, f12);
        sbM172x.append(f13);
        sbM172x.append(")");
        return sbM172x.toString();
    }

    public ImageAdjustmentParams(float f11, float f12, float f13) {
        this.saturation = f11;
        this.brightness = f12;
        this.contrast = f13;
    }

    public /* synthetic */ ImageAdjustmentParams(float f11, float f12, float f13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 1.0f : f11, (i11 & 2) != 0 ? 0.0f : f12, (i11 & 4) != 0 ? 1.0f : f13);
    }
}
