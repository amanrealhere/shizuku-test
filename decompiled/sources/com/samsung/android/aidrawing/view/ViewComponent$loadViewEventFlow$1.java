package com.samsung.android.aidrawing.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.C0436e0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.flow.share.SharedFlowDelegate;
import com.samsung.android.aidrawing.common.flow.share.ViewEvent;
import com.samsung.android.aidrawing.common.flow.share.Views;
import com.samsung.android.aidrawing.common.flow.state.StateFlow;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.utils.DisplayRefreshRateUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingToolbarLayoutBinding;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView;
import com.samsung.android.aidrawing.view.AnimatedHelpTextView$textSwitcherRunnable$1;
import com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate;
import com.samsung.android.aidrawing.view.body.controller.BodyLayoutController;
import com.samsung.android.aidrawing.view.rootview.RootViewController;
import com.samsung.android.aidrawing.view.spen.SpenDrawingView;
import com.samsung.android.aidrawing.view.toolbar.ToolbarAnimDelegate;
import com.samsung.android.aidrawing.view.toolbar.ToolbarController;
import com.samsung.android.aidrawing.view.toolbar.ToolbarView;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sesl.visualeffect.lighteffects.processinglight.ProcessingLightEffect;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightConfig;
import com.samsung.android.sesl.visualeffect.lighteffects.transitionlight.TransitionLightEffect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p015ak.RunnableC0272g;
import p131ey.C4426x0;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m14256d2 = {"<anonymous>", "", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.aidrawing.view.ViewComponent$loadViewEventFlow$1", m18691f = "ViewComponent.kt", m18692l = {99}, m18693m = "invokeSuspend", m18694v = 1)
final class ViewComponent$loadViewEventFlow$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public int f9547e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ViewComponent f9548f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewComponent$loadViewEventFlow$1(ViewComponent viewComponent, Continuation continuation) {
        super(2, continuation);
        this.f9548f = viewComponent;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewComponent$loadViewEventFlow$1(this.f9548f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewComponent$loadViewEventFlow$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f9547e;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            final ViewComponent viewComponent = this.f9548f;
            C4426x0 c4426x0 = viewComponent.f8398b.f8548b;
            InterfaceC4390k interfaceC4390k = new InterfaceC4390k() { // from class: com.samsung.android.aidrawing.view.ViewComponent$loadViewEventFlow$1.1
                @Override // p131ey.InterfaceC4390k
                /* JADX INFO: renamed from: h */
                public final Object mo2071h(Object obj2, Continuation continuation) throws IllegalAccessException, NoSuchFieldException {
                    TransitionLightEffect transitionLightEffect;
                    Display.Mode mode;
                    Float fValueOf;
                    Display.Mode mode2;
                    ViewEvent viewEvent = (ViewEvent) obj2;
                    ViewComponent viewComponent2 = viewComponent;
                    LoggerBase loggerBase = viewComponent2.f9532d;
                    viewEvent.getClass();
                    loggerBase.m4853d(AbstractC2834b.m8492i("handleViewEvent() ", ViewEvent.m4810a(viewEvent)), new Object[0]);
                    RootViewController rootViewController = viewComponent2.f9535g;
                    rootViewController.getClass();
                    BodyLayoutController bodyLayoutController = rootViewController.f9766j;
                    DrawingActivity drawingActivity = bodyLayoutController.f9689a;
                    final BodyLayoutAnimDelegate bodyLayoutAnimDelegate = bodyLayoutController.f9698j;
                    boolean z9 = viewEvent instanceof ViewEvent.SetVisibilityEvent;
                    if (z9) {
                        ViewEvent.SetVisibilityEvent setVisibilityEvent = (ViewEvent.SetVisibilityEvent) viewEvent;
                        Views views = setVisibilityEvent.f8569a;
                        int i12 = setVisibilityEvent.f8570b;
                        if (AbstractC6405j.m14274b(views, Views.LoadingView.f8574a)) {
                            if (i12 == 0) {
                                DisplayRefreshRateUtils.f8713a.getClass();
                                Display display = drawingActivity.getDisplay();
                                Display.Mode[] supportedModes = display != null ? display.getSupportedModes() : null;
                                if (supportedModes == null) {
                                    mode = null;
                                    break;
                                }
                                int length = supportedModes.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length) {
                                        mode = null;
                                        break;
                                    }
                                    mode = supportedModes[i13];
                                    if (Math.abs(mode.getRefreshRate() - 60.0f) < 0.01f) {
                                        break;
                                    }
                                    i13++;
                                }
                                float f11 = DisplayRefreshRateUtils.f8714b;
                                fValueOf = mode != null ? Float.valueOf(mode.getRefreshRate()) : null;
                                if (fValueOf == null || f11 != fValueOf.floatValue()) {
                                    Window window = drawingActivity.getWindow();
                                    AbstractC6405j.m14277e(window, "getWindow(...)");
                                    if (mode != null) {
                                        DisplayRefreshRateUtils.m4888a(window, mode);
                                    }
                                }
                                AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = bodyLayoutAnimDelegate.f9680e;
                                final SpenDrawingView spenDrawingView = aiDrawingBodyLayoutBinding.f8783x2;
                                AbstractC6405j.m14277e(spenDrawingView, "spenDrawingView");
                                LinearInterpolator linearInterpolator = bodyLayoutAnimDelegate.f9685j;
                                ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(bodyLayoutAnimDelegate, spenDrawingView, 1.0f, 0.0f, 0, linearInterpolator, 200L);
                                LinearLayout spenDrawingViewForLoading = aiDrawingBodyLayoutBinding.f8784y2;
                                AbstractC6405j.m14277e(spenDrawingViewForLoading, "spenDrawingViewForLoading");
                                ObjectAnimator objectAnimatorM5051b2 = AiDrawingAnimator.m5051b(bodyLayoutAnimDelegate, spenDrawingViewForLoading, 0.0f, 1.0f, 200, linearInterpolator, 200L);
                                AnimatorSet animatorSet = new AnimatorSet();
                                animatorSet.playTogether(objectAnimatorM5051b, objectAnimatorM5051b2);
                                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate$startLoadingAnimation$lambda$0$$inlined$doOnStart$1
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
                                        spenDrawingView.setVisibility(4);
                                        BodyLayoutAnimDelegate bodyLayoutAnimDelegate2 = bodyLayoutAnimDelegate;
                                        bodyLayoutAnimDelegate2.f9680e.f8780u2.setVisibility(4);
                                        bodyLayoutAnimDelegate2.f9680e.f8784y2.setVisibility(0);
                                        bodyLayoutAnimDelegate2.f9680e.f8777r2.setVisibility(0);
                                    }
                                });
                                animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.body.BodyLayoutAnimDelegate$startLoadingAnimation$lambda$0$$inlined$doOnEnd$1
                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        BodyLayoutAnimDelegate bodyLayoutAnimDelegate2 = bodyLayoutAnimDelegate;
                                        AnimatedHelpTextView animatedHelpTextView = bodyLayoutAnimDelegate2.f9681f.f9612e;
                                        AnimatedHelpTextView$textSwitcherRunnable$1 animatedHelpTextView$textSwitcherRunnable$1 = animatedHelpTextView.f9518f;
                                        Handler handler = animatedHelpTextView.f9513a;
                                        String[] strArr = animatedHelpTextView.f9514b;
                                        if (!animatedHelpTextView.f9516d && strArr.length != 0) {
                                            animatedHelpTextView.f9516d = false;
                                            handler.removeCallbacks(animatedHelpTextView$textSwitcherRunnable$1);
                                            animatedHelpTextView.setInAnimation(animatedHelpTextView.m5045a());
                                            animatedHelpTextView.setOutAnimation(animatedHelpTextView.m5046b());
                                            animatedHelpTextView.f9517e = true;
                                            animatedHelpTextView.f9515c = 0;
                                            animatedHelpTextView.setText(strArr[0]);
                                            if (!animatedHelpTextView.f9516d && strArr.length != 0 && strArr.length > 2) {
                                                animatedHelpTextView.f9516d = true;
                                                handler.postDelayed(animatedHelpTextView$textSwitcherRunnable$1, 1950L);
                                            }
                                        }
                                        bodyLayoutAnimDelegate2.f9680e.f8784y2.post(new RunnableC0272g(28, bodyLayoutAnimDelegate2));
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                    }
                                });
                                animatorSet.start();
                            } else if (i12 == 8) {
                                DisplayRefreshRateUtils.f8713a.getClass();
                                Display display2 = drawingActivity.getDisplay();
                                Display.Mode[] supportedModes2 = display2 != null ? display2.getSupportedModes() : null;
                                if (supportedModes2 == null) {
                                    mode2 = null;
                                    break;
                                }
                                int length2 = supportedModes2.length;
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= length2) {
                                        mode2 = null;
                                        break;
                                    }
                                    mode2 = supportedModes2[i14];
                                    if (Math.abs(mode2.getRefreshRate() - DisplayRefreshRateUtils.f8714b) < 0.01f) {
                                        break;
                                    }
                                    i14++;
                                }
                                Display display3 = drawingActivity.getDisplay();
                                Float fValueOf2 = display3 != null ? Float.valueOf(display3.getRefreshRate()) : null;
                                fValueOf = mode2 != null ? Float.valueOf(mode2.getRefreshRate()) : null;
                                if (fValueOf2 != null ? fValueOf == null || fValueOf2.floatValue() != fValueOf.floatValue() : fValueOf != null) {
                                    Window window2 = drawingActivity.getWindow();
                                    AbstractC6405j.m14277e(window2, "getWindow(...)");
                                    if (mode2 != null) {
                                        DisplayRefreshRateUtils.m4888a(window2, mode2);
                                    }
                                }
                                AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding2 = bodyLayoutAnimDelegate.f9680e;
                                ProcessingLightEffect processingLightEffect = bodyLayoutAnimDelegate.f9682g;
                                if (processingLightEffect != null) {
                                    processingLightEffect.stop();
                                }
                                ViewPager2 viewPager2 = aiDrawingBodyLayoutBinding2.f8779t2;
                                SpenDrawingView spenDrawingView2 = aiDrawingBodyLayoutBinding2.f8783x2;
                                viewPager2.setVisibility(0);
                                aiDrawingBodyLayoutBinding2.f8779t2.setAlpha(1.0f);
                                spenDrawingView2.setVisibility(0);
                                spenDrawingView2.setAlpha(1.0f);
                                aiDrawingBodyLayoutBinding2.f8784y2.setVisibility(4);
                                aiDrawingBodyLayoutBinding2.f8777r2.setVisibility(4);
                                AnimatedHelpTextView animatedHelpTextView = bodyLayoutAnimDelegate.f9681f.f9612e;
                                animatedHelpTextView.f9516d = false;
                                animatedHelpTextView.f9513a.removeCallbacks(animatedHelpTextView.f9518f);
                                animatedHelpTextView.setText("");
                            }
                        } else {
                            View viewM5074a = bodyLayoutController.m5074a(views);
                            if (viewM5074a != null) {
                                viewM5074a.setVisibility(i12);
                            }
                        }
                    } else if (viewEvent instanceof ViewEvent.UpdateViewContent) {
                        Views views2 = ((ViewEvent.UpdateViewContent) viewEvent).f8571a;
                        StateFlow stateFlow = bodyLayoutController.f9692d;
                        View viewM5074a2 = bodyLayoutController.m5074a(views2);
                        if (AbstractC6405j.m14274b(views2, Views.MaskView.f8575a)) {
                            AbstractC6405j.m14276d(viewM5074a2, "null cannot be cast to non-null type android.widget.ImageView");
                            ((ImageView) viewM5074a2).setImageBitmap((Bitmap) stateFlow.f8592c.f21943a.getValue());
                        } else if (AbstractC6405j.m14274b(views2, Views.ResultView.f8576a)) {
                            Bitmap bitmap = (Bitmap) stateFlow.f8594e.f21943a.getValue();
                            if (bitmap != null) {
                                AbstractC6405j.m14276d(viewM5074a2, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
                                ViewPager2 viewPager3 = (ViewPager2) viewM5074a2;
                                if (viewPager3.getAdapter() != null) {
                                    int currentItem = viewPager3.getCurrentItem();
                                    RecyclerView.Adapter adapter = viewPager3.getAdapter();
                                    AbstractC6405j.m14276d(adapter, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.adapter.ResultViewPagerAdapter");
                                    ResultViewPagerAdapter resultViewPagerAdapter = (ResultViewPagerAdapter) adapter;
                                    resultViewPagerAdapter.f9551a.set(currentItem, bitmap);
                                    resultViewPagerAdapter.notifyDataSetChanged();
                                } else {
                                    viewPager3.setAdapter(new ResultViewPagerAdapter(drawingActivity, AbstractC7333p.m15782l(bitmap)));
                                }
                            }
                        } else if (AbstractC6405j.m14274b(views2, Views.RevealResultView.f8577a)) {
                            bodyLayoutAnimDelegate.getClass();
                            if (viewM5074a2 != null) {
                                TransitionLightConfig vi_config_default = TransitionLightConfig.INSTANCE.getVI_CONFIG_DEFAULT();
                                vi_config_default.setRevealMode(TransitionLightConfig.RevealMode.VIEW);
                                vi_config_default.setDurationInMillis(3000L);
                                vi_config_default.setAngle(84.0f);
                                Context context = viewM5074a2.getContext();
                                AbstractC6405j.m14277e(context, "getContext(...)");
                                TransitionLightEffect transitionLightEffect2 = new TransitionLightEffect(context, viewM5074a2, vi_config_default);
                                transitionLightEffect2.start();
                                bodyLayoutAnimDelegate.f9683h = transitionLightEffect2;
                            }
                            FlowFactory.f8474a.getClass();
                            SharedFlowDelegate.Emitter.m4808d(FlowFactory.f8476c.f8552d, new ViewEvent.ResetViewEvent(views2));
                        }
                    } else if (viewEvent instanceof ViewEvent.ResetViewEvent) {
                        Views views3 = ((ViewEvent.ResetViewEvent) viewEvent).f8568a;
                        View viewM5074a3 = bodyLayoutController.m5074a(views3);
                        if (AbstractC6405j.m14274b(views3, Views.MaskView.f8575a)) {
                            AbstractC6405j.m14276d(viewM5074a3, "null cannot be cast to non-null type android.widget.ImageView");
                            ((ImageView) viewM5074a3).setImageResource(0);
                        } else if (AbstractC6405j.m14274b(views3, Views.ResultView.f8576a)) {
                            RecyclerView.Adapter adapter2 = bodyLayoutController.f9693e.getBinding().f8779t2.getAdapter();
                            if (adapter2 != null) {
                                ResultViewPagerAdapter resultViewPagerAdapter2 = (ResultViewPagerAdapter) adapter2;
                                resultViewPagerAdapter2.f9551a.clear();
                                resultViewPagerAdapter2.notifyDataSetChanged();
                            }
                        } else if (AbstractC6405j.m14274b(views3, Views.DrawingView.f8572a)) {
                            AbstractC6405j.m14276d(viewM5074a3, "null cannot be cast to non-null type com.samsung.android.aidrawing.view.spen.SpenDrawingView");
                            ((SpenDrawingView) viewM5074a3).m5136e();
                        } else if (AbstractC6405j.m14274b(views3, Views.RevealResultView.f8577a) && (transitionLightEffect = bodyLayoutAnimDelegate.f9683h) != null) {
                            transitionLightEffect.stop();
                        }
                    }
                    ToolbarController toolbarController = viewComponent2.f9536h;
                    toolbarController.getClass();
                    if (z9) {
                        ViewEvent.SetVisibilityEvent setVisibilityEvent2 = (ViewEvent.SetVisibilityEvent) viewEvent;
                        Views views4 = setVisibilityEvent2.f8569a;
                        int i15 = setVisibilityEvent2.f8570b;
                        final ToolbarAnimDelegate toolbarAnimDelegate = toolbarController.f9846d;
                        if (AbstractC6405j.m14274b(views4, Views.LoadingView.f8574a)) {
                            if (i15 == 0) {
                                ToolbarView drawingTaskBar = toolbarAnimDelegate.f9840d.f8844m2;
                                AbstractC6405j.m14277e(drawingTaskBar, "drawingTaskBar");
                                ObjectAnimator objectAnimatorM5051b3 = AiDrawingAnimator.m5051b(toolbarAnimDelegate, drawingTaskBar, 1.0f, 0.0f, 0, toolbarAnimDelegate.f9841e, 200L);
                                AnimatorSet animatorSet2 = new AnimatorSet();
                                animatorSet2.playTogether(objectAnimatorM5051b3);
                                animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.toolbar.ToolbarAnimDelegate$startToolbarHideAnimation$lambda$0$$inlined$doOnStart$1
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
                                        toolbarAnimDelegate.f9840d.f8844m2.setVisibility(8);
                                    }
                                });
                                animatorSet2.start();
                            } else if (i15 == 8) {
                                AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding = toolbarAnimDelegate.f9840d;
                                aiDrawingToolbarLayoutBinding.f8844m2.setVisibility(0);
                                aiDrawingToolbarLayoutBinding.f8844m2.setAlpha(1.0f);
                            }
                        }
                    }
                    return Unit.f28134a;
                }
            };
            this.f9547e = 1;
            if (c4426x0.f21939a.mo2086c(interfaceC4390k, this) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
        }
        throw new C0436e0(6);
    }
}
