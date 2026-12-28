package com.samsung.android.sesl.outerGlow.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/BlurParams;", "", "blurRadius", "", "(F)V", "getBlurRadius", "()F", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class BlurParams {
    private final float blurRadius;

    public BlurParams() {
        this(0.0f, 1, null);
    }

    public static /* synthetic */ BlurParams copy$default(BlurParams blurParams, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = blurParams.blurRadius;
        }
        return blurParams.copy(f11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getBlurRadius() {
        return this.blurRadius;
    }

    public final BlurParams copy(float blurRadius) {
        return new BlurParams(blurRadius);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof BlurParams) && Float.compare(this.blurRadius, ((BlurParams) other).blurRadius) == 0;
    }

    public final float getBlurRadius() {
        return this.blurRadius;
    }

    public int hashCode() {
        return Float.hashCode(this.blurRadius);
    }

    public String toString() {
        return "BlurParams(blurRadius=" + this.blurRadius + ")";
    }

    public BlurParams(float f11) {
        this.blurRadius = f11;
    }

    public /* synthetic */ BlurParams(float f11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.015f : f11);
    }
}
