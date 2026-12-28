package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.RenderEffect;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.util.Log;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.C2157e;
import com.samsung.android.imagetranslation.util.C2776p;
import com.samsung.android.scs.p069ai.sdkcommon.suggestion.SuggestionConst;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.C3095c;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u001d\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0014J\u0010\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000fH\u0002J\u000e\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020'J\u0010\u0010(\u001a\u00020 2\b\b\u0001\u0010)\u001a\u00020\u000fJ\u000e\u0010*\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000fJ\u0016\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u001cJ\u0018\u0010.\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000f2\b\b\u0001\u0010)\u001a\u00020\u000fJ\u000e\u0010/\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fJ\u0016\u00100\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000f2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u0002022\u0006\u0010,\u001a\u00020\u000fJ\u0016\u00104\u001a\u00020 2\u0006\u0010,\u001a\u00020\u000f2\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u0002062\u0006\u0010,\u001a\u00020\u000fJ\b\u00108\u001a\u00020 H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradRenderEffect;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase;", "<init>", "()V", "shader", "Landroid/graphics/RuntimeShader;", "getShader", "()Landroid/graphics/RuntimeShader;", "setShader", "(Landroid/graphics/RuntimeShader;)V", "renderEffect", "Landroid/graphics/RenderEffect;", "getRenderEffect", "()Landroid/graphics/RenderEffect;", "spotCount", "", "spotEnabled", "", "spotColors", "spotPositions", "spotScales", "value", "blurRadius", "getBlurRadius", "()I", "setBlurRadius", "(I)V", "hasLightMap", "", "resize", "newSize", "onInitialize", "", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "buildSpotArrays", SuggestionConst.KEY_PARAM_COUNT, "setLightMap", "bitmap", "Landroid/graphics/Bitmap;", "setBackgroundColor", WiggleAnimationConfig.KEY_COLORINT, "setSpotCount", "setSpotEnabled", "index", CaptureRoutineContract.Tool.PARAM_ENABLED, "setSpotColor", "getSpotColor", "setSpotPosition", WiggleAnimationConfig.KEY_POSITION, "Landroid/graphics/PointF;", "getSpotPosition", "setSpotScale", WiggleAnimationConfig.KEY_SCALE, "", "getSpotScale", "destroy", "Companion", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class RadialGradRenderEffect extends VibeRenderEffectBase {
    public static final int MAX_SPOTS = 5;
    public static final String SHADER = "\nconst int MaxSpots = 5;\n    \nuniform shader inputShader;\nuniform shader spotLightMapShader;\nuniform half2 uLightMapSize;\n\nuniform half2 uSize;\nuniform half uTime;\n\nuniform half4 uBaseColor;\nuniform int uSpotCount;\n\nuniform half uSpotEnabled[MaxSpots];\nuniform half4 uSpotColors[MaxSpots];\nuniform half2 uSpotPositions[MaxSpots];\nuniform half uSpotScales[MaxSpots];\n\nconst half QPI = 3.141592 * 0.25;\n\nhalf4 spotData(half2 uv, half4 color, half2 pos, half scale) {\n    half asp = uSize.x / uSize.y;\n    \n    pos.x *= asp;\n    pos /= scale;\n    pos -= half2(0.5, 0.5);\n    uv.x *= asp;\n    uv /= scale; // scale by radius\n    uv -= pos; // translate\n    half4 spot = spotLightMapShader.eval(uv * uLightMapSize);\n    half alpha = color.a * length(spot.rgb) / sqrt(3); // TODO use actual alpha channel in future.\n    return half4(color.a * spot.rgb * color.rgb, alpha);\n}\n\nhalf4 main(vec2 fragCoord) {\n    vec2 uv = fragCoord / uSize;\n    half4 spots = uBaseColor;\n    for (int i = 0; i < MaxSpots; i++) { // AGSL not support conditional loop with uniform at least now\n        if (uSpotCount == i) {\n            break;\n        }\n        if (uSpotEnabled[i] > 0) {\n            half4 s = spotData(uv, uSpotColors[i], uSpotPositions[i], uSpotScales[i]);\n            spots.rgb = s.rgb + spots.rgb * (1 - s.a); // using premult\n            spots.a += s.a * (1 - spots.a);\n        }\n    }\n    half4 view = inputShader.eval(fragCoord);\n    half useView = step(0.01, view.a);\n    \n    return mix(spots, view * spots, useView); // tint if there is alpha on the view \n}\n        ";
    public static final String TAG = "RadialGradRenderEffect";
    private int blurRadius;
    private boolean hasLightMap;
    private RuntimeShader shader;
    private float[] spotColors;
    private int spotCount;
    private float[] spotEnabled;
    private float[] spotPositions;
    private float[] spotScales;

    public RadialGradRenderEffect() {
        super(false, 1, null);
        this.shader = new RuntimeShader(SHADER);
        this.spotEnabled = new float[0];
        this.spotColors = new float[0];
        this.spotPositions = new float[0];
        this.spotScales = new float[0];
    }

    private final void buildSpotArrays(int count) {
        this.spotEnabled = resize(this.spotEnabled, count);
        this.spotColors = resize(this.spotColors, count * 4);
        this.spotPositions = resize(this.spotPositions, count * 2);
        this.spotScales = resize(this.spotScales, count);
    }

    private final float[] resize(float[] fArr, int i11) {
        float[] fArr2 = new float[i11];
        int length = fArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            fArr2[i13] = fArr[i12];
            i12++;
            i13++;
        }
        return fArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBackgroundColor$lambda$6(int i11, RadialGradRenderEffect radialGradRenderEffect, RuntimeShader runtimeShader) {
        Color colorValueOf = Color.valueOf(i11);
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uBaseColor", colorValueOf.alpha() * colorValueOf.red(), colorValueOf.alpha() * colorValueOf.green(), colorValueOf.alpha() * colorValueOf.blue(), colorValueOf.alpha());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setLightMap$lambda$4(RadialGradRenderEffect radialGradRenderEffect, Bitmap bitmap, RuntimeShader runtimeShader) {
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            Shader.TileMode tileMode = Shader.TileMode.DECAL;
            shader.setInputBuffer("spotLightMapShader", new BitmapShader(bitmap, tileMode, tileMode));
        }
        RuntimeShader shader2 = radialGradRenderEffect.getShader();
        if (shader2 != null) {
            shader2.setFloatUniform("uLightMapSize", bitmap.getWidth(), bitmap.getHeight());
        }
        radialGradRenderEffect.hasLightMap = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpotColor$lambda$10(int i11, RadialGradRenderEffect radialGradRenderEffect, int i12, RuntimeShader runtimeShader) {
        Color colorValueOf = Color.valueOf(i11);
        int i13 = i12 * 4;
        radialGradRenderEffect.spotColors[i13] = colorValueOf.red();
        radialGradRenderEffect.spotColors[i13 + 1] = colorValueOf.green();
        radialGradRenderEffect.spotColors[i13 + 2] = colorValueOf.blue();
        radialGradRenderEffect.spotColors[i13 + 3] = colorValueOf.alpha();
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSpotColors", radialGradRenderEffect.spotColors);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpotCount$lambda$7(RadialGradRenderEffect radialGradRenderEffect, int i11, RuntimeShader runtimeShader) {
        radialGradRenderEffect.buildSpotArrays(5);
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setIntUniform("uSpotCount", i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpotEnabled$lambda$8(RadialGradRenderEffect radialGradRenderEffect, int i11, boolean z9, RuntimeShader runtimeShader) {
        radialGradRenderEffect.spotEnabled[i11] = z9 ? 1.0f : 0.0f;
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSpotEnabled", radialGradRenderEffect.spotEnabled);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpotPosition$lambda$11(RadialGradRenderEffect radialGradRenderEffect, int i11, PointF pointF, RuntimeShader runtimeShader) {
        float[] fArr = radialGradRenderEffect.spotPositions;
        int i12 = i11 * 2;
        fArr[i12] = pointF.x;
        fArr[i12 + 1] = pointF.y;
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSpotPositions", radialGradRenderEffect.spotPositions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSpotScale$lambda$12(RadialGradRenderEffect radialGradRenderEffect, int i11, float f11, RuntimeShader runtimeShader) {
        radialGradRenderEffect.spotScales[i11] = f11;
        RuntimeShader shader = radialGradRenderEffect.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSpotScales", radialGradRenderEffect.spotScales);
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase, com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void destroy() {
        super.destroy();
        Log.i(TAG, "destroy");
        Companion.Default r1 = Companion.Default.INSTANCE;
        Bitmap bmpLightmap = r1.getBmpLightmap();
        if (bmpLightmap != null) {
            bmpLightmap.recycle();
        }
        r1.setBmpLightmap(null);
        setShader(null);
    }

    public final int getBlurRadius() {
        return this.blurRadius;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public RenderEffect getRenderEffect() {
        RuntimeShader shader = getShader();
        RenderEffect renderEffectCreateRuntimeShaderEffect = shader != null ? RenderEffect.createRuntimeShaderEffect(shader, "inputShader") : null;
        int i11 = this.blurRadius;
        if (i11 <= 0) {
            AbstractC6405j.m14275c(renderEffectCreateRuntimeShaderEffect);
            return renderEffectCreateRuntimeShaderEffect;
        }
        AbstractC6405j.m14275c(renderEffectCreateRuntimeShaderEffect);
        RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(i11, i11, renderEffectCreateRuntimeShaderEffect, Shader.TileMode.MIRROR);
        AbstractC6405j.m14275c(renderEffectCreateBlurEffect);
        return renderEffectCreateBlurEffect;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public RuntimeShader getShader() {
        return this.shader;
    }

    public final int getSpotColor(int index) {
        float[] fArr = this.spotColors;
        int i11 = index * 4;
        return Color.argb(fArr[i11 + 3], fArr[i11], fArr[i11 + 1], fArr[i11 + 2]);
    }

    public final PointF getSpotPosition(int index) {
        float[] fArr = this.spotPositions;
        int i11 = index * 2;
        return new PointF(fArr[i11], fArr[i11 + 1]);
    }

    public final float getSpotScale(int index) {
        return this.spotScales[index];
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase
    public void onInitialize(Context appContext) {
        Bitmap bmpLightmap;
        AbstractC6405j.m14278f(appContext, "appContext");
        Companion.Default r1 = Companion.Default.INSTANCE;
        if (r1.getBmpLightmap() == null) {
            r1.setBmpLightmap(BitmapFactory.decodeResource(appContext.getResources(), r1.getLightmapRes()));
        }
        if (this.hasLightMap || (bmpLightmap = r1.getBmpLightmap()) == null) {
            return;
        }
        setLightMap(bmpLightmap);
    }

    public final void setBackgroundColor(int color) {
        updateShader(new C3120e(color, this));
    }

    public final void setBlurRadius(int i11) {
        this.blurRadius = i11;
        invalidate();
    }

    public final void setLightMap(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        updateShader(new C2157e(6, this, bitmap));
    }

    public void setShader(RuntimeShader runtimeShader) {
        this.shader = runtimeShader;
    }

    public final void setSpotColor(int index, int color) {
        updateShader(new C3095c(this, color, index));
    }

    public final void setSpotCount(int count) {
        if (this.spotCount != count) {
            this.spotCount = count;
            updateShader(new C3120e(this, count));
        }
    }

    public final void setSpotEnabled(final int index, final boolean enabled) {
        updateShader(new Consumer() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.f
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RadialGradRenderEffect.setSpotEnabled$lambda$8(this.f18568a, index, enabled, (RuntimeShader) obj);
            }
        });
    }

    public final void setSpotPosition(int index, PointF position) {
        AbstractC6405j.m14278f(position, "position");
        updateShader(new C2776p(this, index, position, 1));
    }

    public final void setSpotScale(final int index, final float scale) {
        updateShader(new Consumer() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.d
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                RadialGradRenderEffect.setSpotScale$lambda$12(this.f18562a, index, scale, (RuntimeShader) obj);
            }
        });
    }
}
