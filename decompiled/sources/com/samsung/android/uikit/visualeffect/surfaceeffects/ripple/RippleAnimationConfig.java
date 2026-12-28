package com.samsung.android.uikit.visualeffect.surfaceeffects.ripple;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a¢\u0006\u0002\u0010\u001bJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u000eHÆ\u0003J\t\u0010;\u001a\u00020\u000eHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010A\u001a\u00020\u0017HÆ\u0003J\t\u0010B\u001a\u00020\u0017HÆ\u0003J\t\u0010C\u001a\u00020\u001aHÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003JÍ\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001aHÆ\u0001J\u0013\u0010M\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010O\u001a\u00020\u000eHÖ\u0001J\t\u0010P\u001a\u00020QHÖ\u0001R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010*R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010 R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010 R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010 R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010 R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u001a\u0010\u000f\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010 \"\u0004\b7\u00108¨\u0006R"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleAnimationConfig;", "", "duration", "", "centerX", "", "centerY", "moveSpeedX", "moveSpeedY", WiggleAnimationConfig.KEY_SCALE, "maxWidth", "maxHeight", "pixelDensity", WiggleAnimationConfig.KEY_COLORINT, "", "sparkleColor", "opacity", "sparkleStrength", "baseRingFadeParams", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "sparkleRingFadeParams", "centerFillFadeParams", "shouldDistort", "", "isReverse", "interpolator", "Landroid/view/animation/Interpolator;", "(JFFFFFFFFIIIFLcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;ZZLandroid/view/animation/Interpolator;)V", "getBaseRingFadeParams", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/ripple/RippleShader$FadeParams;", "getCenterFillFadeParams", "getCenterX", "()F", "getCenterY", "getColor", "()I", "setColor", "(I)V", "getDuration", "()J", "getInterpolator", "()Landroid/view/animation/Interpolator;", "()Z", "getMaxHeight", "getMaxWidth", "getMoveSpeedX", "getMoveSpeedY", "getOpacity", "getPixelDensity", "getScale", "getShouldDistort", "getSparkleColor", "setSparkleColor", "getSparkleRingFadeParams", "getSparkleStrength", "setSparkleStrength", "(F)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final /* data */ class RippleAnimationConfig {
    private final RippleShader.FadeParams baseRingFadeParams;
    private final RippleShader.FadeParams centerFillFadeParams;
    private final float centerX;
    private final float centerY;
    private int color;
    private final long duration;
    private final Interpolator interpolator;
    private final boolean isReverse;
    private final float maxHeight;
    private final float maxWidth;
    private final float moveSpeedX;
    private final float moveSpeedY;
    private final int opacity;
    private final float pixelDensity;
    private final float scale;
    private final boolean shouldDistort;
    private int sparkleColor;
    private final RippleShader.FadeParams sparkleRingFadeParams;
    private float sparkleStrength;

    public RippleAnimationConfig() {
        this(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, null, null, null, false, false, null, 524287, null);
    }

    public static /* synthetic */ RippleAnimationConfig copy$default(RippleAnimationConfig rippleAnimationConfig, long j11, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i11, int i12, int i13, float f19, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z9, boolean z11, Interpolator interpolator, int i14, Object obj) {
        Interpolator interpolator2;
        boolean z12;
        long j12 = (i14 & 1) != 0 ? rippleAnimationConfig.duration : j11;
        float f21 = (i14 & 2) != 0 ? rippleAnimationConfig.centerX : f11;
        float f22 = (i14 & 4) != 0 ? rippleAnimationConfig.centerY : f12;
        float f23 = (i14 & 8) != 0 ? rippleAnimationConfig.moveSpeedX : f13;
        float f24 = (i14 & 16) != 0 ? rippleAnimationConfig.moveSpeedY : f14;
        float f25 = (i14 & 32) != 0 ? rippleAnimationConfig.scale : f15;
        float f26 = (i14 & 64) != 0 ? rippleAnimationConfig.maxWidth : f16;
        float f27 = (i14 & 128) != 0 ? rippleAnimationConfig.maxHeight : f17;
        float f28 = (i14 & 256) != 0 ? rippleAnimationConfig.pixelDensity : f18;
        int i15 = (i14 & 512) != 0 ? rippleAnimationConfig.color : i11;
        int i16 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? rippleAnimationConfig.sparkleColor : i12;
        int i17 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? rippleAnimationConfig.opacity : i13;
        float f29 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? rippleAnimationConfig.sparkleStrength : f19;
        long j13 = j12;
        RippleShader.FadeParams fadeParams4 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? rippleAnimationConfig.baseRingFadeParams : fadeParams;
        RippleShader.FadeParams fadeParams5 = (i14 & 16384) != 0 ? rippleAnimationConfig.sparkleRingFadeParams : fadeParams2;
        RippleShader.FadeParams fadeParams6 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? rippleAnimationConfig.centerFillFadeParams : fadeParams3;
        boolean z13 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? rippleAnimationConfig.shouldDistort : z9;
        boolean z14 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? rippleAnimationConfig.isReverse : z11;
        if ((i14 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
            z12 = z14;
            interpolator2 = rippleAnimationConfig.interpolator;
        } else {
            interpolator2 = interpolator;
            z12 = z14;
        }
        return rippleAnimationConfig.copy(j13, f21, f22, f23, f24, f25, f26, f27, f28, i15, i16, i17, f29, fadeParams4, fadeParams5, fadeParams6, z13, z12, interpolator2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getSparkleColor() {
        return this.sparkleColor;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final RippleShader.FadeParams getBaseRingFadeParams() {
        return this.baseRingFadeParams;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final RippleShader.FadeParams getSparkleRingFadeParams() {
        return this.sparkleRingFadeParams;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final RippleShader.FadeParams getCenterFillFadeParams() {
        return this.centerFillFadeParams;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShouldDistort() {
        return this.shouldDistort;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getIsReverse() {
        return this.isReverse;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getCenterX() {
        return this.centerX;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getCenterY() {
        return this.centerY;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getMoveSpeedX() {
        return this.moveSpeedX;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getMoveSpeedY() {
        return this.moveSpeedY;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    public final RippleAnimationConfig copy(long duration, float centerX, float centerY, float moveSpeedX, float moveSpeedY, float scale, float maxWidth, float maxHeight, float pixelDensity, int color, int sparkleColor, int opacity, float sparkleStrength, RippleShader.FadeParams baseRingFadeParams, RippleShader.FadeParams sparkleRingFadeParams, RippleShader.FadeParams centerFillFadeParams, boolean shouldDistort, boolean isReverse, Interpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "interpolator");
        return new RippleAnimationConfig(duration, centerX, centerY, moveSpeedX, moveSpeedY, scale, maxWidth, maxHeight, pixelDensity, color, sparkleColor, opacity, sparkleStrength, baseRingFadeParams, sparkleRingFadeParams, centerFillFadeParams, shouldDistort, isReverse, interpolator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RippleAnimationConfig)) {
            return false;
        }
        RippleAnimationConfig rippleAnimationConfig = (RippleAnimationConfig) other;
        return this.duration == rippleAnimationConfig.duration && Float.compare(this.centerX, rippleAnimationConfig.centerX) == 0 && Float.compare(this.centerY, rippleAnimationConfig.centerY) == 0 && Float.compare(this.moveSpeedX, rippleAnimationConfig.moveSpeedX) == 0 && Float.compare(this.moveSpeedY, rippleAnimationConfig.moveSpeedY) == 0 && Float.compare(this.scale, rippleAnimationConfig.scale) == 0 && Float.compare(this.maxWidth, rippleAnimationConfig.maxWidth) == 0 && Float.compare(this.maxHeight, rippleAnimationConfig.maxHeight) == 0 && Float.compare(this.pixelDensity, rippleAnimationConfig.pixelDensity) == 0 && this.color == rippleAnimationConfig.color && this.sparkleColor == rippleAnimationConfig.sparkleColor && this.opacity == rippleAnimationConfig.opacity && Float.compare(this.sparkleStrength, rippleAnimationConfig.sparkleStrength) == 0 && AbstractC6405j.m14274b(this.baseRingFadeParams, rippleAnimationConfig.baseRingFadeParams) && AbstractC6405j.m14274b(this.sparkleRingFadeParams, rippleAnimationConfig.sparkleRingFadeParams) && AbstractC6405j.m14274b(this.centerFillFadeParams, rippleAnimationConfig.centerFillFadeParams) && this.shouldDistort == rippleAnimationConfig.shouldDistort && this.isReverse == rippleAnimationConfig.isReverse && AbstractC6405j.m14274b(this.interpolator, rippleAnimationConfig.interpolator);
    }

    public final RippleShader.FadeParams getBaseRingFadeParams() {
        return this.baseRingFadeParams;
    }

    public final RippleShader.FadeParams getCenterFillFadeParams() {
        return this.centerFillFadeParams;
    }

    public final float getCenterX() {
        return this.centerX;
    }

    public final float getCenterY() {
        return this.centerY;
    }

    public final int getColor() {
        return this.color;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final Interpolator getInterpolator() {
        return this.interpolator;
    }

    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public final float getMaxWidth() {
        return this.maxWidth;
    }

    public final float getMoveSpeedX() {
        return this.moveSpeedX;
    }

    public final float getMoveSpeedY() {
        return this.moveSpeedY;
    }

    public final int getOpacity() {
        return this.opacity;
    }

    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    public final float getScale() {
        return this.scale;
    }

    public final boolean getShouldDistort() {
        return this.shouldDistort;
    }

    public final int getSparkleColor() {
        return this.sparkleColor;
    }

    public final RippleShader.FadeParams getSparkleRingFadeParams() {
        return this.sparkleRingFadeParams;
    }

    public final float getSparkleStrength() {
        return this.sparkleStrength;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r0v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.sparkleStrength, AbstractC2834b.m8485b(this.opacity, AbstractC2834b.m8485b(this.sparkleColor, AbstractC2834b.m8485b(this.color, AbstractC0073a.m149a(this.pixelDensity, AbstractC0073a.m149a(this.maxHeight, AbstractC0073a.m149a(this.maxWidth, AbstractC0073a.m149a(this.scale, AbstractC0073a.m149a(this.moveSpeedY, AbstractC0073a.m149a(this.moveSpeedX, AbstractC0073a.m149a(this.centerY, AbstractC0073a.m149a(this.centerX, Long.hashCode(this.duration) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        RippleShader.FadeParams fadeParams = this.baseRingFadeParams;
        int iHashCode = (iM149a + (fadeParams == null ? 0 : fadeParams.hashCode())) * 31;
        RippleShader.FadeParams fadeParams2 = this.sparkleRingFadeParams;
        int iHashCode2 = (iHashCode + (fadeParams2 == null ? 0 : fadeParams2.hashCode())) * 31;
        RippleShader.FadeParams fadeParams3 = this.centerFillFadeParams;
        int iHashCode3 = (iHashCode2 + (fadeParams3 != null ? fadeParams3.hashCode() : 0)) * 31;
        boolean z9 = this.shouldDistort;
        ?? r5 = z9;
        if (z9) {
            r5 = 1;
        }
        int i11 = (iHashCode3 + r5) * 31;
        boolean z11 = this.isReverse;
        return this.interpolator.hashCode() + ((i11 + (z11 ? 1 : z11)) * 31);
    }

    public final boolean isReverse() {
        return this.isReverse;
    }

    public final void setColor(int i11) {
        this.color = i11;
    }

    public final void setSparkleColor(int i11) {
        this.sparkleColor = i11;
    }

    public final void setSparkleStrength(float f11) {
        this.sparkleStrength = f11;
    }

    public String toString() {
        return "RippleAnimationConfig(duration=" + this.duration + ", centerX=" + this.centerX + ", centerY=" + this.centerY + ", moveSpeedX=" + this.moveSpeedX + ", moveSpeedY=" + this.moveSpeedY + ", scale=" + this.scale + ", maxWidth=" + this.maxWidth + ", maxHeight=" + this.maxHeight + ", pixelDensity=" + this.pixelDensity + ", color=" + this.color + ", sparkleColor=" + this.sparkleColor + ", opacity=" + this.opacity + ", sparkleStrength=" + this.sparkleStrength + ", baseRingFadeParams=" + this.baseRingFadeParams + ", sparkleRingFadeParams=" + this.sparkleRingFadeParams + ", centerFillFadeParams=" + this.centerFillFadeParams + ", shouldDistort=" + this.shouldDistort + ", isReverse=" + this.isReverse + ", interpolator=" + this.interpolator + ")";
    }

    public RippleAnimationConfig(long j11, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i11, int i12, int i13, float f19, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z9, boolean z11, Interpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "interpolator");
        this.duration = j11;
        this.centerX = f11;
        this.centerY = f12;
        this.moveSpeedX = f13;
        this.moveSpeedY = f14;
        this.scale = f15;
        this.maxWidth = f16;
        this.maxHeight = f17;
        this.pixelDensity = f18;
        this.color = i11;
        this.sparkleColor = i12;
        this.opacity = i13;
        this.sparkleStrength = f19;
        this.baseRingFadeParams = fadeParams;
        this.sparkleRingFadeParams = fadeParams2;
        this.centerFillFadeParams = fadeParams3;
        this.shouldDistort = z9;
        this.isReverse = z11;
        this.interpolator = interpolator;
    }

    public /* synthetic */ RippleAnimationConfig(long j11, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i11, int i12, int i13, float f19, RippleShader.FadeParams fadeParams, RippleShader.FadeParams fadeParams2, RippleShader.FadeParams fadeParams3, boolean z9, boolean z11, Interpolator interpolator, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        Interpolator pathInterpolator;
        RippleShader.FadeParams fadeParams4;
        boolean z12;
        float f21;
        long j12 = (i14 & 1) != 0 ? 0L : j11;
        float f22 = (i14 & 2) != 0 ? 0.0f : f11;
        float f23 = (i14 & 4) != 0 ? 0.0f : f12;
        float f24 = (i14 & 8) != 0 ? 0.0f : f13;
        float f25 = (i14 & 16) != 0 ? 0.0f : f14;
        float f26 = (i14 & 32) != 0 ? 1.0f : f15;
        float f27 = (i14 & 64) != 0 ? 0.0f : f16;
        float f28 = (i14 & 128) != 0 ? 0.0f : f17;
        float f29 = (i14 & 256) != 0 ? 1.0f : f18;
        int i15 = (i14 & 512) != 0 ? -1 : i11;
        int i16 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) == 0 ? i12 : -1;
        int i17 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 115 : i13;
        float f31 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 0.3f : f19;
        RippleShader.FadeParams fadeParams5 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? null : fadeParams;
        long j13 = j12;
        RippleShader.FadeParams fadeParams6 = (i14 & 16384) != 0 ? null : fadeParams2;
        RippleShader.FadeParams fadeParams7 = (32768 & i14) == 0 ? fadeParams3 : null;
        boolean z13 = (65536 & i14) != 0 ? true : z9;
        boolean z14 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? false : z11;
        if ((i14 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0) {
            fadeParams4 = fadeParams6;
            z12 = z13;
            pathInterpolator = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);
            f21 = f22;
        } else {
            pathInterpolator = interpolator;
            fadeParams4 = fadeParams6;
            z12 = z13;
            f21 = f22;
        }
        this(j13, f21, f23, f24, f25, f26, f27, f28, f29, i15, i16, i17, f31, fadeParams5, fadeParams4, fadeParams7, z12, z14, pathInterpolator);
    }
}
