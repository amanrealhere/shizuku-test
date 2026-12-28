package com.samsung.android.sesl.outerGlow.data;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/sesl/outerGlow/data/OuterGlowParams;", "", "viewParams", "Lcom/samsung/android/sesl/outerGlow/data/ViewParams;", "animationParams", "Lcom/samsung/android/sesl/outerGlow/data/AnimationParams;", "colorParams", "Lcom/samsung/android/sesl/outerGlow/data/ColorParams;", "blurParams", "Lcom/samsung/android/sesl/outerGlow/data/BlurParams;", "imageAdjustmentParams", "Lcom/samsung/android/sesl/outerGlow/data/ImageAdjustmentParams;", "(Lcom/samsung/android/sesl/outerGlow/data/ViewParams;Lcom/samsung/android/sesl/outerGlow/data/AnimationParams;Lcom/samsung/android/sesl/outerGlow/data/ColorParams;Lcom/samsung/android/sesl/outerGlow/data/BlurParams;Lcom/samsung/android/sesl/outerGlow/data/ImageAdjustmentParams;)V", "getAnimationParams", "()Lcom/samsung/android/sesl/outerGlow/data/AnimationParams;", "getBlurParams", "()Lcom/samsung/android/sesl/outerGlow/data/BlurParams;", "getColorParams", "()Lcom/samsung/android/sesl/outerGlow/data/ColorParams;", "getImageAdjustmentParams", "()Lcom/samsung/android/sesl/outerGlow/data/ImageAdjustmentParams;", "getViewParams", "()Lcom/samsung/android/sesl/outerGlow/data/ViewParams;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final /* data */ class OuterGlowParams {
    private final AnimationParams animationParams;
    private final BlurParams blurParams;
    private final ColorParams colorParams;
    private final ImageAdjustmentParams imageAdjustmentParams;
    private final ViewParams viewParams;

    public OuterGlowParams(ViewParams viewParams, AnimationParams animationParams, ColorParams colorParams, BlurParams blurParams, ImageAdjustmentParams imageAdjustmentParams) {
        AbstractC6405j.m14278f(viewParams, "viewParams");
        AbstractC6405j.m14278f(animationParams, "animationParams");
        AbstractC6405j.m14278f(colorParams, "colorParams");
        AbstractC6405j.m14278f(blurParams, "blurParams");
        this.viewParams = viewParams;
        this.animationParams = animationParams;
        this.colorParams = colorParams;
        this.blurParams = blurParams;
        this.imageAdjustmentParams = imageAdjustmentParams;
    }

    public static /* synthetic */ OuterGlowParams copy$default(OuterGlowParams outerGlowParams, ViewParams viewParams, AnimationParams animationParams, ColorParams colorParams, BlurParams blurParams, ImageAdjustmentParams imageAdjustmentParams, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            viewParams = outerGlowParams.viewParams;
        }
        if ((i11 & 2) != 0) {
            animationParams = outerGlowParams.animationParams;
        }
        if ((i11 & 4) != 0) {
            colorParams = outerGlowParams.colorParams;
        }
        if ((i11 & 8) != 0) {
            blurParams = outerGlowParams.blurParams;
        }
        if ((i11 & 16) != 0) {
            imageAdjustmentParams = outerGlowParams.imageAdjustmentParams;
        }
        ImageAdjustmentParams imageAdjustmentParams2 = imageAdjustmentParams;
        ColorParams colorParams2 = colorParams;
        return outerGlowParams.copy(viewParams, animationParams, colorParams2, blurParams, imageAdjustmentParams2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnimationParams getAnimationParams() {
        return this.animationParams;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ColorParams getColorParams() {
        return this.colorParams;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BlurParams getBlurParams() {
        return this.blurParams;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ImageAdjustmentParams getImageAdjustmentParams() {
        return this.imageAdjustmentParams;
    }

    public final OuterGlowParams copy(ViewParams viewParams, AnimationParams animationParams, ColorParams colorParams, BlurParams blurParams, ImageAdjustmentParams imageAdjustmentParams) {
        AbstractC6405j.m14278f(viewParams, "viewParams");
        AbstractC6405j.m14278f(animationParams, "animationParams");
        AbstractC6405j.m14278f(colorParams, "colorParams");
        AbstractC6405j.m14278f(blurParams, "blurParams");
        return new OuterGlowParams(viewParams, animationParams, colorParams, blurParams, imageAdjustmentParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OuterGlowParams)) {
            return false;
        }
        OuterGlowParams outerGlowParams = (OuterGlowParams) other;
        return AbstractC6405j.m14274b(this.viewParams, outerGlowParams.viewParams) && AbstractC6405j.m14274b(this.animationParams, outerGlowParams.animationParams) && AbstractC6405j.m14274b(this.colorParams, outerGlowParams.colorParams) && AbstractC6405j.m14274b(this.blurParams, outerGlowParams.blurParams) && AbstractC6405j.m14274b(this.imageAdjustmentParams, outerGlowParams.imageAdjustmentParams);
    }

    public final AnimationParams getAnimationParams() {
        return this.animationParams;
    }

    public final BlurParams getBlurParams() {
        return this.blurParams;
    }

    public final ColorParams getColorParams() {
        return this.colorParams;
    }

    public final ImageAdjustmentParams getImageAdjustmentParams() {
        return this.imageAdjustmentParams;
    }

    public final ViewParams getViewParams() {
        return this.viewParams;
    }

    public int hashCode() {
        int iHashCode = (this.blurParams.hashCode() + ((this.colorParams.hashCode() + ((this.animationParams.hashCode() + (this.viewParams.hashCode() * 31)) * 31)) * 31)) * 31;
        ImageAdjustmentParams imageAdjustmentParams = this.imageAdjustmentParams;
        return iHashCode + (imageAdjustmentParams == null ? 0 : imageAdjustmentParams.hashCode());
    }

    public String toString() {
        return "OuterGlowParams(viewParams=" + this.viewParams + ", animationParams=" + this.animationParams + ", colorParams=" + this.colorParams + ", blurParams=" + this.blurParams + ", imageAdjustmentParams=" + this.imageAdjustmentParams + ")";
    }

    public /* synthetic */ OuterGlowParams(ViewParams viewParams, AnimationParams animationParams, ColorParams colorParams, BlurParams blurParams, ImageAdjustmentParams imageAdjustmentParams, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewParams, animationParams, colorParams, blurParams, (i11 & 16) != 0 ? null : imageAdjustmentParams);
    }
}
