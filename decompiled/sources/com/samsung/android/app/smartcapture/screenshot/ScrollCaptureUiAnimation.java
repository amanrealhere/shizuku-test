package com.samsung.android.app.smartcapture.screenshot;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.TranslateAnimation;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.RevealImageView;
import com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ColorBackgroundRenderer;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarAnimator;
import com.samsung.android.app.smartcapture.screenshot.toolbar.ToolbarBackgroundView;
import com.samsung.android.app.smartcapture.screenshot.toolbar.VisionTextBackgroundView;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sesl.token.SeslTokenTypography;
import kotlin.jvm.functions.Function0;
import mh.RunnableC7272e;
import p261kb.RunnableC6343c;
import p474u9.AbstractC10177l0;
import p587yj.C12810b;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
public class ScrollCaptureUiAnimation {

    /* JADX INFO: renamed from: b */
    public static final PathInterpolator f14824b = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: c */
    public static final PathInterpolator f14825c = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);

    /* JADX INFO: renamed from: a */
    public int f14826a;

    public interface AnimationHandler {
        void onAnimationEnd();
    }

    /* JADX INFO: renamed from: a */
    public static void m7347a(View view, int i11) {
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(ScoverState.TYPE_NFC_SMART_COVER, 0);
        valueAnimatorOfInt.setStartDelay(i11);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new C0332s(17, background));
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: b */
    public static void m7348b(View view, ViewGroup viewGroup, RevealImageView revealImageView, MultiWindowAnimationLayout multiWindowAnimationLayout, int i11, RunnableC7272e runnableC7272e) {
        Log.m6504d("ScrollCaptureUiAnimation", "hideToolbarAnimation with " + runnableC7272e);
        m7347a(view.findViewById(R.id.screenshot_toolbar_blur_background), i11);
        m7347a(viewGroup.findViewById(R.id.vision_text_button), i11);
        long j11 = i11;
        view.animate().setStartDelay(j11).setDuration(150L).alpha(0.0f).start();
        viewGroup.animate().setStartDelay(j11).setDuration(150L).alpha(0.0f).start();
        multiWindowAnimationLayout.animate().setStartDelay(j11).setDuration(150L).alpha(0.0f).start();
        if (revealImageView != null) {
            revealImageView.animate().setStartDelay(j11).setDuration(150L).alpha(0.0f).start();
        }
        if (runnableC7272e != null) {
            new Handler(Looper.getMainLooper()).postDelayed(runnableC7272e, 150L);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7349c(RevealImageView revealImageView, Bitmap bitmap, int i11, boolean z9, boolean z11) {
        int i12;
        Resources resources = revealImageView.getResources();
        Rect endRect = revealImageView.getEndRect();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        float f11 = dimensionPixelSize;
        int width = (int) ((f11 / bitmap.getWidth()) * bitmap.getHeight());
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.screen_capture_thumbnail_background_radius);
        int iWidth = z11 ? endRect.width() / 2 : dimensionPixelSize2;
        revealImageView.m6745e(endRect.left, endRect.top, endRect.right, endRect.bottom, iWidth);
        Rect rect = new Rect(endRect);
        if (z11) {
            int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.thumbnail_padding_from_toolbar_for_anim);
            if (z9) {
                rect.left = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_stroke_width);
                rect.top = endRect.height() + rect.top + dimensionPixelSize3;
            }
            rect.top = (rect.top - width) - dimensionPixelSize3;
            rect.right = rect.left + dimensionPixelSize;
            i12 = 366;
        } else {
            i12 = 360;
        }
        int iHeight = rect.top - (width - rect.height());
        revealImageView.setPivotY(0.0f);
        if (iHeight - i11 < 0) {
            if (revealImageView.getDrawableBackgroundRect() == null) {
                revealImageView.setDrawableBackgroundColor(resources.getColor(R.color.capture_standalone_background, null));
                int i13 = rect.left;
                int width2 = dimensionPixelSize + i13;
                int i14 = rect.bottom;
                if (revealImageView.f13507w2) {
                    int width3 = revealImageView.getWidth() - width2;
                    width2 = revealImageView.getWidth() - i13;
                    i13 = width3;
                }
                revealImageView.f13492i2 = new RectF(i13, i11, width2, i14);
                revealImageView.f13491h2 = iWidth;
                revealImageView.setAnimationInterpolator(new LinearInterpolator());
            }
            i12 /= 2;
            int i15 = (int) (((rect.bottom - i11) / width) * f11);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail__min_width);
            if (i15 < dimensionPixelSize4) {
                revealImageView.setPivotY(1.0f);
                i15 = dimensionPixelSize4;
            }
            int iWidth2 = (rect.width() - i15) / 2;
            rect.left += iWidth2;
            rect.right -= iWidth2;
            iHeight = i11;
        } else {
            iWidth = dimensionPixelSize2;
        }
        int i16 = rect.bottom;
        if (DeviceUtils.m6325l0(revealImageView.getContext())) {
            if (z11) {
                int i17 = endRect.bottom;
                iHeight += i17 - i16;
                i16 = i17;
            }
            i12 = 0;
        }
        revealImageView.m6744d(rect.left, iHeight, rect.right, i16, iWidth);
        revealImageView.setImageBitmap(bitmap);
        revealImageView.m6743c(0, i12, null, false, true, false);
    }

    /* JADX INFO: renamed from: e */
    public static void m7350e(final RevealImageView revealImageView, final Bitmap bitmap, final boolean z9, final int i11, final boolean z11, final long j11, final boolean z12) {
        final Resources resources = revealImageView.getResources();
        revealImageView.setAnimationInterpolator(f14824b);
        revealImageView.setBackgroundColor(resources.getColor(R.color.capture_standalone_background, null));
        final int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.stand_alone_capture_thumb_start_margin);
        final int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.stand_alone_capture_thumb_start_margin);
        final int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.stand_alone_thumbnail_width);
        final int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.screen_capture_thumbnail_background_radius);
        final int height = (int) (bitmap.getHeight() * (dimensionPixelSize3 / bitmap.getWidth()));
        revealImageView.post(new Runnable() { // from class: tj.l
            @Override // java.lang.Runnable
            public final void run() {
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                RevealImageView revealImageView2 = revealImageView;
                int height2 = revealImageView2.getHeight();
                revealImageView2.setImageBitmap(bitmap);
                int i12 = dimensionPixelSize3;
                int i13 = dimensionPixelSize;
                int i14 = (i12 / 2) + i13;
                Rect rect = new Rect();
                rect.left = i13;
                int i15 = height;
                int i16 = (height2 - i15) - dimensionPixelSize2;
                rect.top = i16;
                rect.right = i13 + i12;
                rect.bottom = i16 + i15;
                boolean z13 = z11;
                if (z13 && !z9) {
                    Resources resources2 = resources;
                    int dimensionPixelSize5 = resources2.getDimensionPixelSize(R.dimen.thumbnail_padding_from_toolbar_for_anim) + resources2.getDimensionPixelSize(R.dimen.toolbar_height);
                    rect.top -= dimensionPixelSize5;
                    rect.bottom -= dimensionPixelSize5;
                }
                if (z12) {
                    int i17 = rect.top;
                    int i18 = i11;
                    if (i17 - i18 < 0) {
                        rect.top = i18;
                    }
                }
                int i19 = (i15 / 2) + rect.top;
                int i21 = dimensionPixelSize4;
                revealImageView2.m6745e(i14, i19, i14 + 1, i19 + 1, i21);
                revealImageView2.m6744d(rect.left, rect.top, rect.right, rect.bottom, i21);
                if (!z13 || DeviceUtils.m6325l0(revealImageView2.getContext())) {
                    revealImageView2.m6743c(0, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, null, true, false, false);
                } else {
                    revealImageView2.m6743c((int) j11, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, null, true, false, false);
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final void m7351d(View view, int i11, View view2, long j11) {
        View viewFindViewById = view.findViewById(R.id.background_anim_view);
        final Resources resources = viewFindViewById.getContext().getResources();
        viewFindViewById.setAlpha(0.0f);
        final int i12 = 0;
        viewFindViewById.setVisibility(0);
        View viewFindViewById2 = view.findViewById(R.id.screenshot_toolbar_blur_background);
        viewFindViewById2.setAlpha(0.0f);
        viewFindViewById2.setVisibility(0);
        final View viewFindViewById3 = view.findViewById(R.id.toolbar_container);
        viewFindViewById3.setAlpha(0.0f);
        viewFindViewById3.setVisibility(0);
        ToolbarAnimator.m7448a(new View[]{viewFindViewById, viewFindViewById2, viewFindViewById3}, 200L, j11, new LinearInterpolator(), new C9808m(0), new Function0() { // from class: com.samsung.android.app.smartcapture.screenshot.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PathInterpolator pathInterpolator = ScrollCaptureUiAnimation.f14824b;
                View viewFindViewById4 = viewFindViewById3.findViewById(R.id.tool_button_scroll);
                int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.stand_alone_scroll_button_animation_y);
                TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, dimensionPixelOffset);
                translateAnimation.setDuration(167L);
                TranslateAnimation translateAnimation2 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 0, 0.0f, 0, -dimensionPixelOffset);
                translateAnimation2.setStartOffset(167L);
                translateAnimation2.setDuration(300L);
                final AnimationSet animationSet = new AnimationSet(true);
                animationSet.setInterpolator(new PathInterpolator(0.17f, 0.0f, 0.4f, 1.0f));
                animationSet.addAnimation(translateAnimation);
                animationSet.addAnimation(translateAnimation2);
                final ScrollCaptureUiAnimation scrollCaptureUiAnimation = this.f14915a;
                scrollCaptureUiAnimation.f14826a = 1;
                animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: com.samsung.android.app.smartcapture.screenshot.ScrollCaptureUiAnimation.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        ScrollCaptureUiAnimation scrollCaptureUiAnimation2 = ScrollCaptureUiAnimation.this;
                        if (scrollCaptureUiAnimation2.f14826a > 0) {
                            animationSet.start();
                            scrollCaptureUiAnimation2.f14826a = 0;
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }
                });
                if (viewFindViewById4 == null || viewFindViewById4.getVisibility() != 0) {
                    return null;
                }
                viewFindViewById4.postDelayed(new RunnableC6343c(24, viewFindViewById4, animationSet), 50L);
                return null;
            }
        });
        View viewFindViewById4 = view.findViewById(R.id.scroll_capture_action_button_stand_alone_container);
        viewFindViewById4.getLayoutParams().width = i11;
        viewFindViewById4.setScaleX(0.0f);
        viewFindViewById4.animate().scaleX(1.0f).setStartDelay(j11).setDuration(400L).setInterpolator(new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f)).start();
        ToolbarBackgroundView toolbarBackgroundView = (ToolbarBackgroundView) view.findViewById(R.id.screenshot_toolbar_background);
        VisionTextBackgroundView visionTextBackgroundView = (VisionTextBackgroundView) view2.findViewById(R.id.vision_text_button_gradient);
        long j12 = 350 + j11;
        float f11 = DeviceUtils.m6321j0(toolbarBackgroundView.getContext()) ? 0.5f : 0.25f;
        PathInterpolator pathInterpolator = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        final ColorBackgroundRenderer colorBackgroundRenderer = toolbarBackgroundView.f15217a;
        colorBackgroundRenderer.getClass();
        final int i13 = 1;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f11, 0.1f);
        valueAnimatorOfFloat.setDuration(j12);
        valueAnimatorOfFloat.setStartDelay(1000L);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yj.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i14 = i12;
                ColorBackgroundRenderer colorBackgroundRenderer2 = colorBackgroundRenderer;
                switch (i14) {
                    case 0:
                        int i15 = ColorBackgroundRenderer.f15191g;
                        colorBackgroundRenderer2.f15193b.setFloatUniform("uAlpha", ((Float) AbstractC10177l0.m19437c(valueAnimator, "value", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                        colorBackgroundRenderer2.f15192a.invalidate();
                        break;
                    default:
                        int i16 = ColorBackgroundRenderer.f15191g;
                        colorBackgroundRenderer2.f15197f.setAlpha((int) (((Float) AbstractC10177l0.m19437c(valueAnimator, "value", "null cannot be cast to non-null type kotlin.Float")).floatValue() * ScoverState.TYPE_NFC_SMART_COVER));
                        colorBackgroundRenderer2.f15192a.invalidate();
                        break;
                }
            }
        });
        valueAnimatorOfFloat.start();
        if (colorBackgroundRenderer.f15195d) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.3f, 0.0f);
            valueAnimatorOfFloat2.setDuration(j12);
            valueAnimatorOfFloat2.setStartDelay(1000L);
            valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: yj.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int i14 = i13;
                    ColorBackgroundRenderer colorBackgroundRenderer2 = colorBackgroundRenderer;
                    switch (i14) {
                        case 0:
                            int i15 = ColorBackgroundRenderer.f15191g;
                            colorBackgroundRenderer2.f15193b.setFloatUniform("uAlpha", ((Float) AbstractC10177l0.m19437c(valueAnimator, "value", "null cannot be cast to non-null type kotlin.Float")).floatValue());
                            colorBackgroundRenderer2.f15192a.invalidate();
                            break;
                        default:
                            int i16 = ColorBackgroundRenderer.f15191g;
                            colorBackgroundRenderer2.f15197f.setAlpha((int) (((Float) AbstractC10177l0.m19437c(valueAnimator, "value", "null cannot be cast to non-null type kotlin.Float")).floatValue() * ScoverState.TYPE_NFC_SMART_COVER));
                            colorBackgroundRenderer2.f15192a.invalidate();
                            break;
                    }
                }
            });
            valueAnimatorOfFloat2.start();
        }
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        visionTextBackgroundView.getClass();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.3f, 0.0f);
        valueAnimatorOfFloat3.setStartDelay(j12);
        valueAnimatorOfFloat3.setDuration(1000L);
        valueAnimatorOfFloat3.setInterpolator(pathInterpolator2);
        valueAnimatorOfFloat3.addUpdateListener(new C12810b(visionTextBackgroundView, 0));
        valueAnimatorOfFloat3.start();
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.5f, 0.0f);
        valueAnimatorOfFloat4.setStartDelay(j12);
        valueAnimatorOfFloat4.setDuration(1000L);
        valueAnimatorOfFloat4.setInterpolator(pathInterpolator2);
        valueAnimatorOfFloat4.addUpdateListener(new C12810b(visionTextBackgroundView, 1));
        valueAnimatorOfFloat4.start();
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(4.0f, 0.0f);
        valueAnimatorOfFloat5.setStartDelay(j12);
        valueAnimatorOfFloat5.setDuration(1000L);
        valueAnimatorOfFloat5.setInterpolator(pathInterpolator2);
        valueAnimatorOfFloat5.addUpdateListener(new C12810b(visionTextBackgroundView, 2));
        valueAnimatorOfFloat5.start();
    }
}
