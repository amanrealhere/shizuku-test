package com.samsung.android.sesl.visualeffect.lighteffects.radialgrad;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.util.Size;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectBase;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0003H\u0002R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradControl;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectBase;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradConfig;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradRenderEffect;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/IColorEffect;", "config", "<init>", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/radialgrad/RadialGradConfig;)V", "colorRenderEffect", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "getColorRenderEffect", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "value", "Landroid/util/Size;", "drawingBufferSize", "getDrawingBufferSize", "()Landroid/util/Size;", "setDrawingBufferSize", "(Landroid/util/Size;)V", "build", "Lkotlin/Pair;", "", "Landroid/animation/ValueAnimator;", "buildAnimations", "effect", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class RadialGradControl extends VibeEffectBase<RadialGradConfig, RadialGradRenderEffect> implements IColorEffect {
    private Size drawingBufferSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadialGradControl(RadialGradConfig config) {
        super(config);
        AbstractC6405j.m14278f(config, "config");
        Size drawingBufferSize = config.getDrawingBufferSize();
        this.drawingBufferSize = drawingBufferSize == null ? new Size(0, 0) : drawingBufferSize;
    }

    private final List<ValueAnimator> buildAnimations(RadialGradConfig config, RadialGradRenderEffect effect) {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : config.getSpotConfigs()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            RadialGradControl radialGradControl = this;
            arrayList.addAll(buildAnimations$lambda$10$lambda$9$buildWiggle$default((SpotConfig) obj, effect, i11, radialGradControl, false, 16, null));
            this = radialGradControl;
            i11 = i12;
        }
        return arrayList;
    }

    private static final List<ValueAnimator> buildAnimations$lambda$10$lambda$9$buildWiggle(SpotConfig spotConfig, final RadialGradRenderEffect radialGradRenderEffect, final int i11, RadialGradControl radialGradControl, boolean z9) {
        Function1 function1;
        WiggleAnimationConfig wiggle = spotConfig.getWiggle();
        if (wiggle != null) {
            PointF position = spotConfig.getPosition();
            float scale = spotConfig.getScale();
            int color = spotConfig.getColor();
            int spotColor = radialGradRenderEffect.getSpotColor(i11);
            PointF spotPosition = radialGradRenderEffect.getSpotPosition(i11);
            float spotScale = radialGradRenderEffect.getSpotScale(i11);
            if (z9) {
                function1 = null;
            } else {
                final int i12 = 0;
                function1 = new Function1() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        switch (i12) {
                            case 0:
                                return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$4(radialGradRenderEffect, i11, ((Integer) obj).intValue());
                            case 1:
                                return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$5(radialGradRenderEffect, i11, (PointF) obj);
                            default:
                                return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$6(radialGradRenderEffect, i11, ((Float) obj).floatValue());
                        }
                    }
                };
            }
            Function1 function2 = function1;
            final int i13 = 1;
            Function1 function3 = new Function1() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i13) {
                        case 0:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$4(radialGradRenderEffect, i11, ((Integer) obj).intValue());
                        case 1:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$5(radialGradRenderEffect, i11, (PointF) obj);
                        default:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$6(radialGradRenderEffect, i11, ((Float) obj).floatValue());
                    }
                }
            };
            final int i14 = 2;
            List<ValueAnimator> listBuild$sesl_visualeffect_INTERNAL_2_1_10_release = wiggle.build$sesl_visualeffect_INTERNAL_2_1_10_release(position, scale, color, spotPosition, spotScale, spotColor, function3, new Function1() { // from class: com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    switch (i14) {
                        case 0:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$4(radialGradRenderEffect, i11, ((Integer) obj).intValue());
                        case 1:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$5(radialGradRenderEffect, i11, (PointF) obj);
                        default:
                            return RadialGradControl.buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$6(radialGradRenderEffect, i11, ((Float) obj).floatValue());
                    }
                }
            }, function2, new C3118c(radialGradControl, spotConfig, radialGradRenderEffect, i11, 0));
            if (listBuild$sesl_visualeffect_INTERNAL_2_1_10_release != null) {
                return listBuild$sesl_visualeffect_INTERNAL_2_1_10_release;
            }
        }
        return new ArrayList();
    }

    public static /* synthetic */ List buildAnimations$lambda$10$lambda$9$buildWiggle$default(SpotConfig spotConfig, RadialGradRenderEffect radialGradRenderEffect, int i11, RadialGradControl radialGradControl, boolean z9, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z9 = false;
        }
        return buildAnimations$lambda$10$lambda$9$buildWiggle(spotConfig, radialGradRenderEffect, i11, radialGradControl, z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$4(RadialGradRenderEffect radialGradRenderEffect, int i11, int i12) {
        radialGradRenderEffect.setSpotColor(i11, i12);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$5(RadialGradRenderEffect radialGradRenderEffect, int i11, PointF p3) {
        AbstractC6405j.m14278f(p3, "p");
        radialGradRenderEffect.setSpotPosition(i11, p3);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$6(RadialGradRenderEffect radialGradRenderEffect, int i11, float f11) {
        radialGradRenderEffect.setSpotScale(i11, f11);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildAnimations$lambda$10$lambda$9$buildWiggle$lambda$8(RadialGradControl radialGradControl, SpotConfig spotConfig, RadialGradRenderEffect radialGradRenderEffect, int i11, ValueAnimator anim) {
        AbstractC6405j.m14278f(anim, "anim");
        radialGradControl.getAnimators$sesl_visualeffect_INTERNAL_2_1_10_release().remove(anim);
        List<ValueAnimator> listBuildAnimations$lambda$10$lambda$9$buildWiggle = buildAnimations$lambda$10$lambda$9$buildWiggle(spotConfig, radialGradRenderEffect, i11, radialGradControl, true);
        Iterator<T> it = listBuildAnimations$lambda$10$lambda$9$buildWiggle.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).start();
        }
        radialGradControl.getAnimators$sesl_visualeffect_INTERNAL_2_1_10_release().addAll(listBuildAnimations$lambda$10$lambda$9$buildWiggle);
        return Unit.f28134a;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffect
    public VibeRenderEffect getColorRenderEffect() {
        RadialGradRenderEffect renderEffect = getRenderEffect();
        AbstractC6405j.m14275c(renderEffect);
        return renderEffect;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.IColorEffect
    public Size getDrawingBufferSize() {
        return this.drawingBufferSize;
    }

    public void setDrawingBufferSize(Size value) {
        AbstractC6405j.m14278f(value, "value");
        this.drawingBufferSize = value;
        RadialGradRenderEffect renderEffect = getRenderEffect();
        if (renderEffect != null) {
            renderEffect.setSize(this.drawingBufferSize.getWidth(), this.drawingBufferSize.getHeight());
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectBase
    public Pair build(RadialGradConfig config) {
        AbstractC6405j.m14278f(config, "config");
        RadialGradRenderEffect radialGradRenderEffect = new RadialGradRenderEffect();
        radialGradRenderEffect.setBlurRadius(config.getBlurRadius());
        Bitmap radialMap = config.getRadialMap();
        if (radialMap != null) {
            radialGradRenderEffect.setLightMap(radialMap);
        }
        Size drawingBufferSize = config.getDrawingBufferSize();
        if (drawingBufferSize != null) {
            radialGradRenderEffect.setSize(drawingBufferSize.getWidth(), drawingBufferSize.getHeight());
        }
        radialGradRenderEffect.setBackgroundColor(config.getBackgroundColor());
        radialGradRenderEffect.setSpotCount(config.getSpotConfigs().size());
        int i11 = 0;
        for (Object obj : config.getSpotConfigs()) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            SpotConfig spotConfig = (SpotConfig) obj;
            radialGradRenderEffect.setSpotEnabled(i11, spotConfig.getEnabled());
            radialGradRenderEffect.setSpotColor(i11, spotConfig.getColor());
            radialGradRenderEffect.setSpotScale(i11, spotConfig.getScale());
            radialGradRenderEffect.setSpotPosition(i11, spotConfig.getPosition());
            i11 = i12;
        }
        return new Pair(radialGradRenderEffect, buildAnimations(config, radialGradRenderEffect));
    }
}
