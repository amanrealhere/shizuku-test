package com.samsung.android.sesl.visualeffect.lighteffects.transitionlight;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Log;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.BaseVibeEffectConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u0000 o2\u00020\u0001:\u0003opqB·\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010O\u001a\u00020\u0006*\u00020\u00062\u0006\u0010P\u001a\u00020\u0006H\u0002J\u0014\u0010Q\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0002J\r\u0010R\u001a\u00020SH\u0000¢\u0006\u0002\bTJ\u000b\u0010U\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0006HÆ\u0003J\t\u0010X\u001a\u00020\bHÆ\u0003J\t\u0010Y\u001a\u00020\bHÆ\u0003J\t\u0010Z\u001a\u00020\bHÆ\u0003J\t\u0010[\u001a\u00020\bHÆ\u0003J\t\u0010\\\u001a\u00020\bHÆ\u0003J\t\u0010]\u001a\u00020\u000eHÆ\u0003J\t\u0010^\u001a\u00020\u0010HÆ\u0003J\t\u0010_\u001a\u00020\bHÆ\u0003J\t\u0010`\u001a\u00020\bHÆ\u0003J\t\u0010a\u001a\u00020\bHÆ\u0003J\t\u0010b\u001a\u00020\u0015HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\t\u0010d\u001a\u00020\u0019HÆ\u0003J\t\u0010e\u001a\u00020\bHÆ\u0003J¹\u0001\u0010f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\bHÆ\u0001J\u0013\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010jHÖ\u0003J\t\u0010k\u001a\u00020lHÖ\u0001J\t\u0010m\u001a\u00020nHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\n\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001a\u0010\u000b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0011\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010(\"\u0004\b<\u0010*R\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010(\"\u0004\b>\u0010*R\u001a\u0010\u0013\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010\u001a\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010(\"\u0004\bN\u0010*¨\u0006r"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/BaseVibeEffectConfig;", "imageBitmap", "Landroid/graphics/Bitmap;", "transMap", "transPos", "Landroid/graphics/PointF;", "transAlpha", "", "transScale", "tintIntensity", "tintSaturation", "ditherVariation", "revealMode", "Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$RevealMode;", "durationInMillis", "", "angle", "frameRate", "lightStretch", "scaleType", "Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$ScaleType;", "onAnimationEndListener", "Ljava/lang/Runnable;", "scaleInterpolator", "Landroid/view/animation/Interpolator;", "maxScale", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/PointF;FFFFFLcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$RevealMode;JFFFLcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$ScaleType;Ljava/lang/Runnable;Landroid/view/animation/Interpolator;F)V", "getImageBitmap", "()Landroid/graphics/Bitmap;", "setImageBitmap", "(Landroid/graphics/Bitmap;)V", "getTransMap", "setTransMap", "getTransPos", "()Landroid/graphics/PointF;", "setTransPos", "(Landroid/graphics/PointF;)V", "getTransAlpha", "()F", "setTransAlpha", "(F)V", "getTransScale", "setTransScale", "getTintIntensity", "setTintIntensity", "getTintSaturation", "setTintSaturation", "getDitherVariation", "setDitherVariation", "getRevealMode", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$RevealMode;", "setRevealMode", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$RevealMode;)V", "getDurationInMillis", "()J", "setDurationInMillis", "(J)V", "getAngle", "setAngle", "getFrameRate", "setFrameRate", "getLightStretch", "setLightStretch", "getScaleType", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$ScaleType;", "setScaleType", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$ScaleType;)V", "getOnAnimationEndListener", "()Ljava/lang/Runnable;", "setOnAnimationEndListener", "(Ljava/lang/Runnable;)V", "getScaleInterpolator", "()Landroid/view/animation/Interpolator;", "setScaleInterpolator", "(Landroid/view/animation/Interpolator;)V", "getMaxScale", "setMaxScale", "minus", "p", "getRotated", "buildAnimationAttribute", "", "buildAnimationAttribute$sesl_visualeffect_INTERNAL_2_1_10_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "RevealMode", "ScaleType", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class TransitionLightConfig extends BaseVibeEffectConfig {
    public static final float ANGLE = 84.0f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DURATION = 2350;
    public static final String TAG = "TransitionLightConfig";
    private static final TransitionLightConfig VI_CONFIG_BITMAP;
    private static final TransitionLightConfig VI_CONFIG_DEFAULT;
    private static final TransitionLightConfig VI_CONFIG_VIEW;
    private float angle;
    private float ditherVariation;
    private long durationInMillis;
    private float frameRate;
    private Bitmap imageBitmap;
    private float lightStretch;
    private float maxScale;
    private Runnable onAnimationEndListener;
    private RevealMode revealMode;
    private Interpolator scaleInterpolator;
    private ScaleType scaleType;
    private float tintIntensity;
    private float tintSaturation;
    private float transAlpha;
    private Bitmap transMap;
    private PointF transPos;
    private float transScale;

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$Companion;", "", "<init>", "()V", "TAG", "", "VI_CONFIG_DEFAULT", "Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig;", "getVI_CONFIG_DEFAULT", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig;", "VI_CONFIG_VIEW", "getVI_CONFIG_VIEW", "VI_CONFIG_BITMAP", "getVI_CONFIG_BITMAP", "DURATION", "", "ANGLE", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TransitionLightConfig getVI_CONFIG_BITMAP() {
            return TransitionLightConfig.VI_CONFIG_BITMAP;
        }

        public final TransitionLightConfig getVI_CONFIG_DEFAULT() {
            return TransitionLightConfig.VI_CONFIG_DEFAULT;
        }

        public final TransitionLightConfig getVI_CONFIG_VIEW() {
            return TransitionLightConfig.VI_CONFIG_VIEW;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$RevealMode;", "", "<init>", "(Ljava/lang/String;I)V", "BITMAP", "VIEW", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RevealMode {
        BITMAP,
        VIEW;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/transitionlight/TransitionLightConfig$ScaleType;", "", "<init>", "(Ljava/lang/String;I)V", "FIT_XY", "FIT_CENTER", "CENTER_CROP", "CENTER_INSIDE", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ScaleType {
        FIT_XY,
        FIT_CENTER,
        CENTER_CROP,
        CENTER_INSIDE;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Bitmap bitmap = null;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        VI_CONFIG_DEFAULT = new TransitionLightConfig(null, bitmap, null, 0.0f, f11, f12, f13, f14, null, 0L, 0.0f, f15, f16, null, null, null, 0.0f, 131071, null);
        float f17 = 0.0f;
        float f18 = 0.0f;
        TransitionLightConfig transitionLightConfig = new TransitionLightConfig(bitmap, 0 == true ? 1 : 0, null, f11, f12, f13, f14, f17, null, 0L, f15, f16, f18, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0.0f, 131071, null);
        transitionLightConfig.revealMode = RevealMode.VIEW;
        VI_CONFIG_VIEW = transitionLightConfig;
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        TransitionLightConfig transitionLightConfig2 = new TransitionLightConfig(objArr, 0 == true ? 1 : 0, null, f12, f13, f14, f17, 0.0f, null, 0L, f16, f18, 0.0f, objArr2, 0 == true ? 1 : 0, null, 0.0f, 131071, null);
        transitionLightConfig2.revealMode = RevealMode.BITMAP;
        VI_CONFIG_BITMAP = transitionLightConfig2;
    }

    public TransitionLightConfig() {
        this(null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0L, 0.0f, 0.0f, 0.0f, null, null, null, 0.0f, 131071, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAnimationAttribute$lambda$1(TransitionLightConfig transitionLightConfig, PointF pointF, VibeEffectControl vibeEffectControl, float f11, float f12) {
        TransitionLightControl transitionLightControl = vibeEffectControl instanceof TransitionLightControl ? (TransitionLightControl) vibeEffectControl : null;
        if (transitionLightControl != null) {
            transitionLightControl.setProgress(f11);
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            transitionLightControl.setTransAlpha(f12);
            transitionLightControl.setTransScale(transitionLightConfig.scaleInterpolator.getInterpolation(f11) * transitionLightConfig.maxScale);
            transitionLightControl.setTransPosition(pointF);
            transitionLightControl.setRevealMode(transitionLightConfig.revealMode);
        }
        return Unit.f28134a;
    }

    public static /* synthetic */ TransitionLightConfig copy$default(TransitionLightConfig transitionLightConfig, Bitmap bitmap, Bitmap bitmap2, PointF pointF, float f11, float f12, float f13, float f14, float f15, RevealMode revealMode, long j11, float f16, float f17, float f18, ScaleType scaleType, Runnable runnable, Interpolator interpolator, float f19, int i11, Object obj) {
        float f21;
        Interpolator interpolator2;
        Bitmap bitmap3 = (i11 & 1) != 0 ? transitionLightConfig.imageBitmap : bitmap;
        Bitmap bitmap4 = (i11 & 2) != 0 ? transitionLightConfig.transMap : bitmap2;
        PointF pointF2 = (i11 & 4) != 0 ? transitionLightConfig.transPos : pointF;
        float f22 = (i11 & 8) != 0 ? transitionLightConfig.transAlpha : f11;
        float f23 = (i11 & 16) != 0 ? transitionLightConfig.transScale : f12;
        float f24 = (i11 & 32) != 0 ? transitionLightConfig.tintIntensity : f13;
        float f25 = (i11 & 64) != 0 ? transitionLightConfig.tintSaturation : f14;
        float f26 = (i11 & 128) != 0 ? transitionLightConfig.ditherVariation : f15;
        RevealMode revealMode2 = (i11 & 256) != 0 ? transitionLightConfig.revealMode : revealMode;
        long j12 = (i11 & 512) != 0 ? transitionLightConfig.durationInMillis : j11;
        float f27 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? transitionLightConfig.angle : f16;
        float f28 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? transitionLightConfig.frameRate : f17;
        float f29 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? transitionLightConfig.lightStretch : f18;
        Bitmap bitmap5 = bitmap3;
        ScaleType scaleType2 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? transitionLightConfig.scaleType : scaleType;
        Runnable runnable2 = (i11 & 16384) != 0 ? transitionLightConfig.onAnimationEndListener : runnable;
        Interpolator interpolator3 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? transitionLightConfig.scaleInterpolator : interpolator;
        if ((i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0) {
            interpolator2 = interpolator3;
            f21 = transitionLightConfig.maxScale;
        } else {
            f21 = f19;
            interpolator2 = interpolator3;
        }
        return transitionLightConfig.copy(bitmap5, bitmap4, pointF2, f22, f23, f24, f25, f26, revealMode2, j12, f27, f28, f29, scaleType2, runnable2, interpolator2, f21);
    }

    private final PointF getRotated(PointF pointF, float f11) {
        double radians = (float) Math.toRadians(f11);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f12 = pointF.x;
        float f13 = pointF.y;
        return new PointF((f12 * fCos) - (f13 * fSin), (f13 * fCos) + (f12 * fSin));
    }

    private final PointF minus(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x - pointF2.x, pointF.y - pointF2.y);
    }

    /* JADX INFO: renamed from: buildAnimationAttribute$sesl_visualeffect_INTERNAL_2_1_10_release */
    public final void m9449xbc54d8ec() {
        PointF pointFMinus = minus(new PointF(0.5f, 0.5f), getRotated(new PointF(1.0f, 0.0f), this.angle));
        getAnimatableAttribute$sesl_visualeffect_INTERNAL_2_1_10_release().clear();
        this.transPos = pointFMinus;
        long j11 = this.durationInMillis;
        float f11 = this.maxScale;
        add(new AnimatableAttribute<>(j11, 0L, Float.valueOf(0.0f), Float.valueOf(f11), null, 0, 0, new Animator.AnimatorListener() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightConfig$buildAnimationAttribute$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                Log.i(TransitionLightConfig.TAG, "Transition - onAnimationCancel");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                Log.i(TransitionLightConfig.TAG, "Transition - onAnimationEnd: " + this.this$0.getOnAnimationEndListener());
                Runnable onAnimationEndListener = this.this$0.getOnAnimationEndListener();
                if (onAnimationEndListener != null) {
                    onAnimationEndListener.run();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                Log.i(TransitionLightConfig.TAG, "Transition - onAnimationStart: " + this.this$0.getDurationInMillis() + " revealMode: " + this.this$0.getRevealMode());
            }
        }, new C3124a(0, this, pointFMinus), 50, null));
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getFrameRate() {
        return this.frameRate;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getLightStretch() {
        return this.lightStretch;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Runnable getOnAnimationEndListener() {
        return this.onAnimationEndListener;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Interpolator getScaleInterpolator() {
        return this.scaleInterpolator;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getMaxScale() {
        return this.maxScale;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Bitmap getTransMap() {
        return this.transMap;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointF getTransPos() {
        return this.transPos;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTransAlpha() {
        return this.transAlpha;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTransScale() {
        return this.transScale;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getTintIntensity() {
        return this.tintIntensity;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getTintSaturation() {
        return this.tintSaturation;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final RevealMode getRevealMode() {
        return this.revealMode;
    }

    public final TransitionLightConfig copy(Bitmap imageBitmap, Bitmap transMap, PointF transPos, float transAlpha, float transScale, float tintIntensity, float tintSaturation, float ditherVariation, RevealMode revealMode, long durationInMillis, float angle, float frameRate, float lightStretch, ScaleType scaleType, Runnable onAnimationEndListener, Interpolator scaleInterpolator, float maxScale) {
        AbstractC6405j.m14278f(transPos, "transPos");
        AbstractC6405j.m14278f(revealMode, "revealMode");
        AbstractC6405j.m14278f(scaleType, "scaleType");
        AbstractC6405j.m14278f(scaleInterpolator, "scaleInterpolator");
        return new TransitionLightConfig(imageBitmap, transMap, transPos, transAlpha, transScale, tintIntensity, tintSaturation, ditherVariation, revealMode, durationInMillis, angle, frameRate, lightStretch, scaleType, onAnimationEndListener, scaleInterpolator, maxScale);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransitionLightConfig)) {
            return false;
        }
        TransitionLightConfig transitionLightConfig = (TransitionLightConfig) other;
        return AbstractC6405j.m14274b(this.imageBitmap, transitionLightConfig.imageBitmap) && AbstractC6405j.m14274b(this.transMap, transitionLightConfig.transMap) && AbstractC6405j.m14274b(this.transPos, transitionLightConfig.transPos) && Float.compare(this.transAlpha, transitionLightConfig.transAlpha) == 0 && Float.compare(this.transScale, transitionLightConfig.transScale) == 0 && Float.compare(this.tintIntensity, transitionLightConfig.tintIntensity) == 0 && Float.compare(this.tintSaturation, transitionLightConfig.tintSaturation) == 0 && Float.compare(this.ditherVariation, transitionLightConfig.ditherVariation) == 0 && this.revealMode == transitionLightConfig.revealMode && this.durationInMillis == transitionLightConfig.durationInMillis && Float.compare(this.angle, transitionLightConfig.angle) == 0 && Float.compare(this.frameRate, transitionLightConfig.frameRate) == 0 && Float.compare(this.lightStretch, transitionLightConfig.lightStretch) == 0 && this.scaleType == transitionLightConfig.scaleType && AbstractC6405j.m14274b(this.onAnimationEndListener, transitionLightConfig.onAnimationEndListener) && AbstractC6405j.m14274b(this.scaleInterpolator, transitionLightConfig.scaleInterpolator) && Float.compare(this.maxScale, transitionLightConfig.maxScale) == 0;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    public final float getFrameRate() {
        return this.frameRate;
    }

    public final Bitmap getImageBitmap() {
        return this.imageBitmap;
    }

    public final float getLightStretch() {
        return this.lightStretch;
    }

    public final float getMaxScale() {
        return this.maxScale;
    }

    public final Runnable getOnAnimationEndListener() {
        return this.onAnimationEndListener;
    }

    public final RevealMode getRevealMode() {
        return this.revealMode;
    }

    public final Interpolator getScaleInterpolator() {
        return this.scaleInterpolator;
    }

    public final ScaleType getScaleType() {
        return this.scaleType;
    }

    public final float getTintIntensity() {
        return this.tintIntensity;
    }

    public final float getTintSaturation() {
        return this.tintSaturation;
    }

    public final float getTransAlpha() {
        return this.transAlpha;
    }

    public final Bitmap getTransMap() {
        return this.transMap;
    }

    public final PointF getTransPos() {
        return this.transPos;
    }

    public final float getTransScale() {
        return this.transScale;
    }

    public int hashCode() {
        Bitmap bitmap = this.imageBitmap;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.transMap;
        int iHashCode2 = (this.scaleType.hashCode() + AbstractC0073a.m149a(this.lightStretch, AbstractC0073a.m149a(this.frameRate, AbstractC0073a.m149a(this.angle, AbstractC0073a.m153e((this.revealMode.hashCode() + AbstractC0073a.m149a(this.ditherVariation, AbstractC0073a.m149a(this.tintSaturation, AbstractC0073a.m149a(this.tintIntensity, AbstractC0073a.m149a(this.transScale, AbstractC0073a.m149a(this.transAlpha, (this.transPos.hashCode() + ((iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31)) * 31, 31), 31), 31), 31), 31)) * 31, this.durationInMillis, 31), 31), 31), 31)) * 31;
        Runnable runnable = this.onAnimationEndListener;
        int iHashCode3 = runnable != null ? runnable.hashCode() : 0;
        return Float.hashCode(this.maxScale) + ((this.scaleInterpolator.hashCode() + ((iHashCode2 + iHashCode3) * 31)) * 31);
    }

    public final void setAngle(float f11) {
        this.angle = f11;
    }

    public final void setDitherVariation(float f11) {
        this.ditherVariation = f11;
    }

    public final void setDurationInMillis(long j11) {
        this.durationInMillis = j11;
    }

    public final void setFrameRate(float f11) {
        this.frameRate = f11;
    }

    public final void setImageBitmap(Bitmap bitmap) {
        this.imageBitmap = bitmap;
    }

    public final void setLightStretch(float f11) {
        this.lightStretch = f11;
    }

    public final void setMaxScale(float f11) {
        this.maxScale = f11;
    }

    public final void setOnAnimationEndListener(Runnable runnable) {
        this.onAnimationEndListener = runnable;
    }

    public final void setRevealMode(RevealMode revealMode) {
        AbstractC6405j.m14278f(revealMode, "<set-?>");
        this.revealMode = revealMode;
    }

    public final void setScaleInterpolator(Interpolator interpolator) {
        AbstractC6405j.m14278f(interpolator, "<set-?>");
        this.scaleInterpolator = interpolator;
    }

    public final void setScaleType(ScaleType scaleType) {
        AbstractC6405j.m14278f(scaleType, "<set-?>");
        this.scaleType = scaleType;
    }

    public final void setTintIntensity(float f11) {
        this.tintIntensity = f11;
    }

    public final void setTintSaturation(float f11) {
        this.tintSaturation = f11;
    }

    public final void setTransAlpha(float f11) {
        this.transAlpha = f11;
    }

    public final void setTransMap(Bitmap bitmap) {
        this.transMap = bitmap;
    }

    public final void setTransPos(PointF pointF) {
        AbstractC6405j.m14278f(pointF, "<set-?>");
        this.transPos = pointF;
    }

    public final void setTransScale(float f11) {
        this.transScale = f11;
    }

    public String toString() {
        Bitmap bitmap = this.imageBitmap;
        Bitmap bitmap2 = this.transMap;
        PointF pointF = this.transPos;
        float f11 = this.transAlpha;
        float f12 = this.transScale;
        float f13 = this.tintIntensity;
        float f14 = this.tintSaturation;
        float f15 = this.ditherVariation;
        RevealMode revealMode = this.revealMode;
        long j11 = this.durationInMillis;
        float f16 = this.angle;
        float f17 = this.frameRate;
        float f18 = this.lightStretch;
        ScaleType scaleType = this.scaleType;
        Runnable runnable = this.onAnimationEndListener;
        Interpolator interpolator = this.scaleInterpolator;
        float f19 = this.maxScale;
        StringBuilder sb2 = new StringBuilder("TransitionLightConfig(imageBitmap=");
        sb2.append(bitmap);
        sb2.append(", transMap=");
        sb2.append(bitmap2);
        sb2.append(", transPos=");
        sb2.append(pointF);
        sb2.append(", transAlpha=");
        sb2.append(f11);
        sb2.append(", transScale=");
        AbstractC2834b.m8481B(sb2, f12, ", tintIntensity=", f13, ", tintSaturation=");
        AbstractC2834b.m8481B(sb2, f14, ", ditherVariation=", f15, ", revealMode=");
        sb2.append(revealMode);
        sb2.append(", durationInMillis=");
        sb2.append(j11);
        sb2.append(", angle=");
        sb2.append(f16);
        sb2.append(", frameRate=");
        sb2.append(f17);
        sb2.append(", lightStretch=");
        sb2.append(f18);
        sb2.append(", scaleType=");
        sb2.append(scaleType);
        sb2.append(", onAnimationEndListener=");
        sb2.append(runnable);
        sb2.append(", scaleInterpolator=");
        sb2.append(interpolator);
        sb2.append(", maxScale=");
        sb2.append(f19);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ TransitionLightConfig(Bitmap bitmap, Bitmap bitmap2, PointF pointF, float f11, float f12, float f13, float f14, float f15, RevealMode revealMode, long j11, float f16, float f17, float f18, ScaleType scaleType, Runnable runnable, Interpolator interpolator, float f19, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : bitmap, (i11 & 2) != 0 ? null : bitmap2, (i11 & 4) != 0 ? TransitionLightRenderEffect.Companion.Default.INSTANCE.getTransPosition() : pointF, (i11 & 8) != 0 ? 0.0f : f11, (i11 & 16) == 0 ? f12 : 0.0f, (i11 & 32) != 0 ? 0.48f : f13, (i11 & 64) != 0 ? 1.2f : f14, (i11 & 128) != 0 ? 0.07f : f15, (i11 & 256) != 0 ? RevealMode.VIEW : revealMode, (i11 & 512) != 0 ? DURATION : j11, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 84.0f : f16, (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 60.0f : f17, (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 1.0f : f18, (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? TransitionLightRenderEffect.Companion.Default.INSTANCE.getScaleType() : scaleType, (i11 & 16384) != 0 ? null : runnable, (i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? new PathInterpolator(0.35f, 0.52f, 0.28f, 1.0f) : interpolator, (i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? 8.28f : f19);
    }

    public TransitionLightConfig(Bitmap bitmap, Bitmap bitmap2, PointF transPos, float f11, float f12, float f13, float f14, float f15, RevealMode revealMode, long j11, float f16, float f17, float f18, ScaleType scaleType, Runnable runnable, Interpolator scaleInterpolator, float f19) {
        AbstractC6405j.m14278f(transPos, "transPos");
        AbstractC6405j.m14278f(revealMode, "revealMode");
        AbstractC6405j.m14278f(scaleType, "scaleType");
        AbstractC6405j.m14278f(scaleInterpolator, "scaleInterpolator");
        this.imageBitmap = bitmap;
        this.transMap = bitmap2;
        this.transPos = transPos;
        this.transAlpha = f11;
        this.transScale = f12;
        this.tintIntensity = f13;
        this.tintSaturation = f14;
        this.ditherVariation = f15;
        this.revealMode = revealMode;
        this.durationInMillis = j11;
        this.angle = f16;
        this.frameRate = f17;
        this.lightStretch = f18;
        this.scaleType = scaleType;
        this.onAnimationEndListener = runnable;
        this.scaleInterpolator = scaleInterpolator;
        this.maxScale = f19;
    }
}
