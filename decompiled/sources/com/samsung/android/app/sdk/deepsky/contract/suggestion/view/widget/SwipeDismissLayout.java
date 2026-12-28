package com.samsung.android.app.sdk.deepsky.contract.suggestion.view.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.samsung.android.app.sdk.deepsky.contract.search.Contract;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 K2\u00020\u0001:\u0004HIJKB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010 J\u0010\u0010.\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\"J\u0010\u0010/\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010$J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u0013H\u0016J\u0010\u00102\u001a\u00020\u00132\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u0007H\u0016J\u0018\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020\u000eH\u0002J\u0010\u0010:\u001a\u00020\u00132\u0006\u00103\u001a\u000204H\u0016J\u0010\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020\u000eH\u0002J\b\u0010=\u001a\u00020,H\u0002J\b\u0010>\u001a\u00020,H\u0002J\b\u0010?\u001a\u00020,H\u0002J\u0010\u0010@\u001a\u00020,2\u0006\u00103\u001a\u000204H\u0002J\u0010\u0010A\u001a\u00020,2\u0006\u00103\u001a\u000204H\u0002J0\u0010B\u001a\u00020\u00132\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00132\u0006\u00108\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u000eH\u0004R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006L"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mSlop", "mMinFlingVelocity", "mGestureThresholdPx", "", "mActiveTouchId", "mDownX", "mDownY", "isSwipeable", "", "()Z", "setSwipeable", "(Z)V", "mSwiping", "mCanStartSwipe", "mDismissed", "mDiscardIntercept", "mVelocityTracker", "Landroid/view/VelocityTracker;", "mTranslationX", "mDisallowIntercept", "mOnPreSwipeListener", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnPreSwipeListener;", "mDismissedListener", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnDismissedListener;", "mProgressListener", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnSwipeProgressChangedListener;", "mLastX", "dismissMinDragWidthRatio", "getDismissMinDragWidthRatio", "()F", "setDismissMinDragWidthRatio", "(F)V", "setOnPreSwipeListener", "", "listener", "setOnDismissedListener", "setOnSwipeProgressChangedListener", "requestDisallowInterceptTouchEvent", "disallowIntercept", "onInterceptTouchEvent", "ev", "Landroid/view/MotionEvent;", "canScrollHorizontally", "direction", "isPotentialSwipe", "dx", "dy", "onTouchEvent", "setProgress", "deltaX", "dismiss", Contract.COMMAND_ID_CANCEL, "resetMembers", "updateSwiping", "updateDismiss", "canScroll", "v", "Landroid/view/View;", "checkV", "x", "y", "OnPreSwipeListener", "OnDismissedListener", "OnSwipeProgressChangedListener", "Companion", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public class SwipeDismissLayout extends FrameLayout {
    public static final float DEFAULT_DISMISS_DRAG_WIDTH_RATIO = 0.33f;
    private static final float EDGE_SWIPE_THRESHOLD = 0.1f;
    private static final String TAG = "SSS:SwipeDismissLayout";
    private float dismissMinDragWidthRatio;
    private boolean isSwipeable;
    private int mActiveTouchId;
    private boolean mCanStartSwipe;
    private boolean mDisallowIntercept;
    private boolean mDiscardIntercept;
    private boolean mDismissed;
    private OnDismissedListener mDismissedListener;
    private float mDownX;
    private float mDownY;
    private final float mGestureThresholdPx;
    private float mLastX;
    private final int mMinFlingVelocity;
    private OnPreSwipeListener mOnPreSwipeListener;
    private OnSwipeProgressChangedListener mProgressListener;
    private final int mSlop;
    private boolean mSwiping;
    private float mTranslationX;
    private VelocityTracker mVelocityTracker;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnDismissedListener;", "", "onDismissed", "", "layout", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout;", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnDismissedListener {
        void onDismissed(SwipeDismissLayout layout);
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnPreSwipeListener;", "", "onPreSwipe", "", "swipeDismissLayout", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout;", "xDown", "", "yDown", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnPreSwipeListener {
        boolean onPreSwipe(SwipeDismissLayout swipeDismissLayout, float xDown, float yDown);
    }

    @Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\nÀ\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout$OnSwipeProgressChangedListener;", "", "onSwipeProgressChanged", "", "layout", "Lcom/samsung/android/app/sdk/deepsky/contract/suggestion/view/widget/SwipeDismissLayout;", "progress", "", ExtensionConst.VALUE_SCS_OP_TRANSLATE, "onSwipeCanceled", "deepsky-sdk-smartsuggestion-9.5.1_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public interface OnSwipeProgressChangedListener {
        void onSwipeCanceled(SwipeDismissLayout layout);

        void onSwipeProgressChanged(SwipeDismissLayout layout, float progress, float translate);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeDismissLayout(Context context) {
        this(context, null, 0, 0, 14, null);
        AbstractC6405j.m14278f(context, "context");
    }

    private final void cancel() {
        OnSwipeProgressChangedListener onSwipeProgressChangedListener = this.mProgressListener;
        if (onSwipeProgressChangedListener != null) {
            AbstractC6405j.m14275c(onSwipeProgressChangedListener);
            onSwipeProgressChangedListener.onSwipeCanceled(this);
        }
    }

    private final void dismiss() {
        OnDismissedListener onDismissedListener = this.mDismissedListener;
        if (onDismissedListener != null) {
            AbstractC6405j.m14275c(onDismissedListener);
            onDismissedListener.onDismissed(this);
        }
    }

    private final boolean isPotentialSwipe(float dx, float dy2) {
        float f11 = (dy2 * dy2) + (dx * dx);
        int i11 = this.mSlop;
        return f11 > ((float) (i11 * i11));
    }

    private final void resetMembers() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            AbstractC6405j.m14275c(velocityTracker);
            velocityTracker.recycle();
        }
        this.mVelocityTracker = null;
        this.mTranslationX = 0.0f;
        this.mDownX = 0.0f;
        this.mDownY = 0.0f;
        this.mSwiping = false;
        this.mDismissed = false;
        this.mDiscardIntercept = false;
        this.mCanStartSwipe = true;
        this.mDisallowIntercept = false;
    }

    private final void setProgress(float deltaX) {
        this.mTranslationX = deltaX;
        OnSwipeProgressChangedListener onSwipeProgressChangedListener = this.mProgressListener;
        if (onSwipeProgressChangedListener == null || deltaX < 0.0f) {
            return;
        }
        AbstractC6405j.m14275c(onSwipeProgressChangedListener);
        onSwipeProgressChangedListener.onSwipeProgressChanged(this, deltaX / getWidth(), deltaX);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0043  */
    private final void updateDismiss(MotionEvent ev2) {
        float rawX = ev2.getRawX() - this.mDownX;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        AbstractC6405j.m14275c(velocityTracker);
        velocityTracker.addMovement(ev2);
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        AbstractC6405j.m14275c(velocityTracker2);
        velocityTracker2.computeCurrentVelocity(1000);
        if (!this.mDismissed) {
            if (rawX <= getWidth() * this.dismissMinDragWidthRatio || ev2.getRawX() < this.mLastX) {
                VelocityTracker velocityTracker3 = this.mVelocityTracker;
                AbstractC6405j.m14275c(velocityTracker3);
                if (velocityTracker3.getXVelocity() >= this.mMinFlingVelocity) {
                    this.mDismissed = true;
                }
            } else {
                this.mDismissed = true;
            }
        }
        if (this.mDismissed && this.mSwiping) {
            VelocityTracker velocityTracker4 = this.mVelocityTracker;
            AbstractC6405j.m14275c(velocityTracker4);
            if (velocityTracker4.getXVelocity() < (-this.mMinFlingVelocity)) {
                this.mDismissed = false;
            }
        }
    }

    private final void updateSwiping(MotionEvent ev2) {
        if (this.mSwiping) {
            return;
        }
        float rawX = ev2.getRawX() - this.mDownX;
        float rawY = ev2.getRawY() - this.mDownY;
        if (isPotentialSwipe(rawX, rawY)) {
            boolean z9 = this.mCanStartSwipe && Math.abs(rawY) < Math.abs(rawX) && rawX > 0.0f;
            this.mSwiping = z9;
            this.mCanStartSwipe = z9;
        }
    }

    public final boolean canScroll(View v5, boolean checkV, float dx, float x2, float y6) {
        AbstractC6405j.m14278f(v5, "v");
        if (v5 instanceof ViewGroup) {
            int scrollX = v5.getScrollX();
            int scrollY = v5.getScrollY();
            ViewGroup viewGroup = (ViewGroup) v5;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                float f11 = x2 + scrollX;
                if (f11 >= childAt.getLeft() && f11 < childAt.getRight()) {
                    float f12 = y6 + scrollY;
                    if (f12 >= childAt.getTop() && f12 < childAt.getBottom() && canScroll(childAt, true, dx, f11 - childAt.getLeft(), f12 - childAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        return checkV && v5.canScrollHorizontally((int) (-dx));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        return direction < 0 && this.isSwipeable && getVisibility() == 0;
    }

    public final float getDismissMinDragWidthRatio() {
        return this.dismissMinDragWidthRatio;
    }

    /* JADX INFO: renamed from: isSwipeable, reason: from getter */
    public final boolean getIsSwipeable() {
        return this.isSwipeable;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        SwipeDismissLayout swipeDismissLayout;
        AbstractC6405j.m14278f(ev2, "ev");
        if (!this.isSwipeable) {
            return super.onInterceptTouchEvent(ev2);
        }
        ev2.offsetLocation(this.mTranslationX, 0.0f);
        int actionMasked = ev2.getActionMasked();
        if (actionMasked == 0) {
            swipeDismissLayout = this;
            swipeDismissLayout.resetMembers();
            swipeDismissLayout.mDownX = ev2.getRawX();
            swipeDismissLayout.mDownY = ev2.getRawY();
            swipeDismissLayout.mActiveTouchId = ev2.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            swipeDismissLayout.mVelocityTracker = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(ev2);
            }
        } else if (actionMasked == 1) {
            swipeDismissLayout = this;
            swipeDismissLayout.resetMembers();
        } else {
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                    swipeDismissLayout = this;
                    swipeDismissLayout.resetMembers();
                } else if (actionMasked == 5) {
                    this.mActiveTouchId = ev2.getPointerId(ev2.getActionIndex());
                } else if (actionMasked == 6) {
                    int actionIndex = ev2.getActionIndex();
                    if (ev2.getPointerId(actionIndex) == this.mActiveTouchId) {
                        this.mActiveTouchId = ev2.getPointerId(actionIndex == 0 ? 1 : 0);
                    }
                }
            } else if (this.mVelocityTracker != null && !this.mDiscardIntercept) {
                int iFindPointerIndex = ev2.findPointerIndex(this.mActiveTouchId);
                if (iFindPointerIndex == -1) {
                    Log.e(TAG, "Invalid pointer index: ignoring.");
                    this.mDiscardIntercept = true;
                } else {
                    float rawX = ev2.getRawX() - this.mDownX;
                    float x2 = ev2.getX(iFindPointerIndex);
                    float y6 = ev2.getY(iFindPointerIndex);
                    if (rawX != 0.0f && this.mDownX >= this.mGestureThresholdPx) {
                        swipeDismissLayout = this;
                        if (swipeDismissLayout.canScroll(this, false, rawX, x2, y6)) {
                            swipeDismissLayout.mDiscardIntercept = true;
                        }
                    } else {
                        swipeDismissLayout = this;
                    }
                    swipeDismissLayout.updateSwiping(ev2);
                }
            }
            swipeDismissLayout = this;
        }
        OnPreSwipeListener onPreSwipeListener = swipeDismissLayout.mOnPreSwipeListener;
        return ((onPreSwipeListener == null && !swipeDismissLayout.mDisallowIntercept) || (onPreSwipeListener != null && onPreSwipeListener.onPreSwipe(swipeDismissLayout, swipeDismissLayout.mDownX, swipeDismissLayout.mDownY))) && !swipeDismissLayout.mDiscardIntercept && swipeDismissLayout.mSwiping;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        AbstractC6405j.m14278f(ev2, "ev");
        if (this.isSwipeable && this.mVelocityTracker != null) {
            OnPreSwipeListener onPreSwipeListener = this.mOnPreSwipeListener;
            if (onPreSwipeListener != null) {
                AbstractC6405j.m14275c(onPreSwipeListener);
                if (!onPreSwipeListener.onPreSwipe(this, this.mDownX, this.mDownY)) {
                    return super.onTouchEvent(ev2);
                }
            }
            ev2.offsetLocation(this.mTranslationX, 0.0f);
            int actionMasked = ev2.getActionMasked();
            if (actionMasked == 1) {
                updateDismiss(ev2);
                if (this.mDismissed) {
                    dismiss();
                } else if (this.mSwiping) {
                    cancel();
                }
                resetMembers();
            } else if (actionMasked == 2) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                AbstractC6405j.m14275c(velocityTracker);
                velocityTracker.addMovement(ev2);
                this.mLastX = ev2.getRawX();
                updateSwiping(ev2);
                if (this.mSwiping) {
                    setProgress(ev2.getRawX() - this.mDownX);
                }
            } else if (actionMasked == 3) {
                cancel();
                resetMembers();
            }
            return true;
        }
        return super.onTouchEvent(ev2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        this.mDisallowIntercept = disallowIntercept;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(disallowIntercept);
        }
    }

    public final void setDismissMinDragWidthRatio(float f11) {
        this.dismissMinDragWidthRatio = f11;
    }

    public final void setOnDismissedListener(OnDismissedListener listener) {
        this.mDismissedListener = listener;
    }

    public final void setOnPreSwipeListener(OnPreSwipeListener listener) {
        this.mOnPreSwipeListener = listener;
    }

    public final void setOnSwipeProgressChangedListener(OnSwipeProgressChangedListener listener) {
        this.mProgressListener = listener;
    }

    public final void setSwipeable(boolean z9) {
        this.isSwipeable = z9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeDismissLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwipeDismissLayout(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0, 8, null);
        AbstractC6405j.m14278f(context, "context");
    }

    public /* synthetic */ SwipeDismissLayout(Context context, AttributeSet attributeSet, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? null : attributeSet, (i13 & 4) != 0 ? 0 : i11, (i13 & 8) != 0 ? 0 : i12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeDismissLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        AbstractC6405j.m14278f(context, "context");
        this.mCanStartSwipe = true;
        this.dismissMinDragWidthRatio = 0.33f;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mGestureThresholdPx = Resources.getSystem().getDisplayMetrics().widthPixels * 0.1f;
        this.isSwipeable = true;
    }
}
