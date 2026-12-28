package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 12\u00020\u0001:\u00011BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\"\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u0014\u0010#\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u001c\u0010&\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0016\u00100\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010 ¨\u00062"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/PaneDragHelper;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "paneTopInWindow", "headerHeightPx", "Lkotlin/Function1;", "", "", "onFling", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/MotionEvent;", "down", "move", "dispatch", "handOver", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;Lkotlin/jvm/functions/Function1;)Z", "startTracking", "(Landroid/view/MotionEvent;)V", "clearPendingDown", "()V", "reset", "event", "dispatchTouchEvent", "(Landroid/view/MotionEvent;Lkotlin/jvm/functions/Function1;)Z", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "", "density", "F", "resizeAreaPx", "handOverYPx", "flingVelocityPx", "Landroid/view/ViewConfiguration;", "kotlin.jvm.PlatformType", "configuration", "Landroid/view/ViewConfiguration;", "touchSlop", "I", "Landroid/view/VelocityTracker;", "velocityTracker", "Landroid/view/VelocityTracker;", "pendingDown", "Landroid/view/MotionEvent;", "paneTop", "downY", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class PaneDragHelper {
    private final ViewConfiguration configuration;
    private final float density;
    private float downY;
    private final float flingVelocityPx;
    private final float handOverYPx;
    private final Function0 headerHeightPx;
    private final Function1 onFling;
    private int paneTop;
    private final Function0 paneTopInWindow;
    private MotionEvent pendingDown;
    private final float resizeAreaPx;
    private final int touchSlop;
    private VelocityTracker velocityTracker;

    public PaneDragHelper(Context context, Function0 paneTopInWindow, Function0 headerHeightPx, Function1 onFling) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(paneTopInWindow, "paneTopInWindow");
        AbstractC6405j.m14278f(headerHeightPx, "headerHeightPx");
        AbstractC6405j.m14278f(onFling, "onFling");
        this.paneTopInWindow = paneTopInWindow;
        this.headerHeightPx = headerHeightPx;
        this.onFling = onFling;
        float f11 = context.getResources().getDisplayMetrics().density;
        this.density = f11;
        this.resizeAreaPx = 25.0f * f11;
        this.handOverYPx = 22.5f * f11;
        this.flingVelocityPx = f11 * 500.0f;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.configuration = viewConfiguration;
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
    }

    private final void clearPendingDown() {
        MotionEvent motionEvent = this.pendingDown;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.pendingDown = null;
    }

    private final boolean handOver(MotionEvent down, MotionEvent move, Function1 dispatch) {
        MotionEvent motionEventObtain = MotionEvent.obtain(move);
        motionEventObtain.setAction(3);
        dispatch.invoke(motionEventObtain);
        motionEventObtain.recycle();
        startTracking(down);
        down.offsetLocation(0.0f, (this.paneTop + this.handOverYPx) - down.getY());
        dispatch.invoke(down);
        clearPendingDown();
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(move);
        }
        return ((Boolean) dispatch.invoke(move)).booleanValue();
    }

    private final void reset() {
        clearPendingDown();
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.velocityTracker = null;
    }

    private final void startTracking(MotionEvent down) {
        this.downY = down.getY();
        VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
        velocityTrackerObtain.addMovement(down);
        this.velocityTracker = velocityTrackerObtain;
    }

    public final boolean dispatchTouchEvent(MotionEvent event, Function1 dispatch) {
        AbstractC6405j.m14278f(event, "event");
        AbstractC6405j.m14278f(dispatch, "dispatch");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean zBooleanValue = ((Boolean) dispatch.invoke(event)).booleanValue();
                VelocityTracker velocityTracker = this.velocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(event);
                    velocityTracker.computeCurrentVelocity(1000, this.configuration.getScaledMaximumFlingVelocity());
                    float yVelocity = velocityTracker.getYVelocity();
                    if (Math.abs(event.getY() - this.downY) > this.touchSlop && Math.abs(yVelocity) >= this.flingVelocityPx) {
                        this.onFling.invoke(Boolean.valueOf(yVelocity < 0.0f));
                    }
                }
                reset();
                return zBooleanValue;
            }
            if (actionMasked == 2) {
                MotionEvent motionEvent = this.pendingDown;
                if (motionEvent != null) {
                    float fAbs = Math.abs(event.getX() - motionEvent.getX());
                    float fAbs2 = Math.abs(event.getY() - motionEvent.getY());
                    int i11 = this.touchSlop;
                    if (fAbs2 > i11 && fAbs2 > fAbs) {
                        return handOver(motionEvent, event, dispatch);
                    }
                    if (fAbs > i11) {
                        clearPendingDown();
                    }
                }
                VelocityTracker velocityTracker2 = this.velocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(event);
                }
            } else if (actionMasked == 3 || actionMasked == 5) {
                reset();
            }
        } else {
            reset();
            Integer num = (Integer) this.paneTopInWindow.invoke();
            if (num == null) {
                return ((Boolean) dispatch.invoke(event)).booleanValue();
            }
            int iIntValue = num.intValue();
            this.paneTop = iIntValue;
            float y6 = event.getY() - iIntValue;
            if (y6 >= 0.0f && y6 < this.resizeAreaPx) {
                startTracking(event);
            } else if (y6 >= this.resizeAreaPx && y6 < ((Number) this.headerHeightPx.invoke()).intValue()) {
                this.pendingDown = MotionEvent.obtain(event);
            }
        }
        return ((Boolean) dispatch.invoke(event)).booleanValue();
    }
}
