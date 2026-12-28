package com.samsung.android.sesl.outerGlow.data;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/AnimationParams;", "", "speed", "", "tailLength", "headThin", "tailThin", "feather", "tailFadePower", "segments", "(FFFFFFF)V", "getFeather", "()F", "getHeadThin", "getSegments", "getSpeed", "getTailFadePower", "getTailLength", "getTailThin", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class AnimationParams {
    private final float feather;
    private final float headThin;
    private final float segments;
    private final float speed;
    private final float tailFadePower;
    private final float tailLength;
    private final float tailThin;

    public AnimationParams() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 127, null);
    }

    public static /* synthetic */ AnimationParams copy$default(AnimationParams animationParams, float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = animationParams.speed;
        }
        if ((i11 & 2) != 0) {
            f12 = animationParams.tailLength;
        }
        if ((i11 & 4) != 0) {
            f13 = animationParams.headThin;
        }
        if ((i11 & 8) != 0) {
            f14 = animationParams.tailThin;
        }
        if ((i11 & 16) != 0) {
            f15 = animationParams.feather;
        }
        if ((i11 & 32) != 0) {
            f16 = animationParams.tailFadePower;
        }
        if ((i11 & 64) != 0) {
            f17 = animationParams.segments;
        }
        float f18 = f16;
        float f19 = f17;
        float f21 = f15;
        float f22 = f13;
        return animationParams.copy(f11, f12, f22, f14, f21, f18, f19);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTailLength() {
        return this.tailLength;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getHeadThin() {
        return this.headThin;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTailThin() {
        return this.tailThin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getFeather() {
        return this.feather;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTailFadePower() {
        return this.tailFadePower;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getSegments() {
        return this.segments;
    }

    public final AnimationParams copy(float speed, float tailLength, float headThin, float tailThin, float feather, float tailFadePower, float segments) {
        return new AnimationParams(speed, tailLength, headThin, tailThin, feather, tailFadePower, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimationParams)) {
            return false;
        }
        AnimationParams animationParams = (AnimationParams) other;
        return Float.compare(this.speed, animationParams.speed) == 0 && Float.compare(this.tailLength, animationParams.tailLength) == 0 && Float.compare(this.headThin, animationParams.headThin) == 0 && Float.compare(this.tailThin, animationParams.tailThin) == 0 && Float.compare(this.feather, animationParams.feather) == 0 && Float.compare(this.tailFadePower, animationParams.tailFadePower) == 0 && Float.compare(this.segments, animationParams.segments) == 0;
    }

    public final float getFeather() {
        return this.feather;
    }

    public final float getHeadThin() {
        return this.headThin;
    }

    public final float getSegments() {
        return this.segments;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getTailFadePower() {
        return this.tailFadePower;
    }

    public final float getTailLength() {
        return this.tailLength;
    }

    public final float getTailThin() {
        return this.tailThin;
    }

    public int hashCode() {
        return Float.hashCode(this.segments) + AbstractC0073a.m149a(this.tailFadePower, AbstractC0073a.m149a(this.feather, AbstractC0073a.m149a(this.tailThin, AbstractC0073a.m149a(this.headThin, AbstractC0073a.m149a(this.tailLength, Float.hashCode(this.speed) * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        float f11 = this.speed;
        float f12 = this.tailLength;
        float f13 = this.headThin;
        float f14 = this.tailThin;
        float f15 = this.feather;
        float f16 = this.tailFadePower;
        float f17 = this.segments;
        StringBuilder sbM172x = AbstractC0073a.m172x("AnimationParams(speed=", ", tailLength=", ", headThin=", f11, f12);
        AbstractC2834b.m8481B(sbM172x, f13, ", tailThin=", f14, ", feather=");
        AbstractC2834b.m8481B(sbM172x, f15, ", tailFadePower=", f16, ", segments=");
        sbM172x.append(f17);
        sbM172x.append(")");
        return sbM172x.toString();
    }

    public AnimationParams(float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this.speed = f11;
        this.tailLength = f12;
        this.headThin = f13;
        this.tailThin = f14;
        this.feather = f15;
        this.tailFadePower = f16;
        this.segments = f17;
    }

    public /* synthetic */ AnimationParams(float f11, float f12, float f13, float f14, float f15, float f16, float f17, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0.4f : f11, (i11 & 2) != 0 ? 0.5f : f12, (i11 & 4) != 0 ? 0.2f : f13, (i11 & 8) != 0 ? 0.0f : f14, (i11 & 16) != 0 ? 0.2f : f15, (i11 & 32) != 0 ? 0.5f : f16, (i11 & 64) != 0 ? 30.0f : f17);
    }
}
