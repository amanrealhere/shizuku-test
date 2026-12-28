package com.samsung.android.aidrawing.view.rootview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.PendingIntent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.PopupWindow;
import androidx.appcompat.widget.SeslSeekBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.utils.DeviceUtils;
import com.samsung.android.aidrawing.databinding.ActivityDrawingBinding;
import com.samsung.android.aidrawing.databinding.AiDrawingTransparencyPopupLayoutBinding;
import com.samsung.android.aidrawing.view.RootLayout;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.SeekBarAnimator;
import com.samsung.android.aidrawing.view.size.SeekBarParams;
import com.samsung.android.aidrawing.view.size.SeekBarParamsFactory;
import com.samsung.android.aidrawing.view.util.BlurViewUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p233j4.C6078q0;
import p491v.InterfaceC10520e3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/SeekBarDelegate;", "", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SeekBarDelegate {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9774a;

    /* JADX INFO: renamed from: b */
    public final ActivityDrawingBinding f9775b;

    /* JADX INFO: renamed from: c */
    public SeekBarAnimator f9776c;

    /* JADX INFO: renamed from: d */
    public boolean f9777d;

    /* JADX INFO: renamed from: e */
    public PopupWindow f9778e;

    /* JADX INFO: renamed from: f */
    public AiDrawingTransparencyPopupLayoutBinding f9779f;

    /* JADX INFO: renamed from: g */
    public final SeekBarParams f9780g;

    /* JADX INFO: renamed from: h */
    public final SeekBarDelegate$handler$1 f9781h;

    /* JADX INFO: renamed from: i */
    public final SeekBarDelegate$onSeekBarChangeListener$1 f9782i;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/rootview/SeekBarDelegate$Companion;", "", "<init>", "()V", "SEEK_BAR_HIDE_DELAY", "", "MESSAGE_SEEK_BAR_TIMER", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.samsung.android.aidrawing.view.rootview.SeekBarDelegate$onSeekBarChangeListener$1] */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.samsung.android.aidrawing.view.rootview.SeekBarDelegate$handler$1] */
    public SeekBarDelegate(DrawingActivity drawingActivity, ActivityDrawingBinding activityDrawingBinding) {
        ViewGroup viewGroup;
        this.f9774a = drawingActivity;
        this.f9775b = activityDrawingBinding;
        SeekBarParamsFactory.f9794a.getClass();
        RootLayout rootLayout = activityDrawingBinding.f8760l2;
        DeviceUtils.f8709a.getClass();
        if (DeviceUtils.m4882a()) {
            if (DeviceUtils.m4884c()) {
                viewGroup = rootLayout.getBinding().f8892m2.f8844m2;
                AbstractC6405j.m14275c(viewGroup);
            } else {
                viewGroup = rootLayout.getBinding().f8892m2.f8836B2;
                AbstractC6405j.m14275c(viewGroup);
            }
        } else if (DeviceUtils.m4887f()) {
            viewGroup = rootLayout.getBinding().f8892m2.f8836B2;
            AbstractC6405j.m14275c(viewGroup);
        } else if (DeviceUtils.m4885d(drawingActivity)) {
            viewGroup = rootLayout.getBinding().f8892m2.f8836B2;
            AbstractC6405j.m14275c(viewGroup);
        } else {
            viewGroup = rootLayout.getBinding().f8892m2.f8844m2;
            AbstractC6405j.m14275c(viewGroup);
        }
        this.f9780g = new SeekBarParams(drawingActivity, viewGroup);
        final Looper mainLooper = Looper.getMainLooper();
        this.f9781h = new Handler(mainLooper) { // from class: com.samsung.android.aidrawing.view.rootview.SeekBarDelegate$handler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                AbstractC6405j.m14278f(msg, "msg");
                if (msg.what == 1) {
                    SeekBarDelegate seekBarDelegate = this.f9783a;
                    if (seekBarDelegate.f9777d) {
                        return;
                    }
                    seekBarDelegate.f9777d = true;
                    seekBarDelegate.f9781h.removeMessages(1);
                    if (seekBarDelegate.f9779f != null) {
                        final SeekBarAnimator seekBarAnimator = seekBarDelegate.f9776c;
                        if (seekBarAnimator == null) {
                            AbstractC6405j.m14283k("animator");
                            throw null;
                        }
                        final C6078q0 c6078q0 = new C6078q0(2, seekBarDelegate);
                        View view = seekBarAnimator.f9645d;
                        Property SCALE_X = View.SCALE_X;
                        AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
                        PathInterpolator pathInterpolator = seekBarAnimator.f9650i;
                        ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(view, SCALE_X, 1.0f, 0.0f, pathInterpolator, seekBarAnimator.f9647f);
                        View view2 = seekBarAnimator.f9645d;
                        Property SCALE_Y = View.SCALE_Y;
                        AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
                        ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(view2, SCALE_Y, 1.0f, 0.0f, pathInterpolator, seekBarAnimator.f9647f);
                        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(seekBarAnimator, seekBarAnimator.f9645d, 1.0f, 0.0f, 0, pathInterpolator, seekBarAnimator.f9648g);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
                        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.SeekBarAnimator$startSeekBarDisappearAnimation$lambda$0$$inlined$doOnEnd$1
                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) throws PendingIntent.CanceledException {
                                seekBarAnimator.f9645d.setVisibility(8);
                                c6078q0.invoke();
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                            }
                        });
                        animatorSet.start();
                    }
                }
            }
        };
        this.f9782i = new InterfaceC10520e3() { // from class: com.samsung.android.aidrawing.view.rootview.SeekBarDelegate$onSeekBarChangeListener$1
            @Override // p491v.InterfaceC10520e3
            /* JADX INFO: renamed from: c */
            public final void mo5107c() {
                removeMessages(1);
            }

            @Override // p491v.InterfaceC10520e3
            /* JADX INFO: renamed from: e */
            public final void mo5108e(SeslSeekBar seslSeekBar) {
                SeekBarDelegate seekBarDelegate = this.f9784a;
                seekBarDelegate.f9781h.sendEmptyMessageDelayed(1, 3000L);
                int progress = seslSeekBar.getProgress();
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent = Event.f8442t;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4791a(progress, saEvent.f8449a, saEvent.f8450b));
                BlurViewUtil blurViewUtil = new BlurViewUtil();
                DrawingActivity drawingActivity2 = seekBarDelegate.f9774a;
                ConstraintLayout mainLayoutBg = seekBarDelegate.f9775b.f8758j2;
                AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
                BlurViewUtil.m5167b(blurViewUtil, drawingActivity2, mainLayoutBg, 250 - progress, 0, 0, 24);
                FlowFactory.f8474a.getClass();
                FlowFactory.f8475b.f8631P.m4817G(progress);
            }

            @Override // p491v.InterfaceC10520e3
            /* JADX INFO: renamed from: h */
            public final void mo5109h(SeslSeekBar seslSeekBar, int i11, boolean z9) {
                BlurViewUtil blurViewUtil = new BlurViewUtil();
                SeekBarDelegate seekBarDelegate = this.f9784a;
                DrawingActivity drawingActivity2 = seekBarDelegate.f9774a;
                ConstraintLayout mainLayoutBg = seekBarDelegate.f9775b.f8758j2;
                AbstractC6405j.m14277e(mainLayoutBg, "mainLayoutBg");
                BlurViewUtil.m5167b(blurViewUtil, drawingActivity2, mainLayoutBg, 250 - i11, 0, 0, 56);
            }
        };
    }
}
