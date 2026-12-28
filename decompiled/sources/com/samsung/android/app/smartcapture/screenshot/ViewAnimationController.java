package com.samsung.android.app.smartcapture.screenshot;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class ViewAnimationController {

    /* JADX INFO: renamed from: a */
    public final View f14847a;

    /* JADX INFO: renamed from: b */
    public ScrollCaptureUiAnimation.AnimationHandler f14848b;

    /* JADX INFO: renamed from: c */
    public final Animation.AnimationListener f14849c = new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenshot.ViewAnimationController.1
        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            StringBuilder sb2 = new StringBuilder("onAnimationEnd : View=");
            ViewAnimationController viewAnimationController = ViewAnimationController.this;
            View view = viewAnimationController.f14847a;
            sb2.append(DeviceUtils.m6344v(view.getContext(), view.getId()));
            Log.m6501a("ScrollCaptureUiAnimation", sb2.toString());
            Iterator<Animation> it = ((AnimationSet) animation).getAnimations().iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof FadeOutAnimation) && view.getVisibility() != 8) {
                    Log.m6501a("ScrollCaptureUiAnimation", "onAnimationEnd : Set to invisible");
                    view.setVisibility(4);
                }
            }
            ScrollCaptureUiAnimation.AnimationHandler animationHandler = viewAnimationController.f14848b;
            if (animationHandler != null) {
                ((MainUiViewForScreenWrite.C24721) animationHandler).onAnimationEnd();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
            StringBuilder sb2 = new StringBuilder("onAnimationStart : View=");
            View view = ViewAnimationController.this.f14847a;
            sb2.append(DeviceUtils.m6344v(view.getContext(), view.getId()));
            Log.m6501a("ScrollCaptureUiAnimation", sb2.toString());
            Iterator<Animation> it = ((AnimationSet) animation).getAnimations().iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof FadeInAnimation) && view.getVisibility() != 8) {
                    Log.m6501a("ScrollCaptureUiAnimation", "onAnimationStart : Set to visible");
                    view.setVisibility(0);
                }
            }
        }
    };

    public ViewAnimationController(View view) {
        this.f14847a = view;
    }
}
