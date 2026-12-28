package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import fj.RunnableC4750h;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003*\u0001\u001e\b\u0000\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0013\u001a\u00020\tJ\u0006\u0010\u0014\u001a\u00020\tJ\u0006\u0010\u0015\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\fJ\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\tJ\b\u0010\u001b\u001a\u00020\u001cH\u0002J\r\u0010\u001d\u001a\u00020\u001eH\u0002¢\u0006\u0002\u0010\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/HandleWindowHelper;", "", "context", "Landroid/content/Context;", "teView", "Landroid/view/View;", "drawHandles", "Lkotlin/Function1;", "Landroid/graphics/Canvas;", "", "shouldDrawHandles", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Landroid/view/View;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "windowManager", "Landroid/view/WindowManager;", "overlayView", "isActive", "show", "refreshPosition", "invalidate", "setActive", "active", "windowAlpha", "", "dismiss", "createLayoutParams", "Landroid/view/WindowManager$LayoutParams;", "createOverlayView", "com/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/HandleWindowHelper$createOverlayView$1", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/HandleWindowHelper$createOverlayView$1;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class HandleWindowHelper {
    private final Context context;
    private final Function1 drawHandles;
    private boolean isActive;
    private View overlayView;
    private final Function0 shouldDrawHandles;
    private final View teView;
    private final WindowManager windowManager;

    public HandleWindowHelper(Context context, View teView, Function1 drawHandles, Function0 shouldDrawHandles) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(teView, "teView");
        AbstractC6405j.m14278f(drawHandles, "drawHandles");
        AbstractC6405j.m14278f(shouldDrawHandles, "shouldDrawHandles");
        this.context = context;
        this.teView = teView;
        this.drawHandles = drawHandles;
        this.shouldDrawHandles = shouldDrawHandles;
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
    }

    private final WindowManager.LayoutParams createLayoutParams() {
        View rootView = this.teView.getRootView();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(rootView.getWidth(), rootView.getHeight(), 1000, 280, -3);
        layoutParams.token = this.teView.getWindowToken();
        layoutParams.gravity = 8388659;
        layoutParams.alpha = windowAlpha();
        return layoutParams;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.HandleWindowHelper$createOverlayView$1] */
    private final C21981 createOverlayView() {
        return new View(this.context) { // from class: com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.HandleWindowHelper.createOverlayView.1
            {
                setWillNotDraw(false);
            }

            @Override // android.view.View
            public void onDraw(Canvas canvas) {
                AbstractC6405j.m14278f(canvas, "canvas");
                if (((Boolean) HandleWindowHelper.this.shouldDrawHandles.invoke()).booleanValue()) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    getLocationOnScreen(iArr);
                    HandleWindowHelper.this.teView.getLocationOnScreen(iArr2);
                    float f11 = iArr2[0] - iArr[0];
                    float f12 = iArr2[1] - iArr[1];
                    canvas.save();
                    canvas.translate(f11, f12);
                    canvas.scale(HandleWindowHelper.this.teView.getScaleX(), HandleWindowHelper.this.teView.getScaleY());
                    HandleWindowHelper.this.drawHandles.invoke(canvas);
                    canvas.restore();
                }
            }
        };
    }

    private final float windowAlpha() {
        return this.isActive ? 1.0f : 0.0f;
    }

    public final void dismiss() {
        View view = this.overlayView;
        if (view == null) {
            return;
        }
        if (view.getParent() != null) {
            try {
                this.windowManager.removeViewImmediate(view);
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
        }
        this.overlayView = null;
    }

    public final void invalidate() {
        View view = this.overlayView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void refreshPosition() {
        View view = this.overlayView;
        if (view == null || view.getParent() == null || !this.teView.isAttachedToWindow()) {
            return;
        }
        View rootView = this.teView.getRootView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.width = rootView.getWidth();
        layoutParams2.height = rootView.getHeight();
        layoutParams2.x = 0;
        layoutParams2.y = 0;
        try {
            this.windowManager.updateViewLayout(view, layoutParams2);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
        view.invalidate();
    }

    public final void setActive(boolean active) {
        if (this.isActive == active) {
            return;
        }
        this.isActive = active;
        View view = this.overlayView;
        if (view == null || view.getParent() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        layoutParams2.alpha = windowAlpha();
        try {
            this.windowManager.updateViewLayout(view, layoutParams2);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }

    public final void show() {
        Object objM20541a;
        if (this.teView.isAttachedToWindow()) {
            View viewCreateOverlayView = this.overlayView;
            if (viewCreateOverlayView == null) {
                viewCreateOverlayView = createOverlayView();
                this.overlayView = viewCreateOverlayView;
            }
            if (viewCreateOverlayView.getParent() == null) {
                try {
                    this.windowManager.addView(viewCreateOverlayView, createLayoutParams());
                    objM20541a = Unit.f28134a;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                if (Result.m14262a(objM20541a) != null) {
                    return;
                }
            }
            viewCreateOverlayView.post(new RunnableC4750h(4, this));
        }
    }
}
