package androidx.core.widget;

import a10.C0009b;
import af.C0254l;
import af.RunnableC0253k;
import android.R;
import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.os.Parcelable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollFeedbackProvider;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p012ab.C0193e;
import p012ab.RunnableC0209u;
import p044c4.AbstractC1533d;
import p044c4.AbstractC1545p;
import p044c4.C1538i;
import p044c4.C1540k;
import p044c4.C1543n;
import p044c4.C1544o;
import p044c4.InterfaceC1534e;
import p044c4.InterfaceC1535f;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p083d4.AbstractC3906r;
import p083d4.C3864c;
import p083d4.C3882i;
import p083d4.C3891l;
import p083d4.C3900o;
import p083d4.InterfaceC3879h;
import p083d4.InterfaceC3885j;
import p083d4.InterfaceC3888k;
import p125eo.AbstractC4283f;
import p163g0.C4946c;
import p315n4.C7476g;
import p359ow.C8056e;
import p403qr.C8642l;
import p468u3.AbstractC10017a;
import p474u9.AbstractC10236q6;
import p545x9.AbstractC11771j9;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11818n8;
import p546xa.C12004u;
import p578y9.AbstractC12451ib;
import p578y9.AbstractC12521ma;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12540nb;
import za.C13071b;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements InterfaceC3888k, InterfaceC3879h, InterfaceC0322j0 {
    static final int ANIMATED_SCROLL_GAP = 250;
    private static final int DEFAULT_SMOOTH_SCROLL_DURATION = 250;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    private static final int GoToTopScrollingDuration = 700;
    private static final int HOVERSCROLL_DELAY = 7;
    private static final int HOVERSCROLL_DOWN = 2;
    private static final int HOVERSCROLL_HEIGHT_BOTTOM_DP = 25;
    private static final int HOVERSCROLL_HEIGHT_TOP_DP = 25;
    private static final float HOVERSCROLL_SPEED = 10.0f;
    private static final int HOVERSCROLL_UP = 1;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    private static final String KEY_DEBUG_AVAIL_RECT = "sesl.debug.recyclerview.avail_rect";
    static final float MAX_SCROLL_FACTOR = 0.5f;
    private static final int MIN_PIXEL_PER_SECOND = 1;
    private static final int MOTION_EVENT_ACTION_PEN_DOWN = 211;
    private static final int MOTION_EVENT_ACTION_PEN_MOVE = 213;
    private static final int MOTION_EVENT_ACTION_PEN_UP = 212;
    private static final int MSG_HOVERSCROLL_MOVE = 1;
    private static final String NAVIGATION_MODE = "navigation_mode";
    private static final int NAV_BAR_MODE_3BUTTON = 0;
    private static final int NAV_BAR_MODE_GESTURAL = 2;
    private static final int ON_ABSORB_VELOCITY = 10000;
    private static final float SCROLL_FRICTION = 0.015f;
    private static final int SESL_UNSET_GO_TO_TOP_PADDING = -1;
    private static final String TAG = "NestedScrollView";
    public final Interpolator SINE_IN_OUT_70;
    private int mActivePointerId;
    private Rect mAvailableBounds;
    private final Runnable mCheckGoToTopAndAutoScrollCondition;
    private final C3882i mChildHelper;
    private View mChildToScrollTo;
    private Context mContext;
    private boolean mDebugDrawAvailRect;
    C3864c mDifferentialMotionFlingController;
    final C0323k mDifferentialMotionFlingTarget;
    private boolean mDrawHorizontalPadding;
    public EdgeEffect mEdgeGlowBottom;
    public EdgeEffect mEdgeGlowTop;
    private final InterfaceC1535f mFadingEdgeHelper;
    private boolean mFillViewport;
    private boolean mGoToTopBlurEnabled;
    private int mGoToTopBottomPadding;
    private C0335v mGoToTopConfig;
    private C0320i0 mGoToTopController;
    private int mGoToTopDefaultBottomPaddingResId;
    private final InterfaceC0308c0 mGoToTopHost;
    private boolean mGoToTopSuppressed;
    private boolean mHasGoToTopBlurEnabled;
    private boolean mHasNestedScrollRange;
    private boolean mHoverAreaEnter;
    private int mHoverBottomAreaHeight;
    private int mHoverDefaultBottomAreaHeight;
    private int mHoverDefaultTopAreaHeight;
    private HandlerC0325l mHoverHandler;
    private long mHoverRecognitionCurrentTime;
    private long mHoverRecognitionDurationTime;
    private long mHoverRecognitionStartTime;
    private int mHoverScrollDirection;
    private boolean mHoverScrollEnabled;
    private int mHoverScrollSpeed;
    private long mHoverScrollStartTime;
    private boolean mHoverScrollStateChanged;
    private long mHoverScrollTimeInterval;
    private int mHoverTopAreaHeight;
    private int mInitialTopOffsetOfScreen;
    private boolean mIsBeingDragged;
    private boolean mIsBottomHoverScrollWithAppBarEnabled;
    private boolean mIsFastScrolling;
    private boolean mIsHoverOverscrolled;
    private boolean mIsLaidOut;
    private boolean mIsLayoutDirty;
    private boolean mIsSupportHoverScroll;
    private int mLastMotionY;
    private long mLastScroll;
    private int mLastScrollerY;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private int mNaviBarTop;
    private boolean mNeedsHoverScroll;
    private int mNestedScrollRange;
    private int mNestedYOffset;
    private InterfaceC0328o mOnFastScrollListener;
    private InterfaceC0329p mOnGoToTopClickListener;
    View.OnLayoutChangeListener mOnLayoutChangeListener;
    private InterfaceC0326m mOnScrollChangeListener;
    private List<InterfaceC0326m> mOnScrollChangeListeners;
    private final C3891l mParentHelper;
    private final float mPhysicalCoeff;
    private final Paint mRectPaint;
    private int mRemainNestedScrollRange;
    private C0327n mSavedState;
    private int mScrollBarBottomOffset;
    private int mScrollBarTopOffset;
    private final int[] mScrollConsumed;
    C3900o mScrollFeedbackProvider;
    private final InterfaceC1534e mScrollInfoProvider;
    private final int[] mScrollOffset;
    private int mScrollbarBottomPadding;
    private int mScrollbarTopPadding;
    private OverScroller mScroller;
    private boolean mSeslDispatchingScrollbarMove;
    private int mSeslNestedScrollbarDragConnections;
    private boolean mSeslNestedScrollbarDragging;
    private InterfaceC0322j0 mSeslNestedTouchTarget;
    private int mSeslScrollbarDispatchedY;
    private float mSeslScrollbarLastY;
    private int mSeslScrollbarNestedOffsetY;
    private boolean mSeslScrollingByScrollbar;
    private boolean mSmoothScrollingEnabled;
    private final Rect mTempRect;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private float mVerticalScrollFactor;
    private final int[] mWindowOffsets;
    private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
    private static final C0321j ACCESSIBILITY_DELEGATE = new C0321j();
    private static final int[] SCROLLVIEW_STYLEABLE = {R.attr.fillViewport};
    private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();

    public NestedScrollView(Context context) {
        this(context, null);
    }

    private void abortAnimatedScroll() {
        this.mScroller.abortAnimation();
        stopNestedScroll(1);
    }

    private void adjustNestedScrollRange() {
        getLocationInWindow(this.mWindowOffsets);
        int i11 = this.mNestedScrollRange;
        int i12 = this.mInitialTopOffsetOfScreen;
        int i13 = this.mWindowOffsets[1];
        int i14 = i11 - (i12 - i13);
        this.mRemainNestedScrollRange = i14;
        if (i12 - i13 < 0) {
            this.mNestedScrollRange = i14;
            this.mInitialTopOffsetOfScreen = i13;
        }
    }

    private void adjustNestedScrollRangeBy(int i11) {
        if (this.mHasNestedScrollRange) {
            if (canScrollUp() && this.mRemainNestedScrollRange == 0) {
                return;
            }
            int i12 = this.mRemainNestedScrollRange - i11;
            this.mRemainNestedScrollRange = i12;
            if (i12 < 0) {
                this.mRemainNestedScrollRange = 0;
                return;
            }
            int i13 = this.mNestedScrollRange;
            if (i12 > i13) {
                this.mRemainNestedScrollRange = i13;
            }
        }
    }

    private void applyFadingEdge(boolean z9, Runnable runnable) {
        if (z9) {
            ((C1543n) this.mFadingEdgeHelper).f6281m = this;
        }
        if (runnable != null) {
            runnable.run();
        }
        invalidate();
    }

    private void applyGoToTopSettings(boolean z9) {
        int i11 = this.mGoToTopBottomPadding;
        if (i11 != -1) {
            this.mGoToTopController.m874o(i11);
        }
        C0320i0 c0320i0 = this.mGoToTopController;
        c0320i0.f1541h = this.mGoToTopSuppressed;
        if (this.mHasGoToTopBlurEnabled) {
            c0320i0.m873n(this.mGoToTopBlurEnabled, z9);
        }
    }

    private Rect calculateFadingEdgeBounds() {
        Rect rect = new Rect(getScrollX(), getScrollY(), (getRight() + getScrollX()) - getLeft(), (getBottom() + getScrollY()) - getTop());
        if (getClipToPadding()) {
            rect.left = getPaddingLeft() + rect.left;
            rect.right -= getPaddingRight();
            rect.top = getPaddingTop() + rect.top;
            rect.bottom -= getPaddingBottom();
        }
        if (isPaddingOffsetRequired()) {
            rect.top += getTopPaddingOffset();
            rect.bottom += getBottomPaddingOffset();
        }
        return rect;
    }

    private boolean canHoverScroll() {
        return this.mIsSupportHoverScroll && this.mHoverScrollEnabled;
    }

    private boolean canOverScroll() {
        int overScrollMode = getOverScrollMode();
        return overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0);
    }

    private boolean canScroll() {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canScrollDown() {
        return canScrollVertically(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canScrollUp() {
        return canScrollVertically(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkChildScrollableForGoToTopAndAutoScroll() {
        if (!this.mIsBottomHoverScrollWithAppBarEnabled && getChildCount() > 0 && (getChildAt(0) instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) getChildAt(0);
            if (getPaddingBottom() + getPaddingTop() + viewGroup.getHeight() < getHeight()) {
                Log.i(TAG, "GTT HSC not support : Small Height child");
                return false;
            }
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (childAt.getVisibility() != 8 && (childAt.canScrollVertically(1) || childAt.canScrollVertically(-1))) {
                    Log.i(TAG, "GTT HSC not support : Some child view can scroll index: " + i11 + " " + childAt);
                    return false;
                }
            }
        }
        return true;
    }

    private static int clamp(int i11, int i12, int i13) {
        if (i12 >= i13 || i11 < 0) {
            return 0;
        }
        return i12 + i11 > i13 ? i13 - i12 : i11;
    }

    private void dispatchClampedScrollbarScroll(float f11) {
        int iComputeVerticalScrollExtent;
        if (f11 != 0.0f) {
            if (!canScrollVertically(f11 < 0.0f ? -1 : 1) && (iComputeVerticalScrollExtent = computeVerticalScrollExtent()) > 0) {
                int iComputeVerticalScrollRange = ((int) (f11 * ((computeVerticalScrollRange() + getHeight()) / iComputeVerticalScrollExtent))) - this.mSeslScrollbarDispatchedY;
                if (f11 > 0.0f && iComputeVerticalScrollRange > 0) {
                    iComputeVerticalScrollRange -= dispatchScrollbarNestedPreScroll(iComputeVerticalScrollRange);
                }
                if ((f11 >= 0.0f || iComputeVerticalScrollRange >= 0) && (f11 <= 0.0f || iComputeVerticalScrollRange <= 0)) {
                    return;
                }
                dispatchScrollbarNestedScroll(0, iComputeVerticalScrollRange);
            }
        }
    }

    private int dispatchScrollbarNestedPreScroll(int i11) {
        int[] iArr = this.mScrollOffset;
        iArr[1] = 0;
        int[] iArr2 = this.mScrollConsumed;
        iArr2[1] = 0;
        dispatchNestedPreScroll(0, i11, iArr2, iArr, 0);
        this.mSeslScrollbarNestedOffsetY += this.mScrollOffset[1];
        return this.mScrollConsumed[1];
    }

    private void dispatchScrollbarNestedScroll(int i11, int i12) {
        int[] iArr = this.mScrollOffset;
        iArr[1] = 0;
        int[] iArr2 = this.mScrollConsumed;
        iArr2[1] = 0;
        dispatchNestedScroll(0, i11, 0, i12, iArr, 0, iArr2);
        this.mSeslScrollbarNestedOffsetY += this.mScrollOffset[1];
    }

    private boolean dispatchTouchEventInternal(MotionEvent motionEvent) {
        motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int childCount = getChildCount();
        int scrollRange = getScrollRange();
        if (this.mHoverHandler == null) {
            this.mHoverHandler = new HandlerC0325l(this);
        }
        if (this.mHoverDefaultTopAreaHeight <= 0 || this.mHoverDefaultBottomAreaHeight <= 0) {
            this.mHoverDefaultTopAreaHeight = (int) (TypedValue.applyDimension(1, 25.0f, this.mContext.getResources().getDisplayMetrics()) + 0.5f);
            this.mHoverDefaultBottomAreaHeight = (int) (TypedValue.applyDimension(1, 25.0f, this.mContext.getResources().getDisplayMetrics()) + 0.5f);
        }
        int height = childCount != 0 ? getHeight() : 0;
        boolean z9 = motionEvent.getToolType(0) == 2;
        int action = motionEvent.getAction();
        if (action == 1 || action == 3) {
            resetFastScrollState();
        }
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            Rect rect = c0320i0.f1544k;
            if (c0320i0.mo869j()) {
                int actionMasked = motionEvent.getActionMasked();
                int x2 = (int) (motionEvent.getX() + 0.5f);
                int y11 = (int) (motionEvent.getY() + 0.5f);
                if (actionMasked == 0) {
                    c0320i0.f1549p = false;
                    if (c0320i0.f1543j != null) {
                        EnumC0306b0 enumC0306b0 = c0320i0.f1545l;
                        EnumC0306b0 enumC0306b1 = EnumC0306b0.PRESSED;
                        if (enumC0306b0 != enumC0306b1 && rect.contains(x2, y11)) {
                            c0320i0.m861b(enumC0306b1);
                            c0320i0.f1542i.setHotspot(x2, y11);
                            c0320i0.f1542i.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled, R.attr.state_selected});
                            return true;
                        }
                    }
                } else if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            EnumC0306b0 enumC0306b2 = c0320i0.f1545l;
                            EnumC0306b0 enumC0306b3 = EnumC0306b0.NONE;
                            if (enumC0306b2 != enumC0306b3) {
                                c0320i0.f1542i.setState(StateSet.NOTHING);
                                c0320i0.m875p(enumC0306b3);
                            }
                        }
                    } else if (c0320i0.f1545l == EnumC0306b0.PRESSED) {
                        if (!rect.contains(x2, y11)) {
                            c0320i0.m875p(EnumC0306b0.SHOWN);
                            c0320i0.f1542i.setState(StateSet.NOTHING);
                            c0320i0.m863d(1);
                            return true;
                        }
                        return true;
                    }
                } else if (c0320i0.f1545l == EnumC0306b0.PRESSED) {
                    if (((NestedScrollView) ((C0009b) c0320i0.f1538e).f33b).canScrollUp()) {
                        C0254l c0254l = c0320i0.f1548o;
                        if (c0254l == null || !((NestedScrollView) c0254l.f754b).lambda$seslSetGoToTopEnabled$4()) {
                            C0009b c0009b = (C0009b) c0320i0.f1538e;
                            c0009b.getClass();
                            c0009b.m24I(new RunnableC0209u(3, c0009b));
                        }
                        return true;
                    }
                    c0320i0.m861b(EnumC0306b0.SHOWN);
                    c0320i0.m863d(1);
                    c0320i0.f1542i.setState(StateSet.NOTHING);
                    ((NestedScrollView) ((C0009b) c0320i0.f1538e).f33b).playSoundEffect(0);
                    return true;
                }
            }
        }
        if ((y6 > this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight && y6 < (height - this.mHoverBottomAreaHeight) - this.mHoverDefaultBottomAreaHeight) || scrollRange == 0 || !z9 || motionEvent.getButtonState() != 32) {
            if (this.mHoverHandler.hasMessages(1)) {
                this.mHoverHandler.removeMessages(1);
            }
            this.mHoverRecognitionStartTime = 0L;
            this.mHoverScrollStartTime = 0L;
            this.mHoverAreaEnter = false;
            this.mIsHoverOverscrolled = false;
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.mHoverAreaEnter) {
            this.mHoverScrollStartTime = System.currentTimeMillis();
        }
        C0320i0 c0320i1 = this.mGoToTopController;
        if (c0320i1 != null) {
            Rect rect2 = c0320i1.f1544k;
            if (c0320i1.mo869j()) {
                int actionMasked2 = motionEvent.getActionMasked();
                int x5 = (int) (motionEvent.getX() + 0.5f);
                int y12 = (int) (motionEvent.getY() + 0.5f);
                switch (actionMasked2) {
                    case MOTION_EVENT_ACTION_PEN_DOWN /* 211 */:
                        EnumC0306b0 enumC0306b4 = c0320i1.f1545l;
                        EnumC0306b0 enumC0306b5 = EnumC0306b0.PRESSED;
                        if (enumC0306b4 != enumC0306b5 && rect2.contains(x5, y12)) {
                            c0320i1.m861b(enumC0306b5);
                            c0320i1.f1542i.setHotspot(x5, y12);
                            c0320i1.f1542i.setState(new int[]{R.attr.state_pressed, R.attr.state_enabled, R.attr.state_selected});
                            return true;
                        }
                        break;
                    case MOTION_EVENT_ACTION_PEN_UP /* 212 */:
                        if (c0320i1.f1545l == EnumC0306b0.PRESSED) {
                            Log.d("SeslNestedGoToTopController", "pen up false GOTOTOP");
                            if (((NestedScrollView) ((C0009b) c0320i1.f1538e).f33b).canScrollUp()) {
                                C0009b c0009b2 = (C0009b) c0320i1.f1538e;
                                c0009b2.getClass();
                                c0009b2.m24I(new RunnableC0209u(3, c0009b2));
                                NestedScrollView nestedScrollView = (NestedScrollView) ((C0009b) c0320i1.f1538e).f33b;
                                nestedScrollView.mEdgeGlowTop.onAbsorb(10000);
                                nestedScrollView.invalidate();
                            }
                            c0320i1.m875p(EnumC0306b0.SHOWN);
                            c0320i1.f1542i.setState(StateSet.NOTHING);
                            c0320i1.m863d(1);
                            return true;
                        }
                        break;
                    case MOTION_EVENT_ACTION_PEN_MOVE /* 213 */:
                        if (c0320i1.f1545l == EnumC0306b0.PRESSED && !rect2.contains(x5, y12)) {
                            c0320i1.m875p(EnumC0306b0.SHOWN);
                            c0320i1.f1542i.setState(StateSet.NOTHING);
                            return true;
                        }
                        break;
                }
            }
        }
        if (action != MOTION_EVENT_ACTION_PEN_UP) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.mHoverHandler.hasMessages(1)) {
            this.mHoverHandler.removeMessages(1);
        }
        this.mHoverRecognitionStartTime = 0L;
        this.mHoverScrollStartTime = 0L;
        this.mIsHoverOverscrolled = false;
        this.mHoverAreaEnter = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    private boolean dispatchTouchEventWithScrollbarDrag(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            stopNestedScrollbarDrag();
            boolean zDispatchTouchEventInternal = dispatchTouchEventInternal(motionEvent);
            if (zDispatchTouchEventInternal && AbstractC10236q6.m19497b(motionEvent) && isVerticalScrollBarEnabled() && AbstractC12522mb.m22030a(this)) {
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                if (seslIsNestedScrollbarDragEnabled() && startNestedScroll(2, 0)) {
                    if (!this.mScroller.isFinished()) {
                        abortAnimatedScroll();
                    }
                    this.mSeslScrollbarNestedOffsetY = 0;
                    this.mSeslNestedScrollbarDragging = true;
                    this.mSeslScrollbarLastY = motionEvent.getY();
                }
            }
            return zDispatchTouchEventInternal;
        }
        if (!this.mSeslNestedScrollbarDragging) {
            return dispatchTouchEventInternal(motionEvent);
        }
        int i11 = this.mSeslScrollbarNestedOffsetY;
        boolean z9 = actionMasked == 1 || actionMasked == 3;
        motionEvent.offsetLocation(0.0f, i11);
        this.mSeslDispatchingScrollbarMove = actionMasked == 2;
        this.mSeslScrollbarDispatchedY = 0;
        float y6 = motionEvent.getY();
        try {
            boolean zDispatchTouchEventInternal2 = dispatchTouchEventInternal(motionEvent);
            this.mSeslDispatchingScrollbarMove = false;
            motionEvent.offsetLocation(0.0f, -i11);
            if (z9) {
                stopNestedScrollbarDrag();
            }
            if (actionMasked == 2 && this.mSeslNestedScrollbarDragging) {
                float f11 = y6 - this.mSeslScrollbarLastY;
                this.mSeslScrollbarLastY = y6;
                dispatchClampedScrollbarScroll(f11);
            }
            return zDispatchTouchEventInternal2;
        } catch (Throwable th2) {
            this.mSeslDispatchingScrollbarMove = false;
            motionEvent.offsetLocation(0.0f, -i11);
            if (z9) {
                stopNestedScrollbarDrag();
            }
            throw th2;
        }
    }

    private void doScrollY(int i11) {
        if (i11 != 0) {
            if (this.mSmoothScrollingEnabled) {
                smoothScrollBy(0, i11, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, true);
            } else {
                scrollBy(0, i11);
            }
        }
    }

    private boolean edgeEffectFling(int i11) {
        if (AbstractC4283f.m11751b(this.mEdgeGlowTop) != 0.0f) {
            if (shouldAbsorb(this.mEdgeGlowTop, i11)) {
                this.mEdgeGlowTop.onAbsorb(i11);
                return true;
            }
            fling(-i11);
            return true;
        }
        if (AbstractC4283f.m11751b(this.mEdgeGlowBottom) == 0.0f) {
            return false;
        }
        int i12 = -i11;
        if (shouldAbsorb(this.mEdgeGlowBottom, i12)) {
            this.mEdgeGlowBottom.onAbsorb(i12);
            return true;
        }
        fling(i12);
        return true;
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        recycleVelocityTracker();
        stopNestedScroll(0);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    }

    private void endTouchDrag() {
        this.mActivePointerId = -1;
        this.mIsBeingDragged = false;
        recycleVelocityTracker();
        stopNestedScroll(0);
        this.mEdgeGlowTop.onRelease();
        this.mEdgeGlowBottom.onRelease();
    }

    private void ensureGoToTopController() {
        Object c0310d0;
        if (this.mGoToTopController == null) {
            EnumC0314f0 enumC0314f0 = EnumC0314f0.NESTEDSCROLLVIEW;
            C0335v c0335vUpdateGoToTopConfig = updateGoToTopConfig();
            InterfaceC0308c0 interfaceC0308c0 = this.mGoToTopHost;
            Object obj = null;
            obj = null;
            try {
                int i11 = AbstractC0312e0.f1562a[enumC0314f0.ordinal()];
                if (i11 != 1) {
                    if (i11 != 2) {
                        Log.e(TAG, "Unknown controller type: " + enumC0314f0);
                    } else {
                        if (interfaceC0308c0 == null) {
                            throw new IllegalStateException("host required");
                        }
                        if (c0335vUpdateGoToTopConfig == null) {
                            throw new IllegalStateException("config required");
                        }
                        C0320i0 c0320i0 = new C0320i0(interfaceC0308c0, c0335vUpdateGoToTopConfig);
                        c0320i0.f1576C = false;
                        c0320i0.f1538e = interfaceC0308c0;
                        c0310d0 = c0320i0;
                    }
                    this.mGoToTopController = (C0320i0) obj;
                }
                if (interfaceC0308c0 == null) {
                    throw new IllegalStateException("host required");
                }
                if (c0335vUpdateGoToTopConfig == null) {
                    throw new IllegalStateException("config required");
                }
                c0310d0 = new C0310d0(interfaceC0308c0, c0335vUpdateGoToTopConfig);
                obj = c0310d0;
            } catch (Throwable th2) {
                Log.e(TAG, "Failed to initialize GoToTopController", th2);
            }
            this.mGoToTopController = (C0320i0) obj;
        }
    }

    private static View findAccessibilityFocusedView(View view) {
        if (view.isAccessibilityFocused()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View viewFindAccessibilityFocusedView = findAccessibilityFocusedView(viewGroup.getChildAt(i11));
            if (viewFindAccessibilityFocusedView != null) {
                return viewFindAccessibilityFocusedView;
            }
        }
        return null;
    }

    private int findAndGetColor(String str, int i11) {
        try {
            return this.mContext.getColor(this.mContext.getResources().getIdentifier(str, WiggleAnimationConfig.KEY_COLORINT, this.mContext.getPackageName()));
        } catch (Resources.NotFoundException unused) {
            return i11;
        }
    }

    private int findAndGetDimension(String str, int i11) {
        try {
            return this.mContext.getResources().getDimensionPixelSize(this.mContext.getResources().getIdentifier(str, "dimen", this.mContext.getPackageName()));
        } catch (Resources.NotFoundException unused) {
            return i11;
        }
    }

    private Drawable findAndGetDrawable(String str) {
        try {
            return this.mContext.getResources().getDrawable(this.mContext.getResources().getIdentifier(str, "drawable", this.mContext.getPackageName()));
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    private View findFocusableViewInBounds(boolean z9, int i11, int i12) {
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z11 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = focusables.get(i13);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                boolean z12 = i11 < top && bottom < i12;
                if (view == null) {
                    view = view2;
                    z11 = z12;
                } else {
                    boolean z13 = (z9 && top < view.getTop()) || (!z9 && bottom > view.getBottom());
                    if (z11) {
                        if (z12 && z13) {
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z11 = true;
                    } else if (z13) {
                        view = view2;
                    }
                }
            }
        }
        return view;
    }

    private boolean findSuperClass(ViewParent viewParent, String str) {
        for (Class<?> superclass = viewParent.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (superclass.getSimpleName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    private Rect getEffectiveAvailableBounds() {
        int i11;
        int i12;
        InterfaceC1535f interfaceC1535f = this.mFadingEdgeHelper;
        C1543n c1543n = (C1543n) interfaceC1535f;
        int i13 = c1543n.f6259E;
        if (i13 < 0) {
            i13 = c1543n.f6288t ? c1543n.f6266L.f6239b : c1543n.f6265K.f6239b;
        }
        C1543n c1543n2 = (C1543n) interfaceC1535f;
        int i14 = c1543n2.f6260F;
        if (i14 < 0) {
            i14 = c1543n2.f6289u ? c1543n2.f6268N.f6239b : c1543n2.f6267M.f6239b;
        }
        int height = getHeight();
        int width = getWidth();
        Rect rect = this.mAvailableBounds;
        if (rect != null && (i12 = rect.top) != 0) {
            i13 = i12;
        }
        if (rect == null || (i11 = rect.bottom) == height) {
            i11 = height - i14;
        }
        return new Rect(0, i13, width, i11);
    }

    private int getGoToTopDefaultBottomPaddingResource() {
        Resources resources = this.mContext.getResources();
        if (this.mGoToTopDefaultBottomPaddingResId == 0) {
            this.mGoToTopDefaultBottomPaddingResId = resources.getIdentifier("sesl_go_to_top_scrollable_view_gap", "dimen", this.mContext.getPackageName());
        }
        int i11 = this.mGoToTopDefaultBottomPaddingResId;
        if (i11 == 0) {
            return 0;
        }
        try {
            return resources.getDimensionPixelSize(i11);
        } catch (Resources.NotFoundException unused) {
            return 0;
        }
    }

    private C3900o getScrollFeedbackProvider() {
        if (this.mScrollFeedbackProvider == null) {
            this.mScrollFeedbackProvider = new C3900o(this);
        }
        return this.mScrollFeedbackProvider;
    }

    private float getSplineFlingDistance(int i11) {
        double dLog = Math.log((Math.abs(i11) * 0.35f) / (this.mPhysicalCoeff * SCROLL_FRICTION));
        float f11 = DECELERATION_RATE;
        return (float) (Math.exp((((double) f11) / (((double) f11) - 1.0d)) * dLog) * ((double) (this.mPhysicalCoeff * SCROLL_FRICTION)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int scrollRange = getScrollRange();
        if (this.mIsBottomHoverScrollWithAppBarEnabled) {
            scrollRange += this.mRemainNestedScrollRange;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mHoverRecognitionCurrentTime = jCurrentTimeMillis;
        this.mHoverRecognitionDurationTime = (jCurrentTimeMillis - this.mHoverRecognitionStartTime) / 1000;
        if (jCurrentTimeMillis - this.mHoverScrollStartTime < this.mHoverScrollTimeInterval) {
            return;
        }
        int iApplyDimension = (int) (TypedValue.applyDimension(1, 10.0f, this.mContext.getResources().getDisplayMetrics()) + 0.5f);
        this.mHoverScrollSpeed = iApplyDimension;
        long j11 = this.mHoverRecognitionDurationTime;
        if (j11 > 2 && j11 < 4) {
            this.mHoverScrollSpeed = iApplyDimension + ((int) (((double) iApplyDimension) * 0.1d));
        } else if (j11 >= 4 && j11 < 5) {
            this.mHoverScrollSpeed = iApplyDimension + ((int) (((double) iApplyDimension) * 0.2d));
        } else if (j11 >= 5) {
            this.mHoverScrollSpeed = iApplyDimension + ((int) (((double) iApplyDimension) * 0.3d));
        }
        int i11 = this.mHoverScrollDirection == 2 ? this.mHoverScrollSpeed * (-1) : this.mHoverScrollSpeed;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        getLayoutDirection();
        boolean z9 = false;
        if ((i11 < 0 && getScrollY() > 0) || (i11 > 0 && getScrollY() < scrollRange)) {
            startNestedScroll(2, 1);
            if (dispatchNestedPreScroll(0, i11, null, null, 1)) {
                adjustNestedScrollRangeBy(i11);
            } else {
                smoothScrollBy(0, i11);
            }
            this.mHoverHandler.sendEmptyMessageDelayed(1, 7L);
            return;
        }
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
            z9 = true;
        }
        if (z9 && !this.mIsHoverOverscrolled) {
            int i12 = this.mHoverScrollDirection;
            if (i12 == 2) {
                this.mEdgeGlowTop.setSize((getWidth() - getPaddingLeft()) - getPaddingRight(), getHeight());
                this.mEdgeGlowTop.onAbsorb(10000);
                if (!this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onRelease();
                }
            } else if (i12 == 1) {
                this.mEdgeGlowBottom.setSize((getWidth() - getPaddingLeft()) - getPaddingRight(), getHeight());
                this.mEdgeGlowBottom.onAbsorb(10000);
                C0320i0 c0320i0 = this.mGoToTopController;
                if (c0320i0 != null) {
                    c0320i0.m876q();
                }
                if (!this.mEdgeGlowTop.isFinished()) {
                    this.mEdgeGlowTop.onRelease();
                }
            }
            if (!this.mEdgeGlowTop.isFinished() || !this.mEdgeGlowBottom.isFinished()) {
                invalidate();
            }
            this.mIsHoverOverscrolled = true;
        }
        if (z9 || this.mIsHoverOverscrolled) {
            return;
        }
        this.mIsHoverOverscrolled = true;
    }

    private boolean inChild(int i11, int i12) {
        if (getChildCount() > 0) {
            int scrollY = getScrollY();
            View childAt = getChildAt(0);
            if (i12 >= childAt.getTop() - scrollY && i12 < childAt.getBottom() - scrollY && i11 >= childAt.getLeft() && i11 < childAt.getRight()) {
                return true;
            }
        }
        return false;
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initScrollView() {
        this.mScroller = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_UNKNOWN);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        post(this.mCheckGoToTopAndAutoScrollCondition);
        addOnLayoutChangeListener(this.mOnLayoutChangeListener);
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initializeTouchDrag(int i11, int i12) {
        this.mLastMotionY = i11;
        this.mActivePointerId = i12;
        startNestedScroll(2, 0);
    }

    private boolean isFloatingGoToTopScrollRequest(int i11) {
        return i11 == (-getScrollY()) && this.mAvailableBounds != null;
    }

    private boolean isLightTheme(Context context) {
        TypedValue typedValue = new TypedValue();
        return (context.getTheme().resolveAttribute(R.attr.isLightTheme, typedValue, true) && typedValue.data == 0) ? false : true;
    }

    private boolean isLockScreenMode() {
        return ((KeyguardManager) this.mContext.getSystemService("keyguard")).inKeyguardRestrictedInputMode();
    }

    private boolean isOffScreen(View view) {
        return !isWithinDeltaOfScreen(view, 0, getHeight());
    }

    private static boolean isViewDescendantOf(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        return (parent instanceof ViewGroup) && isViewDescendantOf((View) parent, view2);
    }

    private boolean isWithinDeltaOfScreen(View view, int i11, int i12) {
        if (!isViewDescendantOf(view, this)) {
            return false;
        }
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        return this.mTempRect.bottom + i11 >= getScrollY() && this.mTempRect.top - i11 <= getScrollY() + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$seslSetFadingEdgeEnabled$0(boolean z9, int i11, int i12) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        c1543n.f6287s = true;
        boolean z11 = c1543n.f6273e;
        c1543n.f6273e = z9;
        c1543n.f6292x = false;
        c1543n.f6293y = false;
        c1543n.f6294z = false;
        c1543n.f6255A = false;
        C1544o c1544o = c1543n.f6271c;
        c1544o.f6305e = false;
        c1544o.f6306f = false;
        C0254l c0254l = null;
        if (z9) {
            c1543n.m3421e();
            c1543n.f6265K.m3416b(i11, z11);
            c1543n.f6266L.m3416b(i11, z11);
            c1543n.f6267M.m3416b(i12, z11);
            c1543n.f6268N.m3416b(i12, z11);
            c1543n.m3422f();
        } else {
            c1543n.f6292x = false;
            c1543n.f6293y = false;
            c1543n.f6294z = false;
            c1543n.f6255A = false;
            c1543n.m3420d();
            c1544o.f6301a = null;
            c1544o.f6302b = null;
            c1544o.f6303c = null;
            c1544o.f6304d = null;
        }
        View view = c1543n.f6281m;
        if (view != null) {
            if (c1543n.f6273e && !c1543n.f6287s) {
                c0254l = new C0254l(9, c1543n);
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11279i(view, c0254l);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$seslSetFadingEdgeEnabled$1(boolean z9) {
        ((C1543n) this.mFadingEdgeHelper).m3429m(z9, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seslSetFadingEdgeEnabled$2(boolean z9, boolean z11) {
        ((C1543n) this.mFadingEdgeHelper).m3429m(z9, false, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$seslSetFadingEdgeEnabled$3(boolean z9, boolean z11, boolean z12) {
        ((C1543n) this.mFadingEdgeHelper).m3429m(z9, z11, z12);
    }

    private /* synthetic */ boolean lambda$seslSetGoToTopEnabled$4() {
        return false;
    }

    private void onNestedScrollInternal(int i11, int i12, int[] iArr) {
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 == null || !c0320i0.f1549p || this.mScroller.isFinished()) {
            int scrollY = getScrollY();
            scrollBy(0, i11);
            this.mLastScrollerY = getScrollY();
            if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            int scrollY2 = getScrollY() - scrollY;
            if (iArr != null) {
                iArr[1] = iArr[1] + scrollY2;
            }
            this.mChildHelper.m11286d(0, scrollY2, 0, i11 - scrollY2, null, i12, iArr);
        }
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i11 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionY = (int) motionEvent.getY(i11);
            this.mActivePointerId = motionEvent.getPointerId(i11);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    private int releaseVerticalGlow(int i11, float f11) {
        float fM11752c;
        int iRound;
        float width = f11 / getWidth();
        float height = i11 / getHeight();
        float f12 = 0.0f;
        if (AbstractC4283f.m11751b(this.mEdgeGlowTop) == 0.0f) {
            if (AbstractC4283f.m11751b(this.mEdgeGlowBottom) != 0.0f) {
                fM11752c = AbstractC4283f.m11752c(this.mEdgeGlowBottom, height, 1.0f - width);
                if (AbstractC4283f.m11751b(this.mEdgeGlowBottom) == 0.0f) {
                    this.mEdgeGlowBottom.onRelease();
                }
            }
            iRound = Math.round(f12 * getHeight());
            if (iRound != 0) {
                invalidate();
            }
            return iRound;
        }
        fM11752c = -AbstractC4283f.m11752c(this.mEdgeGlowTop, -height, width);
        if (AbstractC4283f.m11751b(this.mEdgeGlowTop) == 0.0f) {
            this.mEdgeGlowTop.onRelease();
        }
        f12 = fM11752c;
        iRound = Math.round(f12 * getHeight());
        if (iRound != 0) {
            invalidate();
        }
        return iRound;
    }

    private void resetFastScrollState() {
        if (this.mSeslScrollingByScrollbar) {
            this.mSeslScrollingByScrollbar = false;
            dispatchOnFastScrollStateChange(false);
        }
    }

    private void runAnimatedScroll(boolean z9) {
        if (z9) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.mLastScrollerY = getScrollY();
        postInvalidateOnAnimation();
    }

    private boolean scrollAndFocus(int i11, int i12, int i13) {
        int height = getHeight();
        int scrollY = getScrollY();
        int i14 = height + scrollY;
        boolean z9 = false;
        boolean z11 = i11 == 33;
        View viewFindFocusableViewInBounds = findFocusableViewInBounds(z11, i12, i13);
        if (viewFindFocusableViewInBounds == null) {
            viewFindFocusableViewInBounds = this;
        }
        if (i12 < scrollY || i13 > i14) {
            doScrollY(z11 ? i12 - scrollY : i13 - i14);
            z9 = true;
        }
        if (viewFindFocusableViewInBounds != findFocus()) {
            viewFindFocusableViewInBounds.requestFocus(i11);
        }
        return z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int scrollBy(int i11, int i12, int i13, boolean z9) {
        return scrollBy(i11, -1, null, i12, i13, z9);
    }

    private void scrollToChild(View view) {
        view.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(this.mTempRect);
        if (iComputeScrollDeltaToGetChildRectOnScreen != 0) {
            scrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
    }

    private boolean scrollToChildRect(Rect rect, boolean z9) {
        int iComputeScrollDeltaToGetChildRectOnScreen = computeScrollDeltaToGetChildRectOnScreen(rect);
        boolean z11 = iComputeScrollDeltaToGetChildRectOnScreen != 0;
        if (z11) {
            if (z9) {
                scrollBy(iComputeScrollDeltaToGetChildRectOnScreen, getWidth() / 2, 1, false);
                return z11;
            }
            smoothScrollBy(0, iComputeScrollDeltaToGetChildRectOnScreen);
        }
        return z11;
    }

    private boolean seslDispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        return this.mChildHelper.m11286d(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    private void seslRenderFadingEffect(Canvas canvas) {
        ((C1543n) this.mFadingEdgeHelper).m3426j(canvas, this.mScrollInfoProvider);
    }

    private boolean shouldAbsorb(EdgeEffect edgeEffect, int i11) {
        if (i11 > 0) {
            return true;
        }
        return getSplineFlingDistance(-i11) < AbstractC4283f.m11751b(edgeEffect) * ((float) getHeight());
    }

    private void showPointerIcon(MotionEvent motionEvent, int i11) {
        motionEvent.getDevice();
        AbstractC12522mb.m22036g(this, motionEvent.getToolType(0), i11 == AbstractC3906r.f20482a ? null : PointerIcon.getSystemIcon(this.mContext, i11));
    }

    private boolean stopGlowAnimations(MotionEvent motionEvent) {
        boolean z9;
        if (AbstractC4283f.m11751b(this.mEdgeGlowTop) != 0.0f) {
            AbstractC4283f.m11752c(this.mEdgeGlowTop, 0.0f, motionEvent.getX() / getWidth());
            z9 = true;
        } else {
            z9 = false;
        }
        if (AbstractC4283f.m11751b(this.mEdgeGlowBottom) == 0.0f) {
            return z9;
        }
        AbstractC4283f.m11752c(this.mEdgeGlowBottom, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
        return true;
    }

    private void stopNestedScrollbarDrag() {
        if (this.mSeslNestedScrollbarDragging) {
            this.mSeslNestedScrollbarDragging = false;
            this.mSeslDispatchingScrollbarMove = false;
            this.mSeslScrollbarNestedOffsetY = 0;
            stopNestedScroll(0);
        }
    }

    private void updateFastScrollState() {
        boolean zM22030a = AbstractC12522mb.m22030a(this);
        if (this.mSeslScrollingByScrollbar != zM22030a) {
            this.mSeslScrollingByScrollbar = zM22030a;
            dispatchOnFastScrollStateChange(zM22030a);
        }
    }

    private C0335v updateGoToTopConfig() {
        int goToTopDefaultBottomPaddingResource = getGoToTopDefaultBottomPaddingResource();
        int iFindAndGetDimension = findAndGetDimension("sesl_go_to_top_scrollable_view_size", -1);
        int iFindAndGetDimension2 = findAndGetDimension("sesl_go_to_top_elevation", -1);
        Drawable drawableFindAndGetDrawable = findAndGetDrawable("sesl_list_go_to_top_light");
        Drawable drawableFindAndGetDrawable2 = findAndGetDrawable("sesl_list_go_to_top_dark");
        Drawable drawableFindAndGetDrawable3 = findAndGetDrawable("sesl_go_to_top_background_light");
        Drawable drawableFindAndGetDrawable4 = findAndGetDrawable("sesl_go_to_top_background_dark");
        Drawable drawableFindAndGetDrawable5 = findAndGetDrawable("sesl_go_to_top_background_blur");
        int iFindAndGetColor = findAndGetColor("sesl_figma_floating_component_blur_background_dark", -1);
        float f11 = iFindAndGetDimension2;
        Interpolator interpolator = this.SINE_IN_OUT_70;
        Interpolator interpolator2 = LINEAR_INTERPOLATOR;
        float fFindAndGetDimension = findAndGetDimension("sesl_go_to_top_stroke_radius", 0);
        if (drawableFindAndGetDrawable == null || drawableFindAndGetDrawable2 == null || drawableFindAndGetDrawable3 == null || drawableFindAndGetDrawable4 == null || drawableFindAndGetDrawable5 == null) {
            throw new IllegalStateException("All drawables must be provided");
        }
        if (iFindAndGetColor == -1) {
            throw new IllegalStateException("All colors must be provided");
        }
        if (interpolator == null || interpolator2 == null) {
            throw new IllegalStateException("Fade interpolators must be provided");
        }
        if (iFindAndGetDimension <= 0) {
            throw new IllegalStateException("size must be > 0");
        }
        if (f11 < 0.0f) {
            throw new IllegalStateException("elevation must be >= 0");
        }
        C0335v c0335v = new C0335v();
        c0335v.f1594a = drawableFindAndGetDrawable;
        c0335v.f1595b = drawableFindAndGetDrawable2;
        c0335v.f1596c = drawableFindAndGetDrawable3;
        c0335v.f1597d = drawableFindAndGetDrawable4;
        c0335v.f1598e = drawableFindAndGetDrawable5;
        c0335v.f1599f = goToTopDefaultBottomPaddingResource;
        c0335v.f1600g = iFindAndGetDimension;
        c0335v.f1601h = f11;
        c0335v.f1602i = 0;
        c0335v.f1603j = false;
        c0335v.f1604k = fFindAndGetDimension;
        return c0335v;
    }

    private void updateScrollbarVerticalPadding() {
        int i11 = this.mScrollbarTopPadding + this.mScrollBarTopOffset;
        Class cls = Integer.TYPE;
        Method methodM21105d = AbstractC11804m6.m21105d(View.class, "semSetScrollBarTopPadding", cls);
        if (methodM21105d != null) {
            AbstractC11804m6.m21109h(this, methodM21105d, Integer.valueOf(i11));
        }
        int i12 = this.mScrollbarBottomPadding + this.mScrollBarBottomOffset;
        Method methodM21105d2 = AbstractC11804m6.m21105d(View.class, "semSetScrollBarBottomPadding", cls);
        if (methodM21105d2 != null) {
            AbstractC11804m6.m21109h(this, methodM21105d2, Integer.valueOf(i12));
        }
    }

    public void addOnScrollChangeListener(InterfaceC0326m interfaceC0326m) {
        if (this.mOnScrollChangeListeners == null) {
            this.mOnScrollChangeListeners = new ArrayList();
        }
        this.mOnScrollChangeListeners.add(interfaceC0326m);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view);
    }

    public boolean arrowScroll(int i11) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i11);
        int maxScrollAmount = getMaxScrollAmount();
        if (viewFindNextFocus == null || !isWithinDeltaOfScreen(viewFindNextFocus, maxScrollAmount, getHeight())) {
            if (i11 == 33 && getScrollY() < maxScrollAmount) {
                int scrollY = getScrollY();
                Rect effectiveAvailableBounds = getEffectiveAvailableBounds();
                if (effectiveAvailableBounds != null) {
                    int i12 = -getScrollY();
                    int i13 = effectiveAvailableBounds.top;
                    if (i12 < i13) {
                        scrollY += i13;
                    }
                }
                maxScrollAmount = scrollY;
            } else if (i11 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i11 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            scrollBy(maxScrollAmount, 0, 1, true);
        } else {
            viewFindNextFocus.getDrawingRect(this.mTempRect);
            offsetDescendantRectToMyCoords(viewFindNextFocus, this.mTempRect);
            scrollBy(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect), 0, 1, true);
            this.mLastScrollerY = getScrollY();
            viewFindNextFocus.requestFocus(i11);
        }
        if (viewFindFocus != null && viewFindFocus.isFocused() && isOffScreen(viewFindFocus)) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(SpenSettingSelectionInfo.FIND_TYPE_STROKE_BRUSH);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.isFinished()) {
            return;
        }
        this.mScroller.computeScrollOffset();
        int currY = this.mScroller.getCurrY();
        int iConsumeFlingInVerticalStretch = consumeFlingInVerticalStretch(currY - this.mLastScrollerY);
        this.mLastScrollerY = currY;
        int[] iArr = this.mScrollConsumed;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, iConsumeFlingInVerticalStretch, iArr, null, 1);
        int i11 = iConsumeFlingInVerticalStretch - this.mScrollConsumed[1];
        int scrollRange = getScrollRange();
        try {
            setFrameContentVelocity(Math.abs(this.mScroller.getCurrVelocity()));
        } catch (LinkageError unused) {
        }
        if (i11 != 0) {
            int scrollY = getScrollY();
            overScrollByCompat(0, i11, getScrollX(), scrollY, 0, scrollRange, 0, 0, false);
            int scrollY2 = getScrollY() - scrollY;
            int i12 = i11 - scrollY2;
            int[] iArr2 = this.mScrollConsumed;
            iArr2[1] = 0;
            if (seslDispatchNestedScroll(0, scrollY2, 0, i12, this.mScrollOffset, 1, iArr2)) {
                int[] iArr3 = this.mScrollOffset;
                iArr3[0] = 0;
                iArr3[1] = 0;
            }
            int[] iArr4 = this.mScrollOffset;
            if (iArr4[0] < 0 || iArr4[1] < 0) {
                iArr4[0] = 0;
                iArr4[1] = 0;
            }
            i11 = i12 - this.mScrollConsumed[1];
        }
        if (i11 != 0) {
            int overScrollMode = getOverScrollMode();
            if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                if (i11 < 0) {
                    if (this.mEdgeGlowTop.isFinished()) {
                        this.mEdgeGlowTop.onAbsorb((int) this.mScroller.getCurrVelocity());
                    }
                } else if (this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onAbsorb((int) this.mScroller.getCurrVelocity());
                }
            }
            abortAnimatedScroll();
        }
        if (this.mScroller.isFinished()) {
            stopNestedScroll(1);
        } else {
            postInvalidateOnAnimation();
        }
        AbstractC12522mb.m22038i(this, Math.abs(this.mScroller.getCurrVelocity()));
    }

    public int computeScrollDeltaToGetChildRectOnScreen(Rect rect) {
        int i11;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        Rect effectiveAvailableBounds = getEffectiveAvailableBounds();
        if (effectiveAvailableBounds != null) {
            int i12 = effectiveAvailableBounds.top;
            scrollY += i12;
            int i13 = height - i12;
            int i14 = effectiveAvailableBounds.bottom;
            i11 = i13 - (height > i14 ? height - i14 : this.mHoverBottomAreaHeight);
        } else {
            i11 = height - this.mHoverBottomAreaHeight;
        }
        int i15 = i11 + scrollY;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i16 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i15 - verticalFadingEdgeLength : i15;
        int i17 = rect.bottom;
        if (i17 > i16 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i16, (childAt.getBottom() + layoutParams.bottomMargin) - i15);
        }
        if (rect.top >= scrollY || i17 >= i16) {
            return 0;
        }
        return Math.max(rect.height() > height ? 0 - (i16 - rect.bottom) : 0 - (scrollY - rect.top), (-getEffectiveAvailableBounds().top) - getScrollY());
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        return scrollY > iMax ? (scrollY - iMax) + bottom : bottom;
    }

    public int consumeFlingInVerticalStretch(int i11) {
        int height = getHeight();
        if (i11 > 0 && AbstractC4283f.m11751b(this.mEdgeGlowTop) != 0.0f) {
            int iRound = Math.round(AbstractC4283f.m11752c(this.mEdgeGlowTop, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (iRound != i11) {
                this.mEdgeGlowTop.finish();
            }
            return i11 - iRound;
        }
        if (i11 >= 0 || AbstractC4283f.m11751b(this.mEdgeGlowBottom) == 0.0f) {
            return i11;
        }
        float f11 = height;
        int iRound2 = Math.round(AbstractC4283f.m11752c(this.mEdgeGlowBottom, (i11 * 4.0f) / f11, 0.5f) * (f11 / 4.0f));
        if (iRound2 != i11) {
            this.mEdgeGlowBottom.finish();
        }
        return i11 - iRound2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.mDebugDrawAvailRect && this.mAvailableBounds != null) {
            int iSave = canvas.save();
            canvas.translate(0.0f, getScrollY());
            Paint paint = new Paint();
            paint.setColor(-16711936);
            paint.setAlpha(64);
            paint.setStyle(Paint.Style.FILL);
            Rect rect = this.mAvailableBounds;
            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
            paint.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
            paint.setStrokeWidth(10.0f);
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setStyle(Paint.Style.STROKE);
            Rect rect2 = this.mAvailableBounds;
            canvas.drawRect(rect2.left, rect2.top, rect2.right, rect2.bottom, paint);
            canvas.restoreToCount(iSave);
        }
        if (this.mDrawHorizontalPadding) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int height = getHeight();
            int width = getWidth();
            int scrollY = getScrollY();
            if (paddingLeft > 0) {
                canvas.drawRect(0.0f, scrollY, paddingLeft, height + scrollY, this.mRectPaint);
            }
            if (paddingRight > 0) {
                canvas.drawRect(width - paddingRight, scrollY, width, height + scrollY, this.mRectPaint);
            }
        }
        if (((C1543n) this.mFadingEdgeHelper).f6273e) {
            seslRenderFadingEffect(canvas);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0124, code lost:
    
        if (r8.f1544k.contains(r5, r6) != false) goto L139;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 9 || this.mHoverScrollStateChanged) {
            if (this.mHasNestedScrollRange) {
                adjustNestedScrollRange();
            }
            int toolType = motionEvent.getToolType(0);
            this.mNeedsHoverScroll = true;
            this.mHoverScrollStateChanged = false;
            if (!canHoverScroll()) {
                this.mNeedsHoverScroll = false;
            }
            if (this.mNeedsHoverScroll && toolType == 2) {
                if (Settings.System.getInt(this.mContext.getContentResolver(), AbstractC12521ma.m22029a(), 0) != 1) {
                    this.mNeedsHoverScroll = false;
                }
            }
            if (this.mNeedsHoverScroll && toolType == 3) {
                this.mNeedsHoverScroll = false;
            }
        }
        if (!this.mNeedsHoverScroll) {
            return super.dispatchHoverEvent(motionEvent);
        }
        int x2 = (int) motionEvent.getX();
        int y6 = (int) motionEvent.getY();
        int childCount = getChildCount();
        int scrollRange = getScrollRange();
        if (this.mIsBottomHoverScrollWithAppBarEnabled) {
            scrollRange += this.mRemainNestedScrollRange;
        }
        if (this.mHoverHandler == null) {
            this.mHoverHandler = new HandlerC0325l(this);
        }
        if (this.mHoverDefaultTopAreaHeight <= 0 || this.mHoverDefaultBottomAreaHeight <= 0) {
            this.mHoverDefaultTopAreaHeight = (int) (TypedValue.applyDimension(1, 25.0f, this.mContext.getResources().getDisplayMetrics()) + 0.5f);
            this.mHoverDefaultBottomAreaHeight = (int) (TypedValue.applyDimension(1, 25.0f, this.mContext.getResources().getDisplayMetrics()) + 0.5f);
        }
        int height = childCount != 0 ? getHeight() : 0;
        boolean z9 = motionEvent.getToolType(0) == 2;
        if ((y6 <= this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight || y6 >= ((height - this.mHoverBottomAreaHeight) - this.mHoverDefaultBottomAreaHeight) - this.mRemainNestedScrollRange) && x2 > 0 && x2 <= getRight() && scrollRange != 0 && ((y6 < 0 || y6 > this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight || getScrollY() > 0 || !this.mIsHoverOverscrolled) && ((y6 < height - this.mHoverBottomAreaHeight || y6 > height || getScrollY() < scrollRange || !this.mIsHoverOverscrolled) && ((!z9 || motionEvent.getButtonState() != 32) && z9 && !isLockScreenMode())))) {
            C0320i0 c0320i0 = this.mGoToTopController;
            if (c0320i0 != null && c0320i0.mo869j()) {
                C0320i0 c0320i1 = this.mGoToTopController;
                if (c0320i1.f1545l != EnumC0306b0.NONE) {
                }
            }
            if (!this.mHoverAreaEnter) {
                this.mHoverScrollStartTime = System.currentTimeMillis();
            }
            if (action != 7) {
                if (action == 9) {
                    this.mHoverAreaEnter = true;
                    if (y6 < 0 || y6 > this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight) {
                        if (y6 >= ((height - this.mHoverBottomAreaHeight) - this.mHoverDefaultBottomAreaHeight) - this.mRemainNestedScrollRange && y6 <= height && !this.mHoverHandler.hasMessages(1)) {
                            this.mHoverRecognitionStartTime = System.currentTimeMillis();
                            showPointerIcon(motionEvent, AbstractC12451ib.m21960c());
                            this.mHoverScrollDirection = 1;
                            this.mHoverHandler.sendEmptyMessage(1);
                            return true;
                        }
                    } else if (!this.mHoverHandler.hasMessages(1)) {
                        this.mHoverRecognitionStartTime = System.currentTimeMillis();
                        showPointerIcon(motionEvent, AbstractC12451ib.m21963f());
                        this.mHoverScrollDirection = 2;
                        this.mHoverHandler.sendEmptyMessage(1);
                        return true;
                    }
                } else if (action == 10) {
                    if (this.mHoverHandler.hasMessages(1)) {
                        this.mHoverHandler.removeMessages(1);
                    }
                    showPointerIcon(motionEvent, AbstractC12451ib.m21958a());
                    this.mHoverRecognitionStartTime = 0L;
                    this.mHoverScrollStartTime = 0L;
                    this.mIsHoverOverscrolled = false;
                    this.mHoverAreaEnter = false;
                    this.mScroller.forceFinished(true);
                    return super.dispatchHoverEvent(motionEvent);
                }
            } else {
                if (!this.mHoverAreaEnter) {
                    this.mHoverAreaEnter = true;
                    motionEvent.setAction(10);
                    return super.dispatchHoverEvent(motionEvent);
                }
                if (y6 < 0 || y6 > this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight) {
                    if (y6 >= ((height - this.mHoverBottomAreaHeight) - this.mHoverDefaultBottomAreaHeight) - this.mRemainNestedScrollRange && y6 <= height && !this.mHoverHandler.hasMessages(1)) {
                        this.mHoverRecognitionStartTime = System.currentTimeMillis();
                        if (!this.mIsHoverOverscrolled || this.mHoverScrollDirection == 2) {
                            showPointerIcon(motionEvent, AbstractC12451ib.m21960c());
                        }
                        this.mHoverScrollDirection = 1;
                        this.mHoverHandler.sendEmptyMessage(1);
                    }
                } else if (!this.mHoverHandler.hasMessages(1)) {
                    this.mHoverRecognitionStartTime = System.currentTimeMillis();
                    if (!this.mIsHoverOverscrolled || this.mHoverScrollDirection == 1) {
                        showPointerIcon(motionEvent, AbstractC12451ib.m21963f());
                    }
                    this.mHoverScrollDirection = 2;
                    this.mHoverHandler.sendEmptyMessage(1);
                    return true;
                }
            }
            return true;
        }
        if (this.mHoverHandler.hasMessages(1)) {
            this.mHoverHandler.removeMessages(1);
            showPointerIcon(motionEvent, AbstractC12451ib.m21958a());
        }
        if ((y6 > this.mHoverTopAreaHeight + this.mHoverDefaultTopAreaHeight && y6 < (height - this.mHoverBottomAreaHeight) - this.mHoverDefaultBottomAreaHeight) || x2 <= 0 || x2 > getRight()) {
            this.mIsHoverOverscrolled = false;
        }
        if (this.mHoverAreaEnter || this.mHoverScrollStartTime != 0) {
            showPointerIcon(motionEvent, AbstractC12451ib.m21958a());
        }
        this.mHoverRecognitionStartTime = 0L;
        this.mHoverScrollStartTime = 0L;
        this.mHoverAreaEnter = false;
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f11, float f12, boolean z9) {
        return this.mChildHelper.m11283a(f11, f12, z9);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f11, float f12) {
        AbstractC12522mb.m22038i(this, 1.0f);
        return this.mChildHelper.m11284b(f11, f12);
    }

    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2, int i13) {
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m868i();
        }
        return this.mChildHelper.m11285c(i11, i12, iArr, iArr2, i13);
    }

    public void dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr, int i15, int[] iArr2) {
        this.mChildHelper.m11286d(i11, i12, i13, i14, iArr, i15, iArr2);
    }

    public void dispatchOnFastScrollStateChange(boolean z9) {
        if (this.mIsFastScrolling == z9) {
            return;
        }
        this.mIsFastScrolling = z9;
        InterfaceC0328o interfaceC0328o = this.mOnFastScrollListener;
        if (interfaceC0328o == null) {
            return;
        }
        if (z9) {
            C13071b c13071b = (C13071b) ((C8056e) interfaceC0328o).f34116b;
            c13071b.f48242c = true;
            if (((NestedScrollView) c13071b.f48240a.get()) != null) {
                Iterator it = c13071b.f48241b.iterator();
                while (it.hasNext()) {
                    C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
                    if (c12004u == null) {
                        it.remove();
                    } else {
                        c12004u.m21417b();
                    }
                }
                return;
            }
            return;
        }
        C13071b c13071b2 = (C13071b) ((C8056e) interfaceC0328o).f34116b;
        c13071b2.f48242c = false;
        if (((NestedScrollView) c13071b2.f48240a.get()) != null) {
            Iterator it2 = c13071b2.f48241b.iterator();
            while (it2.hasNext()) {
                C12004u c12004u2 = (C12004u) ((WeakReference) it2.next()).get();
                if (c12004u2 == null) {
                    it2.remove();
                } else {
                    c12004u2.m21416a();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return AbstractC10017a.m19285a() ? dispatchTouchEventWithScrollbarDrag(motionEvent) : dispatchTouchEventInternal(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int paddingLeft;
        super.draw(canvas);
        int scrollY = getScrollY();
        int paddingLeft2 = 0;
        if (!this.mEdgeGlowTop.isFinished()) {
            int iSave = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int iMin = Math.min(0, scrollY);
            if (getClipToPadding()) {
                width -= getPaddingRight() + getPaddingLeft();
                paddingLeft = getPaddingLeft();
            } else {
                paddingLeft = 0;
            }
            if (getClipToPadding()) {
                height -= getPaddingBottom() + getPaddingTop();
                iMin += getPaddingTop();
            }
            canvas.translate(paddingLeft, iMin);
            this.mEdgeGlowTop.setSize(width, height);
            if (this.mEdgeGlowTop.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave);
        }
        if (!this.mEdgeGlowBottom.isFinished()) {
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int iMax = Math.max(getScrollRange(), scrollY) + height2;
            if (getClipToPadding()) {
                width2 -= getPaddingRight() + getPaddingLeft();
                paddingLeft2 = getPaddingLeft();
            }
            if (getClipToPadding()) {
                height2 -= getPaddingBottom() + getPaddingTop();
                iMax -= getPaddingBottom();
            }
            canvas.translate(paddingLeft2 - width2, iMax);
            canvas.rotate(180.0f, width2, 0.0f);
            this.mEdgeGlowBottom.setSize(width2, height2);
            if (this.mEdgeGlowBottom.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(iSave2);
        }
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m866g();
        }
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        this.mTempRect.setEmpty();
        boolean zCanScroll = canScroll();
        int i11 = MOCRLang.THAI;
        if (!zCanScroll) {
            if (isFocused() && keyEvent.getKeyCode() != 4) {
                View viewFindFocus = findFocus();
                if (viewFindFocus == this) {
                    viewFindFocus = null;
                }
                View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, MOCRLang.THAI);
                if (viewFindNextFocus != null && viewFindNextFocus != this && viewFindNextFocus.requestFocus(MOCRLang.THAI)) {
                    return true;
                }
            }
            return false;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? fullScroll(33) : arrowScroll(33);
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? fullScroll(MOCRLang.THAI) : arrowScroll(MOCRLang.THAI);
            }
            if (keyCode == 62) {
                if (keyEvent.isShiftPressed()) {
                    i11 = 33;
                }
                pageScroll(i11);
                return false;
            }
            if (keyCode == 92) {
                return fullScroll(33);
            }
            if (keyCode == 93) {
                return fullScroll(MOCRLang.THAI);
            }
            if (keyCode == 122) {
                pageScroll(33);
                return false;
            }
            if (keyCode == 123) {
                pageScroll(MOCRLang.THAI);
                return false;
            }
        }
        return false;
    }

    public void fling(int i11) {
        if (getChildCount() > 0) {
            this.mScroller.fling(getScrollX(), getScrollY(), 0, i11, 0, 0, Integer.MIN_VALUE, EnumC1814f0.EDITION_MAX_VALUE, 0, 0);
            AbstractC12522mb.m22038i(this, Math.abs(this.mScroller.getCurrVelocity()));
            runAnimatedScroll(true);
            try {
                setFrameContentVelocity(Math.abs(this.mScroller.getCurrVelocity()));
            } catch (LinkageError unused) {
            }
        }
    }

    public boolean fullScroll(int i11) {
        int childCount;
        boolean z9 = i11 == 130;
        int height = getHeight();
        Rect rect = this.mTempRect;
        rect.top = 0;
        rect.bottom = height;
        if (z9 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            this.mTempRect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            Rect rect2 = this.mTempRect;
            rect2.top = rect2.bottom - height;
        }
        Rect rect3 = this.mTempRect;
        return scrollAndFocus(i11, rect3.top, rect3.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C3891l c3891l = this.mParentHelper;
        return c3891l.f20456b | c3891l.f20455a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.mVerticalScrollFactor == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (!context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.mVerticalScrollFactor = typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return this.mVerticalScrollFactor;
    }

    public boolean hasNestedScrollingParent(int i11) {
        return this.mChildHelper.m11287e(i11) != null;
    }

    public boolean isFillViewport() {
        return this.mFillViewport;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.mChildHelper.f20450d;
    }

    public boolean isSmoothScrollingEnabled() {
        return this.mSmoothScrollingEnabled;
    }

    @Override // android.view.ViewGroup
    public void measureChild(View view, int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public void measureChildWithMargins(View view, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i12, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsLaidOut = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        stopNestedScrollbarDrag();
        super.onDetachedFromWindow();
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 == null || !c0320i0.f1540g) {
            return;
        }
        c0320i0.m864e();
        c0320i0.f1540g = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (((C1543n) this.mFadingEdgeHelper).f6273e) {
            Rect rectCalculateFadingEdgeBounds = calculateFadingEdgeBounds();
            ((C1543n) this.mFadingEdgeHelper).m3424h(canvas, rectCalculateFadingEdgeBounds.left, rectCalculateFadingEdgeBounds.top, rectCalculateFadingEdgeBounds.right, rectCalculateFadingEdgeBounds.bottom);
        }
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue;
        int i11;
        int i12;
        boolean z9;
        boolean z11 = false;
        if (motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            if (AbstractC10236q6.m19496a(motionEvent, 2)) {
                i11 = 9;
                axisValue = motionEvent.getAxisValue(9);
                motionEvent.getX();
            } else if (AbstractC10236q6.m19496a(motionEvent, OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE)) {
                i11 = 26;
                axisValue = motionEvent.getAxisValue(26);
                getWidth();
            } else {
                axisValue = 0.0f;
                i11 = 0;
            }
            if (axisValue != 0.0f) {
                int verticalScrollFactorCompat = (int) (getVerticalScrollFactorCompat() * axisValue);
                boolean zM19496a = AbstractC10236q6.m19496a(motionEvent, 8194);
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i13 = scrollY - verticalScrollFactorCompat;
                if (i13 < 0) {
                    if (!canOverScroll() || zM19496a) {
                        z9 = false;
                    } else {
                        AbstractC4283f.m11752c(this.mEdgeGlowTop, (-i13) / getHeight(), 0.5f);
                        this.mEdgeGlowTop.onRelease();
                        invalidate();
                        z9 = true;
                    }
                    i12 = 0;
                    z11 = z9;
                } else if (i13 > scrollRange) {
                    if (canOverScroll() && !zM19496a) {
                        AbstractC4283f.m11752c(this.mEdgeGlowBottom, (i13 - scrollRange) / getHeight(), 0.5f);
                        this.mEdgeGlowBottom.onRelease();
                        invalidate();
                        z11 = true;
                    }
                    i12 = scrollRange;
                } else {
                    i12 = i13;
                }
                if (i11 != 0) {
                    this.mDifferentialMotionFlingController.m11242a(motionEvent, i11);
                }
                if (i12 != scrollY) {
                    super.scrollTo(getScrollX(), i12);
                    startNestedScroll(i12, 1);
                    C0320i0 c0320i0 = this.mGoToTopController;
                    if (c0320i0 != null) {
                        c0320i0.m872m(i12 - scrollY);
                    }
                    if (!dispatchNestedPreScroll(0, i12, null, null, 1)) {
                        super.scrollTo(getScrollX(), i12);
                    }
                    return true;
                }
            }
        }
        return z11;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z9 = true;
        if (action == 2 && this.mIsBeingDragged) {
            return true;
        }
        int i11 = action & ScoverState.TYPE_NFC_SMART_COVER;
        if (i11 == 0) {
            int y6 = (int) motionEvent.getY();
            if (inChild((int) motionEvent.getX(), y6)) {
                this.mLastMotionY = y6;
                this.mActivePointerId = motionEvent.getPointerId(0);
                initOrResetVelocityTracker();
                this.mVelocityTracker.addMovement(motionEvent);
                this.mScroller.computeScrollOffset();
                AbstractC12522mb.m22038i(this, Math.abs(this.mScroller.getCurrVelocity()));
                if (!stopGlowAnimations(motionEvent) && this.mScroller.isFinished()) {
                    z9 = false;
                }
                this.mIsBeingDragged = z9;
                startNestedScroll(2, 0);
            } else {
                if (!stopGlowAnimations(motionEvent) && this.mScroller.isFinished()) {
                    z9 = false;
                }
                this.mIsBeingDragged = z9;
                recycleVelocityTracker();
            }
        } else if (i11 == 1) {
            this.mIsBeingDragged = false;
            this.mActivePointerId = -1;
            recycleVelocityTracker();
            if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll(0);
        } else if (i11 == 2) {
            int i12 = this.mActivePointerId;
            if (i12 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i12);
                if (iFindPointerIndex == -1) {
                    Log.e(TAG, "Invalid pointerId=" + i12 + " in onInterceptTouchEvent");
                } else {
                    int y11 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y11 - this.mLastMotionY) > this.mTouchSlop && (2 & getNestedScrollAxes()) == 0) {
                        this.mIsBeingDragged = true;
                        this.mLastMotionY = y11;
                        initVelocityTrackerIfNotExists();
                        this.mVelocityTracker.addMovement(motionEvent);
                        this.mNestedYOffset = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i11 == 3) {
            this.mIsBeingDragged = false;
            this.mActivePointerId = -1;
            recycleVelocityTracker();
            if (this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            stopNestedScroll(0);
        } else if (i11 == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        return this.mIsBeingDragged;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int measuredHeight;
        C0320i0 c0320i0;
        EnumC0306b0 enumC0306b0;
        super.onLayout(z9, i11, i12, i13, i14);
        this.mIsLayoutDirty = false;
        View view = this.mChildToScrollTo;
        if (view != null && isViewDescendantOf(view, this)) {
            scrollToChild(this.mChildToScrollTo);
        }
        this.mChildToScrollTo = null;
        if (z9 && (c0320i0 = this.mGoToTopController) != null) {
            C0335v c0335v = c0320i0.f1539f;
            c0335v.f1603j = true;
            c0335v.f1602i = getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_nestedscrollview_overlay_feature_hidden_height);
            C0320i0 c0320i1 = this.mGoToTopController;
            if (c0320i1.m870k()) {
                if (!c0320i1.m871l()) {
                    c0320i1.f1547n.m882a(2);
                    enumC0306b0 = EnumC0306b0.NONE;
                } else if (c0320i1.f1539f.f1603j) {
                    enumC0306b0 = (((NestedScrollView) ((C0009b) c0320i1.f1538e).f33b).canScrollUp() || ((NestedScrollView) ((C0009b) c0320i1.f1538e).f33b).canScrollDown()) ? c0320i1.f1546m : EnumC0306b0.NONE;
                } else if (((NestedScrollView) ((C0009b) c0320i1.f1538e).f33b).canScrollUp() || ((NestedScrollView) ((C0009b) c0320i1.f1538e).f33b).canScrollDown()) {
                    enumC0306b0 = EnumC0306b0.SHOWN;
                }
                c0320i1.m862c(enumC0306b0);
            }
            c0320i1.m863d(1);
        }
        if (!this.mIsLaidOut) {
            if (this.mSavedState != null) {
                scrollTo(getScrollX(), this.mSavedState.f1579a);
                this.mSavedState = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                measuredHeight = 0;
            }
            int paddingTop = ((i14 - i12) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            int iClamp = clamp(scrollY, paddingTop, measuredHeight);
            if (iClamp != scrollY) {
                scrollTo(getScrollX(), iClamp);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.mIsLaidOut = true;
        if (!z9 || computeHorizontalScrollRange() > computeHorizontalScrollExtent()) {
            return;
        }
        this.mHasNestedScrollRange = false;
        for (ViewParent parent = getParent(); parent != null && (parent instanceof ViewGroup); parent = parent.getParent()) {
            if ((parent instanceof InterfaceC3885j) && findSuperClass(parent, "CoordinatorLayout")) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.getLocationInWindow(this.mWindowOffsets);
                int height = viewGroup.getHeight() + this.mWindowOffsets[1];
                getLocationInWindow(this.mWindowOffsets);
                this.mInitialTopOffsetOfScreen = this.mWindowOffsets[1];
                int height2 = getHeight() - (height - this.mInitialTopOffsetOfScreen);
                this.mRemainNestedScrollRange = height2;
                if (height2 < 0) {
                    this.mRemainNestedScrollRange = 0;
                }
                this.mNestedScrollRange = this.mRemainNestedScrollRange;
                this.mHasNestedScrollRange = true;
                break;
            }
        }
        if (this.mHasNestedScrollRange) {
            return;
        }
        this.mInitialTopOffsetOfScreen = 0;
        this.mRemainNestedScrollRange = 0;
        this.mNestedScrollRange = 0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.mFillViewport && View.MeasureSpec.getMode(i12) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i11, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z9) {
        if (z9) {
            return false;
        }
        dispatchNestedFling(0.0f, f12, true);
        fling((int) f12);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return dispatchNestedPreFling(f11, f12);
    }

    @Override // p083d4.InterfaceC3885j
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr, int i13) {
        dispatchNestedPreScroll(i11, i12, iArr, null, i13);
    }

    @Override // p083d4.InterfaceC3888k
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        onNestedScrollInternal(i14, i15, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p083d4.InterfaceC3885j
    public void onNestedScrollAccepted(View view, View view2, int i11, int i12) {
        if (i12 == 0 && AbstractC10017a.m19285a()) {
            this.mSeslNestedTouchTarget = view2 instanceof InterfaceC0322j0 ? (InterfaceC0322j0) view2 : null;
        }
        C3891l c3891l = this.mParentHelper;
        if (i12 == 1) {
            c3891l.f20456b = i11;
        } else {
            c3891l.f20455a = i11;
        }
        startNestedScroll(2, i12);
    }

    @Override // android.view.View
    public void onOverScrolled(int i11, int i12, boolean z9, boolean z11) {
        super.scrollTo(i11, i12);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i11, Rect rect) {
        if (i11 == 2) {
            i11 = MOCRLang.THAI;
        } else if (i11 == 1) {
            i11 = 33;
        }
        View viewFindNextFocus = rect == null ? FocusFinder.getInstance().findNextFocus(this, null, i11) : FocusFinder.getInstance().findNextFocusFromRect(this, rect, i11);
        if (viewFindNextFocus == null || isOffScreen(viewFindNextFocus)) {
            return false;
        }
        return viewFindNextFocus.requestFocus(i11, rect);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View viewFindAccessibilityFocusedView;
        if (accessibilityEvent.getEventType() == 32768 && (viewFindAccessibilityFocusedView = findAccessibilityFocusedView(view)) != null) {
            Rect rect = new Rect();
            viewFindAccessibilityFocusedView.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(viewFindAccessibilityFocusedView, rect);
            scrollToChildRect(rect, true);
        }
        return super.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0327n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0327n c0327n = (C0327n) parcelable;
        super.onRestoreInstanceState(c0327n.getSuperState());
        this.mSavedState = c0327n;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0327n c0327n = new C0327n(super.onSaveInstanceState());
        c0327n.f1579a = getScrollY();
        return c0327n;
    }

    @Override // android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        C0320i0 c0320i0;
        super.onScrollChanged(i11, i12, i13, i14);
        updateFastScrollState();
        if (canOverScroll() && i12 != i14 && (c0320i0 = this.mGoToTopController) != null) {
            c0320i0.m872m(i12 - i14);
        }
        C0320i0 c0320i1 = this.mGoToTopController;
        if (c0320i1 != null) {
            c0320i1.m866g();
        }
        InterfaceC0326m interfaceC0326m = this.mOnScrollChangeListener;
        NestedScrollView nestedScrollView = this;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        int i18 = i14;
        if (interfaceC0326m != null) {
            interfaceC0326m.mo881a(nestedScrollView, i15, i16, i17, i18);
        }
        List<InterfaceC0326m> list = nestedScrollView.mOnScrollChangeListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                int i19 = i18;
                int i21 = i17;
                int i22 = i16;
                int i23 = i15;
                NestedScrollView nestedScrollView2 = nestedScrollView;
                nestedScrollView.mOnScrollChangeListeners.get(size).mo881a(nestedScrollView2, i23, i22, i21, i19);
                nestedScrollView = nestedScrollView2;
                i15 = i23;
                i16 = i22;
                i17 = i21;
                i18 = i19;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        View viewFindFocus = findFocus();
        if (viewFindFocus == null || this == viewFindFocus || !isWithinDeltaOfScreen(viewFindFocus, 0, i14)) {
            return;
        }
        viewFindFocus.getDrawingRect(this.mTempRect);
        offsetDescendantRectToMyCoords(viewFindFocus, this.mTempRect);
        doScrollY(computeScrollDeltaToGetChildRectOnScreen(this.mTempRect));
    }

    @Override // p083d4.InterfaceC3885j
    public boolean onStartNestedScroll(View view, View view2, int i11, int i12) {
        return (i11 & 2) != 0;
    }

    @Override // p083d4.InterfaceC3885j
    public void onStopNestedScroll(View view, int i11) {
        if (i11 == 0 && view == this.mSeslNestedTouchTarget) {
            this.mSeslNestedTouchTarget = null;
        }
        C3891l c3891l = this.mParentHelper;
        if (i11 == 1) {
            c3891l.f20456b = 0;
        } else {
            c3891l.f20455a = 0;
        }
        stopNestedScroll(i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        NestedScrollView nestedScrollView;
        ViewParent parent;
        initVelocityTrackerIfNotExists();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mNestedYOffset = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(0.0f, this.mNestedYOffset);
        if (actionMasked == 0) {
            nestedScrollView = this;
            if (nestedScrollView.getChildCount() == 0) {
                return false;
            }
            if (nestedScrollView.mIsBeingDragged && (parent = nestedScrollView.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!nestedScrollView.mScroller.isFinished()) {
                nestedScrollView.abortAnimatedScroll();
            }
            nestedScrollView.initializeTouchDrag((int) motionEvent.getY(), motionEvent.getPointerId(0));
        } else if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    Log.e(TAG, "Invalid pointerId=" + this.mActivePointerId + " in onTouchEvent");
                } else {
                    int y6 = (int) motionEvent.getY(iFindPointerIndex);
                    int i11 = this.mLastMotionY - y6;
                    int iReleaseVerticalGlow = i11 - releaseVerticalGlow(i11, motionEvent.getX(iFindPointerIndex));
                    if (!this.mIsBeingDragged && Math.abs(iReleaseVerticalGlow) > this.mTouchSlop) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.mIsBeingDragged = true;
                        iReleaseVerticalGlow = iReleaseVerticalGlow > 0 ? iReleaseVerticalGlow - this.mTouchSlop : iReleaseVerticalGlow + this.mTouchSlop;
                    }
                    int i12 = iReleaseVerticalGlow;
                    if (this.mIsBeingDragged) {
                        nestedScrollView = this;
                        int iScrollBy = nestedScrollView.scrollBy(i12, 1, motionEvent, (int) motionEvent.getX(iFindPointerIndex), 0, false);
                        nestedScrollView.mLastMotionY = y6 - iScrollBy;
                        nestedScrollView.mNestedYOffset += iScrollBy;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.mIsBeingDragged && getChildCount() > 0 && this.mScroller.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                endTouchDrag();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.mLastMotionY = (int) motionEvent.getY(actionIndex);
                this.mActivePointerId = motionEvent.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                onSecondaryPointerUp(motionEvent);
                this.mLastMotionY = (int) motionEvent.getY(motionEvent.findPointerIndex(this.mActivePointerId));
            }
            nestedScrollView = this;
        } else {
            nestedScrollView = this;
            VelocityTracker velocityTracker = nestedScrollView.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, nestedScrollView.mMaximumVelocity);
            int yVelocity = (int) velocityTracker.getYVelocity(nestedScrollView.mActivePointerId);
            if (Math.abs(yVelocity) >= nestedScrollView.mMinimumVelocity) {
                if (!nestedScrollView.edgeEffectFling(yVelocity)) {
                    int i13 = -yVelocity;
                    float f11 = i13;
                    if (!nestedScrollView.dispatchNestedPreFling(0.0f, f11)) {
                        nestedScrollView.dispatchNestedFling(0.0f, f11, true);
                        nestedScrollView.fling(i13);
                    }
                }
            } else if (nestedScrollView.mScroller.springBack(nestedScrollView.getScrollX(), nestedScrollView.getScrollY(), 0, 0, 0, nestedScrollView.getScrollRange())) {
                nestedScrollView.postInvalidateOnAnimation();
            }
            nestedScrollView.endTouchDrag();
        }
        VelocityTracker velocityTracker2 = nestedScrollView.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    public boolean overScrollByCompat(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z9) {
        boolean z11;
        boolean z12;
        int i19;
        int overScrollMode = getOverScrollMode();
        boolean z13 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z14 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z15 = overScrollMode == 0 || (overScrollMode == 1 && z13);
        boolean z16 = overScrollMode == 0 || (overScrollMode == 1 && z14);
        int i21 = i13 + i11;
        int i22 = !z15 ? 0 : i17;
        int i23 = i14 + i12;
        int i24 = !z16 ? 0 : i18;
        int i25 = -i22;
        int i26 = i22 + i15;
        int i27 = -i24;
        int i28 = i24 + i16;
        if (i21 > i26) {
            i21 = i26;
            z11 = true;
        } else if (i21 < i25) {
            z11 = true;
            i21 = i25;
        } else {
            z11 = false;
        }
        if (i23 > i28) {
            i23 = i28;
            z12 = true;
        } else if (i23 < i27) {
            z12 = true;
            i23 = i27;
        } else {
            z12 = false;
        }
        if (!z12 || hasNestedScrollingParent(1)) {
            i19 = i21;
        } else {
            int i29 = i21;
            this.mScroller.springBack(i29, i23, 0, 0, 0, getScrollRange());
            i19 = i29;
        }
        onOverScrolled(i19, i23, z11, z12);
        return z11 || z12;
    }

    public boolean pageScroll(int i11) {
        boolean z9 = i11 == 130;
        int height = getHeight();
        if (z9) {
            this.mTempRect.top = getScrollY() + height;
            int childCount = getChildCount();
            if (childCount > 0) {
                View childAt = getChildAt(childCount - 1);
                int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
                Rect rect = this.mTempRect;
                if (rect.top + height > paddingBottom) {
                    rect.top = paddingBottom - height;
                }
            }
        } else {
            this.mTempRect.top = getScrollY() - height;
            Rect rect2 = this.mTempRect;
            if (rect2.top < 0) {
                rect2.top = 0;
            }
        }
        Rect rect3 = this.mTempRect;
        int i12 = rect3.top;
        int i13 = height + i12;
        rect3.bottom = i13;
        return scrollAndFocus(i11, i12, i13);
    }

    public void removeOnScrollChangeListener(InterfaceC0326m interfaceC0326m) {
        List<InterfaceC0326m> list = this.mOnScrollChangeListeners;
        if (list != null) {
            list.remove(interfaceC0326m);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (this.mIsLayoutDirty) {
            this.mChildToScrollTo = view2;
        } else {
            scrollToChild(view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z9) {
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        return scrollToChildRect(rect, z9);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z9) {
        if (z9) {
            recycleVelocityTracker();
        }
        super.requestDisallowInterceptTouchEvent(z9);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mIsLayoutDirty = true;
        super.requestLayout();
    }

    @Override // android.view.View
    public void scrollTo(int i11, int i12) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int iClamp = clamp(i11, width, width2);
            int iClamp2 = clamp(i12, height, height2);
            if (iClamp == getScrollX() && iClamp2 == getScrollY()) {
                return;
            }
            super.scrollTo(iClamp, iClamp2);
        }
    }

    public void seslClearBottomFadingEdgeOverrides() {
        seslSetBottomFadingEdgeOverrides(null);
    }

    public void seslClearTopFadingEdgeOverrides() {
        seslSetTopFadingEdgeOverrides(null);
    }

    public void seslForceBottomFadingEdgeClamped(int i11) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        c1543n.getClass();
        c1543n.f6275g = Math.max(0, i11);
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslForceTopFadingEdgeClamped(int i11) {
        this.mFadingEdgeHelper.mo3412a(i11);
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public Rect seslGetAvailableBounds() {
        return getEffectiveAvailableBounds();
    }

    public int seslGetBottomScrollOffset() {
        return ((C1543n) this.mFadingEdgeHelper).f6283o;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public int seslGetGoToTopBottomPadding() {
        int i11 = this.mGoToTopBottomPadding;
        return i11 != -1 ? i11 : seslGetGoToTopDefaultBottomPadding();
    }

    public boolean seslGetGoToTopBounds(int i11, Rect rect) {
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 == null || !c0320i0.m870k()) {
            return false;
        }
        c0320i0.m865f(i11, rect);
        return true;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public int seslGetGoToTopDefaultBottomPadding() {
        return getGoToTopDefaultBottomPaddingResource();
    }

    public int seslGetHoverBottomPadding() {
        return this.mHoverBottomAreaHeight;
    }

    public int seslGetHoverTopPadding() {
        return this.mHoverTopAreaHeight;
    }

    public float seslGetTopFadingEdgeScrollOffsetMultiplier() {
        return ((C1543n) this.mFadingEdgeHelper).f6258D;
    }

    public void seslHideBottomFadingEdge(boolean z9) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        if (c1543n.f6291w != z9) {
            c1543n.f6291w = z9;
            View view = c1543n.f6281m;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslHideGoToTop() {
        ((C1543n) this.mFadingEdgeHelper).m3427k(false);
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null && c0320i0.f1540g && c0320i0.f1545l == EnumC0306b0.SHOWN) {
            c0320i0.m861b(EnumC0306b0.NONE);
        }
    }

    public void seslHideGoToTopImmediately() {
        EnumC0306b0 enumC0306b0;
        ((C1543n) this.mFadingEdgeHelper).m3427k(false);
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            C0334u c0334u = c0320i0.f1547n;
            if (!c0320i0.f1540g || (enumC0306b0 = c0320i0.f1545l) == EnumC0306b0.PRESSED) {
                return;
            }
            EnumC0306b0 enumC0306b1 = EnumC0306b0.NONE;
            if (enumC0306b0 != enumC0306b1 || c0334u.f1588a == 1) {
                ((C0009b) c0320i0.f1538e).m28M(c0320i0.f1557x);
                ((C0009b) c0320i0.f1538e).m28M(c0320i0.f1555v);
                ((C0009b) c0320i0.f1538e).m28M(c0320i0.f1556w);
                ValueAnimator valueAnimator = c0334u.f1589b;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                }
                ValueAnimator valueAnimator2 = c0334u.f1589b;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                SpringAnimation springAnimation = c0334u.f1590c;
                if (springAnimation != null) {
                    springAnimation.mo1236c();
                }
                c0334u.m882a(0);
                c0320i0.f1543j.setAlpha(0.0f);
                c0320i0.f1543j.setScaleX(0.94f);
                c0320i0.f1543j.setScaleY(0.94f);
                c0320i0.f1543j.setPressed(false);
                c0320i0.f1545l = enumC0306b1;
                enumC0306b1.mo850a(c0320i0);
                c0320i0.m877r(c0320i0.f1545l);
                c0320i0.m860a();
                c0320i0.f1546m = c0320i0.f1545l;
            }
        }
    }

    public void seslHideTopFadingEdge(boolean z9) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        if (c1543n.f6290v != z9) {
            c1543n.f6290v = z9;
            View view = c1543n.f6281m;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public boolean seslIsFadingEdgeEnabled() {
        return ((C1543n) this.mFadingEdgeHelper).f6273e;
    }

    public boolean seslIsNestedScrollbarDragEnabled() {
        return this.mSeslNestedScrollbarDragConnections > 0;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public boolean seslIsNestedScrollbarDragging() {
        if (this.mSeslNestedScrollbarDragging) {
            return true;
        }
        InterfaceC0322j0 interfaceC0322j0 = this.mSeslNestedTouchTarget;
        return interfaceC0322j0 != null && interfaceC0322j0.seslIsNestedScrollbarDragging();
    }

    public void seslRegisterNestedScrollbarDrag() {
        this.mSeslNestedScrollbarDragConnections++;
    }

    public void seslSetAllowTopFadingEdgeWithoutEdgeToEdge(boolean z9) {
        ((C1543n) this.mFadingEdgeHelper).f6256B = z9;
    }

    public void seslSetAvailableBounds(Rect rect) {
        this.mAvailableBounds = rect;
    }

    public void seslSetBottomFadingEdgeOverrides(AbstractC1533d abstractC1533d) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        c1543n.f6271c.getClass();
        if (c1543n.f6273e && !c1543n.f6287s) {
            C1538i c1538i = c1543n.f6267M;
            C1540k c1540k = c1543n.f6263I;
            c1538i.m3416b((c1543n.f6293y && c1543n.f6255A) ? c1540k.f6246f : c1540k.f6245e, true);
            c1543n.f6268N.m3416b(c1543n.m3419c(), true);
            c1543n.m3430n(true);
            View view = c1543n.f6281m;
            if (view != null) {
                view.invalidate();
            }
        }
        invalidate();
    }

    public void seslSetBottomHoverScrollWithAppBar(boolean z9) {
        this.mIsBottomHoverScrollWithAppBarEnabled = z9;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetBottomScrollOffset(int i11) {
        InterfaceC1535f interfaceC1535f = this.mFadingEdgeHelper;
        if (((C1543n) interfaceC1535f).f6283o != i11) {
            ((C1543n) interfaceC1535f).f6283o = i11;
            invalidate();
        }
    }

    public void seslSetFadingEdgeColor(int i11) {
        ((C1543n) this.mFadingEdgeHelper).m3428l(i11, new RunnableC0253k(this, 1));
        invalidate();
    }

    public void seslSetFadingEdgeEnabled(final boolean z9, final int i11, final int i12) {
        applyFadingEdge(z9, new Runnable() { // from class: androidx.core.widget.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f1558a.lambda$seslSetFadingEdgeEnabled$0(z9, i11, i12);
            }
        });
    }

    public void seslSetFadingEdgeWindowBottomAlignment(boolean z9) {
        ((C1543n) this.mFadingEdgeHelper).f6257C = z9;
    }

    public void seslSetFillHorizontalPaddingEnabled(boolean z9, int i11) {
        this.mDrawHorizontalPadding = z9;
        int dimensionPixelOffset = z9 ? getResources().getDimensionPixelOffset(com.samsung.android.app.smartcapture.R.dimen.sesl_nestedscrollview_system_scroller_vertical_padding) : 0;
        this.mScrollbarTopPadding = dimensionPixelOffset;
        this.mScrollbarBottomPadding = dimensionPixelOffset;
        updateScrollbarVerticalPadding();
        this.mRectPaint.setColor(i11);
    }

    public void seslSetForceLegacyFadingEdgeXfermode(boolean z9) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        c1543n.f6262H = z9;
        c1543n.f6271c.f6307g = z9;
    }

    public void seslSetGoToTopBlurEnabled(boolean z9) {
        this.mGoToTopBlurEnabled = z9;
        this.mHasGoToTopBlurEnabled = true;
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m873n(z9, isLightTheme(this.mContext));
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetGoToTopBottomPadding(int i11) {
        if (i11 < 0) {
            return;
        }
        this.mGoToTopBottomPadding = i11;
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m874o(i11);
        }
    }

    public void seslSetGoToTopEnabled(boolean z9) {
        seslSetGoToTopEnabled(z9, isLightTheme(this.mContext));
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetGoToTopSuppressed(boolean z9) {
        this.mGoToTopSuppressed = z9;
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.f1541h = z9;
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetHoverBottomPadding(int i11) {
        int iMax = Math.max(0, i11);
        if (this.mHoverBottomAreaHeight != iMax) {
            this.mHoverBottomAreaHeight = iMax;
        }
    }

    public void seslSetHoverScrollEnabled(boolean z9) {
        this.mHoverScrollEnabled = z9;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetHoverTopPadding(int i11) {
        int iMax = Math.max(0, i11);
        if (this.mHoverTopAreaHeight != iMax) {
            this.mHoverTopAreaHeight = iMax;
        }
    }

    public void seslSetOnFastScrollListener(InterfaceC0328o interfaceC0328o) {
        this.mOnFastScrollListener = interfaceC0328o;
    }

    public void seslSetOnGoToTopClickListener(InterfaceC0329p interfaceC0329p) {
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetScrollBarBottomOffset(int i11) {
        int i12 = i11 - this.mScrollBarTopOffset;
        if (this.mScrollBarBottomOffset != i12) {
            this.mScrollBarBottomOffset = Math.max(i12, 0);
            updateScrollbarVerticalPadding();
        }
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetScrollBarTopOffset(int i11) {
        if (this.mScrollBarTopOffset != i11) {
            this.mScrollBarTopOffset = Math.max(i11, 0);
            updateScrollbarVerticalPadding();
        }
    }

    public void seslSetScrollbarVerticalPadding(int i11, int i12) {
        this.mScrollbarTopPadding = i11;
        this.mScrollbarBottomPadding = i12;
        updateScrollbarVerticalPadding();
    }

    public void seslSetTopFadingEdgeOverrides(AbstractC1545p abstractC1545p) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        C1544o c1544o = c1543n.f6271c;
        C1540k c1540k = c1543n.f6263I;
        c1544o.getClass();
        if (c1543n.f6273e && !c1543n.f6287s) {
            c1543n.f6265K.m3416b((c1543n.f6292x && c1543n.f6294z) ? c1540k.f6242b : c1540k.f6241a, true);
            c1543n.f6266L.m3416b((c1543n.f6292x && c1543n.f6294z) ? c1540k.f6244d : c1540k.f6243c, true);
            c1543n.m3431o(true);
            View view = c1543n.f6281m;
            if (view != null) {
                view.invalidate();
            }
        }
        invalidate();
    }

    public void seslSetTopFadingEdgeScrollOffsetMultiplier(float f11) {
        C1543n c1543n = (C1543n) this.mFadingEdgeHelper;
        if (f11 < 0.0f) {
            c1543n.getClass();
        } else if (c1543n.f6258D != f11) {
            c1543n.f6258D = f11;
            View view = c1543n.f6281m;
            if (view != null) {
                view.invalidate();
            }
        }
        invalidate();
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslShowGoToTop() {
        ((C1543n) this.mFadingEdgeHelper).m3427k(true);
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m876q();
        }
    }

    public void seslSmoothScrollToWithNestedScrolling(int i11, int i12) {
        smoothScrollTo(i11, i12, true);
    }

    public void seslUnregisterNestedScrollbarDrag() {
        int i11 = this.mSeslNestedScrollbarDragConnections;
        if (i11 == 0) {
            return;
        }
        int i12 = i11 - 1;
        this.mSeslNestedScrollbarDragConnections = i12;
        if (i12 == 0) {
            stopNestedScrollbarDrag();
        }
    }

    public void seslUpdateGoToTopBlur() {
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            c0320i0.m868i();
        }
    }

    public void setFillViewport(boolean z9) {
        if (z9 != this.mFillViewport) {
            this.mFillViewport = z9;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z9) {
        C3882i c3882i = this.mChildHelper;
        if (c3882i.f20450d) {
            ViewGroup viewGroup = c3882i.f20449c;
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            AbstractC3880h0.m11281k(viewGroup);
        }
        c3882i.f20450d = z9;
    }

    public void setOnScrollChangeListener(InterfaceC0326m interfaceC0326m) {
        this.mOnScrollChangeListener = interfaceC0326m;
    }

    public void setSmoothScrollingEnabled(boolean z9) {
        this.mSmoothScrollingEnabled = z9;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return true;
    }

    public final void smoothScrollBy(int i11, int i12) {
        smoothScrollBy(i11, i12, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, false);
    }

    public final void smoothScrollTo(int i11, int i12) {
        smoothScrollTo(i11, i12, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, false);
    }

    public boolean startNestedScroll(int i11, int i12) {
        return this.mChildHelper.m11288f(i11, i12);
    }

    @Override // p083d4.InterfaceC3879h
    public void stopNestedScroll(int i11) {
        this.mChildHelper.m11289g(i11);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.nestedScrollViewStyle);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i11, int i12, int[] iArr) {
        onNestedPreScroll(view, i11, i12, iArr, 0);
    }

    @Override // p083d4.InterfaceC3885j
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14, int i15) {
        onNestedScrollInternal(i14, i15, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i11) {
        return onStartNestedScroll(view, view2, i11, 0);
    }

    public int scrollBy(int i11, int i12, MotionEvent motionEvent, int i13, int i14, boolean z9) {
        int i15;
        int i16;
        VelocityTracker velocityTracker;
        if (i14 == 1) {
            startNestedScroll(2, i14);
        }
        boolean z11 = false;
        if (dispatchNestedPreScroll(0, i11, this.mScrollConsumed, this.mScrollOffset, i14)) {
            int i17 = i11 - this.mScrollConsumed[1];
            i16 = this.mScrollOffset[1];
            i15 = i17;
        } else {
            i15 = i11;
            i16 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        boolean z12 = canOverScroll() && !z9;
        int i18 = i15;
        boolean z13 = overScrollByCompat(0, i15, 0, scrollY, 0, scrollRange, 0, 0, true) && !hasNestedScrollingParent(i14);
        int scrollY2 = getScrollY() - scrollY;
        if (motionEvent != null && scrollY2 != 0) {
            ((ScrollFeedbackProvider) getScrollFeedbackProvider().f20467a.f33b).onScrollProgress(motionEvent.getDeviceId(), motionEvent.getSource(), i12, scrollY2);
        }
        int[] iArr = this.mScrollConsumed;
        iArr[1] = 0;
        dispatchNestedScroll(0, scrollY2, 0, i18 - scrollY2, this.mScrollOffset, i14, iArr);
        int i19 = i16 + this.mScrollOffset[1];
        int i21 = i18 - this.mScrollConsumed[1];
        int i22 = scrollY + i21;
        if (i22 < 0) {
            if (z12) {
                AbstractC4283f.m11752c(this.mEdgeGlowTop, (-i21) / getHeight(), i13 / getWidth());
                if (motionEvent != null) {
                    getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i12, true);
                }
                if (!this.mEdgeGlowBottom.isFinished()) {
                    this.mEdgeGlowBottom.onRelease();
                }
            }
        } else if (i22 > scrollRange && z12) {
            AbstractC4283f.m11752c(this.mEdgeGlowBottom, i21 / getHeight(), 1.0f - (i13 / getWidth()));
            if (motionEvent != null) {
                getScrollFeedbackProvider().m11327a(motionEvent.getDeviceId(), motionEvent.getSource(), i12, false);
            }
            if (!this.mEdgeGlowTop.isFinished()) {
                this.mEdgeGlowTop.onRelease();
            }
        }
        if (this.mEdgeGlowTop.isFinished() && this.mEdgeGlowBottom.isFinished()) {
            z11 = z13;
        } else {
            postInvalidateOnAnimation();
        }
        if (z11 && i14 == 0 && (velocityTracker = this.mVelocityTracker) != null) {
            velocityTracker.clear();
        }
        if (i14 == 1) {
            stopNestedScroll(i14);
            this.mEdgeGlowTop.onRelease();
            this.mEdgeGlowBottom.onRelease();
        }
        return i19;
    }

    @Override // androidx.core.widget.InterfaceC0322j0
    public void seslSetAvailableBounds(Rect rect, boolean z9) {
        this.mAvailableBounds = rect;
    }

    public void seslSetFadingEdgeEnabled(boolean z9) {
        applyFadingEdge(z9, new RunnableC0315g(this, 0, z9));
    }

    public void seslSetGoToTopEnabled(boolean z9, boolean z11) {
        if (z9) {
            ensureGoToTopController();
        }
        post(this.mCheckGoToTopAndAutoScrollCondition);
        C0320i0 c0320i0 = this.mGoToTopController;
        if (c0320i0 != null) {
            boolean z12 = c0320i0.f1540g;
            int i11 = 0;
            if (z12 && c0320i0.f1550q != z11 && z12) {
                c0320i0.m864e();
                c0320i0.f1540g = false;
            }
            c0320i0.f1550q = z11;
            if (!c0320i0.m870k()) {
                C0335v c0335v = c0320i0.f1539f;
                c0320i0.f1542i = z11 ? c0335v.f1594a : c0335v.f1595b;
                C0318h0 c0318h0 = new C0318h0(((NestedScrollView) ((C0009b) c0320i0.f1538e).f33b).mContext);
                c0320i0.f1543j = c0318h0;
                c0318h0.setWindowLocationProvider(new C0254l(3, c0320i0));
                c0320i0.f1543j.setImageDrawable(c0320i0.f1542i);
            }
            C0318h0 c0318h1 = c0320i0.f1543j;
            int i12 = 2;
            if (c0318h1 != null && z9 != c0320i0.f1540g) {
                c0320i0.f1540g = z9;
                if (z9) {
                    c0318h1.setAlpha(0.0f);
                    ((NestedScrollView) ((C0009b) c0320i0.f1538e).f33b).getOverlay().add(c0320i0.f1543j);
                    c0320i0.m873n(true, z11);
                    C0334u c0334u = c0320i0.f1547n;
                    C0318h0 c0318h2 = c0320i0.f1543j;
                    boolean z13 = c0320i0.f1582a;
                    RunnableC0336w runnableC0336w = new RunnableC0336w(c0320i0, i12);
                    c0334u.f1592e = z13;
                    c0334u.f1593f = runnableC0336w;
                    if (c0334u.f1589b == null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        c0334u.f1589b = valueAnimator;
                        PathInterpolator pathInterpolator = AbstractC0331r.f1583a;
                        String strM21123a = AbstractC11818n8.m21123a("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG");
                        if (strM21123a == null) {
                            strM21123a = "false";
                        }
                        valueAnimator.setDuration("false".equals(strM21123a) ? 80 : 150);
                        c0334u.f1589b.setInterpolator(AbstractC0331r.f1583a);
                        c0334u.f1589b.addUpdateListener(new C0332s(i11, c0318h2));
                    }
                    if (c0334u.f1590c == null) {
                        C7476g c7476g = new C7476g();
                        c7476g.m16001a(0.65f);
                        c7476g.m16002b(650.0f);
                        SpringAnimation springAnimation = new SpringAnimation(new C4946c(4));
                        c0334u.f1590c = springAnimation;
                        springAnimation.m1240h(9400.0f);
                        SpringAnimation springAnimation2 = c0334u.f1590c;
                        springAnimation2.f1774u = c7476g;
                        springAnimation2.m1235b(new C0193e(c0318h2, i12));
                    }
                } else {
                    c0320i0.m864e();
                }
            }
            if (!z9) {
                this.mGoToTopController.f1548o = null;
            } else {
                this.mGoToTopController.f1548o = new C0254l(i12, this);
                applyGoToTopSettings(z11);
            }
        }
    }

    public final void smoothScrollBy(int i11, int i12, int i13) {
        smoothScrollBy(i11, i12, i13, false);
    }

    public final void smoothScrollTo(int i11, int i12, int i13) {
        smoothScrollTo(i11, i12, i13, false);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i11) {
        return startNestedScroll(i11, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public NestedScrollView(Context context, AttributeSet attributeSet, int i11) {
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        super(context, attributeSet, i11);
        this.mTempRect = new Rect();
        this.mIsLayoutDirty = true;
        this.mIsLaidOut = false;
        this.mChildToScrollTo = null;
        this.mIsBeingDragged = false;
        this.mSmoothScrollingEnabled = true;
        this.mActivePointerId = -1;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mSeslScrollingByScrollbar = false;
        this.mHoverScrollSpeed = 0;
        this.mGoToTopBottomPadding = -1;
        this.mGoToTopDefaultBottomPaddingResId = 0;
        this.mGoToTopSuppressed = false;
        this.mGoToTopBlurEnabled = false;
        this.mHasGoToTopBlurEnabled = false;
        this.mGoToTopHost = new C0009b(1, this);
        this.SINE_IN_OUT_70 = new PathInterpolator(0.33f, 0.0f, 0.3f, 1.0f);
        this.mDrawHorizontalPadding = false;
        Paint paint = new Paint();
        this.mRectPaint = paint;
        this.mScrollbarTopPadding = 0;
        this.mScrollbarBottomPadding = 0;
        this.mIsSupportHoverScroll = false;
        this.mHoverScrollEnabled = true;
        this.mHoverScrollStateChanged = false;
        this.mHoverAreaEnter = false;
        this.mNeedsHoverScroll = false;
        this.mHoverTopAreaHeight = 0;
        this.mHoverBottomAreaHeight = 0;
        this.mHoverDefaultTopAreaHeight = 0;
        this.mHoverDefaultBottomAreaHeight = 0;
        this.mHoverScrollDirection = -1;
        this.mHoverRecognitionDurationTime = 0L;
        this.mHoverRecognitionCurrentTime = 0L;
        this.mHoverRecognitionStartTime = 0L;
        this.mHoverScrollTimeInterval = 300L;
        this.mHoverScrollStartTime = 0L;
        this.mIsHoverOverscrolled = false;
        this.mInitialTopOffsetOfScreen = 0;
        this.mHasNestedScrollRange = false;
        this.mWindowOffsets = new int[2];
        this.mRemainNestedScrollRange = 0;
        this.mNestedScrollRange = 0;
        this.mIsBottomHoverScrollWithAppBarEnabled = false;
        this.mScrollBarTopOffset = 0;
        this.mScrollBarBottomOffset = 0;
        this.mNaviBarTop = -1;
        this.mScrollInfoProvider = new C8642l(2, this);
        C0323k c0323k = new C0323k(this);
        this.mDifferentialMotionFlingTarget = c0323k;
        this.mDifferentialMotionFlingController = new C3864c(getContext(), c0323k);
        this.mAvailableBounds = null;
        this.mDebugDrawAvailRect = false;
        this.mOnLayoutChangeListener = new ViewOnLayoutChangeListenerC0319i(0, this);
        this.mCheckGoToTopAndAutoScrollCondition = new RunnableC0209u(4, this);
        this.mContext = context;
        this.mDebugDrawAvailRect = AbstractC11771j9.m21082b(KEY_DEBUG_AVAIL_RECT);
        if (AbstractC12540nb.m22060a()) {
            edgeEffect = AbstractC0307c.m852a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.mEdgeGlowTop = edgeEffect;
        if (AbstractC12540nb.m22060a()) {
            edgeEffect2 = AbstractC0307c.m852a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.mEdgeGlowBottom = edgeEffect2;
        this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        initScrollView();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SCROLLVIEW_STYLEABLE, i11, 0);
        setFillViewport(typedArrayObtainStyledAttributes.getBoolean(0, false));
        typedArrayObtainStyledAttributes.recycle();
        this.mParentHelper = new C3891l();
        this.mChildHelper = new C3882i(this);
        setNestedScrollingEnabled(true);
        AbstractC3898n0.m11322h(this, ACCESSIBILITY_DELEGATE);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mFadingEdgeHelper = new C1543n(this.mContext);
    }

    private void smoothScrollBy(int i11, int i12, int i13, boolean z9) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.mLastScroll > 250) {
            boolean zIsFloatingGoToTopScrollRequest = isFloatingGoToTopScrollRequest(i12);
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            getHeight();
            getPaddingTop();
            getPaddingBottom();
            int scrollY = getScrollY();
            int iMax = Math.max(0, Math.min(i12 + scrollY, Math.max(0, height))) - scrollY;
            if (zIsFloatingGoToTopScrollRequest) {
                iMax -= this.mAvailableBounds.top;
            }
            this.mScroller.startScroll(getScrollX(), scrollY, 0, iMax, i13);
            runAnimatedScroll(z9);
        } else {
            if (!this.mScroller.isFinished()) {
                abortAnimatedScroll();
            }
            scrollBy(i11, i12);
        }
        this.mLastScroll = AnimationUtils.currentAnimationTimeMillis();
    }

    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr, int i15) {
        return this.mChildHelper.m11286d(i11, i12, i13, i14, iArr, i15, null);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i11, int i12, int i13, int i14) {
        onNestedScrollInternal(i14, 0, null);
    }

    public void seslSetFadingEdgeEnabled(final boolean z9, final boolean z11) {
        applyFadingEdge(z9, new Runnable() { // from class: androidx.core.widget.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f1563a.lambda$seslSetFadingEdgeEnabled$2(z9, z11);
            }
        });
    }

    public void smoothScrollTo(int i11, int i12, boolean z9) {
        smoothScrollTo(i11, i12, LlmServiceConst.Error.Code.DEVICE_EXCEED_RATE_LIMIT, z9);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        if (getChildCount() <= 0) {
            super.addView(view, i11);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i11, int i12, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i11, i12, iArr, iArr2, 0);
    }

    public void seslSetFadingEdgeEnabled(final boolean z9, final boolean z11, final boolean z12) {
        applyFadingEdge(z9, new Runnable() { // from class: androidx.core.widget.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f1569a.lambda$seslSetFadingEdgeEnabled$3(z9, z11, z12);
            }
        });
    }

    public void smoothScrollTo(int i11, int i12, int i13, boolean z9) {
        smoothScrollBy(i11 - getScrollX(), i12 - getScrollY(), i13, z9);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i11, int i12, int i13, int i14, int[] iArr) {
        return this.mChildHelper.m11286d(i11, i12, i13, i14, iArr, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i11) {
        onNestedScrollAccepted(view, view2, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i11, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.View
    public void scrollBy(int i11, int i12) {
        if (this.mSeslDispatchingScrollbarMove && i12 != 0) {
            this.mSeslDispatchingScrollbarMove = false;
            try {
                this.mSeslScrollbarDispatchedY += i12;
                int iDispatchScrollbarNestedPreScroll = i12 - dispatchScrollbarNestedPreScroll(i12);
                int scrollY = getScrollY();
                super.scrollBy(i11, iDispatchScrollbarNestedPreScroll);
                int scrollY2 = getScrollY() - scrollY;
                dispatchScrollbarNestedScroll(scrollY2, iDispatchScrollbarNestedPreScroll - scrollY2);
                return;
            } finally {
                this.mSeslDispatchingScrollbarMove = this.mSeslNestedScrollbarDragging;
            }
        }
        super.scrollBy(i11, i12);
    }
}
