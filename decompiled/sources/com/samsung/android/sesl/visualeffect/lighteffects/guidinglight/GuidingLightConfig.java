package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.graphics.Color;
import android.graphics.PointF;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.BaseVibeEffectConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.PresetEffectColor;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.InterfaceC6854c;
import p004a3.AbstractC0073a;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\bg\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u0097\u00012\u00020\u0001:\b\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001B\u0097\u0002\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r\u0012\b\b\u0002\u0010\u0013\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r\u0012\b\b\u0002\u0010\u0018\u001a\u00020\r\u0012\b\b\u0002\u0010\u0019\u001a\u00020\r\u0012\b\b\u0002\u0010\u001a\u001a\u00020\r\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\r\u0012\b\b\u0002\u0010\u001f\u001a\u00020\r\u0012\b\b\u0002\u0010 \u001a\u00020\r\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020\r\u0012\b\b\u0002\u0010$\u001a\u00020%¢\u0006\u0004\b&\u0010'B\u0011\b\u0017\u0012\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b&\u0010)J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0005HÆ\u0003J\t\u0010r\u001a\u00020\u0007HÆ\u0003J\t\u0010s\u001a\u00020\tHÆ\u0003J\t\u0010t\u001a\u00020\u000bHÆ\u0003J\t\u0010u\u001a\u00020\rHÆ\u0003J\t\u0010v\u001a\u00020\rHÆ\u0003J\t\u0010w\u001a\u00020\rHÆ\u0003J\t\u0010x\u001a\u00020\rHÆ\u0003J\t\u0010y\u001a\u00020\rHÆ\u0003J\t\u0010z\u001a\u00020\rHÆ\u0003J\t\u0010{\u001a\u00020\rHÆ\u0003J\t\u0010|\u001a\u00020\rHÆ\u0003J\t\u0010}\u001a\u00020\rHÆ\u0003J\t\u0010~\u001a\u00020\rHÆ\u0003J\t\u0010\u007f\u001a\u00020\rHÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0081\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0082\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0083\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0084\u0001\u001a\u00020\u001dHÆ\u0003J\n\u0010\u0085\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0086\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0087\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u0088\u0001\u001a\u00020\"HÆ\u0003J\n\u0010\u0089\u0001\u001a\u00020\rHÆ\u0003J\n\u0010\u008a\u0001\u001a\u00020%HÆ\u0003J\u0098\u0002\u0010\u008b\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010\u001a\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\r2\b\b\u0002\u0010\u001f\u001a\u00020\r2\b\b\u0002\u0010 \u001a\u00020\r2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020%HÆ\u0001J\u0017\u0010\u008c\u0001\u001a\u00030\u008d\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001HÖ\u0003J\u000b\u0010\u0090\u0001\u001a\u00030\u0091\u0001HÖ\u0001J\u000b\u0010\u0092\u0001\u001a\u00030\u0093\u0001HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001a\u0010\u000e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R\u001a\u0010\u0010\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\u001a\u0010\u0011\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010=\"\u0004\bG\u0010?R\u001a\u0010\u0012\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010=\"\u0004\bI\u0010?R\u001a\u0010\u0013\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?R\u001a\u0010\u0014\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R\u001a\u0010\u0015\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010=\"\u0004\bO\u0010?R\u001a\u0010\u0016\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\u001a\u0010\u0017\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010=\"\u0004\bS\u0010?R\u001a\u0010\u0018\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010=\"\u0004\bU\u0010?R\u001a\u0010\u0019\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010=\"\u0004\bW\u0010?R\u001a\u0010\u001a\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010=\"\u0004\bY\u0010?R\u001a\u0010\u001b\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010=\"\u0004\b[\u0010?R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001a\u0010\u001e\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010=\"\u0004\ba\u0010?R\u001a\u0010\u001f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010=\"\u0004\bc\u0010?R\u001a\u0010 \u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010=\"\u0004\be\u0010?R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u001a\u0010#\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010=\"\u0004\bk\u0010?R\u001a\u0010$\u001a\u00020%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006\u0098\u0001"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/BaseVibeEffectConfig;", "shape", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Shape;", "roundRectDirection", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$RoundRectDirection;", "colorState", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;", "lightBaseColor", "Landroid/graphics/Color;", "lightPos", "Landroid/graphics/PointF;", "lightRadius", "", "lightIntensity", "glowIntensity", "glowRadius", "glowSharpness", "reflLightIntensity", "reflLightRadius", "reflAlbedo", "globalLuminance", "ditherVariation", "saturation", "outerSaturation", "stretch", "stretchDirLit", "initialViewAlpha", "lightMovement", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightEffect$Movement;", "frameRate", "outlineThickness", "boundarySmoothWidth", "shaderPrecision", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;", "touchIntensity", "lightMovementInterval", "", "<init>", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Shape;Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$RoundRectDirection;Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;Landroid/graphics/Color;Landroid/graphics/PointF;FFFFFFFFFFFFFFFLcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightEffect$Movement;FFFLcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;FJ)V", TextConst.KEY_PARAM_SOURCE, "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;)V", "getShape", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Shape;", "setShape", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Shape;)V", "getRoundRectDirection", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$RoundRectDirection;", "getColorState", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;", "setColorState", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/PresetEffectColor$State;)V", "getLightBaseColor", "()Landroid/graphics/Color;", "setLightBaseColor", "(Landroid/graphics/Color;)V", "getLightPos", "()Landroid/graphics/PointF;", "setLightPos", "(Landroid/graphics/PointF;)V", "getLightRadius", "()F", "setLightRadius", "(F)V", "getLightIntensity", "setLightIntensity", "getGlowIntensity", "setGlowIntensity", "getGlowRadius", "setGlowRadius", "getGlowSharpness", "setGlowSharpness", "getReflLightIntensity", "setReflLightIntensity", "getReflLightRadius", "setReflLightRadius", "getReflAlbedo", "setReflAlbedo", "getGlobalLuminance", "setGlobalLuminance", "getDitherVariation", "setDitherVariation", "getSaturation", "setSaturation", "getOuterSaturation", "setOuterSaturation", "getStretch", "setStretch", "getStretchDirLit", "setStretchDirLit", "getInitialViewAlpha", "setInitialViewAlpha", "getLightMovement", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightEffect$Movement;", "setLightMovement", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightEffect$Movement;)V", "getFrameRate", "setFrameRate", "getOutlineThickness", "setOutlineThickness", "getBoundarySmoothWidth", "setBoundarySmoothWidth", "getShaderPrecision", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;", "setShaderPrecision", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;)V", "getTouchIntensity", "setTouchIntensity", "getLightMovementInterval", "()J", "setLightMovementInterval", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Shape", "RoundRectDirection", "ShaderPrecision", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class GuidingLightConfig extends BaseVibeEffectConfig {
    public static final GuidingLightConfig ACTION_DARK;
    public static final GuidingLightConfig ACTION_LIGHT;
    public static final GuidingLightConfig BUTTON_DARK;
    public static final GuidingLightConfig BUTTON_LIGHT;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final GuidingLightConfig DEFAULT;
    public static final GuidingLightConfig DEFAULT_DARK;
    public static final GuidingLightConfig DEFAULT_LIGHT;
    public static final GuidingLightConfig NUDGE;
    public static final GuidingLightConfig NUDGE_AUTOMATION_DARK;
    public static final GuidingLightConfig NUDGE_AUTOMATION_LIGHT;
    public static final GuidingLightConfig NUDGE_DARK;
    public static final GuidingLightConfig NUDGE_LIGHT;
    public static final GuidingLightConfig PROCESSING_85;
    public static final GuidingLightConfig RESULT;
    public static final GuidingLightConfig RESULT_DARK;
    public static final GuidingLightConfig RESULT_LIGHT;
    public static final String TAG = "GuidingLightConfig";
    public static final float TOUCH_INTENSITY = 0.6f;
    private static final GuidingLightConfig VI_CONFIG_DEFAULT;
    private static final GuidingLightConfig VI_CONFIG_DEFAULT_DARK;
    private static final GuidingLightConfig VI_CONFIG_DEFAULT_LIGHT;
    private float boundarySmoothWidth;
    private PresetEffectColor.State colorState;
    private float ditherVariation;
    private float frameRate;
    private float globalLuminance;
    private float glowIntensity;
    private float glowRadius;
    private float glowSharpness;
    private float initialViewAlpha;
    private Color lightBaseColor;
    private float lightIntensity;
    private GuidingLightEffect.Movement lightMovement;
    private long lightMovementInterval;
    private PointF lightPos;
    private float lightRadius;
    private float outerSaturation;
    private float outlineThickness;
    private float reflAlbedo;
    private float reflLightIntensity;
    private float reflLightRadius;
    private final RoundRectDirection roundRectDirection;
    private float saturation;
    private ShaderPrecision shaderPrecision;
    private Shape shape;
    private float stretch;
    private float stretchDirLit;
    private float touchIntensity;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0003\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u0012\u0010\fR\u0016\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0014\u0010\u0003R\u0010\u0010\u0015\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u0003R\u0010\u0010\u001d\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b \u0010\u0003R\u0016\u0010!\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u0003R\u0010\u0010#\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Companion;", "", "<init>", "()V", "TAG", "", "TOUCH_INTENSITY", "", "VI_CONFIG_DEFAULT", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;", "getVI_CONFIG_DEFAULT$annotations", "getVI_CONFIG_DEFAULT", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;", "VI_CONFIG_DEFAULT_LIGHT", "getVI_CONFIG_DEFAULT_LIGHT$annotations", "getVI_CONFIG_DEFAULT_LIGHT", "VI_CONFIG_DEFAULT_DARK", "getVI_CONFIG_DEFAULT_DARK$annotations", "getVI_CONFIG_DEFAULT_DARK", "DEFAULT", "getDEFAULT$annotations", "BUTTON_LIGHT", "BUTTON_DARK", "DEFAULT_LIGHT", "DEFAULT_DARK", "ACTION_LIGHT", "ACTION_DARK", "PROCESSING_85", "getPROCESSING_85$annotations", "RESULT_LIGHT", "RESULT_DARK", "RESULT", "getRESULT$annotations", "NUDGE", "getNUDGE$annotations", "NUDGE_LIGHT", "NUDGE_DARK", "NUDGE_AUTOMATION_LIGHT", "NUDGE_AUTOMATION_DARK", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC6854c
        public static /* synthetic */ void getDEFAULT$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getNUDGE$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getPROCESSING_85$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getRESULT$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getVI_CONFIG_DEFAULT$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getVI_CONFIG_DEFAULT_DARK$annotations() {
        }

        @InterfaceC6854c
        public static /* synthetic */ void getVI_CONFIG_DEFAULT_LIGHT$annotations() {
        }

        public final GuidingLightConfig getVI_CONFIG_DEFAULT() {
            return GuidingLightConfig.VI_CONFIG_DEFAULT;
        }

        public final GuidingLightConfig getVI_CONFIG_DEFAULT_DARK() {
            return GuidingLightConfig.VI_CONFIG_DEFAULT_DARK;
        }

        public final GuidingLightConfig getVI_CONFIG_DEFAULT_LIGHT() {
            return GuidingLightConfig.VI_CONFIG_DEFAULT_LIGHT;
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$RoundRectDirection;", "", "vector", "Landroid/graphics/PointF;", "<init>", "(Ljava/lang/String;ILandroid/graphics/PointF;)V", "getVector", "()Landroid/graphics/PointF;", "ALL", "UP", "RIGHT", "DOWN", "LEFT", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum RoundRectDirection {
        ALL(new PointF(0.0f, 0.0f)),
        UP(new PointF(0.0f, -1.0f)),
        RIGHT(new PointF(1.0f, 0.0f)),
        DOWN(new PointF(0.0f, 1.0f)),
        LEFT(new PointF(-1.0f, 0.0f));

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
        private final PointF vector;

        RoundRectDirection(PointF pointF) {
            this.vector = pointF;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final PointF getVector() {
            return this.vector;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000ej\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;", "", "level", "", "description", "", "colorPrecision", "geometryPrecision", "coordinatePrecision", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLevel", "()I", "getDescription", "()Ljava/lang/String;", "getColorPrecision", "getGeometryPrecision", "getCoordinatePrecision", "LEVEL_0", "LEVEL_1", "LEVEL_2", "LEVEL_3", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ShaderPrecision {
        LEVEL_0(0, "Ultra Low Power", "lowp", "lowp", "mediump"),
        LEVEL_1(1, "Low Power", "lowp", "mediump", "mediump"),
        LEVEL_2(2, "Balanced", "mediump", "highp", "highp"),
        LEVEL_3(3, "High Quality", "highp", "highp", "highp");

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());
        private final String colorPrecision;
        private final String coordinatePrecision;
        private final String description;
        private final String geometryPrecision;
        private final int level;

        ShaderPrecision(int i11, String str, String str2, String str3, String str4) {
            this.level = i11;
            this.description = str;
            this.colorPrecision = str2;
            this.geometryPrecision = str3;
            this.coordinatePrecision = str4;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final String getColorPrecision() {
            return this.colorPrecision;
        }

        public final String getCoordinatePrecision() {
            return this.coordinatePrecision;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getGeometryPrecision() {
            return this.geometryPrecision;
        }

        public final int getLevel() {
            return this.level;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$Shape;", "", "<init>", "(Ljava/lang/String;I)V", "RoundRect", "Circle", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum Shape {
        RoundRect,
        Circle;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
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
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        float f23 = 0.0f;
        float f24 = 0.0f;
        float f25 = 0.0f;
        float f26 = 0.0f;
        float f27 = 0.0f;
        VI_CONFIG_DEFAULT = new GuidingLightConfig(null, null, null, null, null, 0.0f, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, null, 0.0f, f26, f27, null, 0.0f, 0L, 134217727, null);
        float f28 = 0.0f;
        float f29 = 0.0f;
        GuidingLightConfig guidingLightConfig = new GuidingLightConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f28, null, f26, f27, f29, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig.saturation = 1.15f;
        VI_CONFIG_DEFAULT_LIGHT = guidingLightConfig;
        float f31 = 0.0f;
        float f32 = 0.0f;
        GuidingLightConfig guidingLightConfig2 = new GuidingLightConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f28, f31, null, f27, f29, f32, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig2.saturation = 1.25f;
        VI_CONFIG_DEFAULT_DARK = guidingLightConfig2;
        float f33 = 0.0f;
        float f34 = 0.0f;
        DEFAULT = new GuidingLightConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f28, f31, f33, null, f29, f32, f34, null, 0.0f, 0L, 134217727, null);
        GuidingLightConfig guidingLightConfig3 = new GuidingLightConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f28, f31, f33, 0.0f, null, f32, f34, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig3.lightRadius = 3.0f;
        guidingLightConfig3.lightIntensity = 0.27f;
        guidingLightConfig3.glowIntensity = 0.2f;
        guidingLightConfig3.glowRadius = 2.0f;
        guidingLightConfig3.glowSharpness = 20.0f;
        guidingLightConfig3.reflLightIntensity = 0.85f;
        guidingLightConfig3.reflLightRadius = 2.0f;
        guidingLightConfig3.reflAlbedo = 0.15f;
        guidingLightConfig3.ditherVariation = 0.0f;
        guidingLightConfig3.globalLuminance = 1.1f;
        guidingLightConfig3.saturation = 1.16f;
        guidingLightConfig3.outerSaturation = 1.03f;
        guidingLightConfig3.stretch = 1.0f;
        guidingLightConfig3.stretchDirLit = 0.0f;
        guidingLightConfig3.outlineThickness = 75.0f;
        guidingLightConfig3.boundarySmoothWidth = 0.008f;
        guidingLightConfig3.colorState = PresetEffectColor.State.Button;
        GuidingLightEffect.Movement movement = GuidingLightEffect.Movement.NONE;
        guidingLightConfig3.lightMovement = movement;
        BUTTON_LIGHT = guidingLightConfig3;
        GuidingLightConfig guidingLightConfigCopy$default = copy$default(guidingLightConfig3, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfigCopy$default.lightIntensity = 0.5f;
        guidingLightConfigCopy$default.glowSharpness = 30.0f;
        guidingLightConfigCopy$default.globalLuminance = 1.15f;
        guidingLightConfigCopy$default.outerSaturation = 0.5f;
        guidingLightConfigCopy$default.outlineThickness = 80.0f;
        BUTTON_DARK = guidingLightConfigCopy$default;
        DEFAULT_LIGHT = guidingLightConfig3;
        DEFAULT_DARK = guidingLightConfigCopy$default;
        GuidingLightConfig guidingLightConfig4 = new GuidingLightConfig(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig4.lightRadius = 3.0f;
        guidingLightConfig4.lightIntensity = 0.27f;
        guidingLightConfig4.glowIntensity = 0.2f;
        guidingLightConfig4.glowRadius = 2.0f;
        guidingLightConfig4.glowSharpness = 20.0f;
        guidingLightConfig4.reflLightIntensity = 0.85f;
        guidingLightConfig4.reflLightRadius = 2.0f;
        guidingLightConfig4.reflAlbedo = 0.15f;
        guidingLightConfig4.ditherVariation = 0.0f;
        guidingLightConfig4.globalLuminance = 1.0f;
        guidingLightConfig4.saturation = 1.16f;
        guidingLightConfig4.outerSaturation = 1.03f;
        guidingLightConfig4.stretch = 1.0f;
        guidingLightConfig4.stretchDirLit = 0.0f;
        guidingLightConfig4.outlineThickness = 45.0f;
        guidingLightConfig4.colorState = PresetEffectColor.State.Action;
        ACTION_LIGHT = guidingLightConfig4;
        float f35 = 0.0f;
        float f36 = 0.0f;
        float f37 = 0.0f;
        float f38 = 0.0f;
        float f39 = 0.0f;
        float f41 = 0.0f;
        float f42 = 0.0f;
        float f43 = 0.0f;
        float f44 = 0.0f;
        float f45 = 0.0f;
        float f46 = 0.0f;
        float f47 = 0.0f;
        float f48 = 0.0f;
        GuidingLightConfig guidingLightConfigCopy$default2 = copy$default(guidingLightConfig4, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfigCopy$default2.lightIntensity = 0.5f;
        guidingLightConfigCopy$default2.glowIntensity = 0.3f;
        guidingLightConfigCopy$default2.glowSharpness = 25.0f;
        guidingLightConfigCopy$default2.globalLuminance = 1.0f;
        guidingLightConfigCopy$default2.outerSaturation = 0.6f;
        ACTION_DARK = guidingLightConfigCopy$default2;
        GuidingLightConfig guidingLightConfig5 = new GuidingLightConfig(null, null, null, null, null, f35, f36, f37, f38, f39, f41, f42, f43, f44, f45, f46, 0.0f, 0.0f, f47, f48, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig5.lightRadius = 3.0f;
        guidingLightConfig5.lightIntensity = 0.3f;
        guidingLightConfig5.glowIntensity = 0.2f;
        guidingLightConfig5.glowRadius = 2.0f;
        guidingLightConfig5.glowSharpness = 20.0f;
        guidingLightConfig5.reflLightIntensity = 0.85f;
        guidingLightConfig5.reflLightRadius = 2.0f;
        guidingLightConfig5.reflAlbedo = 0.15f;
        guidingLightConfig5.ditherVariation = 0.0f;
        guidingLightConfig5.globalLuminance = 1.0f;
        guidingLightConfig5.saturation = 1.16f;
        guidingLightConfig5.outerSaturation = 1.03f;
        guidingLightConfig5.stretch = 1.0f;
        guidingLightConfig5.stretchDirLit = 0.0f;
        guidingLightConfig5.outlineThickness = 0.0f;
        guidingLightConfig5.colorState = PresetEffectColor.State.Processing85;
        PROCESSING_85 = guidingLightConfig5;
        GuidingLightConfig guidingLightConfigCopy$default3 = copy$default(guidingLightConfig4, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfigCopy$default3.lightPos = new PointF(0.5f, -0.1f);
        guidingLightConfigCopy$default3.lightRadius = 2.2f;
        guidingLightConfigCopy$default3.lightIntensity = 0.5f;
        guidingLightConfigCopy$default3.outlineThickness = 45.0f;
        PresetEffectColor.State state = PresetEffectColor.State.Result;
        guidingLightConfigCopy$default3.colorState = state;
        guidingLightConfigCopy$default3.lightMovement = movement;
        RESULT_LIGHT = guidingLightConfigCopy$default3;
        GuidingLightConfig guidingLightConfigCopy$default4 = copy$default(guidingLightConfigCopy$default2, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfigCopy$default4.lightPos = new PointF(0.5f, -0.1f);
        guidingLightConfigCopy$default4.lightRadius = 2.2f;
        guidingLightConfigCopy$default4.lightIntensity = 0.25f;
        guidingLightConfigCopy$default4.colorState = state;
        guidingLightConfigCopy$default4.lightMovement = movement;
        RESULT_DARK = guidingLightConfigCopy$default4;
        RESULT = copy$default(guidingLightConfigCopy$default3, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        float f49 = 0.0f;
        float f51 = 0.0f;
        float f52 = 0.0f;
        GuidingLightConfig guidingLightConfig6 = new GuidingLightConfig(null, null, null, 0 == true ? 1 : 0, null, 0.0f, 0.0f, 0.0f, f35, f36, f37, f38, f39, f41, f42, f43, f44, f45, f46, f49, null, f47, f48, f51, null, f52, 0L, 134217727, null);
        guidingLightConfig6.lightRadius = 3.0f;
        guidingLightConfig6.lightIntensity = 0.1f;
        guidingLightConfig6.glowIntensity = 0.45f;
        guidingLightConfig6.glowRadius = 6.0f;
        guidingLightConfig6.glowSharpness = 20.0f;
        guidingLightConfig6.reflLightIntensity = 0.55f;
        guidingLightConfig6.reflLightRadius = 1.85f;
        guidingLightConfig6.reflAlbedo = 0.15f;
        guidingLightConfig6.ditherVariation = 0.0f;
        guidingLightConfig6.globalLuminance = 1.1f;
        guidingLightConfig6.saturation = 1.0f;
        guidingLightConfig6.outerSaturation = 1.0f;
        guidingLightConfig6.stretch = 1.0f;
        guidingLightConfig6.stretchDirLit = 0.0f;
        guidingLightConfig6.outlineThickness = 55.0f;
        guidingLightConfig6.lightMovement = movement;
        PresetEffectColor.State state2 = PresetEffectColor.State.Nudge;
        guidingLightConfig6.colorState = state2;
        NUDGE = guidingLightConfig6;
        float f53 = 0.0f;
        float f54 = 0.0f;
        float f55 = 0.0f;
        GuidingLightConfig guidingLightConfig7 = new GuidingLightConfig(0 == true ? 1 : 0, null, null, null, null, f36, f37, f38, f39, f41, f42, f43, f44, f45, f46, f49, f53, f47, f48, f51, 0 == true ? 1 : 0, f52, f54, f55, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig7.lightRadius = 3.0f;
        guidingLightConfig7.lightIntensity = 0.1f;
        guidingLightConfig7.glowIntensity = 0.45f;
        guidingLightConfig7.glowRadius = 6.0f;
        guidingLightConfig7.glowSharpness = 20.0f;
        guidingLightConfig7.reflLightIntensity = 0.55f;
        guidingLightConfig7.reflLightRadius = 1.85f;
        guidingLightConfig7.reflAlbedo = 0.15f;
        guidingLightConfig7.ditherVariation = 0.0f;
        guidingLightConfig7.globalLuminance = 1.1f;
        guidingLightConfig7.saturation = 1.0f;
        guidingLightConfig7.outerSaturation = 1.0f;
        guidingLightConfig7.stretch = 1.0f;
        guidingLightConfig7.stretchDirLit = 0.0f;
        guidingLightConfig7.outlineThickness = 55.0f;
        guidingLightConfig7.touchIntensity = 0.1f;
        guidingLightConfig7.lightBaseColor = Color.valueOf(Color.parseColor("#FFFFFFFF"));
        guidingLightConfig7.lightMovement = movement;
        guidingLightConfig7.colorState = state2;
        NUDGE_LIGHT = guidingLightConfig7;
        GuidingLightConfig guidingLightConfig8 = new GuidingLightConfig(0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, f37, f38, f39, f41, f42, f43, f44, f45, f46, f49, f53, f47, f48, f51, 0.0f, null, f54, f55, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfig8.lightRadius = 3.0f;
        guidingLightConfig8.lightIntensity = 0.05f;
        guidingLightConfig8.glowIntensity = 0.4f;
        guidingLightConfig8.glowRadius = 6.0f;
        guidingLightConfig8.glowSharpness = 20.0f;
        guidingLightConfig8.reflLightIntensity = 0.55f;
        guidingLightConfig8.reflLightRadius = 1.85f;
        guidingLightConfig8.reflAlbedo = 0.15f;
        guidingLightConfig8.ditherVariation = 0.0f;
        guidingLightConfig8.globalLuminance = 1.1f;
        guidingLightConfig8.saturation = 1.0f;
        guidingLightConfig8.outerSaturation = 1.0f;
        guidingLightConfig8.stretch = 1.0f;
        guidingLightConfig8.stretchDirLit = 0.0f;
        guidingLightConfig8.outlineThickness = 55.0f;
        guidingLightConfig8.touchIntensity = 0.1f;
        guidingLightConfig8.lightBaseColor = Color.valueOf(Color.parseColor("#FFFFFFFF"));
        guidingLightConfig8.lightMovement = movement;
        guidingLightConfig8.colorState = state2;
        NUDGE_DARK = guidingLightConfig8;
        GuidingLightConfig guidingLightConfigCopy$default5 = copy$default(guidingLightConfig7, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        PresetEffectColor.State state3 = PresetEffectColor.State.NudgeAutomation;
        guidingLightConfigCopy$default5.colorState = state3;
        NUDGE_AUTOMATION_LIGHT = guidingLightConfigCopy$default5;
        GuidingLightConfig guidingLightConfigCopy$default6 = copy$default(guidingLightConfig8, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
        guidingLightConfigCopy$default6.colorState = state3;
        NUDGE_AUTOMATION_DARK = guidingLightConfigCopy$default6;
    }

    public GuidingLightConfig() {
        this(null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217727, null);
    }

    public static /* synthetic */ GuidingLightConfig copy$default(GuidingLightConfig guidingLightConfig, Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State state, Color color, PointF pointF, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement movement, float f27, float f28, float f29, ShaderPrecision shaderPrecision, float f31, long j11, int i11, Object obj) {
        long j12;
        float f32;
        float f33;
        Shape shape2 = (i11 & 1) != 0 ? guidingLightConfig.shape : shape;
        RoundRectDirection roundRectDirection2 = (i11 & 2) != 0 ? guidingLightConfig.roundRectDirection : roundRectDirection;
        PresetEffectColor.State state2 = (i11 & 4) != 0 ? guidingLightConfig.colorState : state;
        Color color2 = (i11 & 8) != 0 ? guidingLightConfig.lightBaseColor : color;
        PointF pointF2 = (i11 & 16) != 0 ? guidingLightConfig.lightPos : pointF;
        float f34 = (i11 & 32) != 0 ? guidingLightConfig.lightRadius : f11;
        float f35 = (i11 & 64) != 0 ? guidingLightConfig.lightIntensity : f12;
        float f36 = (i11 & 128) != 0 ? guidingLightConfig.glowIntensity : f13;
        float f37 = (i11 & 256) != 0 ? guidingLightConfig.glowRadius : f14;
        float f38 = (i11 & 512) != 0 ? guidingLightConfig.glowSharpness : f15;
        float f39 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? guidingLightConfig.reflLightIntensity : f16;
        float f41 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? guidingLightConfig.reflLightRadius : f17;
        float f42 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? guidingLightConfig.reflAlbedo : f18;
        float f43 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? guidingLightConfig.globalLuminance : f19;
        Shape shape3 = shape2;
        float f44 = (i11 & 16384) != 0 ? guidingLightConfig.ditherVariation : f21;
        float f45 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? guidingLightConfig.saturation : f22;
        float f46 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? guidingLightConfig.outerSaturation : f23;
        float f47 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? guidingLightConfig.stretch : f24;
        float f48 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 ? guidingLightConfig.stretchDirLit : f25;
        float f49 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? guidingLightConfig.initialViewAlpha : f26;
        GuidingLightEffect.Movement movement2 = (i11 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? guidingLightConfig.lightMovement : movement;
        float f51 = (i11 & 2097152) != 0 ? guidingLightConfig.frameRate : f27;
        float f52 = (i11 & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 0 ? guidingLightConfig.outlineThickness : f28;
        float f53 = (i11 & 8388608) != 0 ? guidingLightConfig.boundarySmoothWidth : f29;
        ShaderPrecision shaderPrecision2 = (i11 & SpenWritingView.CAPTURE_BACKGROUND) != 0 ? guidingLightConfig.shaderPrecision : shaderPrecision;
        float f54 = (i11 & 33554432) != 0 ? guidingLightConfig.touchIntensity : f31;
        if ((i11 & 67108864) != 0) {
            f33 = f44;
            f32 = f54;
            j12 = guidingLightConfig.lightMovementInterval;
        } else {
            j12 = j11;
            f32 = f54;
            f33 = f44;
        }
        return guidingLightConfig.copy(shape3, roundRectDirection2, state2, color2, pointF2, f34, f35, f36, f37, f38, f39, f41, f42, f43, f33, f45, f46, f47, f48, f49, movement2, f51, f52, f53, shaderPrecision2, f32, j12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Shape getShape() {
        return this.shape;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final float getGlowSharpness() {
        return this.glowSharpness;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final float getReflLightIntensity() {
        return this.reflLightIntensity;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final float getReflLightRadius() {
        return this.reflLightRadius;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final float getReflAlbedo() {
        return this.reflAlbedo;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getGlobalLuminance() {
        return this.globalLuminance;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final float getSaturation() {
        return this.saturation;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getOuterSaturation() {
        return this.outerSaturation;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getStretch() {
        return this.stretch;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final float getStretchDirLit() {
        return this.stretchDirLit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RoundRectDirection getRoundRectDirection() {
        return this.roundRectDirection;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final float getInitialViewAlpha() {
        return this.initialViewAlpha;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final GuidingLightEffect.Movement getLightMovement() {
        return this.lightMovement;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final float getFrameRate() {
        return this.frameRate;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final float getOutlineThickness() {
        return this.outlineThickness;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final float getBoundarySmoothWidth() {
        return this.boundarySmoothWidth;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final ShaderPrecision getShaderPrecision() {
        return this.shaderPrecision;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final float getTouchIntensity() {
        return this.touchIntensity;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final long getLightMovementInterval() {
        return this.lightMovementInterval;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PresetEffectColor.State getColorState() {
        return this.colorState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Color getLightBaseColor() {
        return this.lightBaseColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PointF getLightPos() {
        return this.lightPos;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getLightRadius() {
        return this.lightRadius;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getLightIntensity() {
        return this.lightIntensity;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getGlowIntensity() {
        return this.glowIntensity;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final float getGlowRadius() {
        return this.glowRadius;
    }

    public final GuidingLightConfig copy(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float lightRadius, float lightIntensity, float glowIntensity, float glowRadius, float glowSharpness, float reflLightIntensity, float reflLightRadius, float reflAlbedo, float globalLuminance, float ditherVariation, float saturation, float outerSaturation, float stretch, float stretchDirLit, float initialViewAlpha, GuidingLightEffect.Movement lightMovement, float frameRate, float outlineThickness, float boundarySmoothWidth, ShaderPrecision shaderPrecision, float touchIntensity, long lightMovementInterval) {
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
        AbstractC6405j.m14278f(shaderPrecision, "shaderPrecision");
        return new GuidingLightConfig(shape, roundRectDirection, colorState, lightBaseColor, lightPos, lightRadius, lightIntensity, glowIntensity, glowRadius, glowSharpness, reflLightIntensity, reflLightRadius, reflAlbedo, globalLuminance, ditherVariation, saturation, outerSaturation, stretch, stretchDirLit, initialViewAlpha, lightMovement, frameRate, outlineThickness, boundarySmoothWidth, shaderPrecision, touchIntensity, lightMovementInterval);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuidingLightConfig)) {
            return false;
        }
        GuidingLightConfig guidingLightConfig = (GuidingLightConfig) other;
        return this.shape == guidingLightConfig.shape && this.roundRectDirection == guidingLightConfig.roundRectDirection && this.colorState == guidingLightConfig.colorState && AbstractC6405j.m14274b(this.lightBaseColor, guidingLightConfig.lightBaseColor) && AbstractC6405j.m14274b(this.lightPos, guidingLightConfig.lightPos) && Float.compare(this.lightRadius, guidingLightConfig.lightRadius) == 0 && Float.compare(this.lightIntensity, guidingLightConfig.lightIntensity) == 0 && Float.compare(this.glowIntensity, guidingLightConfig.glowIntensity) == 0 && Float.compare(this.glowRadius, guidingLightConfig.glowRadius) == 0 && Float.compare(this.glowSharpness, guidingLightConfig.glowSharpness) == 0 && Float.compare(this.reflLightIntensity, guidingLightConfig.reflLightIntensity) == 0 && Float.compare(this.reflLightRadius, guidingLightConfig.reflLightRadius) == 0 && Float.compare(this.reflAlbedo, guidingLightConfig.reflAlbedo) == 0 && Float.compare(this.globalLuminance, guidingLightConfig.globalLuminance) == 0 && Float.compare(this.ditherVariation, guidingLightConfig.ditherVariation) == 0 && Float.compare(this.saturation, guidingLightConfig.saturation) == 0 && Float.compare(this.outerSaturation, guidingLightConfig.outerSaturation) == 0 && Float.compare(this.stretch, guidingLightConfig.stretch) == 0 && Float.compare(this.stretchDirLit, guidingLightConfig.stretchDirLit) == 0 && Float.compare(this.initialViewAlpha, guidingLightConfig.initialViewAlpha) == 0 && this.lightMovement == guidingLightConfig.lightMovement && Float.compare(this.frameRate, guidingLightConfig.frameRate) == 0 && Float.compare(this.outlineThickness, guidingLightConfig.outlineThickness) == 0 && Float.compare(this.boundarySmoothWidth, guidingLightConfig.boundarySmoothWidth) == 0 && this.shaderPrecision == guidingLightConfig.shaderPrecision && Float.compare(this.touchIntensity, guidingLightConfig.touchIntensity) == 0 && this.lightMovementInterval == guidingLightConfig.lightMovementInterval;
    }

    public final float getBoundarySmoothWidth() {
        return this.boundarySmoothWidth;
    }

    public final PresetEffectColor.State getColorState() {
        return this.colorState;
    }

    public final float getDitherVariation() {
        return this.ditherVariation;
    }

    public final float getFrameRate() {
        return this.frameRate;
    }

    public final float getGlobalLuminance() {
        return this.globalLuminance;
    }

    public final float getGlowIntensity() {
        return this.glowIntensity;
    }

    public final float getGlowRadius() {
        return this.glowRadius;
    }

    public final float getGlowSharpness() {
        return this.glowSharpness;
    }

    public final float getInitialViewAlpha() {
        return this.initialViewAlpha;
    }

    public final Color getLightBaseColor() {
        return this.lightBaseColor;
    }

    public final float getLightIntensity() {
        return this.lightIntensity;
    }

    public final GuidingLightEffect.Movement getLightMovement() {
        return this.lightMovement;
    }

    public final long getLightMovementInterval() {
        return this.lightMovementInterval;
    }

    public final PointF getLightPos() {
        return this.lightPos;
    }

    public final float getLightRadius() {
        return this.lightRadius;
    }

    public final float getOuterSaturation() {
        return this.outerSaturation;
    }

    public final float getOutlineThickness() {
        return this.outlineThickness;
    }

    public final float getReflAlbedo() {
        return this.reflAlbedo;
    }

    public final float getReflLightIntensity() {
        return this.reflLightIntensity;
    }

    public final float getReflLightRadius() {
        return this.reflLightRadius;
    }

    public final RoundRectDirection getRoundRectDirection() {
        return this.roundRectDirection;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public final ShaderPrecision getShaderPrecision() {
        return this.shaderPrecision;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final float getStretch() {
        return this.stretch;
    }

    public final float getStretchDirLit() {
        return this.stretchDirLit;
    }

    public final float getTouchIntensity() {
        return this.touchIntensity;
    }

    public int hashCode() {
        return Long.hashCode(this.lightMovementInterval) + AbstractC0073a.m149a(this.touchIntensity, (this.shaderPrecision.hashCode() + AbstractC0073a.m149a(this.boundarySmoothWidth, AbstractC0073a.m149a(this.outlineThickness, AbstractC0073a.m149a(this.frameRate, (this.lightMovement.hashCode() + AbstractC0073a.m149a(this.initialViewAlpha, AbstractC0073a.m149a(this.stretchDirLit, AbstractC0073a.m149a(this.stretch, AbstractC0073a.m149a(this.outerSaturation, AbstractC0073a.m149a(this.saturation, AbstractC0073a.m149a(this.ditherVariation, AbstractC0073a.m149a(this.globalLuminance, AbstractC0073a.m149a(this.reflAlbedo, AbstractC0073a.m149a(this.reflLightRadius, AbstractC0073a.m149a(this.reflLightIntensity, AbstractC0073a.m149a(this.glowSharpness, AbstractC0073a.m149a(this.glowRadius, AbstractC0073a.m149a(this.glowIntensity, AbstractC0073a.m149a(this.lightIntensity, AbstractC0073a.m149a(this.lightRadius, (this.lightPos.hashCode() + ((this.lightBaseColor.hashCode() + ((this.colorState.hashCode() + ((this.roundRectDirection.hashCode() + (this.shape.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31)) * 31, 31);
    }

    public final void setBoundarySmoothWidth(float f11) {
        this.boundarySmoothWidth = f11;
    }

    public final void setColorState(PresetEffectColor.State state) {
        AbstractC6405j.m14278f(state, "<set-?>");
        this.colorState = state;
    }

    public final void setDitherVariation(float f11) {
        this.ditherVariation = f11;
    }

    public final void setFrameRate(float f11) {
        this.frameRate = f11;
    }

    public final void setGlobalLuminance(float f11) {
        this.globalLuminance = f11;
    }

    public final void setGlowIntensity(float f11) {
        this.glowIntensity = f11;
    }

    public final void setGlowRadius(float f11) {
        this.glowRadius = f11;
    }

    public final void setGlowSharpness(float f11) {
        this.glowSharpness = f11;
    }

    public final void setInitialViewAlpha(float f11) {
        this.initialViewAlpha = f11;
    }

    public final void setLightBaseColor(Color color) {
        AbstractC6405j.m14278f(color, "<set-?>");
        this.lightBaseColor = color;
    }

    public final void setLightIntensity(float f11) {
        this.lightIntensity = f11;
    }

    public final void setLightMovement(GuidingLightEffect.Movement movement) {
        AbstractC6405j.m14278f(movement, "<set-?>");
        this.lightMovement = movement;
    }

    public final void setLightMovementInterval(long j11) {
        this.lightMovementInterval = j11;
    }

    public final void setLightPos(PointF pointF) {
        AbstractC6405j.m14278f(pointF, "<set-?>");
        this.lightPos = pointF;
    }

    public final void setLightRadius(float f11) {
        this.lightRadius = f11;
    }

    public final void setOuterSaturation(float f11) {
        this.outerSaturation = f11;
    }

    public final void setOutlineThickness(float f11) {
        this.outlineThickness = f11;
    }

    public final void setReflAlbedo(float f11) {
        this.reflAlbedo = f11;
    }

    public final void setReflLightIntensity(float f11) {
        this.reflLightIntensity = f11;
    }

    public final void setReflLightRadius(float f11) {
        this.reflLightRadius = f11;
    }

    public final void setSaturation(float f11) {
        this.saturation = f11;
    }

    public final void setShaderPrecision(ShaderPrecision shaderPrecision) {
        AbstractC6405j.m14278f(shaderPrecision, "<set-?>");
        this.shaderPrecision = shaderPrecision;
    }

    public final void setShape(Shape shape) {
        AbstractC6405j.m14278f(shape, "<set-?>");
        this.shape = shape;
    }

    public final void setStretch(float f11) {
        this.stretch = f11;
    }

    public final void setStretchDirLit(float f11) {
        this.stretchDirLit = f11;
    }

    public final void setTouchIntensity(float f11) {
        this.touchIntensity = f11;
    }

    public String toString() {
        Shape shape = this.shape;
        RoundRectDirection roundRectDirection = this.roundRectDirection;
        PresetEffectColor.State state = this.colorState;
        Color color = this.lightBaseColor;
        PointF pointF = this.lightPos;
        float f11 = this.lightRadius;
        float f12 = this.lightIntensity;
        float f13 = this.glowIntensity;
        float f14 = this.glowRadius;
        float f15 = this.glowSharpness;
        float f16 = this.reflLightIntensity;
        float f17 = this.reflLightRadius;
        float f18 = this.reflAlbedo;
        float f19 = this.globalLuminance;
        float f21 = this.ditherVariation;
        float f22 = this.saturation;
        float f23 = this.outerSaturation;
        float f24 = this.stretch;
        float f25 = this.stretchDirLit;
        float f26 = this.initialViewAlpha;
        GuidingLightEffect.Movement movement = this.lightMovement;
        float f27 = this.frameRate;
        float f28 = this.outlineThickness;
        float f29 = this.boundarySmoothWidth;
        ShaderPrecision shaderPrecision = this.shaderPrecision;
        float f31 = this.touchIntensity;
        long j11 = this.lightMovementInterval;
        StringBuilder sb2 = new StringBuilder("GuidingLightConfig(shape=");
        sb2.append(shape);
        sb2.append(", roundRectDirection=");
        sb2.append(roundRectDirection);
        sb2.append(", colorState=");
        sb2.append(state);
        sb2.append(", lightBaseColor=");
        sb2.append(color);
        sb2.append(", lightPos=");
        sb2.append(pointF);
        sb2.append(", lightRadius=");
        sb2.append(f11);
        sb2.append(", lightIntensity=");
        AbstractC2834b.m8481B(sb2, f12, ", glowIntensity=", f13, ", glowRadius=");
        AbstractC2834b.m8481B(sb2, f14, ", glowSharpness=", f15, ", reflLightIntensity=");
        AbstractC2834b.m8481B(sb2, f16, ", reflLightRadius=", f17, ", reflAlbedo=");
        AbstractC2834b.m8481B(sb2, f18, ", globalLuminance=", f19, ", ditherVariation=");
        AbstractC2834b.m8481B(sb2, f21, ", saturation=", f22, ", outerSaturation=");
        AbstractC2834b.m8481B(sb2, f23, ", stretch=", f24, ", stretchDirLit=");
        AbstractC2834b.m8481B(sb2, f25, ", initialViewAlpha=", f26, ", lightMovement=");
        sb2.append(movement);
        sb2.append(", frameRate=");
        sb2.append(f27);
        sb2.append(", outlineThickness=");
        AbstractC2834b.m8481B(sb2, f28, ", boundarySmoothWidth=", f29, ", shaderPrecision=");
        sb2.append(shaderPrecision);
        sb2.append(", touchIntensity=");
        sb2.append(f31);
        sb2.append(", lightMovementInterval=");
        return AbstractC0073a.m157i(j11, ")", sb2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape) {
        this(shape, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217726, null);
        AbstractC6405j.m14278f(shape, "shape");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection) {
        this(shape, roundRectDirection, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217724, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState) {
        this(shape, roundRectDirection, colorState, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217720, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor) {
        this(shape, roundRectDirection, colorState, lightBaseColor, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217712, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217696, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217664, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217600, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217472, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134217216, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134216704, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134215680, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134213632, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134209536, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134201344, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134184960, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, 0.0f, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134152192, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, 0.0f, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 134086656, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, 0.0f, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 133955584, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, 0.0f, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 133693440, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, null, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 133169152, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, 0.0f, 0.0f, 0.0f, null, 0.0f, 0L, 132120576, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, f27, 0.0f, 0.0f, null, 0.0f, 0L, 130023424, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27, float f28) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, f27, f28, 0.0f, null, 0.0f, 0L, 125829120, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27, float f28, float f29) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, f27, f28, f29, null, 0.0f, 0L, 117440512, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27, float f28, float f29, ShaderPrecision shaderPrecision) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, f27, f28, f29, shaderPrecision, 0.0f, 0L, 100663296, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
        AbstractC6405j.m14278f(shaderPrecision, "shaderPrecision");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27, float f28, float f29, ShaderPrecision shaderPrecision, float f31) {
        this(shape, roundRectDirection, colorState, lightBaseColor, lightPos, f11, f12, f13, f14, f15, f16, f17, f18, f19, f21, f22, f23, f24, f25, f26, lightMovement, f27, f28, f29, shaderPrecision, f31, 0L, 67108864, null);
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
        AbstractC6405j.m14278f(shaderPrecision, "shaderPrecision");
    }

    public /* synthetic */ GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State state, Color color, PointF pointF, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement movement, float f27, float f28, float f29, ShaderPrecision shaderPrecision, float f31, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? Shape.RoundRect : shape, (i11 & 2) != 0 ? RoundRectDirection.ALL : roundRectDirection, (i11 & 4) != 0 ? PresetEffectColor.State.Common : state, (i11 & 8) != 0 ? Color.valueOf(Color.parseColor("#60FFFFFF")) : color, (i11 & 16) != 0 ? GuidingLightRenderEffect.Companion.Default.INSTANCE.getLightPos() : pointF, (i11 & 32) != 0 ? 1.92f : f11, (i11 & 64) != 0 ? 0.28f : f12, (i11 & 128) == 0 ? f13 : 0.28f, (i11 & 256) != 0 ? 1.25f : f14, (i11 & 512) != 0 ? 36.0f : f15, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? 0.48f : f16, (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? 1.82f : f17, (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? 0.0f : f18, (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? 1.0f : f19, (i11 & 16384) != 0 ? 0.07f : f21, (i11 & SpenSettingSelectionInfo.FIND_TYPE_VIDEO) != 0 ? 1.15f : f22, (i11 & SpenSettingSelectionInfo.FIND_TYPE_LINK) != 0 ? 0.9f : f23, (i11 & SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH) != 0 ? 1.65f : f24, (i11 & SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN) != 0 ? 0.0f : f25, (i11 & SpenSettingSelectionInfo.FIND_TYPE_PLOT) != 0 ? GuidingLightRenderEffect.Companion.Default.INSTANCE.getInitialViewAlpha$sesl_visualeffect_INTERNAL_2_1_10_release() : f26, (i11 & SpenSettingSelectionInfo.FIND_TYPE_MATH) != 0 ? GuidingLightEffect.Movement.DEFAULT : movement, (i11 & 2097152) != 0 ? 60.0f : f27, (i11 & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 0 ? 48.0f : f28, (i11 & 8388608) != 0 ? 0.0f : f29, (i11 & SpenWritingView.CAPTURE_BACKGROUND) != 0 ? ShaderPrecision.LEVEL_1 : shaderPrecision, (i11 & 33554432) != 0 ? 0.6f : f31, (i11 & 67108864) != 0 ? 1100L : j11);
    }

    public GuidingLightConfig(Shape shape, RoundRectDirection roundRectDirection, PresetEffectColor.State colorState, Color lightBaseColor, PointF lightPos, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f21, float f22, float f23, float f24, float f25, float f26, GuidingLightEffect.Movement lightMovement, float f27, float f28, float f29, ShaderPrecision shaderPrecision, float f31, long j11) {
        AbstractC6405j.m14278f(shape, "shape");
        AbstractC6405j.m14278f(roundRectDirection, "roundRectDirection");
        AbstractC6405j.m14278f(colorState, "colorState");
        AbstractC6405j.m14278f(lightBaseColor, "lightBaseColor");
        AbstractC6405j.m14278f(lightPos, "lightPos");
        AbstractC6405j.m14278f(lightMovement, "lightMovement");
        AbstractC6405j.m14278f(shaderPrecision, "shaderPrecision");
        this.shape = shape;
        this.roundRectDirection = roundRectDirection;
        this.colorState = colorState;
        this.lightBaseColor = lightBaseColor;
        this.lightPos = lightPos;
        this.lightRadius = f11;
        this.lightIntensity = f12;
        this.glowIntensity = f13;
        this.glowRadius = f14;
        this.glowSharpness = f15;
        this.reflLightIntensity = f16;
        this.reflLightRadius = f17;
        this.reflAlbedo = f18;
        this.globalLuminance = f19;
        this.ditherVariation = f21;
        this.saturation = f22;
        this.outerSaturation = f23;
        this.stretch = f24;
        this.stretchDirLit = f25;
        this.initialViewAlpha = f26;
        this.lightMovement = lightMovement;
        this.frameRate = f27;
        this.outlineThickness = f28;
        this.boundarySmoothWidth = f29;
        this.shaderPrecision = shaderPrecision;
        this.touchIntensity = f31;
        this.lightMovementInterval = j11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GuidingLightConfig(GuidingLightConfig source) {
        AbstractC6405j.m14278f(source, "source");
        Shape shape = source.shape;
        RoundRectDirection roundRectDirection = source.roundRectDirection;
        PresetEffectColor.State state = source.colorState;
        PointF pointF = source.lightPos;
        this(shape, roundRectDirection, state, null, new PointF(pointF.x, pointF.y), source.lightRadius, source.lightIntensity, source.glowIntensity, source.glowRadius, source.glowSharpness, source.reflLightIntensity, source.reflLightRadius, source.reflAlbedo, source.globalLuminance, source.ditherVariation, source.saturation, source.outerSaturation, source.stretch, source.stretchDirLit, source.initialViewAlpha, source.lightMovement, source.frameRate, source.outlineThickness, source.boundarySmoothWidth, source.shaderPrecision, source.touchIntensity, source.lightMovementInterval, 8, null);
    }
}
