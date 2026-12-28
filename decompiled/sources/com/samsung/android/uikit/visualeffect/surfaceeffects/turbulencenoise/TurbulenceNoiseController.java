package com.samsung.android.uikit.visualeffect.surfaceeffects.turbulencenoise;

import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0002J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m14256d2 = {"Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseController;", "", "turbulenceNoiseView", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseView;", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseView;)V", "random", "Ljava/util/Random;", "value", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseController$Companion$AnimationState;", "state", "getState$annotations", "()V", "getState", "()Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseController$Companion$AnimationState;", "setState", "(Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseController$Companion$AnimationState;)V", "finish", "", "play", "config", "Lcom/samsung/android/uikit/visualeffect/surfaceeffects/turbulencenoise/TurbulenceNoiseAnimationConfig;", "playEaseInAnimation", "playEaseOutAnimation", "playMainAnimation", "updateNoiseColor", WiggleAnimationConfig.KEY_COLORINT, "", "Companion", "VisualEffect-0.0.10_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class TurbulenceNoiseController {
    private final Random random;
    private Companion.AnimationState state;
    private final TurbulenceNoiseView turbulenceNoiseView;

    public TurbulenceNoiseController(TurbulenceNoiseView turbulenceNoiseView) {
        AbstractC6405j.m14278f(turbulenceNoiseView, "turbulenceNoiseView");
        this.turbulenceNoiseView = turbulenceNoiseView;
        this.random = new Random();
        this.state = Companion.AnimationState.NOT_PLAYING;
        turbulenceNoiseView.setVisibility(4);
    }

    public static /* synthetic */ void getState$annotations() {
    }

    private final void playEaseInAnimation() {
        if (this.state != Companion.AnimationState.NOT_PLAYING) {
            return;
        }
        setState(Companion.AnimationState.EASE_IN);
        this.turbulenceNoiseView.playEaseIn(this.random.nextFloat(), this.random.nextFloat(), new RunnableC3190a(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playEaseOutAnimation() {
        if (this.state != Companion.AnimationState.MAIN) {
            return;
        }
        setState(Companion.AnimationState.EASE_OUT);
        this.turbulenceNoiseView.playEaseOut(new RunnableC3190a(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playEaseOutAnimation$lambda$0(TurbulenceNoiseController this$0) {
        AbstractC6405j.m14278f(this$0, "this$0");
        this$0.setState(Companion.AnimationState.NOT_PLAYING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playMainAnimation() {
        if (this.state != Companion.AnimationState.EASE_IN) {
            return;
        }
        setState(Companion.AnimationState.MAIN);
        this.turbulenceNoiseView.play(new RunnableC3190a(this, 0));
    }

    public final void finish() {
        if (this.state == Companion.AnimationState.MAIN) {
            this.turbulenceNoiseView.finish(new RunnableC3190a(this, 0));
        }
    }

    public final Companion.AnimationState getState() {
        return this.state;
    }

    public final void play(TurbulenceNoiseAnimationConfig config) {
        AbstractC6405j.m14278f(config, "config");
        if (this.state != Companion.AnimationState.NOT_PLAYING) {
            return;
        }
        this.turbulenceNoiseView.applyConfig(config);
        playEaseInAnimation();
    }

    public final void setState(Companion.AnimationState value) {
        AbstractC6405j.m14278f(value, "value");
        this.state = value;
        if (value != Companion.AnimationState.NOT_PLAYING) {
            this.turbulenceNoiseView.setVisibility(0);
        } else {
            this.turbulenceNoiseView.setVisibility(4);
            this.turbulenceNoiseView.clearConfig$VisualEffect_0_0_10_release();
        }
    }

    public final void updateNoiseColor(int color) {
        if (this.state == Companion.AnimationState.NOT_PLAYING) {
            return;
        }
        this.turbulenceNoiseView.updateColor$VisualEffect_0_0_10_release(color);
    }
}
