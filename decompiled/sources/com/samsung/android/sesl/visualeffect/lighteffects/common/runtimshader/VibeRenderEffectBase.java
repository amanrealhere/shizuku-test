package com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader;

import android.content.Context;
import android.graphics.RuntimeShader;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewTreeObserver;
import cg.C1701c;
import com.samsung.android.p064ia.support.C2740a;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import com.samsung.android.sesl.visualeffect.utils.WeakViewHashSet;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 W2\u00020\u0001:\u0002WXB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\b2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!H\u0004¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0018¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\nJ\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0011J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0011J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R.\u00103\u001a\u0004\u0018\u00010\u00182\b\u00102\u001a\u0004\u0018\u00010\u00188\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u00109\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u00028\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00101\u001a\u0004\b:\u0010/\"\u0004\b;\u0010\u0005R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R?\u0010B\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0@0?j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0@`A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER?\u0010F\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0@0?j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0@`A8\u0006¢\u0006\f\n\u0004\bF\u0010C\u001a\u0004\bG\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00101R$\u0010M\u001a\u00020L2\u0006\u00102\u001a\u00020L8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006Y"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase;", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffect;", "", "autoUpdate", "<init>", "(Z)V", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "", "onInitialize", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "add", "(Landroid/view/View;)V", "remove", "tryStart", "()V", "start", "stop", "destroy", "forceUpdate", "update", "invalidate", "", "alpha", "setViewAlpha", "(Landroid/view/View;F)V", "", IParameterKey.SRC_WIDTH, IParameterKey.SRC_HEIGHT, "setSize", "(II)V", "Ljava/util/function/Consumer;", "Landroid/graphics/RuntimeShader;", "updater", "updateShader", "(Ljava/util/function/Consumer;)V", "frameRate", "setFrameRate", "(F)V", "context", "initializeWithContext", "attachFrameCallback", "updateOnFrameCallback", "removeFrameCallback", "hasVisibleView", "()Z", "removeViewTreeObserverListener", "Z", "value", "requestedMaxFrameRate", "Ljava/lang/Float;", "getRequestedMaxFrameRate", "()Ljava/lang/Float;", "setRequestedMaxFrameRate", "(Ljava/lang/Float;)V", "shaderUpdated", "getShaderUpdated", "setShaderUpdated$sesl_visualeffect_INTERNAL_2_1_10_release", "Lcom/samsung/android/sesl/visualeffect/utils/WeakViewHashSet;", "targetViewSet", "Lcom/samsung/android/sesl/visualeffect/utils/WeakViewHashSet;", "Ljava/util/ArrayList;", "Lkotlin/Function1;", "Lkotlin/collections/ArrayList;", "onUpdateListeners", "Ljava/util/ArrayList;", "getOnUpdateListeners", "()Ljava/util/ArrayList;", "onUpdateListenersEachView", "getOnUpdateListenersEachView", "Landroid/view/ViewTreeObserver;", "viewTreeObserverOnAdd", "Landroid/view/ViewTreeObserver;", "initializedWithContext", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase$State;", "runningState", "Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase$State;", "getRunningState", "()Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase$State;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "invalidationListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/Choreographer$FrameCallback;", "frameCallback", "Landroid/view/Choreographer$FrameCallback;", "Companion", "State", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VibeRenderEffectBase implements VibeRenderEffect {
    public static final String TAG = "VibeRenderEffectBase";
    private final boolean autoUpdate;
    private final Choreographer.FrameCallback frameCallback;
    private boolean initializedWithContext;
    private ViewTreeObserver.OnGlobalLayoutListener invalidationListener;
    private final ArrayList<Function1> onUpdateListeners;
    private final ArrayList<Function1> onUpdateListenersEachView;
    private Float requestedMaxFrameRate;
    private State runningState;
    private boolean shaderUpdated;
    private final WeakViewHashSet targetViewSet;
    private ViewTreeObserver viewTreeObserverOnAdd;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sesl/visualeffect/lighteffects/common/runtimshader/VibeRenderEffectBase$State;", "", "<init>", "(Ljava/lang/String;I)V", "READY", "RUNNING", "sesl-visualeffect-INTERNAL-2.1.10_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum State {
        READY,
        RUNNING;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public VibeRenderEffectBase() {
        this(false, 1, null);
    }

    private final void attachFrameCallback() {
        if (this.runningState != State.READY) {
            Log.i(TAG, "effect is already in running state.");
            return;
        }
        this.runningState = State.RUNNING;
        Log.i(TAG, "attachFrameCallback");
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroy$lambda$6(VibeRenderEffectBase vibeRenderEffectBase, View it) {
        AbstractC6405j.m14278f(it, "it");
        vibeRenderEffectBase.removeViewTreeObserverListener(it);
    }

    private final boolean hasVisibleView() {
        if (this.targetViewSet.size() > 0) {
            return this.targetViewSet.stream().filter(new C2740a(3, new C1701c(10))).count() > 0;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasVisibleView$lambda$2(WeakReference weakReference) {
        View view;
        View view2 = (View) weakReference.get();
        return view2 != null && view2.getVisibility() == 0 && (view = (View) weakReference.get()) != null && view.getWindowVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasVisibleView$lambda$3(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void initializeWithContext(Context context) {
        if (this.initializedWithContext) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        onInitialize(applicationContext);
        this.initializedWithContext = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invalidationListener$lambda$0(VibeRenderEffectBase vibeRenderEffectBase) {
        if (vibeRenderEffectBase.runningState == State.RUNNING && vibeRenderEffectBase.hasVisibleView()) {
            vibeRenderEffectBase.update(true);
        }
    }

    private final void removeFrameCallback() {
        if (this.runningState != State.RUNNING) {
            Log.i(TAG, "effect is already in ready state.");
            return;
        }
        this.runningState = State.READY;
        Log.i(TAG, "removeFrameCallback");
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
    }

    private final void removeViewTreeObserverListener(View view) {
        ViewTreeObserver viewTreeObserver;
        int iHashCode = view.getViewTreeObserver().hashCode();
        ViewTreeObserver viewTreeObserver2 = this.viewTreeObserverOnAdd;
        if (iHashCode != (viewTreeObserver2 != null ? viewTreeObserver2.hashCode() : 0)) {
            Log.w(TAG, "removeOnGlobalLayoutListener: viewTreeObserver " + view.getViewTreeObserver().hashCode() + " is changed, use saved one");
            ViewTreeObserver viewTreeObserver3 = this.viewTreeObserverOnAdd;
            if (viewTreeObserver3 != null && viewTreeObserver3.isAlive() && (viewTreeObserver = this.viewTreeObserverOnAdd) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.invalidationListener);
            }
        } else {
            ViewTreeObserver viewTreeObserver4 = this.viewTreeObserverOnAdd;
            Integer numValueOf = viewTreeObserver4 != null ? Integer.valueOf(viewTreeObserver4.hashCode()) : null;
            Log.i(TAG, "removeOnGlobalLayoutListener observer: " + numValueOf + " view: " + view.hashCode());
            if (view.getViewTreeObserver().isAlive()) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.invalidationListener);
            }
        }
        this.viewTreeObserverOnAdd = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSize$lambda$10(VibeRenderEffectBase vibeRenderEffectBase, int i11, int i12, RuntimeShader runtimeShader) {
        RuntimeShader shader = vibeRenderEffectBase.getShader();
        if (shader != null) {
            shader.setFloatUniform("uSize", i11, i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$4(View it) {
        AbstractC6405j.m14278f(it, "it");
        it.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stop$lambda$5(View it) {
        AbstractC6405j.m14278f(it, "it");
        it.setRenderEffect(null);
        it.invalidate();
    }

    public static /* synthetic */ void update$default(VibeRenderEffectBase vibeRenderEffectBase, boolean z9, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i11 & 1) != 0) {
            z9 = false;
        }
        vibeRenderEffectBase.update(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void update$lambda$9(VibeRenderEffectBase vibeRenderEffectBase, View it) {
        AbstractC6405j.m14278f(it, "it");
        vibeRenderEffectBase.setSize(it.getWidth(), it.getHeight());
        vibeRenderEffectBase.setViewAlpha(it, it.getAlpha());
        Iterator<T> it2 = vibeRenderEffectBase.onUpdateListenersEachView.iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(it);
        }
        it.setRenderEffect(vibeRenderEffectBase.getRenderEffect());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateOnFrameCallback() {
        if (this.autoUpdate) {
            if (!hasVisibleView()) {
                Log.i(TAG, "there is no visible view state: " + this.runningState);
                removeFrameCallback();
                return;
            }
            update$default(this, false, 1, null);
            if (this.runningState == State.RUNNING) {
                Float requestedMaxFrameRate = getRequestedMaxFrameRate();
                if (requestedMaxFrameRate == null || AbstractC6405j.m14273a(requestedMaxFrameRate, 120.0f)) {
                    Choreographer.getInstance().postFrameCallback(this.frameCallback);
                } else {
                    Choreographer.getInstance().postFrameCallbackDelayed(this.frameCallback, (long) (1000 / requestedMaxFrameRate.floatValue()));
                }
            }
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void add(View view) {
        AbstractC6405j.m14278f(view, "view");
        Context context = view.getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        initializeWithContext(context);
        if (this.targetViewSet.add(view) && this.viewTreeObserverOnAdd == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.viewTreeObserverOnAdd = viewTreeObserver;
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                this.viewTreeObserverOnAdd = null;
                return;
            }
            ViewTreeObserver viewTreeObserver2 = this.viewTreeObserverOnAdd;
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.addOnGlobalLayoutListener(this.invalidationListener);
            }
            ViewTreeObserver viewTreeObserver3 = this.viewTreeObserverOnAdd;
            Integer numValueOf = viewTreeObserver3 != null ? Integer.valueOf(viewTreeObserver3.hashCode()) : null;
            Log.i(TAG, "addOnGlobalLayoutListener observer: " + numValueOf + " view: " + view.hashCode());
        }
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void destroy() {
        Log.i(TAG, "destroy Render Effect ");
        stop();
        this.targetViewSet.forEachAlive(new C3096d(this, 0));
        this.invalidationListener = null;
        this.targetViewSet.clear();
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
    }

    public final ArrayList<Function1> getOnUpdateListeners() {
        return this.onUpdateListeners;
    }

    public final ArrayList<Function1> getOnUpdateListenersEachView() {
        return this.onUpdateListenersEachView;
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public Float getRequestedMaxFrameRate() {
        return this.requestedMaxFrameRate;
    }

    public final State getRunningState() {
        return this.runningState;
    }

    public final boolean getShaderUpdated() {
        return this.shaderUpdated;
    }

    public final void invalidate() {
        this.shaderUpdated = true;
    }

    public void onInitialize(Context appContext) {
        AbstractC6405j.m14278f(appContext, "appContext");
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void remove(View view) {
        AbstractC6405j.m14278f(view, "view");
        if (this.targetViewSet.remove(view)) {
            removeViewTreeObserverListener(view);
            view.setRenderEffect(null);
            if (this.targetViewSet.size() == 0) {
                removeFrameCallback();
            }
        }
    }

    public final void setFrameRate(float frameRate) {
        setRequestedMaxFrameRate(Float.valueOf(frameRate));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void setRequestedMaxFrameRate(Float f11) {
        this.requestedMaxFrameRate = f11;
        Log.i(TAG, "Set FrameRate to " + f11);
    }

    public final void setShaderUpdated$sesl_visualeffect_INTERNAL_2_1_10_release(boolean z9) {
        this.shaderUpdated = z9;
    }

    public void setSize(int width, int height) {
        updateShader(new C3095c(this, width, height));
    }

    public void setViewAlpha(View view, float alpha) {
        AbstractC6405j.m14278f(view, "view");
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void start() {
        Log.i(TAG, "start - runningState: " + this.runningState);
        if (this.runningState != State.RUNNING) {
            attachFrameCallback();
        }
        this.targetViewSet.forEachAlive(new C3029a(2));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void stop() {
        Log.i(TAG, "stop - runningState: " + this.runningState);
        if (this.runningState != State.READY) {
            removeFrameCallback();
        }
        this.targetViewSet.forEachAlive(new C3029a(1));
    }

    @Override // com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.VibeRenderEffect
    public void tryStart() {
        if (this.runningState != State.RUNNING) {
            start();
        }
    }

    public void update(boolean forceUpdate) {
        boolean z9 = forceUpdate | this.shaderUpdated;
        Iterator<T> it = this.onUpdateListeners.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z9));
        }
        if (z9) {
            this.targetViewSet.forEachAlive(new C3096d(this, 1));
            this.shaderUpdated = false;
        }
    }

    public final void updateShader(Consumer<RuntimeShader> updater) {
        AbstractC6405j.m14278f(updater, "updater");
        invalidate();
        updater.accept(getShader());
    }

    public VibeRenderEffectBase(boolean z9) {
        this.autoUpdate = z9;
        this.shaderUpdated = true;
        this.targetViewSet = new WeakViewHashSet();
        this.onUpdateListeners = new ArrayList<>();
        this.onUpdateListenersEachView = new ArrayList<>();
        this.runningState = State.READY;
        int i11 = 0;
        this.invalidationListener = new ViewTreeObserverOnGlobalLayoutListenerC3093a(i11, this);
        this.frameCallback = new ChoreographerFrameCallbackC3094b(i11, this);
    }

    public /* synthetic */ VibeRenderEffectBase(boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? true : z9);
    }
}
