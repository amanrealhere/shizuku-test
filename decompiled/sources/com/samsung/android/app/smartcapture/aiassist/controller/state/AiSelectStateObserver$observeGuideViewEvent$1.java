package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.C0436e0;
import com.airbnb.lottie.LottieAnimationView;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import com.samsung.android.app.smartcapture.aiassist.p061vi.AiSelectAnimator;
import com.samsung.android.app.smartcapture.aiassist.util.PreferenceUtil;
import com.samsung.android.app.smartcapture.aiassist.view.GuideTextView;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p434ry.C9275a1;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeGuideViewEvent$1", m18691f = "AiSelectStateObserver.kt", m18692l = {73}, m18693m = "invokeSuspend", m18694v = 1)
final class AiSelectStateObserver$observeGuideViewEvent$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f11788e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AiSelectStateObserver f11789f;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeGuideViewEvent$1$1 */
    @Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "event", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateObserver$observeGuideViewEvent$1$1", m18691f = "AiSelectStateObserver.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
    final class C22951 extends AbstractC9534h implements Function2 {

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f11790e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ AiSelectStateObserver f11791f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22951(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
            super(2, continuation);
            this.f11791f = aiSelectStateObserver;
        }

        @Override // su.AbstractC9527a
        public final Continuation create(Object obj, Continuation continuation) {
            C22951 c22951 = new C22951(this.f11791f, continuation);
            c22951.f11790e = obj;
            return c22951;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C22951 c22951 = (C22951) create((GuideViewUiState) obj, (Continuation) obj2);
            Unit unit = Unit.f28134a;
            c22951.invokeSuspend(unit);
            return unit;
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            GuideViewUiState event = (GuideViewUiState) this.f11790e;
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            AbstractC11267qe.m20542b(obj);
            AiSelectStateHandler aiSelectStateHandler = this.f11791f.f11783j;
            if (aiSelectStateHandler != null) {
                AiAssistSmartSelectActivity aiAssistSmartSelectActivity = aiSelectStateHandler.f11759a;
                AiSelectMainLayoutBinding aiSelectMainLayoutBinding = aiSelectStateHandler.f11760b;
                AbstractC6405j.m14278f(event, "event");
                if (event instanceof GuideViewUiState.UpdateIcon) {
                    GuideViewUiState.UpdateIcon updateIcon = (GuideViewUiState.UpdateIcon) event;
                    int i11 = updateIcon.f11811a;
                    final boolean z9 = updateIcon.f11812b;
                    if (i11 == 0) {
                        LottieAnimationView lottieAnimationView = aiSelectMainLayoutBinding.f11943j2;
                        lottieAnimationView.setAlpha(0.0f);
                        lottieAnimationView.setVisibility(i11);
                        AiSelectAnimator aiSelectAnimator = AiSelectAnimator.f12476a;
                        final LottieAnimationView aiSelectGuideIcon = aiSelectMainLayoutBinding.f11943j2;
                        AbstractC6405j.m14277e(aiSelectGuideIcon, "aiSelectGuideIcon");
                        aiSelectAnimator.getClass();
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(aiSelectGuideIcon, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(150L);
                        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f));
                        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.AiSelectAnimator$showGuideIconAnimation$lambda$0$$inlined$doOnStart$1
                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                LottieAnimationView lottieAnimationView2 = aiSelectGuideIcon;
                                lottieAnimationView2.setVisibility(0);
                                if (z9) {
                                    lottieAnimationView2.setRepeatCount(-1);
                                } else {
                                    AiSelectAnimator.f12476a.getClass();
                                    AiSelectAnimator.m6110c(lottieAnimationView2, 600L);
                                }
                                lottieAnimationView2.m3558d();
                            }
                        });
                        objectAnimatorOfFloat.start();
                    } else {
                        AiSelectAnimator aiSelectAnimator2 = AiSelectAnimator.f12476a;
                        LottieAnimationView aiSelectGuideIcon2 = aiSelectMainLayoutBinding.f11943j2;
                        AbstractC6405j.m14277e(aiSelectGuideIcon2, "aiSelectGuideIcon");
                        aiSelectAnimator2.getClass();
                        AiSelectAnimator.m6110c(aiSelectGuideIcon2, 0L);
                    }
                } else {
                    if (event instanceof GuideViewUiState.UpdateText) {
                        if (DeviceUtils.m6291P() && aiSelectStateHandler.f11761c.m5615g(aiAssistSmartSelectActivity)) {
                            AiSelectAnimator.f12476a.getClass();
                            ObjectAnimator objectAnimator = AiSelectAnimator.f12477b;
                            if (objectAnimator != null) {
                                objectAnimator.removeAllListeners();
                                objectAnimator.cancel();
                            }
                            AiSelectAnimator.f12477b = null;
                            LottieAnimationView lottieAnimationView2 = aiSelectMainLayoutBinding.f11943j2;
                            lottieAnimationView2.setAlpha(1.0f);
                            lottieAnimationView2.setVisibility(0);
                            lottieAnimationView2.setRepeatCount(-1);
                            if (!lottieAnimationView2.f6763e.m20048i()) {
                                lottieAnimationView2.m3558d();
                            }
                            final LinearLayout aiSelectGuideContainer = aiSelectMainLayoutBinding.f11942i2;
                            AbstractC6405j.m14277e(aiSelectGuideContainer, "aiSelectGuideContainer");
                            final C9275a1 c9275a1 = new C9275a1(2, aiSelectStateHandler);
                            aiSelectGuideContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.state.AiSelectStateHandler$waitForLayout$1
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    View view = aiSelectGuideContainer;
                                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    c9275a1.invoke(view);
                                }
                            });
                        } else {
                            aiSelectMainLayoutBinding.f11943j2.setVisibility(8);
                        }
                        GuideViewUiState.UpdateText updateText = (GuideViewUiState.UpdateText) event;
                        int i12 = updateText.f11814b;
                        String str = updateText.f11813a;
                        DisplayMetrics displayMetrics = aiAssistSmartSelectActivity.getResources().getDisplayMetrics();
                        LinearLayout linearLayout = aiSelectMainLayoutBinding.f11942i2;
                        GuideTextView guideTextView = aiSelectMainLayoutBinding.f11944k2;
                        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        if (DeviceUtils.m6291P()) {
                            layoutParams2.gravity = 17;
                            layoutParams2.bottomMargin = 0;
                        } else {
                            layoutParams2.gravity = 81;
                            layoutParams2.bottomMargin = (int) (((double) displayMetrics.heightPixels) * 0.15d);
                        }
                        aiSelectMainLayoutBinding.f11942i2.setLayoutParams(layoutParams2);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams3.setMarginStart(i12);
                        layoutParams3.setMarginEnd(i12);
                        guideTextView.setAlpha(0.0f);
                        guideTextView.setVisibility(0);
                        guideTextView.setText(str);
                        guideTextView.setLayoutParams(layoutParams3);
                        PreferenceUtil.f12448a.getClass();
                        boolean z11 = !PreferenceUtil.m6102c(aiAssistSmartSelectActivity);
                        LottieAnimationView lottieAnimationView3 = DeviceUtils.m6291P() ? aiSelectMainLayoutBinding.f11943j2 : null;
                        AiSelectAnimator.f12476a.getClass();
                        AiSelectAnimator.m6114g(lottieAnimationView3, guideTextView, z11);
                    } else if (event instanceof GuideViewUiState.HideAll) {
                        GuideViewUiState.HideAll hideAll = (GuideViewUiState.HideAll) event;
                        int i13 = hideAll.f11809a;
                        boolean z12 = hideAll.f11810b;
                        if (DeviceUtils.m6291P()) {
                            AiSelectAnimator.f12476a.getClass();
                            ObjectAnimator objectAnimator2 = AiSelectAnimator.f12477b;
                            if (objectAnimator2 != null) {
                                objectAnimator2.removeAllListeners();
                                objectAnimator2.cancel();
                            }
                            AiSelectAnimator.f12477b = null;
                            aiSelectMainLayoutBinding.f11942i2.setTranslationY(0.0f);
                            aiSelectMainLayoutBinding.f11943j2.m3555a();
                        }
                        aiSelectMainLayoutBinding.f11942i2.setVisibility(i13);
                        LottieAnimationView lottieAnimationView4 = aiSelectMainLayoutBinding.f11943j2;
                        lottieAnimationView4.setAlpha(0.0f);
                        lottieAnimationView4.setVisibility(i13);
                        GuideTextView guideTextView2 = aiSelectMainLayoutBinding.f11944k2;
                        guideTextView2.setAlpha(0.0f);
                        guideTextView2.setVisibility(i13);
                        if (z12 && !DeviceUtils.m6291P()) {
                            FrameLayout frameLayout = aiSelectMainLayoutBinding.f11947n2;
                            AiSelectAnimator aiSelectAnimator3 = AiSelectAnimator.f12476a;
                            AbstractC6405j.m14275c(frameLayout);
                            aiSelectAnimator3.getClass();
                            AiSelectAnimator.m6109b(frameLayout);
                        }
                    } else {
                        if (!(event instanceof GuideViewUiState.UpdateTextCoordination)) {
                            throw new C0436e0(7);
                        }
                        aiSelectMainLayoutBinding.f11944k2.m6141d(((GuideViewUiState.UpdateTextCoordination) event).f11815a);
                    }
                }
            }
            return Unit.f28134a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiSelectStateObserver$observeGuideViewEvent$1(AiSelectStateObserver aiSelectStateObserver, Continuation continuation) {
        super(2, continuation);
        this.f11789f = aiSelectStateObserver;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new AiSelectStateObserver$observeGuideViewEvent$1(this.f11789f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AiSelectStateObserver$observeGuideViewEvent$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f11788e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            AiSelectStateObserver aiSelectStateObserver = this.f11789f;
            C4410q1 c4410q1 = aiSelectStateObserver.f11780g.f10451e;
            C22951 c22951 = new C22951(aiSelectStateObserver, null);
            this.f11788e = 1;
            if (AbstractC4374e1.m11842i(c4410q1, c22951, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        return Unit.f28134a;
    }
}
