package com.samsung.android.sesl.visualeffect.lighteffects.processinglight;

import android.graphics.Color;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.BaseVibeEffectConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.visual.p074ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p021ay.C0901l;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\bY\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 u2\u00020\u0001:\u0002tuB½\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0003\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\t\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010O\u001a\u00020\u0000H\u0000¢\u0006\u0002\bPJ\f\u0010Q\u001a\u00020\t*\u00020\tH\u0002J \u0010R\u001a\u00020\u00072\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\tH\u0002J\u0014\u0010V\u001a\u00020\u0007*\u00020\u00072\u0006\u0010W\u001a\u00020\u0007H\u0002J\u0014\u0010X\u001a\u00020\u0007*\u00020\u00072\u0006\u0010W\u001a\u00020\u0007H\u0002J\u0014\u0010Y\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\tH\u0002J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0007HÆ\u0003J\t\u0010]\u001a\u00020\tHÆ\u0003J\t\u0010^\u001a\u00020\tHÆ\u0003J\t\u0010_\u001a\u00020\tHÆ\u0003J\t\u0010`\u001a\u00020\rHÆ\u0003J\t\u0010a\u001a\u00020\tHÆ\u0003J\t\u0010b\u001a\u00020\tHÆ\u0003J\u0010\u0010c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u00109J\t\u0010d\u001a\u00020\tHÆ\u0003J\t\u0010e\u001a\u00020\tHÆ\u0003J\t\u0010f\u001a\u00020\tHÆ\u0003J\t\u0010g\u001a\u00020\tHÆ\u0003J\t\u0010h\u001a\u00020\u0016HÆ\u0003J\t\u0010i\u001a\u00020\u0003HÆ\u0003J\t\u0010j\u001a\u00020\tHÆ\u0003J\t\u0010k\u001a\u00020\u0016HÆ\u0003JÄ\u0001\u0010l\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0019\u001a\u00020\u0016HÆ\u0001¢\u0006\u0002\u0010mJ\u0013\u0010n\u001a\u00020\u00032\b\u0010o\u001a\u0004\u0018\u00010pHÖ\u0003J\t\u0010q\u001a\u00020\rHÖ\u0001J\t\u0010r\u001a\u00020sHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010)\"\u0004\b-\u0010+R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010)\"\u0004\b/\u0010+R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010)\"\u0004\b5\u0010+R\u001a\u0010\u000f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010)\"\u0004\b7\u0010+R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010<\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010)\"\u0004\b>\u0010+R\u001a\u0010\u0012\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010)\"\u0004\b@\u0010+R\u001a\u0010\u0013\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010)\"\u0004\bB\u0010+R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010)\"\u0004\bD\u0010+R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010\u001fR\u001a\u0010\u0018\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010)\"\u0004\bL\u0010+R\u001a\u0010\u0019\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010F\"\u0004\bN\u0010H¨\u0006v"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/BaseVibeEffectConfig;", "useLightnessCalibration", "", "blendMode", "Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;", "lightPos", "Landroid/graphics/PointF;", "lightAngle", "", "lightScale", "lightStretch", "lightColor", "", "lightIntensity", "lightSaturation", "domainColor", "domainStrength", "domainDeltaRatio", "ditherVariation", "angle", "durationInMillis", "", "useDynamicDomainColor", "frameRate", "repeatDelay", "<init>", "(ZLcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;Landroid/graphics/PointF;FFFIFFLjava/lang/Integer;FFFFJZFJ)V", "getUseLightnessCalibration", "()Z", "setUseLightnessCalibration", "(Z)V", "getBlendMode", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;", "setBlendMode", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;)V", "getLightPos", "()Landroid/graphics/PointF;", "setLightPos", "(Landroid/graphics/PointF;)V", "getLightAngle", "()F", "setLightAngle", "(F)V", "getLightScale", "setLightScale", "getLightStretch", "setLightStretch", "getLightColor", "()I", "setLightColor", "(I)V", "getLightIntensity", "setLightIntensity", "getLightSaturation", "setLightSaturation", "getDomainColor", "()Ljava/lang/Integer;", "setDomainColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDomainStrength", "setDomainStrength", "getDomainDeltaRatio", "setDomainDeltaRatio", "getDitherVariation", "setDitherVariation", "getAngle", "setAngle", "getDurationInMillis", "()J", "setDurationInMillis", "(J)V", "getUseDynamicDomainColor", "setUseDynamicDomainColor", "getFrameRate", "setFrameRate", "getRepeatDelay", "setRepeatDelay", "makeConfigWithAnimator", "makeConfigWithAnimator$sesl_visualeffect_INTERNAL_2_1_10_release", "toRadian", ImageConst.PARAM_MODE_WALLPAPER_MIX, "p1", "p2", "ratio", "minus", "p", "plus", "getRotated", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(ZLcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;Landroid/graphics/PointF;FFFIFFLjava/lang/Integer;FFFFJZFJ)Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig;", "equals", "other", "", "hashCode", "toString", "", "BlendMode", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class ProcessingLightConfig extends BaseVibeEffectConfig {
    public static final float ANGLE = 84.0f;
    public static final long DURATION = 2000;
    public static final String TAG = "ProcessingLightConfig";
    private static final ProcessingLightConfig VI_CONFIG_CAPTURE;
    private static final ProcessingLightConfig VI_CONFIG_DEFAULT;
    private static final ProcessingLightConfig VI_CONFIG_OVERLAY;
    private float angle;
    private BlendMode blendMode;
    private float ditherVariation;
    private Integer domainColor;
    private float domainDeltaRatio;
    private float domainStrength;
    private long durationInMillis;
    private float frameRate;
    private float lightAngle;
    private int lightColor;
    private float lightIntensity;
    private PointF lightPos;
    private float lightSaturation;
    private float lightScale;
    private float lightStretch;
    private long repeatDelay;
    private boolean useDynamicDomainColor;
    private boolean useLightnessCalibration;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final PathInterpolator positionInterpolator = new PathInterpolator(0.33f, 0.22f, 0.42f, 1.0f);

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$BlendMode;", "", "<init>", "(Ljava/lang/String;I)V", "PREMULT", "ADD", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum BlendMode {
        PREMULT,
        ADD;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0080T¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig$Companion;", "", "<init>", "()V", "TAG", "", "DURATION", "", "positionInterpolator", "Landroid/view/animation/PathInterpolator;", "getPositionInterpolator$sesl_visualeffect_INTERNAL_2_1_10_release", "()Landroid/view/animation/PathInterpolator;", "ANGLE", "", "VI_CONFIG_DEFAULT", "Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig;", "getVI_CONFIG_DEFAULT", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/processinglight/ProcessingLightConfig;", "VI_CONFIG_OVERLAY", "getVI_CONFIG_OVERLAY", "VI_CONFIG_CAPTURE", "getVI_CONFIG_CAPTURE", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getPositionInterpolator$sesl_visualeffect_INTERNAL_2_1_10_release */
        public final PathInterpolator m9401x1d9fcf6c() {
            return ProcessingLightConfig.positionInterpolator;
        }

        public final ProcessingLightConfig getVI_CONFIG_CAPTURE() {
            return ProcessingLightConfig.VI_CONFIG_CAPTURE;
        }

        public final ProcessingLightConfig getVI_CONFIG_DEFAULT() {
            return ProcessingLightConfig.VI_CONFIG_DEFAULT;
        }

        public final ProcessingLightConfig getVI_CONFIG_OVERLAY() {
            return ProcessingLightConfig.VI_CONFIG_OVERLAY;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        ProcessingLightConfig processingLightConfig = new ProcessingLightConfig(false, null, null, 0.0f, f11, f12, 0, 0.0f, f13, null, 0.0f, f14, f15, f16, 0L, false, 0.0f, 0L, 262143, null);
        BlendMode blendMode = BlendMode.PREMULT;
        processingLightConfig.blendMode = blendMode;
        processingLightConfig.domainDeltaRatio = 0.23f;
        processingLightConfig.useDynamicDomainColor = true;
        processingLightConfig.useLightnessCalibration = true;
        VI_CONFIG_DEFAULT = processingLightConfig;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        ProcessingLightConfig processingLightConfig2 = new ProcessingLightConfig(false, null == true ? 1 : 0, null, f11, f12, f17, 0, f13, f18, null, f14, f15, f16, f19, 0L, false, 0.0f, 0L, 262143, null);
        processingLightConfig2.blendMode = BlendMode.ADD;
        processingLightConfig2.domainColor = Integer.valueOf(Color.parseColor("#010101"));
        processingLightConfig2.useDynamicDomainColor = false;
        processingLightConfig2.useLightnessCalibration = true;
        processingLightConfig2.lightScale = 2.5f;
        processingLightConfig2.lightStretch = 1.0f;
        processingLightConfig2.lightIntensity = 0.7f;
        processingLightConfig2.lightSaturation = 3.0f;
        processingLightConfig2.domainDeltaRatio = 0.0f;
        processingLightConfig2.ditherVariation = 0.05f;
        VI_CONFIG_OVERLAY = processingLightConfig2;
        ProcessingLightConfig processingLightConfig3 = new ProcessingLightConfig(false, null == true ? 1 : 0, null, f12, f17, 0.0f, 0, f18, 0.0f, null, f15, f16, f19, 0.0f, 0L, false, 0.0f, 0L, 262143, null);
        processingLightConfig3.blendMode = blendMode;
        processingLightConfig3.domainDeltaRatio = 0.0f;
        processingLightConfig3.useDynamicDomainColor = false;
        processingLightConfig3.domainColor = -1;
        processingLightConfig3.useLightnessCalibration = false;
        VI_CONFIG_CAPTURE = processingLightConfig3;
    }

    public ProcessingLightConfig() {
        this(false, null, null, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, 0.0f, 0L, false, 0.0f, 0L, 262143, null);
    }

    public static /* synthetic */ ProcessingLightConfig copy$default(ProcessingLightConfig processingLightConfig, boolean z9, BlendMode blendMode, PointF pointF, float f11, float f12, float f13, int i11, float f14, float f15, Integer num, float f16, float f17, float f18, float f19, long j11, boolean z11, float f21, long j12, int i12, Object obj) {
        long j13;
        boolean z12;
        float f22;
        boolean z13 = (i12 & 1) != 0 ? processingLightConfig.useLightnessCalibration : z9;
        BlendMode blendMode2 = (i12 & 2) != 0 ? processingLightConfig.blendMode : blendMode;
        PointF pointF2 = (i12 & 4) != 0 ? processingLightConfig.lightPos : pointF;
        float f23 = (i12 & 8) != 0 ? processingLightConfig.lightAngle : f11;
        float f24 = (i12 & 16) != 0 ? processingLightConfig.lightScale : f12;
        float f25 = (i12 & 32) != 0 ? processingLightConfig.lightStretch : f13;
        int i13 = (i12 & 64) != 0 ? processingLightConfig.lightColor : i11;
        float f26 = (i12 & 128) != 0 ? processingLightConfig.lightIntensity : f14;
        float f27 = (i12 & 256) != 0 ? processingLightConfig.lightSaturation : f15;
        Integer num2 = (i12 & 512) != 0 ? processingLightConfig.domainColor : num;
        float f28 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? processingLightConfig.domainStrength : f16;
        float f29 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? processingLightConfig.domainDeltaRatio : f17;
        float f31 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? processingLightConfig.ditherVariation : f18;
        float f32 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? processingLightConfig.angle : f19;
        boolean z14 = z13;
        long j14 = (i12 & 16384) != 0 ? processingLightConfig.durationInMillis : j11;
        boolean z15 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? processingLightConfig.useDynamicDomainColor : z11;
        float f33 = (i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? processingLightConfig.frameRate : f21;
        if ((i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0) {
            z12 = z15;
            f22 = f33;
            j13 = processingLightConfig.repeatDelay;
        } else {
            j13 = j12;
            z12 = z15;
            f22 = f33;
        }
        return processingLightConfig.copy(z14, blendMode2, pointF2, f23, f24, f25, i13, f26, f27, num2, f28, f29, f31, f32, j14, z12, f22, j13);
    }

    private final PointF getRotated(PointF pointF, float f11) {
        double radians = (float) Math.toRadians(f11);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f12 = pointF.x;
        float f13 = pointF.y;
        return new PointF((f12 * fCos) - (f13 * fSin), (f13 * fCos) + (f12 * fSin));
    }

    private static final float makeConfigWithAnimator$lambda$1$getHypotenuse(ProcessingLightConfig processingLightConfig, float f11, float f12) {
        return f11 / ((float) Math.cos(processingLightConfig.toRadian(f12)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit makeConfigWithAnimator$lambda$1$lambda$0(ProcessingLightConfig processingLightConfig, VibeEffectControl vibeEffectControl, float f11, float f12) {
        float f13 = processingLightConfig.angle % 90;
        if (f13 > 45.0f) {
            f13 = 90.0f - f13;
        }
        PointF rotated = processingLightConfig.getRotated(new PointF(makeConfigWithAnimator$lambda$1$getHypotenuse(processingLightConfig, 0.5f, f13) + makeConfigWithAnimator$lambda$1$getHypotenuse(processingLightConfig, processingLightConfig.lightScale * 0.5f, f13), 0.0f), processingLightConfig.angle);
        PointF pointF = new PointF(0.5f, 0.5f);
        PointF pointFMix = processingLightConfig.mix(processingLightConfig.minus(pointF, rotated), processingLightConfig.plus(pointF, rotated), positionInterpolator.getInterpolation(f11));
        boolean z9 = vibeEffectControl instanceof ProcessingLightControl;
        ProcessingLightControl processingLightControl = z9 ? (ProcessingLightControl) vibeEffectControl : null;
        if (processingLightControl != null) {
            processingLightControl.setLightPosition(pointFMix);
        }
        ProcessingLightControl processingLightControl2 = z9 ? (ProcessingLightControl) vibeEffectControl : null;
        if (processingLightControl2 != null) {
            processingLightControl2.setLightScale(processingLightConfig.lightScale);
        }
        return Unit.f28134a;
    }

    private final PointF minus(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x - pointF2.x, pointF.y - pointF2.y);
    }

    private final PointF mix(PointF p3, PointF p11, float ratio) {
        float f11 = 1.0f - ratio;
        return new PointF((p11.x * ratio) + (p3.x * f11), (p11.y * ratio) + (p3.y * f11));
    }

    private final PointF plus(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    private final float toRadian(float f11) {
        return (f11 * 3.1415927f) / 180.0f;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUseLightnessCalibration() {
        return this.useLightnessCalibration;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getDomainColor() {
        return this.domainColor;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getDomainStrength() {
        return this.domainStrength;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getDomainDeltaRatio() {
        return this.domainDeltaRatio;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getUseDynamicDomainColor() {
        return this.useDynamicDomainColor;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getFrameRate() {
        return this.frameRate;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final long getRepeatDelay() {
        return this.repeatDelay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PointF getLightPos() {
        return this.lightPos;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getLightAngle() {
        return this.lightAngle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getLightScale() {
        return this.lightScale;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getLightStretch() {
        return this.lightStretch;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLightColor() {
        return this.lightColor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getLightIntensity() {
        return this.lightIntensity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getLightSaturation() {
        return this.lightSaturation;
    }

    public final ProcessingLightConfig copy(boolean useLightnessCalibration, BlendMode blendMode, PointF lightPos, float lightAngle, float lightScale, float lightStretch, int lightColor, float lightIntensity, float lightSaturation, Integer domainColor, float domainStrength, float domainDeltaRatio, float ditherVariation, float angle, long durationInMillis, boolean useDynamicDomainColor, float frameRate, long repeatDelay) {
        AbstractC6405j.m14278f(blendMode, "blendMode");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        return new ProcessingLightConfig(useLightnessCalibration, blendMode, lightPos, lightAngle, lightScale, lightStretch, lightColor, lightIntensity, lightSaturation, domainColor, domainStrength, domainDeltaRatio, ditherVariation, angle, durationInMillis, useDynamicDomainColor, frameRate, repeatDelay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessingLightConfig)) {
            return false;
        }
        ProcessingLightConfig processingLightConfig = (ProcessingLightConfig) other;
        return this.useLightnessCalibration == processingLightConfig.useLightnessCalibration && this.blendMode == processingLightConfig.blendMode && AbstractC6405j.m14274b(this.lightPos, processingLightConfig.lightPos) && Float.compare(this.lightAngle, processingLightConfig.lightAngle) == 0 && Float.compare(this.lightScale, processingLightConfig.lightScale) == 0 && Float.compare(this.lightStretch, processingLightConfig.lightStretch) == 0 && this.lightColor == processingLightConfig.lightColor && Float.compare(this.lightIntensity, processingLightConfig.lightIntensity) == 0 && Float.compare(this.lightSaturation, processingLightConfig.lightSaturation) == 0 && AbstractC6405j.m14274b(this.domainColor, processingLightConfig.domainColor) && Float.compare(this.domainStrength, processingLightConfig.domainStrength) == 0 && Float.compare(this.domainDeltaRatio, processingLightConfig.domainDeltaRatio) == 0 && Float.compare(this.ditherVariation, processingLightConfig.ditherVariation) == 0 && Float.compare(this.angle, processingLightConfig.angle) == 0 && this.durationInMillis == processingLightConfig.durationInMillis && this.useDynamicDomainColor == processingLightConfig.useDynamicDomainColor && Float.compare(this.frameRate, processingLightConfig.frameRate) == 0 && this.repeatDelay == processingLightConfig.repeatDelay;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final BlendMode getBlendMode() {
        return this.blendMode;
    }

    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    public final Integer getDomainColor() {
        return this.domainColor;
    }

    public final float getDomainDeltaRatio() {
        return this.domainDeltaRatio;
    }

    public final float getDomainStrength() {
        return this.domainStrength;
    }

    public final long getDurationInMillis() {
        return this.durationInMillis;
    }

    public final float getFrameRate() {
        return this.frameRate;
    }

    public final float getLightAngle() {
        return this.lightAngle;
    }

    public final int getLightColor() {
        return this.lightColor;
    }

    public final float getLightIntensity() {
        return this.lightIntensity;
    }

    public final PointF getLightPos() {
        return this.lightPos;
    }

    public final float getLightSaturation() {
        return this.lightSaturation;
    }

    public final float getLightScale() {
        return this.lightScale;
    }

    public final float getLightStretch() {
        return this.lightStretch;
    }

    public final long getRepeatDelay() {
        return this.repeatDelay;
    }

    public final boolean getUseDynamicDomainColor() {
        return this.useDynamicDomainColor;
    }

    public final boolean getUseLightnessCalibration() {
        return this.useLightnessCalibration;
    }

    public int hashCode() {
        int iM149a = AbstractC0073a.m149a(this.lightSaturation, AbstractC0073a.m149a(this.lightIntensity, AbstractC2834b.m8485b(this.lightColor, AbstractC0073a.m149a(this.lightStretch, AbstractC0073a.m149a(this.lightScale, AbstractC0073a.m149a(this.lightAngle, (this.lightPos.hashCode() + ((this.blendMode.hashCode() + (Boolean.hashCode(this.useLightnessCalibration) * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31);
        Integer num = this.domainColor;
        return Long.hashCode(this.repeatDelay) + AbstractC0073a.m149a(this.frameRate, AbstractC0073a.m151c(AbstractC0073a.m153e(AbstractC0073a.m149a(this.angle, AbstractC0073a.m149a(this.ditherVariation, AbstractC0073a.m149a(this.domainDeltaRatio, AbstractC0073a.m149a(this.domainStrength, (iM149a + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31), 31), this.durationInMillis, 31), 31, this.useDynamicDomainColor), 31);
    }

    public final ProcessingLightConfig makeConfigWithAnimator$sesl_visualeffect_INTERNAL_2_1_10_release() {
        boolean z9 = this.useLightnessCalibration;
        BlendMode blendMode = this.blendMode;
        int i11 = this.lightColor;
        float f11 = this.lightIntensity;
        PointF pointF = null;
        float f12 = 0.0f;
        ProcessingLightConfig processingLightConfig = new ProcessingLightConfig(z9, blendMode, pointF, this.lightAngle, this.lightScale, this.lightStretch, i11, f11, f12, this.domainColor, this.domainStrength, this.domainDeltaRatio, this.ditherVariation, this.angle, this.durationInMillis, false, this.frameRate, this.repeatDelay, 33028, null);
        processingLightConfig.getAnimatableAttribute$sesl_visualeffect_INTERNAL_2_1_10_release().clear();
        long j11 = 0;
        Interpolator interpolator = null;
        int i12 = -1;
        int i13 = 0;
        processingLightConfig.add(new AnimatableAttribute<>(processingLightConfig.durationInMillis, j11, Float.valueOf(0.0f), Float.valueOf(1.0f), interpolator, i12, i13, new ProcessingLightConfig$makeConfigWithAnimator$1$1(processingLightConfig), new C0901l(2, processingLightConfig), 82, null));
        return processingLightConfig;
    }

    public final void setAngle(float f11) {
        this.angle = f11;
    }

    public final void setBlendMode(BlendMode blendMode) {
        AbstractC6405j.m14278f(blendMode, "<set-?>");
        this.blendMode = blendMode;
    }

    public final void setDitherVariation(float f11) {
        this.ditherVariation = f11;
    }

    public final void setDomainColor(Integer num) {
        this.domainColor = num;
    }

    public final void setDomainDeltaRatio(float f11) {
        this.domainDeltaRatio = f11;
    }

    public final void setDomainStrength(float f11) {
        this.domainStrength = f11;
    }

    public final void setDurationInMillis(long j11) {
        this.durationInMillis = j11;
    }

    public final void setFrameRate(float f11) {
        this.frameRate = f11;
    }

    public final void setLightAngle(float f11) {
        this.lightAngle = f11;
    }

    public final void setLightColor(int i11) {
        this.lightColor = i11;
    }

    public final void setLightIntensity(float f11) {
        this.lightIntensity = f11;
    }

    public final void setLightPos(PointF pointF) {
        AbstractC6405j.m14278f(pointF, "<set-?>");
        this.lightPos = pointF;
    }

    public final void setLightSaturation(float f11) {
        this.lightSaturation = f11;
    }

    public final void setLightScale(float f11) {
        this.lightScale = f11;
    }

    public final void setLightStretch(float f11) {
        this.lightStretch = f11;
    }

    public final void setRepeatDelay(long j11) {
        this.repeatDelay = j11;
    }

    public final void setUseDynamicDomainColor(boolean z9) {
        this.useDynamicDomainColor = z9;
    }

    public final void setUseLightnessCalibration(boolean z9) {
        this.useLightnessCalibration = z9;
    }

    public String toString() {
        boolean z9 = this.useLightnessCalibration;
        BlendMode blendMode = this.blendMode;
        PointF pointF = this.lightPos;
        float f11 = this.lightAngle;
        float f12 = this.lightScale;
        float f13 = this.lightStretch;
        int i11 = this.lightColor;
        float f14 = this.lightIntensity;
        float f15 = this.lightSaturation;
        Integer num = this.domainColor;
        float f16 = this.domainStrength;
        float f17 = this.domainDeltaRatio;
        float f18 = this.ditherVariation;
        float f19 = this.angle;
        long j11 = this.durationInMillis;
        boolean z11 = this.useDynamicDomainColor;
        float f21 = this.frameRate;
        long j12 = this.repeatDelay;
        StringBuilder sb2 = new StringBuilder("ProcessingLightConfig(useLightnessCalibration=");
        sb2.append(z9);
        sb2.append(", blendMode=");
        sb2.append(blendMode);
        sb2.append(", lightPos=");
        sb2.append(pointF);
        sb2.append(", lightAngle=");
        sb2.append(f11);
        sb2.append(", lightScale=");
        AbstractC2834b.m8481B(sb2, f12, ", lightStretch=", f13, ", lightColor=");
        sb2.append(i11);
        sb2.append(", lightIntensity=");
        sb2.append(f14);
        sb2.append(", lightSaturation=");
        sb2.append(f15);
        sb2.append(", domainColor=");
        sb2.append(num);
        sb2.append(", domainStrength=");
        AbstractC2834b.m8481B(sb2, f16, ", domainDeltaRatio=", f17, ", ditherVariation=");
        AbstractC2834b.m8481B(sb2, f18, ", angle=", f19, ", durationInMillis=");
        sb2.append(j11);
        sb2.append(", useDynamicDomainColor=");
        sb2.append(z11);
        sb2.append(", frameRate=");
        sb2.append(f21);
        sb2.append(", repeatDelay=");
        return AbstractC0073a.m157i(j12, ")", sb2);
    }

    public /* synthetic */ ProcessingLightConfig(boolean z9, BlendMode blendMode, PointF pointF, float f11, float f12, float f13, int i11, float f14, float f15, Integer num, float f16, float f17, float f18, float f19, long j11, boolean z11, float f21, long j12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? true : z9, (i12 & 2) != 0 ? BlendMode.ADD : blendMode, (i12 & 4) != 0 ? ProcessingLightRenderEffect.Companion.Default.INSTANCE.getLightPos() : pointF, (i12 & 8) != 0 ? 0.0f : f11, (i12 & 16) != 0 ? 2.05f : f12, (i12 & 32) != 0 ? 1.0f : f13, (i12 & 64) != 0 ? -1 : i11, (i12 & 128) == 0 ? f14 : 1.0f, (i12 & 256) != 0 ? 1.15f : f15, (i12 & 512) != 0 ? null : num, (i12 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 1.16f : f16, (i12 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 0.2f : f17, (i12 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 0.05f : f18, (i12 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? 84.0f : f19, (i12 & 16384) != 0 ? 2000L : j11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? false : z11, (i12 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? 60.0f : f21, (i12 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? 0L : j12);
    }

    public ProcessingLightConfig(boolean z9, BlendMode blendMode, PointF lightPos, float f11, float f12, float f13, int i11, float f14, float f15, Integer num, float f16, float f17, float f18, float f19, long j11, boolean z11, float f21, long j12) {
        AbstractC6405j.m14278f(blendMode, "blendMode");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        this.useLightnessCalibration = z9;
        this.blendMode = blendMode;
        this.lightPos = lightPos;
        this.lightAngle = f11;
        this.lightScale = f12;
        this.lightStretch = f13;
        this.lightColor = i11;
        this.lightIntensity = f14;
        this.lightSaturation = f15;
        this.domainColor = num;
        this.domainStrength = f16;
        this.domainDeltaRatio = f17;
        this.ditherVariation = f18;
        this.angle = f19;
        this.durationInMillis = j11;
        this.useDynamicDomainColor = z11;
        this.frameRate = f21;
        this.repeatDelay = j12;
    }
}
