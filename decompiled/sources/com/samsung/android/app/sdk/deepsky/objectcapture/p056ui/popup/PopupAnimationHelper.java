package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.popup;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 =2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\u001dH\u0002J \u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%H\u0002J\u0006\u0010&\u001a\u00020\u0015J\u0006\u0010'\u001a\u00020\u0015J\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020*J\u0006\u0010+\u001a\u00020\u0015JF\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020*JF\u00108\u001a\u00020\u00152\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020*J\b\u00109\u001a\u00020\u0013H\u0002J\u000e\u0010:\u001a\u00020\u00152\u0006\u0010;\u001a\u00020\u0013J\b\u0010<\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/PopupAnimationHelper;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mLogAccelerateInterpolator", "Landroid/view/animation/Interpolator;", "mFastOutSlowInInterpolator", "mLinearOutSlowInInterpolator", "mFastOutLinearInInterpolator", "mShowAnimation", "Landroid/animation/AnimatorSet;", "mDismissAnimation", "mHideAnimation", "mOpenOverflowAnimation", "Landroid/view/animation/AnimationSet;", "mCloseOverflowAnimation", "mTransitionDurationScale", "", "initAnimation", "", "overflowListener", "Landroid/view/animation/Animation$AnimationListener;", "contentContainer", "Landroid/view/ViewGroup;", "popupWindow", "Landroid/widget/PopupWindow;", "parentRoot", "Landroid/view/View;", "anchorDetachedListener", "Landroid/view/View$OnAttachStateChangeListener;", "createEnterAnimation", "view", "createExitAnimation", "startDelay", "listener", "Landroid/animation/Animator$AnimatorListener;", "runDismissAnimation", "runShowAnimation", "runHideAnimation", "isOverflowAnimating", "", "cancelAnimation", "openOverflowAnimation", "mMainPanelSize", "Landroid/util/Size;", "mOverflowPanelSize", "mContentContainer", "mIsClosedOpposites", "mMainPanel", "mOverflowPanel", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/popup/OverflowPanel;", "mOverflowButton", "Landroid/widget/ImageButton;", "mOpenOverflowUpwards", "closeOverflowAnimation", "getAdjustedDuration", "setTransitionDurationScale", "value", "isInRTLMode", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PopupAnimationHelper {
    public static final long DISMISS_START_DELAY = 150;
    public static final long ENTER_DURATION = 150;
    public static final long EXIT_DURATION = 100;
    private static final int TRANSITION_DEFAULT_DURATION = 250;
    private final Context context;
    private AnimationSet mCloseOverflowAnimation;
    private AnimatorSet mDismissAnimation;
    public Interpolator mFastOutLinearInInterpolator;
    private Interpolator mFastOutSlowInInterpolator;
    private AnimatorSet mHideAnimation;
    public Interpolator mLinearOutSlowInInterpolator;
    private Interpolator mLogAccelerateInterpolator;
    private AnimationSet mOpenOverflowAnimation;
    private AnimatorSet mShowAnimation;
    private int mTransitionDurationScale;

    public PopupAnimationHelper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.context = context;
    }

    private final AnimatorSet createEnterAnimation(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(150L));
        return animatorSet;
    }

    private final AnimatorSet createExitAnimation(View view, int startDelay, Animator.AnimatorListener listener) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f).setDuration(100L));
        animatorSet.setStartDelay(startDelay);
        animatorSet.addListener(listener);
        return animatorSet;
    }

    private final int getAdjustedDuration() {
        int i11 = this.mTransitionDurationScale;
        if (i11 < 150) {
            return 200;
        }
        return i11 > 300 ? 300 : 250;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInRTLMode() {
        return this.context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public final void cancelAnimation() {
        AnimatorSet animatorSet = this.mHideAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.mDismissAnimation;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
    }

    public final void closeOverflowAnimation(final Size mMainPanelSize, final Size mOverflowPanelSize, final View mContentContainer, final boolean mIsClosedOpposites, final View mMainPanel, final OverflowPanel mOverflowPanel, final ImageButton mOverflowButton, final boolean mOpenOverflowUpwards) {
        AbstractC6405j.m14278f(mMainPanelSize, "mMainPanelSize");
        AbstractC6405j.m14278f(mOverflowPanelSize, "mOverflowPanelSize");
        AbstractC6405j.m14278f(mContentContainer, "mContentContainer");
        AbstractC6405j.m14278f(mMainPanel, "mMainPanel");
        AbstractC6405j.m14278f(mOverflowPanel, "mOverflowPanel");
        AbstractC6405j.m14278f(mOverflowButton, "mOverflowButton");
        final int width = mMainPanelSize.getWidth();
        final int width2 = mContentContainer.getWidth();
        final float x2 = mContentContainer.getX();
        final float width3 = x2 + mContentContainer.getWidth();
        Animation animation = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$closeOverflowAnimation$widthAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                int i11 = width;
                int i12 = width2;
                ViewUtils.setWidth(mContentContainer, i12 + ((int) (interpolatedTime * (i11 - i12))));
                float width4 = width3 - mContentContainer.getWidth();
                if (this.isInRTLMode() != mIsClosedOpposites) {
                    width4 = x2;
                }
                mContentContainer.setX(width4);
                if (this.isInRTLMode()) {
                    mMainPanel.setX(0.0f);
                    mOverflowPanel.setX(0.0f);
                } else {
                    mMainPanel.setX(mContentContainer.getWidth() - width);
                    mOverflowPanel.setX(mContentContainer.getWidth() - width2);
                }
            }
        };
        final int height = mMainPanelSize.getHeight();
        final int height2 = mContentContainer.getHeight();
        final float y6 = mContentContainer.getY() + mContentContainer.getHeight();
        Animation animation2 = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$closeOverflowAnimation$heightAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                int i11 = height;
                int i12 = height2;
                ViewUtils.setHeight(mContentContainer, i12 + ((int) (interpolatedTime * (i11 - i12))));
                if (mOpenOverflowUpwards) {
                    View view = mContentContainer;
                    view.setY(y6 - view.getHeight());
                    mMainPanel.setY(mContentContainer.getHeight() - mMainPanelSize.getHeight());
                    mOverflowButton.setY(mContentContainer.getHeight() - mOverflowButton.getHeight());
                    mOverflowPanel.setY(mContentContainer.getHeight() - mOverflowPanelSize.getHeight());
                }
            }
        };
        final float x5 = mOverflowButton.getX();
        final float width4 = isInRTLMode() ? (x5 - width2) + mOverflowButton.getWidth() : (width2 + x5) - mOverflowButton.getWidth();
        Animation animation3 = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$closeOverflowAnimation$overflowButtonAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                float f11 = x5;
                mOverflowButton.setX(AbstractC2834b.m8484a(width4, f11, interpolatedTime, f11) + (this.isInRTLMode() ? 0 : mContentContainer.getWidth() - width2));
            }
        };
        animation.setInterpolator(this.mFastOutSlowInInterpolator);
        animation.setDuration(getAdjustedDuration());
        animation2.setInterpolator(this.mLogAccelerateInterpolator);
        animation2.setDuration(getAdjustedDuration());
        animation3.setInterpolator(this.mFastOutSlowInInterpolator);
        animation3.setDuration(getAdjustedDuration());
        AnimationSet animationSet = this.mCloseOverflowAnimation;
        if (animationSet != null) {
            animationSet.getAnimations().clear();
            animationSet.addAnimation(animation);
            animationSet.addAnimation(animation2);
            animationSet.addAnimation(animation3);
        }
        mContentContainer.startAnimation(this.mCloseOverflowAnimation);
        mMainPanel.animate().alpha(1.0f).withLayer().setInterpolator(this.mFastOutLinearInInterpolator).setDuration(100L).start();
        mOverflowPanel.animate().alpha(0.0f).withLayer().setInterpolator(this.mLinearOutSlowInInterpolator).setDuration(150L).start();
    }

    public final void initAnimation(Animation.AnimationListener overflowListener, final ViewGroup contentContainer, final PopupWindow popupWindow, final View parentRoot, final View.OnAttachStateChangeListener anchorDetachedListener) {
        AbstractC6405j.m14278f(overflowListener, "overflowListener");
        AbstractC6405j.m14278f(contentContainer, "contentContainer");
        AbstractC6405j.m14278f(popupWindow, "popupWindow");
        AbstractC6405j.m14278f(anchorDetachedListener, "anchorDetachedListener");
        this.mLogAccelerateInterpolator = new LogAccelerateInterpolator();
        this.mFastOutSlowInInterpolator = AnimationUtils.loadInterpolator(this.context, R.interpolator.fast_out_slow_in);
        this.mLinearOutSlowInInterpolator = AnimationUtils.loadInterpolator(this.context, R.interpolator.linear_out_slow_in);
        this.mFastOutLinearInInterpolator = AnimationUtils.loadInterpolator(this.context, R.interpolator.fast_out_linear_in);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setAnimationListener(overflowListener);
        this.mOpenOverflowAnimation = animationSet;
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setAnimationListener(overflowListener);
        this.mCloseOverflowAnimation = animationSet2;
        this.mShowAnimation = createEnterAnimation(contentContainer);
        this.mDismissAnimation = createExitAnimation(contentContainer, 150, new AnimatorListenerAdapter() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper.initAnimation.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                popupWindow.dismiss();
                contentContainer.removeAllViews();
                View view = parentRoot;
                if (view != null) {
                    view.removeOnAttachStateChangeListener(anchorDetachedListener);
                }
            }
        });
        this.mHideAnimation = createExitAnimation(contentContainer, 0, new AnimatorListenerAdapter() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper.initAnimation.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                popupWindow.dismiss();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    public final boolean isOverflowAnimating() {
        boolean z9;
        boolean z11;
        AnimationSet animationSet = this.mOpenOverflowAnimation;
        if (animationSet != null ? animationSet.hasStarted() : false) {
            AnimationSet animationSet2 = this.mOpenOverflowAnimation;
            AbstractC6405j.m14275c(animationSet2);
            if (animationSet2.hasEnded()) {
                z9 = false;
            } else {
                z9 = true;
            }
        } else {
            z9 = false;
        }
        AnimationSet animationSet3 = this.mCloseOverflowAnimation;
        if (animationSet3 != null ? animationSet3.hasStarted() : false) {
            AnimationSet animationSet4 = this.mCloseOverflowAnimation;
            AbstractC6405j.m14275c(animationSet4);
            if (animationSet4.hasEnded()) {
                z11 = false;
            } else {
                z11 = true;
            }
        } else {
            z11 = false;
        }
        return z9 || z11;
    }

    public final void openOverflowAnimation(final Size mMainPanelSize, final Size mOverflowPanelSize, final View mContentContainer, final boolean mIsClosedOpposites, final View mMainPanel, final OverflowPanel mOverflowPanel, final ImageButton mOverflowButton, final boolean mOpenOverflowUpwards) {
        AbstractC6405j.m14278f(mMainPanelSize, "mMainPanelSize");
        AbstractC6405j.m14278f(mOverflowPanelSize, "mOverflowPanelSize");
        AbstractC6405j.m14278f(mContentContainer, "mContentContainer");
        AbstractC6405j.m14278f(mMainPanel, "mMainPanel");
        AbstractC6405j.m14278f(mOverflowPanel, "mOverflowPanel");
        AbstractC6405j.m14278f(mOverflowButton, "mOverflowButton");
        final int width = mOverflowPanelSize.getWidth();
        final int height = mOverflowPanelSize.getHeight();
        final int width2 = mContentContainer.getWidth();
        final int height2 = mContentContainer.getHeight();
        final float y6 = mContentContainer.getY();
        final float x2 = mContentContainer.getX();
        final float width3 = x2 + mContentContainer.getWidth();
        Animation animation = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$openOverflowAnimation$widthAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                int i11 = width;
                int i12 = width2;
                ViewUtils.setWidth(mContentContainer, i12 + ((int) (interpolatedTime * (i11 - i12))));
                mContentContainer.setX(this.isInRTLMode() != mIsClosedOpposites ? x2 : width3 - mContentContainer.getWidth());
                if (this.isInRTLMode()) {
                    mMainPanel.setX(0.0f);
                    mOverflowPanel.setX(0.0f);
                } else {
                    mMainPanel.setX(mContentContainer.getWidth() - width2);
                    mOverflowPanel.setX(mContentContainer.getWidth() - width);
                }
            }
        };
        Animation animation2 = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$openOverflowAnimation$heightAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                int i11 = height;
                int i12 = height2;
                ViewUtils.setHeight(mContentContainer, i12 + ((int) (interpolatedTime * (i11 - i12))));
                if (mOpenOverflowUpwards) {
                    View view = mContentContainer;
                    view.setY(y6 - (view.getHeight() - height2));
                    mMainPanel.setY(mContentContainer.getHeight() - mMainPanelSize.getHeight());
                    mOverflowButton.setY(mContentContainer.getHeight() - mOverflowButton.getHeight());
                    mOverflowPanel.setY(mContentContainer.getHeight() - mOverflowPanelSize.getHeight());
                }
            }
        };
        final float x5 = mOverflowButton.getX();
        final float width4 = isInRTLMode() ? (width + x5) - mOverflowButton.getWidth() : (x5 - width) + mOverflowButton.getWidth();
        Animation animation3 = new Animation() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.popup.PopupAnimationHelper$openOverflowAnimation$overflowButtonAnimation$1
            @Override // android.view.animation.Animation
            public void applyTransformation(float interpolatedTime, Transformation t5) {
                AbstractC6405j.m14278f(t5, "t");
                float f11 = x5;
                mOverflowButton.setX(AbstractC2834b.m8484a(width4, f11, interpolatedTime, f11) + (this.isInRTLMode() ? 0 : mContentContainer.getWidth() - width2));
            }
        };
        animation.setInterpolator(this.mLogAccelerateInterpolator);
        animation.setDuration(getAdjustedDuration());
        animation2.setInterpolator(this.mFastOutSlowInInterpolator);
        animation2.setDuration(getAdjustedDuration());
        animation3.setInterpolator(this.mFastOutSlowInInterpolator);
        animation3.setDuration(getAdjustedDuration());
        AnimationSet animationSet = this.mOpenOverflowAnimation;
        if (animationSet != null) {
            animationSet.getAnimations().clear();
            animationSet.addAnimation(animation);
            animationSet.addAnimation(animation2);
            animationSet.addAnimation(animation3);
        }
        mContentContainer.startAnimation(this.mOpenOverflowAnimation);
        mMainPanel.animate().alpha(0.0f).withLayer().setInterpolator(this.mLinearOutSlowInInterpolator).setDuration(250L).start();
        mOverflowPanel.setAlpha(1.0f);
    }

    public final void runDismissAnimation() {
        AnimatorSet animatorSet = this.mHideAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.mDismissAnimation;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void runHideAnimation() {
        AnimatorSet animatorSet = this.mHideAnimation;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public final void runShowAnimation() {
        AnimatorSet animatorSet = this.mDismissAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.mHideAnimation;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.mShowAnimation;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final void setTransitionDurationScale(int value) {
        this.mTransitionDurationScale = value;
    }
}
