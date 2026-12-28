package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.capsule;

import af.ViewOnClickListenerC0248f;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.SemBlurInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.PopupWindow;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.common.Rune;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.sdk.bixby2.action.ActionHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0153r;
import p012ab.C0201m;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11346v1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u0000 72\u00020\u0001:\u000267B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\"\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u0018J\u0010\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\bJ\b\u0010&\u001a\u00020\bH\u0002J\b\u0010(\u001a\u00020\bH\u0002J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020,H\u0002J4\u00101\u001a\u00020\b2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020$2\b\b\u0002\u0010#\u001a\u00020$2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010'\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001aR\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010+\u001a\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00068"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/capsule/GenerateStickersCapsule;", "", "ctx", "Landroid/content/Context;", "parent", "Landroid/view/View;", "onClickAction", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "context", "contentView", "popupWindow", "Landroid/widget/PopupWindow;", "windowManager", "Landroid/view/WindowManager;", "toolbarSpacing", "", "capsuleHeight", "capsuleWidth", "applyBackdrop", "view", "isReduceTransparencyEnabled", "", "isNightMode", "()Z", "getSelectableItemBackground", "Landroid/graphics/drawable/Drawable;", "updatePosition", "toolbarRectOnWindow", "Landroid/graphics/Rect;", "viewPortOnWindow", "toolbarBelowContent", "dismiss", "startDelay", "", "dismissImmediately", "dismissImmediate", "isInRtlMode", "runShowAnimation", "windowAlphaAnimator", "Landroid/animation/ValueAnimator;", "windowLayoutParams", "Landroid/view/WindowManager$LayoutParams;", "getWindowLayoutParams", "()Landroid/view/WindowManager$LayoutParams;", "updateWindowLayout", ActionHandler.PARAMS, "animateWindowAlpha", "target", "", "duration", "endAction", "ColorCurve", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class GenerateStickersCapsule {
    private static final int ALPHA_OPAQUE_MASK = -16777216;
    private static final int COMPONENT_BLUR_LG_RADIUS = 270;
    private static final String TAG = "GenerateStickersCapsule";
    private final int capsuleHeight;
    private final int capsuleWidth;
    private final View contentView;
    private final Context context;
    private final Function0 onClickAction;
    private final View parent;
    private final PopupWindow popupWindow;
    private final int toolbarSpacing;
    private ValueAnimator windowAlphaAnimator;
    private final WindowManager windowManager;
    private static final ColorCurve COMPONENT_BLUR_LG_LIGHT = new ColorCurve(0.35f, 25.0f, 15.0f, 235.0f, 204.9f, 250.8f);
    private static final ColorCurve COMPONENT_BLUR_LG_DARK = new ColorCurve(0.35f, -15.0f, 0.0f, 235.0f, 35.8f, 91.9f);

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/capsule/GenerateStickersCapsule$ColorCurve;", "", "saturation", "", "curveLevel", "minX", "maxX", "minY", "maxY", "<init>", "(FFFFFF)V", "getSaturation", "()F", "getCurveLevel", "getMinX", "getMaxX", "getMinY", "getMaxY", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class ColorCurve {
        private final float curveLevel;
        private final float maxX;
        private final float maxY;
        private final float minX;
        private final float minY;
        private final float saturation;

        public ColorCurve(float f11, float f12, float f13, float f14, float f15, float f16) {
            this.saturation = f11;
            this.curveLevel = f12;
            this.minX = f13;
            this.maxX = f14;
            this.minY = f15;
            this.maxY = f16;
        }

        public final float getCurveLevel() {
            return this.curveLevel;
        }

        public final float getMaxX() {
            return this.maxX;
        }

        public final float getMaxY() {
            return this.maxY;
        }

        public final float getMinX() {
            return this.minX;
        }

        public final float getMinY() {
            return this.minY;
        }

        public final float getSaturation() {
            return this.saturation;
        }
    }

    public GenerateStickersCapsule(Context ctx, View parent, Function0 onClickAction) {
        AbstractC6405j.m14278f(ctx, "ctx");
        AbstractC6405j.m14278f(parent, "parent");
        AbstractC6405j.m14278f(onClickAction, "onClickAction");
        this.parent = parent;
        this.onClickAction = onClickAction;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(ctx, R.style.Theme.DeviceDefault.DayNight);
        this.context = contextThemeWrapper;
        View viewInflate = LayoutInflater.from(contextThemeWrapper).inflate(C2139R.layout.generate_stickers_capsule, (ViewGroup) null);
        AbstractC6405j.m14277e(viewInflate, "inflate(...)");
        this.contentView = viewInflate;
        PopupWindow popupWindow = new PopupWindow(viewInflate);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        this.popupWindow = popupWindow;
        Object systemService = contextThemeWrapper.getSystemService("window");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.toolbarSpacing = contextThemeWrapper.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_capsule_toolbar_spacing);
        int dimensionPixelSize = contextThemeWrapper.getResources().getDimensionPixelSize(C2139R.dimen.object_capture_capsule_height);
        this.capsuleHeight = dimensionPixelSize;
        viewInflate.setOutlineProvider(new ViewOutlineProvider() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.capsule.GenerateStickersCapsule$1$1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                AbstractC6405j.m14278f(view, "view");
                AbstractC6405j.m14278f(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
            }
        });
        viewInflate.setClipToOutline(true);
        applyBackdrop(viewInflate);
        viewInflate.setForeground(getSelectableItemBackground());
        viewInflate.setContentDescription(viewInflate.getContext().getString(C2139R.string.object_capture_capsule_generate_stickers));
        viewInflate.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.capsule.GenerateStickersCapsule$1$2
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                AbstractC6405j.m14278f(host, "host");
                AbstractC6405j.m14278f(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName("android.widget.Button");
            }
        });
        viewInflate.setOnClickListener(new ViewOnClickListenerC0248f(4, this));
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824));
        this.capsuleWidth = viewInflate.findViewById(C2139R.id.generate_stickers_capsule_content).getMeasuredWidth();
    }

    private final void animateWindowAlpha(float target, long duration, long startDelay, final Function0 endAction) {
        ValueAnimator valueAnimator = this.windowAlphaAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        WindowManager.LayoutParams windowLayoutParams = getWindowLayoutParams();
        if (windowLayoutParams == null) {
            if (endAction != null) {
                endAction.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(windowLayoutParams.alpha, target);
        valueAnimatorOfFloat.setDuration(duration);
        valueAnimatorOfFloat.setStartDelay(startDelay);
        valueAnimatorOfFloat.addUpdateListener(new C0201m(1, windowLayoutParams, this));
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.capsule.GenerateStickersCapsule$animateWindowAlpha$1$2
            private boolean cancelled;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                AbstractC6405j.m14278f(animation, "animation");
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Function0 function0;
                AbstractC6405j.m14278f(animation, "animation");
                if (this.this$0.windowAlphaAnimator == animation) {
                    this.this$0.windowAlphaAnimator = null;
                }
                if (this.cancelled || (function0 = endAction) == null) {
                    return;
                }
                function0.invoke();
            }
        });
        valueAnimatorOfFloat.start();
        this.windowAlphaAnimator = valueAnimatorOfFloat;
    }

    public static /* synthetic */ void animateWindowAlpha$default(GenerateStickersCapsule generateStickersCapsule, float f11, long j11, long j12, Function0 function0, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            j12 = 0;
        }
        long j13 = j12;
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        generateStickersCapsule.animateWindowAlpha(f11, j11, j13, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateWindowAlpha$lambda$8$lambda$7(WindowManager.LayoutParams layoutParams, GenerateStickersCapsule generateStickersCapsule, ValueAnimator valueAnimator) {
        layoutParams.alpha = ((Float) AbstractC10177l0.m19437c(valueAnimator, "it", "null cannot be cast to non-null type kotlin.Float")).floatValue();
        generateStickersCapsule.updateWindowLayout(layoutParams);
    }

    private final void applyBackdrop(View view) {
        float f11 = this.capsuleHeight / 2.0f;
        boolean zIsReduceTransparencyEnabled = isReduceTransparencyEnabled();
        if (Rune.INSTANCE.getSUPPORT_WINDOW_BLUR() && !zIsReduceTransparencyEnabled) {
            ColorCurve colorCurve = isNightMode() ? COMPONENT_BLUR_LG_DARK : COMPONENT_BLUR_LG_LIGHT;
            SemBlurInfo semBlurInfoBuild = new SemBlurInfo.Builder(0).setRadius(COMPONENT_BLUR_LG_RADIUS).setBackgroundCornerRadius(f11).setBackgroundColor(0).setColorCurve(colorCurve.getSaturation(), colorCurve.getCurveLevel(), colorCurve.getMinX(), colorCurve.getMaxX(), colorCurve.getMinY(), colorCurve.getMaxY()).build();
            AbstractC6405j.m14277e(semBlurInfoBuild, "build(...)");
            view.semSetBlurInfo(semBlurInfoBuild);
            return;
        }
        LibLogger.m5252i(TAG, "applyBackdrop: blur unavailable, use Surface tint");
        int color = this.context.getColor(C2139R.color.object_capture_capsule_fallback_bg_color);
        if (zIsReduceTransparencyEnabled) {
            color |= -16777216;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f11);
        gradientDrawable.setColor(color);
        view.setBackground(gradientDrawable);
    }

    public static /* synthetic */ void dismiss$default(GenerateStickersCapsule generateStickersCapsule, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 0;
        }
        generateStickersCapsule.dismiss(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismiss$lambda$5(GenerateStickersCapsule generateStickersCapsule) {
        generateStickersCapsule.dismissImmediate();
        return Unit.f28134a;
    }

    private final void dismissImmediate() {
        if (this.popupWindow.isShowing()) {
            try {
                this.popupWindow.dismiss();
            } catch (Exception e2) {
                LibLogger.m5250e(TAG, "dismiss error : " + e2.getMessage());
            }
        }
    }

    private final Drawable getSelectableItemBackground() {
        TypedValue typedValue = new TypedValue();
        this.context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        return this.context.getDrawable(typedValue.resourceId);
    }

    private final WindowManager.LayoutParams getWindowLayoutParams() {
        if (this.popupWindow.isShowing()) {
            ViewGroup.LayoutParams layoutParams = this.contentView.getRootView().getLayoutParams();
            if (layoutParams instanceof WindowManager.LayoutParams) {
                return (WindowManager.LayoutParams) layoutParams;
            }
        }
        return null;
    }

    private final boolean isInRtlMode() {
        return this.context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    private final boolean isNightMode() {
        return (this.context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private final boolean isReduceTransparencyEnabled() {
        try {
            return Settings.System.getInt(this.context.getContentResolver(), "accessibility_reduce_transparency", 0) == 1;
        } catch (Exception e2) {
            LibLogger.m5253w(TAG, "isReduceTransparencyEnabled error : " + e2.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$2$lambda$1(GenerateStickersCapsule generateStickersCapsule, View view) {
        LibLogger.m5252i(TAG, "Generate stickers capsule clicked");
        generateStickersCapsule.onClickAction.invoke();
    }

    private final void runShowAnimation() {
        this.contentView.setClickable(true);
        WindowManager.LayoutParams windowLayoutParams = getWindowLayoutParams();
        if (windowLayoutParams != null) {
            windowLayoutParams.alpha = 0.0f;
            updateWindowLayout(windowLayoutParams);
        }
        animateWindowAlpha$default(this, 1.0f, 150L, 0L, null, 12, null);
    }

    private final void updateWindowLayout(WindowManager.LayoutParams params) {
        try {
            this.windowManager.updateViewLayout(this.contentView.getRootView(), params);
        } catch (Exception e2) {
            LibLogger.m5253w(TAG, "updateWindowLayout error : " + e2.getMessage());
        }
    }

    public final void dismiss(long startDelay) {
        if (this.popupWindow.isShowing()) {
            this.contentView.setClickable(false);
            animateWindowAlpha(0.0f, 100L, startDelay, new C0153r(11, this));
        }
    }

    public final void dismissImmediately() {
        ValueAnimator valueAnimator = this.windowAlphaAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dismissImmediate();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    public final void updatePosition(Rect toolbarRectOnWindow, Rect viewPortOnWindow, boolean toolbarBelowContent) {
        if (toolbarRectOnWindow == null || viewPortOnWindow == null) {
            dismiss$default(this, 0L, 1, null);
            return;
        }
        if (!this.parent.isAttachedToWindow()) {
            LibLogger.m5253w(TAG, "updatePosition: parent is not attached");
            dismiss$default(this, 0L, 1, null);
            return;
        }
        int i11 = isInRtlMode() ? toolbarRectOnWindow.right - this.capsuleWidth : toolbarRectOnWindow.left;
        int i12 = viewPortOnWindow.left;
        int iM20596c = AbstractC11346v1.m20596c(i11, i12, Math.max(i12, viewPortOnWindow.right - this.capsuleWidth));
        int i13 = toolbarRectOnWindow.top;
        int i14 = this.toolbarSpacing;
        int i15 = this.capsuleHeight;
        int i16 = (i13 - i14) - i15;
        int i17 = toolbarRectOnWindow.bottom + i14;
        int i18 = viewPortOnWindow.top;
        boolean z9 = i16 >= i18 && i16 + i15 <= viewPortOnWindow.bottom;
        boolean z11 = i17 >= i18 && i15 + i17 <= viewPortOnWindow.bottom;
        if (toolbarBelowContent && z11) {
            i16 = i17;
        } else if (toolbarBelowContent || !z9) {
            if (z11) {
                i16 = i17;
            } else if (!z9) {
                LibLogger.m5253w(TAG, "updatePosition: no space for the capsule, hide it");
                dismiss$default(this, 0L, 1, null);
                return;
            }
        }
        try {
            if (!this.popupWindow.isShowing()) {
                this.popupWindow.setWidth(this.capsuleWidth);
                this.popupWindow.setHeight(this.capsuleHeight);
                this.popupWindow.showAtLocation(this.parent, 0, iM20596c, i16);
                runShowAnimation();
                return;
            }
            ValueAnimator valueAnimator = this.windowAlphaAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            WindowManager.LayoutParams windowLayoutParams = getWindowLayoutParams();
            if (windowLayoutParams != null) {
                windowLayoutParams.alpha = 1.0f;
            }
            this.contentView.setClickable(true);
            this.popupWindow.update(iM20596c, i16, this.capsuleWidth, this.capsuleHeight);
        } catch (Exception e2) {
            LibLogger.m5250e(TAG, "updatePosition error : " + e2.getMessage());
        }
    }
}
