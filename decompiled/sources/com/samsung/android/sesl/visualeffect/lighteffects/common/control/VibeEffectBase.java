package com.samsung.android.sesl.visualeffect.lighteffects.common.control;

import android.animation.ValueAnimator;
import android.view.View;
import com.samsung.android.sesl.visualeffect.lighteffects.common.config.VibeEffectConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect;
import com.samsung.android.sesl.visualeffect.utils.WeakViewArrayList;
import dj.C4001e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u00052\u00020\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ)\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00028\u0001\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001c0\u001b2\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\u0006\u0010!\u001a\u00020\u001fJ\u0010\u0010\"\u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020#J\u0006\u0010$\u001a\u00020\u001fJ\u0006\u0010%\u001a\u00020\u001fJ\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0016R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u000fj\b\u0012\u0004\u0012\u00020\u0004`\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00018\u00018F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u000fj\b\u0012\u0004\u0012\u00020\u0017`\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R.\u0010\u0019\u001a\"\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00000\u000fj\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0000`\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectBase;", "T", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/VibeEffectConfig;", "R", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/VibeEffectControl;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/control/IFrameRateControl;", "config", "<init>", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/VibeEffectConfig;)V", "views", "Lcom/samsung/android/sesl/visualeffect/utils/WeakViewArrayList;", "getViews", "()Lcom/samsung/android/sesl/visualeffect/utils/WeakViewArrayList;", "vibeRenderEffect", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getVibeRenderEffect", "()Ljava/util/ArrayList;", "renderEffect", "getRenderEffect", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "animators", "Landroid/animation/ValueAnimator;", "getAnimators$sesl_visualeffect_INTERNAL_2_1_10_release", "child", "build", "Lkotlin/Pair;", "", "(Lcom/samsung/android/sesl/visualeffect/lighteffects/common/config/VibeEffectConfig;)Lkotlin/Pair;", "start", "", "stop", "reset", "pause", "", "resume", "destroy", "setFrameRate", "frameRate", "", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VibeEffectBase<T extends VibeEffectConfig, R extends VibeRenderEffect> implements VibeEffectControl, IFrameRateControl {
    private final ArrayList<ValueAnimator> animators;
    private ArrayList<VibeEffectBase<?, ?>> child;
    private final ArrayList<VibeRenderEffect> vibeRenderEffect;
    private final WeakViewArrayList views;

    /* JADX WARN: Multi-variable type inference failed */
    public VibeEffectBase(T config) {
        AbstractC6405j.m14278f(config, "config");
        this.views = new WeakViewArrayList();
        ArrayList<VibeRenderEffect> arrayList = new ArrayList<>();
        this.vibeRenderEffect = arrayList;
        ArrayList<ValueAnimator> arrayList2 = new ArrayList<>();
        this.animators = arrayList2;
        this.child = new ArrayList<>();
        Pair pairBuild = build(config);
        arrayList.add(pairBuild.f28131a);
        List list = (List) pairBuild.f28132b;
        if (list != null) {
            arrayList2.addAll(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroy$lambda$15(VibeEffectBase vibeEffectBase, View it) {
        AbstractC6405j.m14278f(it, "it");
        VibeRenderEffect renderEffect = vibeEffectBase.getRenderEffect();
        if (renderEffect != null) {
            renderEffect.remove(it);
        }
    }

    public static /* synthetic */ void pause$default(VibeEffectBase vibeEffectBase, boolean z9, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pause");
        }
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        vibeEffectBase.pause(z9);
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public void add(View view) {
        VibeEffectControl.DefaultImpls.add(this, view);
    }

    public abstract Pair build(T config);

    public final void destroy() {
        this.child.clear();
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        this.animators.clear();
        getViews().forEachAlive(new C4001e(7, this));
        getViews().clear();
        Iterator<T> it2 = this.vibeRenderEffect.iterator();
        while (it2.hasNext()) {
            ((VibeRenderEffect) it2.next()).destroy();
        }
        this.vibeRenderEffect.clear();
    }

    public final ArrayList<ValueAnimator> getAnimators$sesl_visualeffect_INTERNAL_2_1_10_release() {
        return this.animators;
    }

    public final R getRenderEffect() {
        if (this.vibeRenderEffect.size() >= 1) {
            VibeRenderEffect vibeRenderEffect = this.vibeRenderEffect.get(0);
            if (vibeRenderEffect instanceof VibeRenderEffect) {
                return (R) vibeRenderEffect;
            }
        }
        return null;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public final ArrayList<VibeRenderEffect> getVibeRenderEffect() {
        return this.vibeRenderEffect;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public WeakViewArrayList getViews() {
        return this.views;
    }

    public final void pause(boolean reset) {
        if (reset) {
            reset();
        }
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).pause();
        }
        Iterator<T> it2 = this.child.iterator();
        while (it2.hasNext()) {
            pause$default((VibeEffectBase) it2.next(), false, 1, null);
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public void remove(View view) {
        VibeEffectControl.DefaultImpls.remove(this, view);
    }

    public final void reset() {
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).setCurrentFraction(0.0f);
        }
        Iterator<T> it2 = this.child.iterator();
        while (it2.hasNext()) {
            ((VibeEffectBase) it2.next()).reset();
        }
    }

    public final void resume() {
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).resume();
        }
        Iterator<T> it2 = this.child.iterator();
        while (it2.hasNext()) {
            ((VibeEffectBase) it2.next()).resume();
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.IFrameRateControl
    public void setFrameRate(float frameRate) {
        Iterator<T> it = this.vibeRenderEffect.iterator();
        while (it.hasNext()) {
            ((VibeRenderEffect) it.next()).setRequestedMaxFrameRate(Float.valueOf(frameRate));
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public void start() {
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).start();
        }
        Iterator<T> it2 = this.vibeRenderEffect.iterator();
        while (it2.hasNext()) {
            ((VibeRenderEffect) it2.next()).start();
        }
        Iterator<T> it3 = this.child.iterator();
        while (it3.hasNext()) {
            ((VibeEffectBase) it3.next()).start();
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.control.VibeEffectControl
    public void stop() {
        Iterator<T> it = this.animators.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        Iterator<T> it2 = this.vibeRenderEffect.iterator();
        while (it2.hasNext()) {
            ((VibeRenderEffect) it2.next()).stop();
        }
        Iterator<T> it3 = this.child.iterator();
        while (it3.hasNext()) {
            ((VibeEffectBase) it3.next()).stop();
        }
    }
}
