package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.view.animation.Animation;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, m14256d2 = {"com/samsung/android/app/sdk/deepsky/objectcapture/ui/ObjectCapturePopup$createOverflowAnimationListener$listener$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationStart", "", "animation", "Landroid/view/animation/Animation;", "onAnimationEnd", "onAnimationRepeat", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ObjectCapturePopup$createOverflowAnimationListener$listener$1 implements Animation.AnimationListener {
    final /* synthetic */ ObjectCapturePopup this$0;

    public ObjectCapturePopup$createOverflowAnimationListener$listener$1(ObjectCapturePopup objectCapturePopup) {
        this.this$0 = objectCapturePopup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAnimationEnd$lambda$0(ObjectCapturePopup objectCapturePopup) {
        objectCapturePopup.setPanelsStatesAtRestingPosition();
        objectCapturePopup.setContentAreaAsTouchableSurface();
        objectCapturePopup.notifyToolbarPositionChanged();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
        this.this$0.contentContainer.post(new RunnableC2156d(this.this$0, 1));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        AbstractC6405j.m14278f(animation, "animation");
        this.this$0.overflowButton.setEnabled(false);
        this.this$0.mainPanel.setVisibility(0);
        this.this$0.overflowPanel.setVisibility(0);
    }
}
