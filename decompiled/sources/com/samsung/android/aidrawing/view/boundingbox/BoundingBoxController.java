package com.samsung.android.aidrawing.view.boundingbox;

import af.C0244b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.Toast;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.p054sa.AiDrawingSamsungAnalyticsUtils;
import com.samsung.android.aidrawing.base.p054sa.Event;
import com.samsung.android.aidrawing.base.p054sa.SaEvent;
import com.samsung.android.aidrawing.common.flow.FlowFactory;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.common.state.ModeStateManager;
import com.samsung.android.aidrawing.common.utils.DisplayUtils;
import com.samsung.android.aidrawing.common.utils.RtlUtils;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.view.ImageLocationInfo;
import com.samsung.android.aidrawing.view.anim.AiDrawingAnimator;
import com.samsung.android.aidrawing.view.anim.BoundingBoxAnimator;
import com.samsung.android.aidrawing.view.generate.GenerateFlowDelegate;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/boundingbox/BoundingBoxController;", "", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BoundingBoxController {

    /* JADX INFO: renamed from: a */
    public final DrawingActivity f9706a;

    /* JADX INFO: renamed from: b */
    public final AiDrawingBodyLayoutBinding f9707b;

    /* JADX INFO: renamed from: c */
    public final LoggerBase f9708c;

    /* JADX INFO: renamed from: d */
    public final BoundingBoxAnimator f9709d;

    /* JADX INFO: renamed from: e */
    public final GenerateFlowDelegate f9710e;

    /* JADX INFO: renamed from: f */
    public final BoundingBoxController$boundingBoxHandler$1 f9711f;

    /* JADX WARN: Type inference failed for: r3v6, types: [com.samsung.android.aidrawing.view.boundingbox.BoundingBoxController$boundingBoxHandler$1] */
    public BoundingBoxController(DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding binding) {
        AbstractC6405j.m14278f(binding, "binding");
        this.f9706a = drawingActivity;
        this.f9707b = binding;
        Logger.f8663a.getClass();
        this.f9708c = Logger.Companion.m4849a("BoundingBoxController");
        this.f9709d = new BoundingBoxAnimator();
        this.f9710e = new GenerateFlowDelegate(drawingActivity);
        final Looper mainLooper = Looper.getMainLooper();
        this.f9711f = new Handler(mainLooper) { // from class: com.samsung.android.aidrawing.view.boundingbox.BoundingBoxController$boundingBoxHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                AbstractC6405j.m14278f(msg, "msg");
                BoundingBoxController boundingBoxController = this.f9712a;
                BoundingBoxAnimator boundingBoxAnimator = boundingBoxController.f9709d;
                DrawingActivity drawingActivity2 = boundingBoxController.f9706a;
                LoggerBase loggerBase = boundingBoxController.f9708c;
                BoundingBoxController$boundingBoxHandler$1 boundingBoxController$boundingBoxHandler$1 = boundingBoxController.f9711f;
                AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = boundingBoxController.f9707b;
                RectF allObjectsRect = aiDrawingBodyLayoutBinding.f8783x2.getAllObjectsRect();
                int i11 = msg.what;
                if (i11 == 0) {
                    loggerBase.m4853d("showBoundingBoxWhenDrawingChange()", new Object[0]);
                    if (!BoundingBoxController.m5081c(allObjectsRect)) {
                        boundingBoxController$boundingBoxHandler$1.removeMessages(1);
                        return;
                    }
                    if (!BoundingBoxController.m5080b(allObjectsRect)) {
                        boundingBoxController$boundingBoxHandler$1.removeMessages(1);
                        return;
                    }
                    Toast.makeText(drawingActivity2, drawingActivity2.getString(R.string.ai_drawing_bounding_box_too_big_toast), 0).show();
                    AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                    Event.f8423a.getClass();
                    SaEvent saEvent = Event.f8413K;
                    AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent.f8449a, saEvent.f8450b));
                    boundingBoxController.m5083e(allObjectsRect);
                    BoundingBoxView boundingBox = aiDrawingBodyLayoutBinding.f8770k2;
                    AbstractC6405j.m14277e(boundingBox, "boundingBox");
                    boundingBoxAnimator.m5055f(boundingBox);
                    return;
                }
                if (i11 == 1) {
                    BoundingBoxController.m5079a(boundingBoxController);
                    return;
                }
                if (i11 != 2) {
                    if (i11 == 3) {
                        BoundingBoxController.m5079a(boundingBoxController);
                        return;
                    }
                    return;
                }
                GenerateFlowDelegate generateFlowDelegate = boundingBoxController.f9710e;
                loggerBase.m4853d("showBoundingBoxWhenGenerate()", new Object[0]);
                if (!BoundingBoxController.m5081c(allObjectsRect)) {
                    boundingBoxController$boundingBoxHandler$1.removeMessages(3);
                    generateFlowDelegate.m5088a();
                    return;
                }
                if (!BoundingBoxController.m5080b(allObjectsRect)) {
                    boundingBoxController$boundingBoxHandler$1.removeMessages(3);
                    generateFlowDelegate.m5088a();
                    return;
                }
                Toast.makeText(drawingActivity2, drawingActivity2.getString(R.string.ai_drawing_bounding_box_too_big_toast), 0).show();
                AiDrawingSamsungAnalyticsUtils.f8400a.getClass();
                Event.f8423a.getClass();
                SaEvent saEvent2 = Event.f8414L;
                AiDrawingSamsungAnalyticsUtils.m4794d(AiDrawingSamsungAnalyticsUtils.m4792b(saEvent2.f8449a, saEvent2.f8450b));
                boundingBoxController.m5083e(allObjectsRect);
                BoundingBoxView boundingBox2 = aiDrawingBodyLayoutBinding.f8770k2;
                AbstractC6405j.m14277e(boundingBox2, "boundingBox");
                boundingBoxAnimator.m5055f(boundingBox2);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final void m5079a(BoundingBoxController boundingBoxController) {
        boundingBoxController.f9708c.m4853d("hideBoundingBox()", new Object[0]);
        BoundingBoxAnimator boundingBoxAnimator = boundingBoxController.f9709d;
        final BoundingBoxView boundingBox = boundingBoxController.f9707b.f8770k2;
        AbstractC6405j.m14277e(boundingBox, "boundingBox");
        int i11 = BoundingBoxAnimator.f9564j;
        final C0244b c0244b = new C0244b(25);
        boundingBoxAnimator.getClass();
        boundingBoxAnimator.f9565d.m4853d("startBoundingBoxDisappearAnim", new Object[0]);
        Property SCALE_X = View.SCALE_X;
        AbstractC6405j.m14277e(SCALE_X, "SCALE_X");
        PathInterpolator pathInterpolator = boundingBoxAnimator.f9570i;
        ObjectAnimator objectAnimatorM5054e = AiDrawingAnimator.m5054e(boundingBox, SCALE_X, 1.0f, 0.98f, pathInterpolator, boundingBoxAnimator.f9568g);
        Property SCALE_Y = View.SCALE_Y;
        AbstractC6405j.m14277e(SCALE_Y, "SCALE_Y");
        ObjectAnimator objectAnimatorM5054e2 = AiDrawingAnimator.m5054e(boundingBox, SCALE_Y, 1.0f, 0.98f, pathInterpolator, boundingBoxAnimator.f9568g);
        ObjectAnimator objectAnimatorM5051b = AiDrawingAnimator.m5051b(boundingBoxAnimator, boundingBox, 1.0f, 0.0f, 0, boundingBoxAnimator.f9562b, boundingBoxAnimator.f9569h);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorM5054e, objectAnimatorM5054e2, objectAnimatorM5051b);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.aidrawing.view.anim.BoundingBoxAnimator$startBoundingBoxDisappearAnim$lambda$1$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                boundingBox.setVisibility(8);
                c0244b.invoke();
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

    /* JADX INFO: renamed from: b */
    public static boolean m5080b(RectF rectF) {
        FlowFactory.f8474a.getClass();
        ImageLocationInfo imageLocationInfo = (ImageLocationInfo) FlowFactory.f8475b.f8632Q.f8605p.f21943a.getValue();
        int i11 = imageLocationInfo.f9520a * imageLocationInfo.f9521b;
        if (rectF != null) {
            return (rectF.height() * rectF.width()) / ((float) i11) >= 0.33333f;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m5081c(RectF rectF) {
        boolean z9 = (rectF == null || rectF.isEmpty()) ? false : true;
        ModeStateManager.f8683a.getClass();
        return ModeStateManager.m4861a() && ModeStateManager.m4863c() && z9;
    }

    /* JADX INFO: renamed from: d */
    public final void m5082d() {
        this.f9708c.m4853d("sendMessageWhenDrawingChange()", new Object[0]);
        BoundingBoxController$boundingBoxHandler$1 boundingBoxController$boundingBoxHandler$1 = this.f9711f;
        boundingBoxController$boundingBoxHandler$1.removeMessages(0);
        boundingBoxController$boundingBoxHandler$1.removeMessages(1);
        boundingBoxController$boundingBoxHandler$1.removeMessages(2);
        boundingBoxController$boundingBoxHandler$1.removeMessages(3);
        this.f9707b.f8770k2.setVisibility(8);
        boundingBoxController$boundingBoxHandler$1.sendEmptyMessageDelayed(0, 400L);
        boundingBoxController$boundingBoxHandler$1.sendEmptyMessageDelayed(1, 1200L);
    }

    /* JADX INFO: renamed from: e */
    public final void m5083e(RectF rectF) {
        int iM4892d;
        AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding = this.f9707b;
        ViewGroup.LayoutParams layoutParams = aiDrawingBodyLayoutBinding.f8770k2.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        FlowFactory.f8474a.getClass();
        ImageLocationInfo imageLocationInfo = (ImageLocationInfo) FlowFactory.f8475b.f8632Q.f8605p.f21943a.getValue();
        float f11 = imageLocationInfo.f9522c;
        float f12 = imageLocationInfo.f9523d;
        RectF rectF2 = new RectF(f11, f12, imageLocationInfo.f9520a + f11, imageLocationInfo.f9521b + f12);
        if (rectF != null) {
            RtlUtils.f8739a.getClass();
            DrawingActivity drawingActivity = this.f9706a;
            if (RtlUtils.m4900a(drawingActivity)) {
                float f13 = rectF2.right;
                DisplayUtils.f8715a.getClass();
                iM4892d = ((int) (DisplayUtils.m4892d(drawingActivity) - f13)) + ((int) (rectF2.width() - rectF.right));
            } else {
                iM4892d = (int) (rectF2.left + rectF.left);
            }
            marginLayoutParams.width = (int) rectF.width();
            marginLayoutParams.height = (int) rectF.height();
            marginLayoutParams.topMargin = (int) (rectF2.top + rectF.top);
            marginLayoutParams.setMarginStart(iM4892d);
        }
        aiDrawingBodyLayoutBinding.f8770k2.setLayoutParams(marginLayoutParams);
    }
}
