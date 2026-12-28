package com.samsung.android.sesl.visualeffect.surfaceeffects.turbulencenoise;

import android.graphics.BlendMode;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 K2\u00020\u0001:\u0001KB½\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\tHÆ\u0003J\t\u00108\u001a\u00020\tHÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0013HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J¿\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020\tHÖ\u0001J\t\u0010I\u001a\u00020JHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001bR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001b¨\u0006L"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "", "gridCount", "", "luminosityMultiplier", "noiseMoveSpeedX", "noiseMoveSpeedY", "noiseMoveSpeedZ", WiggleAnimationConfig.KEY_COLORINT, "", "backgroundColor", "opacity", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "maxDuration", "easeInDuration", "easeOutDuration", "pixelDensity", "blendMode", "Landroid/graphics/BlendMode;", "onAnimationEnd", "Ljava/lang/Runnable;", "lumaMatteBlendFactor", "lumaMatteOverallBrightness", "<init>", "(FFFFFIIIFFFFFFLandroid/graphics/BlendMode;Ljava/lang/Runnable;FF)V", "getGridCount", "()F", "getLuminosityMultiplier", "getNoiseMoveSpeedX", "getNoiseMoveSpeedY", "getNoiseMoveSpeedZ", "getColor", "()I", "setColor", "(I)V", "getBackgroundColor", "getOpacity", "getWidth", "getHeight", "getMaxDuration", "getEaseInDuration", "getEaseOutDuration", "getPixelDensity", "getBlendMode", "()Landroid/graphics/BlendMode;", "getOnAnimationEnd", "()Ljava/lang/Runnable;", "getLumaMatteBlendFactor", "getLumaMatteOverallBrightness", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TurbulenceNoiseAnimationConfig {
    public static final int DEFAULT_BACKGROUND_COLOR = -16777216;
    public static final int DEFAULT_COLOR = -1;
    public static final float DEFAULT_EASING_DURATION_IN_MILLIS = 750.0f;
    public static final float DEFAULT_LUMA_MATTE_BLEND_FACTOR = 1.0f;
    public static final float DEFAULT_LUMA_MATTE_OVERALL_BRIGHTNESS = 0.0f;
    public static final float DEFAULT_LUMINOSITY_MULTIPLIER = 1.0f;
    public static final float DEFAULT_MAX_DURATION_IN_MILLIS = 30000.0f;
    public static final float DEFAULT_NOISE_GRID_COUNT = 1.2f;
    public static final float DEFAULT_NOISE_SPEED_Z = 0.3f;
    public static final int DEFAULT_OPACITY = 150;
    private final int backgroundColor;
    private final BlendMode blendMode;
    private int color;
    private final float easeInDuration;
    private final float easeOutDuration;
    private final float gridCount;
    private final float height;
    private final float lumaMatteBlendFactor;
    private final float lumaMatteOverallBrightness;
    private final float luminosityMultiplier;
    private final float maxDuration;
    private final float noiseMoveSpeedX;
    private final float noiseMoveSpeedY;
    private final float noiseMoveSpeedZ;
    private final Runnable onAnimationEnd;
    private final int opacity;
    private final float pixelDensity;
    private final float width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BlendMode DEFAULT_BLEND_MODE = BlendMode.SRC_OVER;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig$Companion;", "", "<init>", "()V", "DEFAULT_MAX_DURATION_IN_MILLIS", "", "DEFAULT_EASING_DURATION_IN_MILLIS", "DEFAULT_LUMINOSITY_MULTIPLIER", "DEFAULT_NOISE_GRID_COUNT", "DEFAULT_NOISE_SPEED_Z", "DEFAULT_OPACITY", "", "DEFAULT_COLOR", "DEFAULT_LUMA_MATTE_BLEND_FACTOR", "DEFAULT_LUMA_MATTE_OVERALL_BRIGHTNESS", "DEFAULT_BACKGROUND_COLOR", "DEFAULT_BLEND_MODE", "Landroid/graphics/BlendMode;", "getDEFAULT_BLEND_MODE", "()Landroid/graphics/BlendMode;", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BlendMode getDEFAULT_BLEND_MODE() {
            return TurbulenceNoiseAnimationConfig.DEFAULT_BLEND_MODE;
        }

        private Companion() {
        }
    }

    public TurbulenceNoiseAnimationConfig() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 262143, null);
    }

    public static /* synthetic */ TurbulenceNoiseAnimationConfig copy$default(TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig, float f11, float f12, float f13, float f14, float f15, int i11, int i12, int i13, float f16, float f17, float f18, float f19, float f21, float f22, BlendMode blendMode, Runnable runnable, float f23, float f24, int i14, Object obj) {
        float f25;
        float f26;
        float f27 = (i14 & 1) != 0 ? turbulenceNoiseAnimationConfig.gridCount : f11;
        float f28 = (i14 & 2) != 0 ? turbulenceNoiseAnimationConfig.luminosityMultiplier : f12;
        float f29 = (i14 & 4) != 0 ? turbulenceNoiseAnimationConfig.noiseMoveSpeedX : f13;
        float f31 = (i14 & 8) != 0 ? turbulenceNoiseAnimationConfig.noiseMoveSpeedY : f14;
        float f32 = (i14 & 16) != 0 ? turbulenceNoiseAnimationConfig.noiseMoveSpeedZ : f15;
        int i15 = (i14 & 32) != 0 ? turbulenceNoiseAnimationConfig.color : i11;
        int i16 = (i14 & 64) != 0 ? turbulenceNoiseAnimationConfig.backgroundColor : i12;
        int i17 = (i14 & 128) != 0 ? turbulenceNoiseAnimationConfig.opacity : i13;
        float f33 = (i14 & 256) != 0 ? turbulenceNoiseAnimationConfig.width : f16;
        float f34 = (i14 & 512) != 0 ? turbulenceNoiseAnimationConfig.height : f17;
        float f35 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? turbulenceNoiseAnimationConfig.maxDuration : f18;
        float f36 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? turbulenceNoiseAnimationConfig.easeInDuration : f19;
        float f37 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? turbulenceNoiseAnimationConfig.easeOutDuration : f21;
        float f38 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? turbulenceNoiseAnimationConfig.pixelDensity : f22;
        float f39 = f27;
        BlendMode blendMode2 = (i14 & 16384) != 0 ? turbulenceNoiseAnimationConfig.blendMode : blendMode;
        Runnable runnable2 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? turbulenceNoiseAnimationConfig.onAnimationEnd : runnable;
        float f41 = (i14 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? turbulenceNoiseAnimationConfig.lumaMatteBlendFactor : f23;
        if ((i14 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
            f26 = f41;
            f25 = turbulenceNoiseAnimationConfig.lumaMatteOverallBrightness;
        } else {
            f25 = f24;
            f26 = f41;
        }
        return turbulenceNoiseAnimationConfig.copy(f39, f28, f29, f31, f32, i15, i16, i17, f33, f34, f35, f36, f37, f38, blendMode2, runnable2, f26, f25);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getGridCount() {
        return this.gridCount;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getMaxDuration() {
        return this.maxDuration;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getEaseInDuration() {
        return this.easeInDuration;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getEaseOutDuration() {
        return this.easeOutDuration;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Runnable getOnAnimationEnd() {
        return this.onAnimationEnd;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getLumaMatteBlendFactor() {
        return this.lumaMatteBlendFactor;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getLumaMatteOverallBrightness() {
        return this.lumaMatteOverallBrightness;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getLuminosityMultiplier() {
        return this.luminosityMultiplier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getNoiseMoveSpeedX() {
        return this.noiseMoveSpeedX;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getNoiseMoveSpeedY() {
        return this.noiseMoveSpeedY;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getNoiseMoveSpeedZ() {
        return this.noiseMoveSpeedZ;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    public final TurbulenceNoiseAnimationConfig copy(float gridCount, float luminosityMultiplier, float noiseMoveSpeedX, float noiseMoveSpeedY, float noiseMoveSpeedZ, int color, int backgroundColor, int opacity, float width, float height, float maxDuration, float easeInDuration, float easeOutDuration, float pixelDensity, BlendMode blendMode, Runnable onAnimationEnd, float lumaMatteBlendFactor, float lumaMatteOverallBrightness) {
        AbstractC6405j.m14278f(blendMode, "blendMode");
        return new TurbulenceNoiseAnimationConfig(gridCount, luminosityMultiplier, noiseMoveSpeedX, noiseMoveSpeedY, noiseMoveSpeedZ, color, backgroundColor, opacity, width, height, maxDuration, easeInDuration, easeOutDuration, pixelDensity, blendMode, onAnimationEnd, lumaMatteBlendFactor, lumaMatteOverallBrightness);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TurbulenceNoiseAnimationConfig)) {
            return false;
        }
        TurbulenceNoiseAnimationConfig turbulenceNoiseAnimationConfig = (TurbulenceNoiseAnimationConfig) other;
        return Float.compare(this.gridCount, turbulenceNoiseAnimationConfig.gridCount) == 0 && Float.compare(this.luminosityMultiplier, turbulenceNoiseAnimationConfig.luminosityMultiplier) == 0 && Float.compare(this.noiseMoveSpeedX, turbulenceNoiseAnimationConfig.noiseMoveSpeedX) == 0 && Float.compare(this.noiseMoveSpeedY, turbulenceNoiseAnimationConfig.noiseMoveSpeedY) == 0 && Float.compare(this.noiseMoveSpeedZ, turbulenceNoiseAnimationConfig.noiseMoveSpeedZ) == 0 && this.color == turbulenceNoiseAnimationConfig.color && this.backgroundColor == turbulenceNoiseAnimationConfig.backgroundColor && this.opacity == turbulenceNoiseAnimationConfig.opacity && Float.compare(this.width, turbulenceNoiseAnimationConfig.width) == 0 && Float.compare(this.height, turbulenceNoiseAnimationConfig.height) == 0 && Float.compare(this.maxDuration, turbulenceNoiseAnimationConfig.maxDuration) == 0 && Float.compare(this.easeInDuration, turbulenceNoiseAnimationConfig.easeInDuration) == 0 && Float.compare(this.easeOutDuration, turbulenceNoiseAnimationConfig.easeOutDuration) == 0 && Float.compare(this.pixelDensity, turbulenceNoiseAnimationConfig.pixelDensity) == 0 && this.blendMode == turbulenceNoiseAnimationConfig.blendMode && AbstractC6405j.m14274b(this.onAnimationEnd, turbulenceNoiseAnimationConfig.onAnimationEnd) && Float.compare(this.lumaMatteBlendFactor, turbulenceNoiseAnimationConfig.lumaMatteBlendFactor) == 0 && Float.compare(this.lumaMatteOverallBrightness, turbulenceNoiseAnimationConfig.lumaMatteOverallBrightness) == 0;
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    public final int getColor() {
        return this.color;
    }

    public final float getEaseInDuration() {
        return this.easeInDuration;
    }

    public final float getEaseOutDuration() {
        return this.easeOutDuration;
    }

    public final float getGridCount() {
        return this.gridCount;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLumaMatteBlendFactor() {
        return this.lumaMatteBlendFactor;
    }

    public final float getLumaMatteOverallBrightness() {
        return this.lumaMatteOverallBrightness;
    }

    public final float getLuminosityMultiplier() {
        return this.luminosityMultiplier;
    }

    public final float getMaxDuration() {
        return this.maxDuration;
    }

    public final float getNoiseMoveSpeedX() {
        return this.noiseMoveSpeedX;
    }

    public final float getNoiseMoveSpeedY() {
        return this.noiseMoveSpeedY;
    }

    public final float getNoiseMoveSpeedZ() {
        return this.noiseMoveSpeedZ;
    }

    public final Runnable getOnAnimationEnd() {
        return this.onAnimationEnd;
    }

    public final int getOpacity() {
        return this.opacity;
    }

    public final float getPixelDensity() {
        return this.pixelDensity;
    }

    public final float getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = (this.blendMode.hashCode() + AbstractC0073a.m149a(this.pixelDensity, AbstractC0073a.m149a(this.easeOutDuration, AbstractC0073a.m149a(this.easeInDuration, AbstractC0073a.m149a(this.maxDuration, AbstractC0073a.m149a(this.height, AbstractC0073a.m149a(this.width, AbstractC2834b.m8485b(this.opacity, AbstractC2834b.m8485b(this.backgroundColor, AbstractC2834b.m8485b(this.color, AbstractC0073a.m149a(this.noiseMoveSpeedZ, AbstractC0073a.m149a(this.noiseMoveSpeedY, AbstractC0073a.m149a(this.noiseMoveSpeedX, AbstractC0073a.m149a(this.luminosityMultiplier, Float.hashCode(this.gridCount) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31;
        Runnable runnable = this.onAnimationEnd;
        return Float.hashCode(this.lumaMatteOverallBrightness) + AbstractC0073a.m149a(this.lumaMatteBlendFactor, (iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31, 31);
    }

    public final void setColor(int i11) {
        this.color = i11;
    }

    public String toString() {
        float f11 = this.gridCount;
        float f12 = this.luminosityMultiplier;
        float f13 = this.noiseMoveSpeedX;
        float f14 = this.noiseMoveSpeedY;
        float f15 = this.noiseMoveSpeedZ;
        int i11 = this.color;
        int i12 = this.backgroundColor;
        int i13 = this.opacity;
        float f16 = this.width;
        float f17 = this.height;
        float f18 = this.maxDuration;
        float f19 = this.easeInDuration;
        float f21 = this.easeOutDuration;
        float f22 = this.pixelDensity;
        BlendMode blendMode = this.blendMode;
        Runnable runnable = this.onAnimationEnd;
        float f23 = this.lumaMatteBlendFactor;
        float f24 = this.lumaMatteOverallBrightness;
        StringBuilder sbM172x = AbstractC0073a.m172x("TurbulenceNoiseAnimationConfig(gridCount=", ", luminosityMultiplier=", ", noiseMoveSpeedX=", f11, f12);
        AbstractC2834b.m8481B(sbM172x, f13, ", noiseMoveSpeedY=", f14, ", noiseMoveSpeedZ=");
        sbM172x.append(f15);
        sbM172x.append(", color=");
        sbM172x.append(i11);
        sbM172x.append(", backgroundColor=");
        AbstractC6317a.m14178v(sbM172x, i12, ", opacity=", i13, ", width=");
        AbstractC2834b.m8481B(sbM172x, f16, ", height=", f17, ", maxDuration=");
        AbstractC2834b.m8481B(sbM172x, f18, ", easeInDuration=", f19, ", easeOutDuration=");
        AbstractC2834b.m8481B(sbM172x, f21, ", pixelDensity=", f22, ", blendMode=");
        sbM172x.append(blendMode);
        sbM172x.append(", onAnimationEnd=");
        sbM172x.append(runnable);
        sbM172x.append(", lumaMatteBlendFactor=");
        sbM172x.append(f23);
        sbM172x.append(", lumaMatteOverallBrightness=");
        sbM172x.append(f24);
        sbM172x.append(")");
        return sbM172x.toString();
    }

    public TurbulenceNoiseAnimationConfig(float f11, float f12, float f13, float f14, float f15, int i11, int i12, int i13, float f16, float f17, float f18, float f19, float f21, float f22, BlendMode blendMode, Runnable runnable, float f23, float f24) {
        AbstractC6405j.m14278f(blendMode, "blendMode");
        this.gridCount = f11;
        this.luminosityMultiplier = f12;
        this.noiseMoveSpeedX = f13;
        this.noiseMoveSpeedY = f14;
        this.noiseMoveSpeedZ = f15;
        this.color = i11;
        this.backgroundColor = i12;
        this.opacity = i13;
        this.width = f16;
        this.height = f17;
        this.maxDuration = f18;
        this.easeInDuration = f19;
        this.easeOutDuration = f21;
        this.pixelDensity = f22;
        this.blendMode = blendMode;
        this.onAnimationEnd = runnable;
        this.lumaMatteBlendFactor = f23;
        this.lumaMatteOverallBrightness = f24;
    }

    public /* synthetic */ TurbulenceNoiseAnimationConfig(float f11, float f12, float f13, float f14, float f15, int i11, int i12, int i13, float f16, float f17, float f18, float f19, float f21, float f22, BlendMode blendMode, Runnable runnable, float f23, float f24, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 1.2f : f11, (i14 & 2) != 0 ? 1.0f : f12, (i14 & 4) != 0 ? 0.0f : f13, (i14 & 8) != 0 ? 0.0f : f14, (i14 & 16) != 0 ? 0.3f : f15, (i14 & 32) != 0 ? -1 : i11, (i14 & 64) != 0 ? -16777216 : i12, (i14 & 128) != 0 ? 150 : i13, (i14 & 256) != 0 ? 0.0f : f16, (i14 & 512) != 0 ? 0.0f : f17, (i14 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 30000.0f : f18, (i14 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 750.0f : f19, (i14 & SpenSettingSelectionInfo.FIND_TYPE_WEB) == 0 ? f21 : 750.0f, (i14 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? 1.0f : f22, (i14 & 16384) != 0 ? DEFAULT_BLEND_MODE : blendMode, (i14 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? null : runnable, (i14 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? 1.0f : f23, (i14 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? 0.0f : f24);
    }
}
