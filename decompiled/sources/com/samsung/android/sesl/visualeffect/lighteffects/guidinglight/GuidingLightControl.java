package com.samsung.android.sesl.visualeffect.lighteffects.guidinglight;

import android.util.Log;
import ar.C0758b;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.AnimatableAttribute;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffectKt;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectBase;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\b2\u0006\u0010\u0004\u001a\u00020\u0002H\u0016J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightControl;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectBase;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightRenderEffect;", "config", "<init>", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/guidinglight/GuidingLightConfig;)V", "build", "Lkotlin/Pair;", "", "Landroid/animation/ValueAnimator;", "setColorEffect", "", "colorEffect", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/IColorEffect;", "applyConfig", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class GuidingLightControl extends VibeEffectBase<GuidingLightConfig, GuidingLightRenderEffect> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuidingLightControl(GuidingLightConfig config) {
        super(config);
        AbstractC6405j.m14278f(config, "config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setColorEffect$lambda$1(VibeRenderEffectBase vibeRenderEffectBase, GuidingLightControl guidingLightControl, IColorEffect iColorEffect, boolean z9) {
        if (vibeRenderEffectBase.getShaderUpdated()) {
            GuidingLightRenderEffect renderEffect = guidingLightControl.getRenderEffect();
            if (renderEffect != null) {
                renderEffect.setTintShader(vibeRenderEffectBase.getShader(), IColorEffectKt.toPointF(iColorEffect.getDrawingBufferSize()));
            }
            vibeRenderEffectBase.setShaderUpdated$sesl_visualeffect_INTERNAL_2_1_10_release(false);
        }
        return Unit.f28134a;
    }

    public final void applyConfig(GuidingLightConfig config) {
        AbstractC6405j.m14278f(config, "config");
        GuidingLightRenderEffect renderEffect = getRenderEffect();
        if (renderEffect == null) {
            return;
        }
        renderEffect.setLightPos(config.getLightPos());
        renderEffect.setLightRadius(config.getLightRadius());
        renderEffect.setLightIntensity(config.getLightIntensity());
        renderEffect.setGlowRadius(config.getGlowRadius());
        renderEffect.setGlowIntensity(config.getGlowIntensity());
        renderEffect.setGlowSharpness(config.getGlowSharpness());
        renderEffect.setReflLightRadius(config.getReflLightRadius());
        renderEffect.setReflLightIntensity(config.getReflLightIntensity());
        renderEffect.setReflAlbedo(config.getReflAlbedo());
        renderEffect.setFrameRate(config.getFrameRate());
        renderEffect.setGlobalLuminance(config.getGlobalLuminance());
        renderEffect.setDitherVariation(config.getDitherVariation());
        renderEffect.setSaturation(config.getSaturation());
        renderEffect.setStretch(config.getStretch());
        renderEffect.setOuterSaturation(config.getOuterSaturation());
        renderEffect.setStretchDirLit(config.getStretchDirLit());
        renderEffect.setOutlineThickness(config.getOutlineThickness());
        renderEffect.setBoundarySmoothWidth(config.getBoundarySmoothWidth());
        GuidingLightConfig.Shape shape = config.getShape();
        GuidingLightConfig.ShaderPrecision shaderPrecision = config.getShaderPrecision();
        float lightRadius = config.getLightRadius();
        float lightIntensity = config.getLightIntensity();
        float frameRate = config.getFrameRate();
        float glowIntensity = config.getGlowIntensity();
        float glowRadius = config.getGlowRadius();
        float glowSharpness = config.getGlowSharpness();
        float reflLightIntensity = config.getReflLightIntensity();
        float reflLightRadius = config.getReflLightRadius();
        float reflAlbedo = config.getReflAlbedo();
        float globalLuminance = config.getGlobalLuminance();
        float saturation = config.getSaturation();
        float outerSaturation = config.getOuterSaturation();
        float stretch = config.getStretch();
        float stretchDirLit = config.getStretchDirLit();
        StringBuilder sb2 = new StringBuilder("GuidingLightConfig shape:");
        sb2.append(shape);
        sb2.append(" precision:");
        sb2.append(shaderPrecision);
        sb2.append(" radius:");
        AbstractC2834b.m8481B(sb2, lightRadius, " intensity:", lightIntensity, " frameRate:");
        AbstractC2834b.m8481B(sb2, frameRate, " glowIntensity:", glowIntensity, " glowRadius:");
        AbstractC2834b.m8481B(sb2, glowRadius, " glowSharpness:", glowSharpness, " refIntensity:");
        AbstractC2834b.m8481B(sb2, reflLightIntensity, " refRadius:", reflLightRadius, " refAlbedo: ");
        AbstractC2834b.m8481B(sb2, reflAlbedo, "  gLuminance:", globalLuminance, " saturation:");
        AbstractC2834b.m8481B(sb2, saturation, " outerSaturation:", outerSaturation, " stretch:");
        sb2.append(stretch);
        sb2.append(" stretchDirLit: ");
        sb2.append(stretchDirLit);
        Log.i(GuidingLightConfig.TAG, sb2.toString());
    }

    public final void setColorEffect(IColorEffect colorEffect) {
        ArrayList<Function1> onUpdateListeners;
        AbstractC6405j.m14278f(colorEffect, "colorEffect");
        VibeRenderEffect colorRenderEffect = colorEffect.getColorRenderEffect();
        AbstractC6405j.m14276d(colorRenderEffect, "null cannot be cast to non-null type com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffectBase");
        VibeRenderEffectBase vibeRenderEffectBase = (VibeRenderEffectBase) colorRenderEffect;
        GuidingLightRenderEffect renderEffect = getRenderEffect();
        if (renderEffect != null) {
            renderEffect.setTintShader(vibeRenderEffectBase.getShader(), IColorEffectKt.toPointF(colorEffect.getDrawingBufferSize()));
        }
        GuidingLightRenderEffect renderEffect2 = getRenderEffect();
        if (renderEffect2 == null || (onUpdateListeners = renderEffect2.getOnUpdateListeners()) == null) {
            return;
        }
        onUpdateListeners.add(new C0758b(vibeRenderEffectBase, this, colorEffect, 2));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectBase
    public Pair build(GuidingLightConfig config) {
        AbstractC6405j.m14278f(config, "config");
        GuidingLightRenderEffect guidingLightRenderEffect = new GuidingLightRenderEffect(config.getShape() == GuidingLightConfig.Shape.RoundRect, config.getShaderPrecision());
        getVibeRenderEffect().add(guidingLightRenderEffect);
        applyConfig(config);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = config.getAnimatableAttribute$sesl_visualeffect_INTERNAL_2_1_10_release().iterator();
        while (it.hasNext()) {
            arrayList.add(((AnimatableAttribute) it.next()).build$sesl_visualeffect_INTERNAL_2_1_10_release(this));
        }
        return new Pair(guidingLightRenderEffect, arrayList);
    }
}
