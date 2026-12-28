package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Log;
import android.view.View;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.scs.p071ai.asr.tasks.C2962a;
import com.samsung.android.sesl.visualeffect.C3090R;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p004a3.AbstractC0073a;
import p157fv.AbstractC4891a;
import p157fv.AbstractC4894d;
import p566xx.AbstractC12166p;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 _2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001_B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\"H\u0002J\u000e\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\"J\u000e\u0010+\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\"J\u000e\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\"J\u000e\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\"J\u000e\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\"J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u000204H\u0002J\u000e\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020\u001d2\u0006\u00109\u001a\u000204J\u000e\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\"J\u0010\u0010<\u001a\u00020\u001d2\b\u0010=\u001a\u0004\u0018\u00010>J\u0010\u0010?\u001a\u00020\u001d2\b\u0010=\u001a\u0004\u0018\u00010>J\u000e\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u000204J\u000e\u0010B\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\"J\u000e\u0010C\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\"J\u0010\u0010E\u001a\u00020\u001d2\b\b\u0001\u0010F\u001a\u00020GJ\u000e\u0010H\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\"J\u000e\u0010I\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\"J\u000e\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\"J\u000e\u0010L\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\"J\u000e\u0010M\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020\"J\u000e\u0010N\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020\"J\u000e\u0010P\u001a\u00020\u001d2\u0006\u0010Q\u001a\u00020\"J\u000e\u0010R\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020\"J\u0012\u0010S\u001a\u00020\u001d2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u001c\u0010T\u001a\u00020\u001d2\b\u0010U\u001a\u0004\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u000104H\u0016J\u000e\u0010X\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\u0005J\u000e\u0010Z\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\"J\u000e\u0010\\\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020\"J\b\u0010^\u001a\u00020\u001dH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00118VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0012\u0010'\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0004\n\u0002\u0010(¨\u0006`"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightRenderEffect;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/IColorizable;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/IProgressive;", "roundRectType", "", "precision", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;", "<init>", "(ZLcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;)V", "shader", "Landroid/graphics/RuntimeShader;", "getShader", "()Landroid/graphics/RuntimeShader;", "setShader", "(Landroid/graphics/RuntimeShader;)V", "renderEffect", "Landroid/graphics/RenderEffect;", "getRenderEffect", "()Landroid/graphics/RenderEffect;", "setRenderEffect", "(Landroid/graphics/RenderEffect;)V", "startProgress", "", "getStartProgress", "()J", "setStartProgress", "(J)V", "onInitialize", "", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "setProgress", "progress", "", "setViewAlpha", "view", "Landroid/view/View;", "alpha", "prevViewAlpha", "Ljava/lang/Float;", "setStretch", "stretch", "setStretchDirLit", "setSaturation", "saturation", "setGlobalLuminance", "luminance", "setOuterSaturation", "outerSaturation", "setViewCenter", "center", "Landroid/graphics/PointF;", "setBorderWidth", "borderInPixel", "Landroid/graphics/Point;", "setRoundRectDirection", "directionVector", "setViewCornerRadius", "radius", "setLightmap", "bitmap", "Landroid/graphics/Bitmap;", "setLightmapGlow", "setLightPos", "pos", "setLightRadius", "setLightIntensity", "intensity", "setLightColor", WiggleAnimationConfig.KEY_COLORINT, "", "setGlowIntensity", "setGlowRadius", "setGlowSharpness", "sharpness", "setReflLightRadius", "setReflLightIntensity", "setReflAlbedo", "albedo", "setDitherVariation", "ditherVariation", "setCircleRadius", "setTintTexture", "setTintShader", "tintShader", "Landroid/graphics/Shader;", "tintFragSize", "setTintFlipX", "flipX", "setOutlineThickness", CaptureRoutineContract.Tool.PARAM_SIZE, "setBoundarySmoothWidth", IParameterKey.SRC_WIDTH, "destroy", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class GuidingLightRenderEffect extends VibeRenderEffectBase implements IColorizable, IProgressive {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final GuidingLightConfig.ShaderPrecision precision;
    private Float prevViewAlpha;
    private RenderEffect renderEffect;
    private final boolean roundRectType;
    private RuntimeShader shader;
    private long startProgress;

    @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightRenderEffect$Companion;", "", "<init>", "()V", "generateShader", "", "precision", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig$ShaderPrecision;", "Default", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {

        @Metadata(m14255d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020\u0015X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006("}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightRenderEffect$Companion$Default;", "", "<init>", "()V", "lightmapRes", "", "getLightmapRes", "()I", "lightPos", "Landroid/graphics/PointF;", "getLightPos", "()Landroid/graphics/PointF;", "lightColor", "getLightColor", "bmpLightmap", "Landroid/graphics/Bitmap;", "getBmpLightmap", "()Landroid/graphics/Bitmap;", "setBmpLightmap", "(Landroid/graphics/Bitmap;)V", "lightRadius", "", "lightIntensity", "glowIntensity", "glowRadius", "glowSharpness", "reflLightIntensity", "reflLightRadius", "reflAlbedo", "ditherVariation", "globalLuminance", "saturation", "outerSaturation", "stretch", "stretchDirLit", "outlineThickness", "boundarySmoothWidth", "initialViewAlpha", "getInitialViewAlpha$sesl_visualeffect_INTERNAL_2_1_10_release", "()F", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Default {
            private static Bitmap bmpLightmap = null;
            public static final float boundarySmoothWidth = 0.0f;
            public static final float ditherVariation = 0.07f;
            public static final float globalLuminance = 1.0f;
            public static final float glowIntensity = 0.28f;
            public static final float glowRadius = 1.25f;
            public static final float glowSharpness = 36.0f;
            public static final float lightIntensity = 0.28f;
            public static final float lightRadius = 1.92f;
            public static final float outerSaturation = 0.9f;
            public static final float outlineThickness = 48.0f;
            public static final float reflAlbedo = 0.0f;
            public static final float reflLightIntensity = 0.48f;
            public static final float reflLightRadius = 1.82f;
            public static final float saturation = 1.15f;
            public static final float stretch = 1.65f;
            public static final float stretchDirLit = 0.0f;
            public static final Default INSTANCE = new Default();
            private static final int lightmapRes = C3090R.drawable.lightmap;
            private static final PointF lightPos = new PointF(0.5f, 0.5f);
            private static final int lightColor = Color.parseColor("#FFFFFF");
            private static final float initialViewAlpha = 1.0f;

            private Default() {
            }

            public final Bitmap getBmpLightmap() {
                return bmpLightmap;
            }

            public final float getInitialViewAlpha$sesl_visualeffect_INTERNAL_2_1_10_release() {
                return initialViewAlpha;
            }

            public final int getLightColor() {
                return lightColor;
            }

            public final PointF getLightPos() {
                return lightPos;
            }

            public final int getLightmapRes() {
                return lightmapRes;
            }

            public final void setBmpLightmap(Bitmap bitmap) {
                bmpLightmap = bitmap;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String generateShader(GuidingLightConfig.ShaderPrecision precision) {
            AbstractC6405j.m14278f(precision, "precision");
            String str = (AbstractC6405j.m14274b(precision.getColorPrecision(), "lowp") || AbstractC6405j.m14274b(precision.getColorPrecision(), "mediump")) ? "half" : "float";
            String str2 = (AbstractC6405j.m14274b(precision.getGeometryPrecision(), "lowp") || AbstractC6405j.m14274b(precision.getGeometryPrecision(), "mediump")) ? "half" : "float";
            String str3 = (AbstractC6405j.m14274b(precision.getCoordinatePrecision(), "lowp") || AbstractC6405j.m14274b(precision.getCoordinatePrecision(), "mediump")) ? "half" : "float";
            StringBuilder sbM17555p = AbstractC8471a.m17555p("\n\nuniform shader tintShader;\nuniform half2 uTintShaderSize;\n// TODO possible for any transforming with mat3 for trs, but currently just for flipping since there's no requirements at least now.\nuniform half2 uTintFlipDirection; \n\nhalf useTint() {\n    return step(0.01, abs(uTintShaderSize.x * uTintShaderSize.y)); \n}\n    \nhalf4 texTint(half2 uv) {\n    uv = mix(uv, half2(1 - uv.x, uv.y), step(0.5, uTintFlipDirection.x));\n    return tintShader.eval(uv * uTintShaderSize);\n}\n\n// get tint color aligned center\nhalf3 getTintColor(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    return clamp(texTint(guv).rgb, half3(0), half3(1));\n}\n\n// get tint color aligned center\nhalf4 getTintColorAlpha(half2 uv, half2 resolution) {\n    half2 guv = uv;\n    half asp = resolution.x / resolution.y;\n    if (asp > 1) {\n        guv.y /= asp;\n        guv.y += 0.5 * (1 - 1 / asp);\n    } else {\n        guv.x *= asp;\n        guv.x += 0.5 * (1 - asp);\n    }\n    half4 tint = texTint(guv);\n    return clamp(tint, half4(0), half4(1));\n}\n        \nuniform shader inputShader;\nuniform shader lightMapShader;\nuniform shader lightMapGlowShader;\n\nuniform ", str3, "2 uSize;\nuniform ", str, " uProgress;\n\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 uLightMapSize;\nuniform ", str3, "2 uLightMapGlowSize;\n\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uDitherVariation;\n\n// for view shape\nuniform ", str3, "2 uViewCenter; // normalized value\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uViewAlpha;\nuniform int uRoundRectShape;\nuniform ", str2, " uCornerRadius;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str2, " uOutlineThickness;\nuniform ", str3, "2 uRoundRectDirection;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str2, " uCircleRadius;\nuniform ", str3, "2 uBorderWidth; // inset\n\n// directional light \nuniform ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 uLightPos;\nuniform ", str, " uLightRadius;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, "4 uLightColor;\nuniform ", str, " uLightIntensity;\n\n// glow light\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uGlowIntensity;\nuniform ", str, " uGlowRadius;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uGlowSharpness;\n\n// reflection light\nuniform ", str, " uReflRadius;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uReflLightIntensity;\nuniform ", str, " uReflAlbedo;\n\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uGlobalLuminance;\nuniform ", str, " uOuterSaturation;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uSaturation;\n\nuniform ", str, " uStretch;\nuniform ");
            AbstractC0073a.m146B(sbM17555p, str, " uStretchDirLit;\n\nuniform ", str, " uBoundarySmoothWidth;\n\n// get relative uv based on longer length among width and height of the view.\n");
            AbstractC0073a.m146B(sbM17555p, str3, "2 relativeUv(", str3, "2 uv, ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 pos, ", str, " scale, ");
            AbstractC0073a.m146B(sbM17555p, str, " stretch) {\n    ", str3, " asp = uSize.x / uSize.y;\n    asp = stretch >= 0.01 ? stretch : asp;\n\n    if (asp > 1) {\n    pos.y /= asp;\n    uv.y /= asp;\n    } else {\n    pos.x *= asp;\n    uv.x *= asp;\n    }\n    pos /= scale;\n    uv /= scale;\n    uv -= pos - ");
            AbstractC0073a.m146B(sbM17555p, str3, "2(0.5);// translate\n    return uv;\n}\n\n", str, "4 texView(");
            AbstractC0073a.m146B(sbM17555p, str3, "2 uv) {\n    ", str, "4 c = inputShader.eval(uv * uSize);\n    c.rgb *= c.a;\n    return c;\n}\n\n");
            AbstractC0073a.m146B(sbM17555p, str, " rand(", str3, "2 uv) {\n    return fract(sin(dot(uv, ");
            AbstractC0073a.m146B(sbM17555p, str3, "2(12.9898, 78.233))) * 43758.5453);\n}\n\n", str, " dither(");
            AbstractC0073a.m146B(sbM17555p, str3, "2 uv, ", str, " variation) {\n    return 1 + variation * 2 * (rand(uv * 10.0) - 0.5);\n}\n\n");
            AbstractC0073a.m146B(sbM17555p, str2, " sdRoundRect(vec2 fragCoord, ", str3, "2 center, ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 size, ", str2, " radius) {\n    return length(max(abs(fragCoord - center) - size + radius, 0.0)) - radius;\n}\n\n");
            AbstractC0073a.m146B(sbM17555p, str, " lightmap(", str3, "2 uv, ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 pos, ", str, " scale, ");
            AbstractC0073a.m146B(sbM17555p, str, " intensity, ", str, " stretch) {\n    uv = relativeUv(uv, pos, scale, stretch);\n    return length(lightMapShader.eval(uv * uLightMapSize).rgb) / sqrt(3) * intensity;\n}\n\n");
            AbstractC0073a.m146B(sbM17555p, str, " lightmapGlow(", str3, "2 uv, ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 pos, ", str, " scale, ");
            AbstractC0073a.m146B(sbM17555p, str, " intensity, ", str, " stretch) {\n    uv = relativeUv(uv, pos, scale, stretch);\n    return length(lightMapGlowShader.eval(uv * uLightMapGlowSize).rgb) / sqrt(3) * intensity;\n}\n\nfloat getRadius(");
            AbstractC0073a.m146B(sbM17555p, str3, "2 halfViewSize, bool useDirection, bool isCornerDirection) {\n    if (uRoundRectShape == 0) { // circle\n        return uCircleRadius;\n    }\n    \n    if (!useDirection || isCornerDirection) {\n        return min(min(halfViewSize.x, halfViewSize.y), uCornerRadius);\n    }\n\n    return 0.01;\n}\n\nfloat sdf(vec2 fragCoord, ", str3, "2 halfViewSize) {\n    // detect rounded direction\n    vec2 signedQuadrant = fragCoord - uViewCenter * uSize;\n    vec2 dv = uRoundRectDirection * signedQuadrant;\n    bool useDirection = length(uRoundRectDirection) >= 0.1;\n    bool isCornerDirection = dv.x + dv.y >= 1.;\n    float radius = getRadius(halfViewSize, useDirection, isCornerDirection);\n\n    ");
            AbstractC0073a.m146B(sbM17555p, str2, " dist = sdRoundRect(fragCoord, uViewCenter * uSize, halfViewSize, radius);\n    ", str2, " attenuation = uOutlineThickness;\n\n    return dist / attenuation;\n}\n\n");
            AbstractC0073a.m146B(sbM17555p, str, "4 main(vec2 fragCoord) {\n    vec2 uv = fragCoord / uSize;\n\n    ", str, "4 view = texView(uv);\n    ");
            AbstractC0073a.m146B(sbM17555p, str3, "2 halfViewSize = 0.5 * uSize - uBorderWidth;\n    ", str3, " ratioByY = uSize.x / uSize.y;\n    ");
            AbstractC0073a.m146B(sbM17555p, str3, " minSizeLength = ratioByY >= 1. ? uSize.y : uSize.x;\n\n    // use proper sdf by primitive type of the view.\n    float dist = sdf(fragCoord, halfViewSize);\n\n    // smooth transition factor for inner/outer boundary (0.0 = inner, 1.0 = outer)\n    float outFactor = smoothstep(-uBoundarySmoothWidth, uBoundarySmoothWidth, dist);\n\n    // compute light\n    ", str, " lit = lightmap(uv, uLightPos, uLightRadius, uLightIntensity, uStretchDirLit);\n\n    // compute glow\n    // Note that RoundedRect using direction should have disabled the glow light because of limitation of the sdf.\n    ");
            AbstractC0073a.m146B(sbM17555p, str, " useDirection = step(0.1, length(uRoundRectDirection));\n    ", str, " glowLit = lightmapGlow(uv, uLightPos, uGlowRadius, uGlowIntensity, uStretch);\n    ");
            AbstractC0073a.m146B(sbM17555p, str, " glow = (1 - useDirection) * smoothstep(glowLit, 0, abs(dist));\n    glow = pow(glow, uGlowSharpness);\n\n    // compute fakey light reflection by sdf\n    ", str, " reflLit = lightmapGlow(uv, uLightPos, uReflRadius, uReflLightIntensity, uStretch);\n    ");
            AbstractC0073a.m146B(sbM17555p, str, " distForOut = clamp(dist, 0.0, 0.99);\n    ", str, " outerReflLit = reflLit * clamp(pow(1 - distForOut, 4.5) + 0.1 * (1 - distForOut), 0, 1);\n    ");
            AbstractC0073a.m146B(sbM17555p, str, " innerReflLit = uReflAlbedo * reflLit;\n    reflLit = mix(innerReflLit, outerReflLit, outFactor);\n    ", str, " refl = smoothstep(uReflRadius, 0, dist);\n\n    // build lights\n    ");
            AbstractC0073a.m146B(sbM17555p, str, " luminance = max(glow * glowLit, refl * reflLit);\n    // add directional light on the view (smoothly blended at boundary)\n    luminance += mix(lit, 0.0, outFactor);\n    ", str, " alpha = mix(luminance * uGlobalLuminance, view.a, view.a);\n    const ");
            AbstractC0073a.m146B(sbM17555p, str, " epsilon = 0.0001;\n    if (alpha < epsilon) {\n    return ", str, "4(0, 0, 0, 0);\n    }\n    luminance = clamp(luminance, 0, 1);\n\n    ");
            AbstractC0073a.m146B(sbM17555p, str, "4 litColor = ", str, "4(0.0);\n    litColor.rgb += luminance * uLightColor.rgb;\n    litColor.rgb *= dither(fract(uv * uProgress), uDitherVariation);\n    litColor.rgb = clamp(litColor.rgb, ");
            AbstractC0073a.m146B(sbM17555p, str, "3(0), ", str, "3(1));\n\n    // apply color tint\n    ");
            AbstractC0073a.m146B(sbM17555p, str, "4 tintColor = getTintColorAlpha(uv, uSize);\n    litColor.rgb = mix(litColor.rgb, litColor.rgb * tintColor.rgb, useTint()) * uSaturation;\n    // smooth transition for outer saturation at boundary\n    litColor.rgb = mix(litColor.rgb, litColor.rgb * uOuterSaturation, outFactor);\n    luminance *= tintColor.a;\n    litColor.a = luminance * uGlobalLuminance;\n\n    ", str, "3 color = litColor.rgb * uGlobalLuminance + view.rgb * view.a * (1 - litColor.a);\n    // use premult as default btw lighting and view\n    return ");
            sbM17555p.append(str);
            sbM17555p.append("4(color, alpha);\n}\n            ");
            return AbstractC12166p.m21682c(sbM17555p.toString());
        }

        private Companion() {
        }
    }

    public /* synthetic */ GuidingLightRenderEffect(boolean z9, GuidingLightConfig.ShaderPrecision shaderPrecision, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z9, (i11 & 2) != 0 ? GuidingLightConfig.ShaderPrecision.LEVEL_1 : shaderPrecision);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(GuidingLightRenderEffect guidingLightRenderEffect, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setIntUniform("uRoundRectShape", guidingLightRenderEffect.roundRectType ? 1 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBorderWidth$lambda$11(GuidingLightRenderEffect guidingLightRenderEffect, Point point, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uBorderWidth", point.x, point.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBoundarySmoothWidth$lambda$37(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uBoundarySmoothWidth", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCircleRadius$lambda$29(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uCircleRadius", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDitherVariation$lambda$28(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uDitherVariation", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setGlobalLuminance$lambda$8(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uGlobalLuminance", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setGlowIntensity$lambda$22(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uGlowIntensity", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setGlowRadius$lambda$23(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uGlowRadius", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setGlowSharpness$lambda$24(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uGlowSharpness", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightColor$lambda$21(GuidingLightRenderEffect guidingLightRenderEffect, Color color, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uLightColor", color.red(), color.green(), color.blue(), color.alpha());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightIntensity$lambda$20(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uLightIntensity", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightPos$lambda$18(GuidingLightRenderEffect guidingLightRenderEffect, PointF pointF, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uLightPos", pointF.x, pointF.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightRadius$lambda$19(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uLightRadius", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightmap$lambda$15(Bitmap bitmap, GuidingLightRenderEffect guidingLightRenderEffect, RuntimeShader runtimeShader) {
        if (bitmap != null) {
            RuntimeShader shader = guidingLightRenderEffect.getShader();
            if (shader != null) {
                Shader.TileMode tileMode = Shader.TileMode.DECAL;
                shader.setInputBuffer("lightMapShader", new BitmapShader(bitmap, tileMode, tileMode));
            }
            RuntimeShader shader2 = guidingLightRenderEffect.getShader();
            if (shader2 != null) {
                shader2.setFloatUniform("uLightMapSize", bitmap.getWidth(), bitmap.getHeight());
                return;
            }
            return;
        }
        Bitmap bmpLightmap = Companion.Default.INSTANCE.getBmpLightmap();
        if (bmpLightmap != null) {
            RuntimeShader shader3 = guidingLightRenderEffect.getShader();
            if (shader3 != null) {
                Shader.TileMode tileMode2 = Shader.TileMode.DECAL;
                shader3.setInputBuffer("lightMapShader", new BitmapShader(bmpLightmap, tileMode2, tileMode2));
            }
            RuntimeShader shader4 = guidingLightRenderEffect.getShader();
            if (shader4 != null) {
                shader4.setFloatUniform("uLightMapSize", bmpLightmap.getWidth(), bmpLightmap.getHeight());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightmapGlow$lambda$17(Bitmap bitmap, GuidingLightRenderEffect guidingLightRenderEffect, RuntimeShader runtimeShader) {
        if (bitmap != null) {
            RuntimeShader shader = guidingLightRenderEffect.getShader();
            if (shader != null) {
                Shader.TileMode tileMode = Shader.TileMode.DECAL;
                shader.setInputBuffer("lightMapGlowShader", new BitmapShader(bitmap, tileMode, tileMode));
            }
            RuntimeShader shader2 = guidingLightRenderEffect.getShader();
            if (shader2 != null) {
                shader2.setFloatUniform("uLightMapGlowSize", bitmap.getWidth(), bitmap.getHeight());
                return;
            }
            return;
        }
        Bitmap bmpLightmap = Companion.Default.INSTANCE.getBmpLightmap();
        if (bmpLightmap != null) {
            RuntimeShader shader3 = guidingLightRenderEffect.getShader();
            if (shader3 != null) {
                Shader.TileMode tileMode2 = Shader.TileMode.DECAL;
                shader3.setInputBuffer("lightMapGlowShader", new BitmapShader(bmpLightmap, tileMode2, tileMode2));
            }
            RuntimeShader shader4 = guidingLightRenderEffect.getShader();
            if (shader4 != null) {
                shader4.setFloatUniform("uLightMapGlowSize", bmpLightmap.getWidth(), bmpLightmap.getHeight());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOuterSaturation$lambda$9(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uOuterSaturation", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOutlineThickness$lambda$36(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uOutlineThickness", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgress$lambda$3(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uProgress", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setReflAlbedo$lambda$27(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uReflAlbedo", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setReflLightIntensity$lambda$26(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uReflLightIntensity", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setReflLightRadius$lambda$25(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uReflRadius", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setRoundRectDirection$lambda$12(GuidingLightRenderEffect guidingLightRenderEffect, PointF pointF, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uRoundRectDirection", pointF.x, pointF.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSaturation$lambda$7(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSaturation", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStretch$lambda$5(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uStretch", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setStretchDirLit$lambda$6(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uStretchDirLit", f11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTintFlipX$lambda$35(GuidingLightRenderEffect guidingLightRenderEffect, boolean z9, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            guidingLightRenderEffect.setTintFlipDirection(shader, new PointF(z9 ? 1.0f : 0.0f, 0.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTintShader$lambda$33(GuidingLightRenderEffect guidingLightRenderEffect, Shader shader, PointF pointF, RuntimeShader runtimeShader) {
        RuntimeShader shader2 = guidingLightRenderEffect.getShader();
        if (shader2 != null) {
            guidingLightRenderEffect.setTintShaderUniforms(shader2, shader, pointF);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTintTexture$lambda$31(GuidingLightRenderEffect guidingLightRenderEffect, Bitmap bitmap, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            guidingLightRenderEffect.setTintTexture(shader, bitmap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewAlpha$lambda$4(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uViewAlpha", f11);
        }
        guidingLightRenderEffect.prevViewAlpha = Float.valueOf(f11);
    }

    private final void setViewCenter(PointF center) {
        updateShader(new C3110m(this, center, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewCenter$lambda$10(GuidingLightRenderEffect guidingLightRenderEffect, PointF pointF, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uViewCenter", pointF.x, pointF.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setViewCornerRadius$lambda$13(GuidingLightRenderEffect guidingLightRenderEffect, float f11, RuntimeShader runtimeShader) {
        RuntimeShader shader = guidingLightRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uCornerRadius", f11);
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase, com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void destroy() {
        super.destroy();
        Log.i(VibeRenderEffectBase.TAG, "destroy");
        Companion.Default r1 = Companion.Default.INSTANCE;
        Bitmap bmpLightmap = r1.getBmpLightmap();
        if (bmpLightmap != null) {
            bmpLightmap.recycle();
        }
        r1.setBmpLightmap(null);
        setRenderEffect(null);
        setShader(null);
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public RenderEffect getRenderEffect() {
        RuntimeShader shader = getShader();
        if (shader != null) {
            return RenderEffect.createRuntimeShaderEffect(shader, "inputShader");
        }
        return null;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public RuntimeShader getShader() {
        return this.shader;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive
    public long getStartProgress() {
        return this.startProgress;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive
    public void initProgressByTime() {
        IProgressive.DefaultImpls.initProgressByTime(this);
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase
    public void onInitialize(Context appContext) {
        AbstractC6405j.m14278f(appContext, "appContext");
        Companion.Default r1 = Companion.Default.INSTANCE;
        if (r1.getBmpLightmap() == null) {
            r1.setBmpLightmap(BitmapFactory.decodeResource(appContext.getResources(), r1.getLightmapRes()));
        }
        Bitmap bmpLightmap = r1.getBmpLightmap();
        if (bmpLightmap != null) {
            setLightmap(bmpLightmap);
            setLightmapGlow(bmpLightmap);
        }
    }

    public final void setBorderWidth(Point borderInPixel) {
        AbstractC6405j.m14278f(borderInPixel, "borderInPixel");
        updateShader(new C2157e(4, this, borderInPixel));
    }

    public final void setBoundarySmoothWidth(float width) {
        updateShader(new C3106i(this, width, 18));
    }

    public final void setCircleRadius(float radius) {
        updateShader(new C3106i(this, radius, 17));
    }

    public final void setDitherVariation(float ditherVariation) {
        updateShader(new C3106i(this, ditherVariation, 13));
    }

    public final void setGlobalLuminance(float luminance) {
        updateShader(new C3106i(this, luminance, 2));
    }

    public final void setGlowIntensity(float intensity) {
        updateShader(new C3106i(this, intensity, 9));
    }

    public final void setGlowRadius(float radius) {
        updateShader(new C3106i(this, radius, 10));
    }

    public final void setGlowSharpness(float sharpness) {
        updateShader(new C3106i(this, sharpness, 16));
    }

    public final void setLightColor(int color) {
        Color colorValueOf = Color.valueOf(color);
        AbstractC6405j.m14277e(colorValueOf, "valueOf(...)");
        updateShader(new C2157e(3, this, colorValueOf));
    }

    public final void setLightIntensity(float intensity) {
        updateShader(new C3106i(this, intensity, 8));
    }

    public final void setLightPos(PointF pos) {
        AbstractC6405j.m14278f(pos, "pos");
        updateShader(new C3110m(this, pos, 2));
    }

    public final void setLightRadius(float radius) {
        updateShader(new C3106i(this, radius, 11));
    }

    public final void setLightmap(Bitmap bitmap) {
        updateShader(new C3107j(bitmap, this, 1));
    }

    public final void setLightmapGlow(Bitmap bitmap) {
        updateShader(new C3107j(bitmap, this, 2));
    }

    public final void setOuterSaturation(float outerSaturation) {
        updateShader(new C3106i(this, outerSaturation, 19));
    }

    public final void setOutlineThickness(float size) {
        updateShader(new C3106i(this, size, 7));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive
    public void setProgress(float progress) {
        updateShader(new C3106i(this, progress, 4));
    }

    public final void setReflAlbedo(float albedo) {
        updateShader(new C3106i(this, albedo, 1));
    }

    public final void setReflLightIntensity(float intensity) {
        updateShader(new C3106i(this, intensity, 0));
    }

    public final void setReflLightRadius(float radius) {
        updateShader(new C3106i(this, radius, 6));
    }

    public void setRenderEffect(RenderEffect renderEffect) {
        this.renderEffect = renderEffect;
    }

    public final void setRoundRectDirection(PointF directionVector) {
        AbstractC6405j.m14278f(directionVector, "directionVector");
        updateShader(new C3110m(this, directionVector, 1));
    }

    public final void setSaturation(float saturation) {
        updateShader(new C3106i(this, saturation, 14));
    }

    public void setShader(RuntimeShader runtimeShader) {
        this.shader = runtimeShader;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive
    public void setStartProgress(long j11) {
        this.startProgress = j11;
    }

    public final void setStretch(float stretch) {
        updateShader(new C3106i(this, stretch, 3));
    }

    public final void setStretchDirLit(float stretch) {
        updateShader(new C3106i(this, stretch, 12));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable
    public void setTintFlipDirection(RuntimeShader runtimeShader, PointF pointF) {
        IColorizable.DefaultImpls.setTintFlipDirection(this, runtimeShader, pointF);
    }

    public final void setTintFlipX(boolean flipX) {
        updateShader(new C3109l(this, flipX, 0));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable
    public void setTintShader(Shader tintShader, PointF tintFragSize) {
        updateShader(new C3108k(this, tintShader, tintFragSize, 0));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable
    public void setTintShaderUniforms(RuntimeShader runtimeShader, Shader shader, PointF pointF) {
        IColorizable.DefaultImpls.setTintShaderUniforms(this, runtimeShader, shader, pointF);
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable
    public void setTintTexture(RuntimeShader runtimeShader, Bitmap bitmap) {
        IColorizable.DefaultImpls.setTintTexture(this, runtimeShader, bitmap);
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase
    public void setViewAlpha(View view, float alpha) {
        AbstractC6405j.m14278f(view, "view");
        setViewAlpha(alpha);
    }

    public final void setViewCornerRadius(float radius) {
        updateShader(new C3106i(this, radius, 5));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IProgressive
    public void updateProgressByTime() {
        IProgressive.DefaultImpls.updateProgressByTime(this);
    }

    private final void setViewAlpha(float alpha) {
        Float f11 = this.prevViewAlpha;
        if (f11 == null || Float.compare(f11.floatValue(), alpha) != 0) {
            updateShader(new C3106i(this, alpha, 15));
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.IColorizable
    public void setTintTexture(Bitmap bitmap) {
        updateShader(new C3107j(this, bitmap));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuidingLightRenderEffect(boolean z9, GuidingLightConfig.ShaderPrecision precision) {
        super(false, 1, null);
        AbstractC6405j.m14278f(precision, "precision");
        this.roundRectType = z9;
        this.precision = precision;
        this.shader = new RuntimeShader(INSTANCE.generateShader(precision));
        AbstractC4891a abstractC4891a = AbstractC4894d.f23327a;
        float fNextFloat = AbstractC4894d.f23327a.mo12350f().nextFloat() * 10000;
        this.startProgress = (long) (fNextFloat < 1.0f ? 1.0f : fNextFloat);
        updateShader(new C2962a(2, this));
        setViewCenter(new PointF(0.5f, 0.5f));
        Companion.Default r5 = Companion.Default.INSTANCE;
        setViewAlpha(r5.getInitialViewAlpha$sesl_visualeffect_INTERNAL_2_1_10_release());
        setSaturation(1.15f);
        setGlobalLuminance(1.0f);
        setOuterSaturation(0.9f);
        setLightPos(r5.getLightPos());
        setLightRadius(1.92f);
        setLightColor(r5.getLightColor());
        setLightIntensity(0.28f);
        setGlowIntensity(0.28f);
        setGlowRadius(1.25f);
        setGlowSharpness(36.0f);
        setReflLightIntensity(0.48f);
        setReflLightRadius(1.82f);
        setReflAlbedo(0.0f);
        setProgress(getStartProgress());
        setDitherVariation(0.07f);
        setOutlineThickness(48.0f);
        setBoundarySmoothWidth(0.0f);
        setTintShader(null, null);
    }
}
