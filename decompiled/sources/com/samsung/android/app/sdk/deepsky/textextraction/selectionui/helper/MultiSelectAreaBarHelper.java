package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper;

import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.widget.ImageButton;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$dimen;
import com.samsung.android.app.sdk.deepsky.textextraction.R$id;
import com.samsung.android.app.sdk.deepsky.textextraction.R$layout;
import com.samsung.android.app.sdk.deepsky.textextraction.R$plurals;
import com.samsung.android.app.sdk.deepsky.textextraction.util.TaskBarUtils;
import com.samsung.android.sesl.visualeffect.lighteffects.common.runtimshader.ViewTreeObserverOnGlobalLayoutListenerC3093a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.RunnableC0129f;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00072\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b \u0010!J/\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u00020\u00102\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00102\u0006\u00102\u001a\u00020\t¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0010¢\u0006\u0004\b5\u0010\u0012J\r\u00106\u001a\u00020\u0010¢\u0006\u0004\b6\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00109R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00109R\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00109R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00108R\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001e\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00109¨\u0006H"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/helper/MultiSelectAreaBarHelper;", "", "Landroid/content/Context;", "context", "Landroid/view/View;", "teView", "Lkotlin/Function0;", "Landroid/graphics/RectF;", "imageRectProvider", "", "capsuleTopOnScreenProvider", "bottomMarginProvider", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/MultiSelectBarHorizontalPosition;", "horizontalPositionProvider", "<init>", "(Landroid/content/Context;Landroid/view/View;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "removeGlobalLayoutListener", "()V", "view", "updatePosition", "(Landroid/view/View;)V", "Landroid/graphics/Rect;", "windowBounds", "Lkotlin/Pair;", "", "resolveViewRange", "(Landroid/graphics/Rect;)Lkotlin/Pair;", "", "location", "imageRect", "viewRange", "resolveImageRange", "([ILandroid/graphics/RectF;Lkotlin/Pair;)Lkotlin/Pair;", "barWidth", "resolveBarLeft", "(I[ILandroid/graphics/RectF;Landroid/graphics/Rect;)I", "bottomMargin", "resolveBarBottom", "([ILandroid/graphics/RectF;I)F", "getCurrentWindowBoundsWithoutInsets", "()Landroid/graphics/Rect;", "Landroid/view/WindowManager$LayoutParams;", "createLayoutParams", "()Landroid/view/WindowManager$LayoutParams;", "createOverlayView", "()Landroid/view/View;", "listener", "setOnResetClickListener", "(Lkotlin/jvm/functions/Function0;)V", "areaCount", "show", "(I)V", "refreshPosition", "hide", "Landroid/content/Context;", "Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", "Landroid/view/WindowManager;", "windowManager", "Landroid/view/WindowManager;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "globalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver;", "viewTreeObserver", "Landroid/view/ViewTreeObserver;", "overlayView", "Landroid/widget/TextView;", "areaCountText", "Landroid/widget/TextView;", "onResetClickListener", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class MultiSelectAreaBarHelper {
    private TextView areaCountText;
    private final Function0 bottomMarginProvider;
    private final Function0 capsuleTopOnScreenProvider;
    private final Context context;
    private final ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    private final Function0 horizontalPositionProvider;
    private final Function0 imageRectProvider;
    private Function0 onResetClickListener;
    private View overlayView;
    private final View teView;
    private ViewTreeObserver viewTreeObserver;
    private final WindowManager windowManager;

    public MultiSelectAreaBarHelper(Context context, View teView, Function0 imageRectProvider, Function0 capsuleTopOnScreenProvider, Function0 bottomMarginProvider, Function0 horizontalPositionProvider) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(teView, "teView");
        AbstractC6405j.m14278f(imageRectProvider, "imageRectProvider");
        AbstractC6405j.m14278f(capsuleTopOnScreenProvider, "capsuleTopOnScreenProvider");
        AbstractC6405j.m14278f(bottomMarginProvider, "bottomMarginProvider");
        AbstractC6405j.m14278f(horizontalPositionProvider, "horizontalPositionProvider");
        this.context = context;
        this.teView = teView;
        this.imageRectProvider = imageRectProvider;
        this.capsuleTopOnScreenProvider = capsuleTopOnScreenProvider;
        this.bottomMarginProvider = bottomMarginProvider;
        this.horizontalPositionProvider = horizontalPositionProvider;
        Object systemService = context.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.globalLayoutListener = new ViewTreeObserverOnGlobalLayoutListenerC3093a(2, this);
    }

    private final WindowManager.LayoutParams createLayoutParams() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 1000, 40, -3);
        layoutParams.token = this.teView.getWindowToken();
        layoutParams.gravity = 51;
        return layoutParams;
    }

    private final View createOverlayView() {
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.multi_select_bar, (ViewGroup) null);
        this.areaCountText = (TextView) viewInflate.findViewById(R$id.multi_select_areas_selected_text);
        ((ImageButton) viewInflate.findViewById(R$id.multi_select_reset_button)).setOnClickListener(new ViewOnClickListenerC0248f(12, this));
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOverlayView$lambda$10(MultiSelectAreaBarHelper multiSelectAreaBarHelper, View view) {
        Function0 function0 = multiSelectAreaBarHelper.onResetClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final Rect getCurrentWindowBoundsWithoutInsets() {
        WindowMetrics currentWindowMetrics = this.windowManager.getCurrentWindowMetrics();
        AbstractC6405j.m14277e(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.systemBars());
        AbstractC6405j.m14277e(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Rect rect = new Rect(currentWindowMetrics.getBounds());
        TaskBarUtils taskBarUtils = TaskBarUtils.INSTANCE;
        if (taskBarUtils.isTaskBarAvailable(this.context) == TaskBarUtils.TaskBarMode.None) {
            rect.inset(insetsIgnoringVisibility);
            return rect;
        }
        rect.inset(Insets.of(insetsIgnoringVisibility.left, insetsIgnoringVisibility.top, insetsIgnoringVisibility.right, taskBarUtils.getTaskBarCurrentSize(this.context)));
        return rect;
    }

    private final void removeGlobalLayoutListener() {
        ViewTreeObserver viewTreeObserver = this.viewTreeObserver;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.globalLayoutListener);
        }
        this.viewTreeObserver = null;
    }

    private final float resolveBarBottom(int[] location, RectF imageRect, int bottomMargin) {
        float f11;
        float height;
        float scaleY;
        Integer num = (Integer) this.bottomMarginProvider.invoke();
        if (num != null) {
            return ((location[1] - (this.teView.getTranslationY() + ((1 - this.teView.getScaleY()) * this.teView.getPivotY()))) + this.teView.getHeight()) - num.intValue();
        }
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.multi_select_bar_margin_bottom_capsule);
        if (imageRect.isEmpty()) {
            f11 = location[1];
            height = this.teView.getHeight();
            scaleY = this.teView.getScaleY();
        } else {
            f11 = location[1];
            height = imageRect.bottom;
            scaleY = this.teView.getScaleY();
        }
        float f12 = ((scaleY * height) + f11) - bottomMargin;
        Integer num2 = (Integer) this.capsuleTopOnScreenProvider.invoke();
        return num2 != null ? Math.min(f12, num2.intValue() - dimensionPixelSize) : f12;
    }

    private final int resolveBarLeft(int barWidth, int[] location, RectF imageRect, Rect windowBounds) {
        if (this.horizontalPositionProvider.invoke() != null) {
            throw new ClassCastException();
        }
        Pair pairResolveImageRange = resolveImageRange(location, imageRect, resolveViewRange(windowBounds));
        return (int) (((((Number) pairResolveImageRange.f28132b).floatValue() + ((Number) pairResolveImageRange.f28131a).floatValue()) / 2.0f) - (barWidth / 2));
    }

    private final Pair resolveImageRange(int[] location, RectF imageRect, Pair viewRange) {
        if (!imageRect.isEmpty()) {
            float scaleX = (this.teView.getScaleX() * imageRect.left) + location[0];
            float scaleX2 = (this.teView.getScaleX() * imageRect.right) + location[0];
            float fMax = Math.max(((Number) viewRange.f28131a).floatValue(), scaleX);
            float fMin = Math.min(((Number) viewRange.f28132b).floatValue(), scaleX2);
            if (fMax < fMin) {
                return new Pair(Float.valueOf(fMax), Float.valueOf(fMin));
            }
        }
        return viewRange;
    }

    private final Pair resolveViewRange(Rect windowBounds) {
        int[] iArr = new int[2];
        Object parent = this.teView.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        return new Pair(Float.valueOf(Math.max(this.teView.getLeft() + iArr[0], windowBounds.left)), Float.valueOf(Math.min(this.teView.getWidth() + this.teView.getLeft() + iArr[0], windowBounds.right)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePosition(View view) {
        if (view.getParent() == null || !this.teView.isAttachedToWindow()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        AbstractC6405j.m14276d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        int[] iArr = new int[2];
        this.teView.getLocationOnScreen(iArr);
        RectF rectF = (RectF) this.imageRectProvider.invoke();
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(R$dimen.multi_select_bar_margin_bottom);
        Rect currentWindowBoundsWithoutInsets = getCurrentWindowBoundsWithoutInsets();
        int iResolveBarLeft = resolveBarLeft(view.getWidth(), iArr, rectF, currentWindowBoundsWithoutInsets);
        int iResolveBarBottom = (int) (resolveBarBottom(iArr, rectF, dimensionPixelSize) - view.getHeight());
        int height = (currentWindowBoundsWithoutInsets.bottom - view.getHeight()) - dimensionPixelSize;
        if (iResolveBarBottom > height) {
            iResolveBarBottom = height;
        }
        if (layoutParams2.x == iResolveBarLeft && layoutParams2.y == iResolveBarBottom) {
            return;
        }
        layoutParams2.x = iResolveBarLeft;
        layoutParams2.y = iResolveBarBottom;
        try {
            this.windowManager.updateViewLayout(view, layoutParams2);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }

    public final void hide() {
        removeGlobalLayoutListener();
        View view = this.overlayView;
        if (view == null) {
            return;
        }
        if (view.getParent() != null) {
            try {
                this.windowManager.removeView(view);
            } catch (Throwable th2) {
                AbstractC11267qe.m20541a(th2);
            }
        }
        this.overlayView = null;
        this.areaCountText = null;
    }

    public final void refreshPosition() {
        View view = this.overlayView;
        if (view == null || view.getParent() == null) {
            return;
        }
        updatePosition(view);
    }

    public final void setOnResetClickListener(Function0 listener) {
        AbstractC6405j.m14278f(listener, "listener");
        this.onResetClickListener = listener;
    }

    public final void show(int areaCount) {
        Object objM20541a;
        if (this.teView.isAttachedToWindow()) {
            View viewCreateOverlayView = this.overlayView;
            if (viewCreateOverlayView == null) {
                viewCreateOverlayView = createOverlayView();
                this.overlayView = viewCreateOverlayView;
            }
            TextView textView = this.areaCountText;
            if (textView != null) {
                textView.setText(this.context.getResources().getQuantityString(R$plurals.multi_select_areas_selected, areaCount, Integer.valueOf(areaCount)));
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
                removeGlobalLayoutListener();
                ViewTreeObserver viewTreeObserver = this.teView.getViewTreeObserver();
                this.viewTreeObserver = viewTreeObserver;
                viewTreeObserver.addOnGlobalLayoutListener(this.globalLayoutListener);
            }
            viewCreateOverlayView.post(new RunnableC0129f(21, this, viewCreateOverlayView));
        }
    }
}
