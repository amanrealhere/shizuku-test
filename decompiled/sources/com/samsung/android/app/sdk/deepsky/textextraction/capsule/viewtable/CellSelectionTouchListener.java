package com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.widget.HorizontalScrollView;
import androidx.core.widget.NestedScrollView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p491v.RunnableC10523f1;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e*\u0001\"\b\u0000\u0018\u0000 72\u00020\u0001:\u00017B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u000fH\u0002J\b\u0010-\u001a\u00020*H\u0002J\b\u0010.\u001a\u00020\u0011H\u0002J(\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u0011H\u0002J\b\u00104\u001a\u00020*H\u0002J\b\u00105\u001a\u00020*H\u0002J\b\u00106\u001a\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#¨\u00068"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/CellSelectionTouchListener;", "Landroid/view/View$OnTouchListener;", "tableGridView", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;", "horizontalScrollView", "Landroid/widget/HorizontalScrollView;", "verticalScrollView", "Landroidx/core/widget/NestedScrollView;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridView;Landroid/widget/HorizontalScrollView;Landroidx/core/widget/NestedScrollView;)V", "longPressTimeoutMs", "", "touchSlop", "", "density", "", "isSelecting", "", "longPressArmed", "downX", "downY", "downCell", "Lkotlin/Pair;", "lastTouchX", "lastTouchY", "autoScrollScheduled", "lastTickTimeMs", "scrollRemainderX", "scrollRemainderY", "rowsContainer", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/TableGridLayout;", "longPressRunnable", "Ljava/lang/Runnable;", "autoScrollRunnable", "com/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/CellSelectionTouchListener$autoScrollRunnable$1", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/viewtable/CellSelectionTouchListener$autoScrollRunnable$1;", "onTouch", "v", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "extendSelectionAt", "", "localX", "localY", "scheduleAutoScrollIfNeeded", "tick", "edgeVelocity", "visible", "extent", "canScrollBack", "canScrollForward", "resetAutoScrollState", "cancelPendingLongPress", "finishSelecting", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CellSelectionTouchListener implements View.OnTouchListener {
    private final CellSelectionTouchListener$autoScrollRunnable$1 autoScrollRunnable;
    private boolean autoScrollScheduled;
    private final float density;
    private Pair downCell;
    private float downX;
    private float downY;
    private final HorizontalScrollView horizontalScrollView;
    private boolean isSelecting;
    private long lastTickTimeMs;
    private float lastTouchX;
    private float lastTouchY;
    private boolean longPressArmed;
    private final Runnable longPressRunnable;
    private final long longPressTimeoutMs;
    private final TableGridLayout rowsContainer;
    private float scrollRemainderX;
    private float scrollRemainderY;
    private final TableGridView tableGridView;
    private final int touchSlop;
    private final NestedScrollView verticalScrollView;

    /* JADX WARN: Type inference failed for: r3v3, types: [com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.CellSelectionTouchListener$autoScrollRunnable$1] */
    public CellSelectionTouchListener(TableGridView tableGridView, HorizontalScrollView horizontalScrollView, NestedScrollView verticalScrollView) {
        AbstractC6405j.m14278f(tableGridView, "tableGridView");
        AbstractC6405j.m14278f(horizontalScrollView, "horizontalScrollView");
        AbstractC6405j.m14278f(verticalScrollView, "verticalScrollView");
        this.tableGridView = tableGridView;
        this.horizontalScrollView = horizontalScrollView;
        this.verticalScrollView = verticalScrollView;
        this.longPressTimeoutMs = ViewConfiguration.getLongPressTimeout();
        this.touchSlop = ViewConfiguration.get(horizontalScrollView.getContext()).getScaledTouchSlop();
        this.density = horizontalScrollView.getContext().getResources().getDisplayMetrics().density;
        this.rowsContainer = tableGridView.getRowsContainer();
        this.longPressRunnable = new RunnableC10523f1(16, this);
        this.autoScrollRunnable = new Runnable() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.capsule.viewtable.CellSelectionTouchListener$autoScrollRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                this.this$0.autoScrollScheduled = false;
                if (this.this$0.isSelecting && this.this$0.tick()) {
                    this.this$0.autoScrollScheduled = true;
                    this.this$0.rowsContainer.postOnAnimation(this);
                }
            }
        };
    }

    private final void cancelPendingLongPress() {
        this.longPressArmed = false;
        this.rowsContainer.removeCallbacks(this.longPressRunnable);
    }

    private final float edgeVelocity(float visible, float extent, boolean canScrollBack, boolean canScrollForward) {
        float f11;
        float fMin = Math.min(this.density * 32.0f, 0.25f * extent);
        if (visible >= fMin || !canScrollBack) {
            float f12 = extent - fMin;
            if (visible <= f12 || !canScrollForward) {
                return 0.0f;
            }
            f11 = visible - f12;
        } else {
            f11 = fMin - visible;
        }
        float fM20595b = ((AbstractC11346v1.m20595b(f11 / ((this.density * 48.0f) + fMin), 0.0f, 1.0f) * 400.0f) + 100.0f) * this.density;
        return visible < fMin ? -fM20595b : fM20595b;
    }

    private final void extendSelectionAt(float localX, float localY) {
        Pair pairFindCellAt = this.tableGridView.findCellAt((int) localX, (int) localY);
        if (pairFindCellAt != null) {
            this.tableGridView.extendSelection(((Number) pairFindCellAt.f28131a).intValue(), ((Number) pairFindCellAt.f28132b).intValue());
        }
    }

    private final void finishSelecting() {
        this.isSelecting = false;
        resetAutoScrollState();
        this.rowsContainer.requestDisallowInterceptTouchEvent(false);
        this.tableGridView.finishSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void longPressRunnable$lambda$0(CellSelectionTouchListener cellSelectionTouchListener) {
        Pair pair = cellSelectionTouchListener.downCell;
        if (!cellSelectionTouchListener.longPressArmed || pair == null) {
            return;
        }
        cellSelectionTouchListener.isSelecting = true;
        cellSelectionTouchListener.longPressArmed = false;
        cellSelectionTouchListener.resetAutoScrollState();
        cellSelectionTouchListener.tableGridView.beginSelection(((Number) pair.f28131a).intValue(), ((Number) pair.f28132b).intValue());
        cellSelectionTouchListener.rowsContainer.requestDisallowInterceptTouchEvent(true);
    }

    private final void resetAutoScrollState() {
        this.lastTickTimeMs = 0L;
        this.scrollRemainderX = 0.0f;
        this.scrollRemainderY = 0.0f;
    }

    private final void scheduleAutoScrollIfNeeded() {
        if (this.autoScrollScheduled) {
            return;
        }
        this.autoScrollScheduled = true;
        this.rowsContainer.postOnAnimation(this.autoScrollRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean tick() {
        int scrollX;
        int scrollY;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        long j11 = this.lastTickTimeMs;
        long jM20597d = j11 == 0 ? 16L : AbstractC11346v1.m20597d(jCurrentAnimationTimeMillis - j11, 1L, 50L);
        this.lastTickTimeMs = jCurrentAnimationTimeMillis;
        float f11 = this.lastTouchX;
        boolean z9 = false;
        Rect rect = new Rect((int) f11, 0, (int) f11, 0);
        this.horizontalScrollView.offsetDescendantRectToMyCoords(this.rowsContainer, rect);
        float fEdgeVelocity = edgeVelocity(rect.left - this.horizontalScrollView.getScrollX(), this.horizontalScrollView.getWidth(), this.horizontalScrollView.canScrollHorizontally(-1), this.horizontalScrollView.canScrollHorizontally(1));
        float f12 = this.lastTouchY;
        Rect rect2 = new Rect(0, (int) f12, 0, (int) f12);
        this.verticalScrollView.offsetDescendantRectToMyCoords(this.rowsContainer, rect2);
        float fEdgeVelocity2 = edgeVelocity(rect2.top - this.verticalScrollView.getScrollY(), this.verticalScrollView.getHeight(), this.verticalScrollView.canScrollVertically(-1), this.verticalScrollView.canScrollVertically(1));
        if (fEdgeVelocity == 0.0f) {
            this.scrollRemainderX = 0.0f;
            scrollX = 0;
        } else {
            float f13 = ((fEdgeVelocity * jM20597d) / 1000.0f) + this.scrollRemainderX;
            int i11 = (int) f13;
            this.scrollRemainderX = f13 - i11;
            int scrollX2 = this.horizontalScrollView.getScrollX();
            this.horizontalScrollView.scrollBy(i11, 0);
            scrollX = this.horizontalScrollView.getScrollX() - scrollX2;
            this.lastTouchX += scrollX;
        }
        if (fEdgeVelocity2 == 0.0f) {
            this.scrollRemainderY = 0.0f;
            scrollY = 0;
        } else {
            float f14 = ((fEdgeVelocity2 * jM20597d) / 1000.0f) + this.scrollRemainderY;
            int i12 = (int) f14;
            this.scrollRemainderY = f14 - i12;
            int scrollY2 = this.verticalScrollView.getScrollY();
            this.verticalScrollView.scrollBy(0, i12);
            scrollY = this.verticalScrollView.getScrollY() - scrollY2;
            this.lastTouchY += scrollY;
        }
        if (scrollX != 0 || scrollY != 0) {
            extendSelectionAt(this.lastTouchX, this.lastTouchY);
        }
        if (this.isSelecting && (fEdgeVelocity != 0.0f || fEdgeVelocity2 != 0.0f)) {
            z9 = true;
        }
        if (!z9) {
            resetAutoScrollState();
        }
        return z9;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v5, MotionEvent event) {
        AbstractC6405j.m14278f(v5, "v");
        AbstractC6405j.m14278f(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.downX = event.getX();
            this.downY = event.getY();
            this.lastTouchX = event.getX();
            this.lastTouchY = event.getY();
            Pair pairFindCellAt = this.tableGridView.findCellAt((int) event.getX(), (int) event.getY());
            this.downCell = pairFindCellAt;
            if (pairFindCellAt == null) {
                return false;
            }
            this.longPressArmed = true;
            this.rowsContainer.postDelayed(this.longPressRunnable, this.longPressTimeoutMs);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.isSelecting) {
                    this.lastTouchX = event.getX();
                    float y6 = event.getY();
                    this.lastTouchY = y6;
                    extendSelectionAt(this.lastTouchX, y6);
                    scheduleAutoScrollIfNeeded();
                } else if (this.longPressArmed && (Math.abs(event.getX() - this.downX) > this.touchSlop || Math.abs(event.getY() - this.downY) > this.touchSlop)) {
                    cancelPendingLongPress();
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        cancelPendingLongPress();
        if (this.isSelecting) {
            finishSelecting();
        } else if (event.getActionMasked() == 1) {
            this.tableGridView.deselectIfNeeded();
        }
        return true;
    }
}
