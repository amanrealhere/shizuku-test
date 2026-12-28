package com.samsung.android.app.smartcapture.aiassist.p061vi.renderer;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.p061vi.OverlayConfigs;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.PaintUtil;
import com.samsung.android.app.smartcapture.aiassist.view.OverlayView;
import com.samsung.android.app.smartcapture.baseutil.log.TraceUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p012ab.C0201m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/vi/renderer/BackgroundRenderer;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class BackgroundRenderer {

    /* JADX INFO: renamed from: a */
    public final WeakReference f12532a;

    /* JADX INFO: renamed from: b */
    public boolean f12533b;

    /* JADX INFO: renamed from: c */
    public boolean f12534c;

    /* JADX INFO: renamed from: d */
    public float f12535d;

    /* JADX INFO: renamed from: e */
    public final int f12536e;

    /* JADX INFO: renamed from: f */
    public final int[] f12537f;

    /* JADX INFO: renamed from: g */
    public final int[] f12538g = {Color.parseColor("#00000000"), Color.parseColor("#cc000000")};

    /* JADX INFO: renamed from: h */
    public final Paint f12539h;

    /* JADX INFO: renamed from: i */
    public final Paint f12540i;

    /* JADX INFO: renamed from: j */
    public final Paint f12541j;

    /* JADX INFO: renamed from: k */
    public float f12542k;

    /* JADX INFO: renamed from: l */
    public float f12543l;

    /* JADX INFO: renamed from: m */
    public final PathInterpolator f12544m;

    /* JADX INFO: renamed from: n */
    public final ValueAnimator f12545n;

    /* JADX INFO: renamed from: o */
    public boolean f12546o;

    /* JADX INFO: renamed from: p */
    public final ValueAnimator f12547p;

    public BackgroundRenderer(OverlayView overlayView) {
        this.f12532a = new WeakReference(overlayView);
        this.f12536e = overlayView.getContext().getResources().getColor(R.color.ai_select_dim_background_bottom, null);
        this.f12537f = new int[]{overlayView.getContext().getColor(R.color.ai_select_color_dim_gradient_start), overlayView.getContext().getColor(R.color.ai_select_color_dim_gradient_55), overlayView.getContext().getColor(R.color.ai_select_color_dim_gradient_80), overlayView.getContext().getColor(R.color.ai_select_color_dim_gradient_end)};
        Paint paint = new Paint(1);
        PaintUtil paintUtil = PaintUtil.f12664a;
        int iM6138a = PaintUtil.m6138a(0.0f);
        paintUtil.getClass();
        paint.setAlpha(iM6138a);
        this.f12539h = paint;
        Paint paint2 = new Paint(1);
        paint2.setAlpha(iM6138a);
        this.f12540i = paint2;
        Paint paint3 = new Paint(1);
        paint3.setAlpha(iM6138a);
        this.f12541j = paint3;
        this.f12544m = new PathInterpolator(0.22f, 0.0f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        OverlayConfigs.f12500a.getClass();
        valueAnimatorOfFloat.setDuration(OverlayConfigs.f12518s);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new C0332s(8, this));
        this.f12545n = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, OverlayConfigs.f12502c);
        valueAnimatorOfFloat2.setDuration(OverlayConfigs.f12503d);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new C0201m(8, this, overlayView));
        valueAnimatorOfFloat2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.BackgroundRenderer$dimmedBackgroundAnimator$lambda$0$$inlined$doOnStart$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                TraceUtils.m6516a("smartSelectAnimationLight");
            }
        });
        valueAnimatorOfFloat2.addListener(new Animator.AnimatorListener() { // from class: com.samsung.android.app.smartcapture.aiassist.vi.renderer.BackgroundRenderer$dimmedBackgroundAnimator$lambda$0$$inlined$doOnEnd$1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f12548a.f12546o = true;
                TraceUtils.m6517b("smartSelectAnimationLight");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        });
        this.f12547p = valueAnimatorOfFloat2;
    }

    /* JADX INFO: renamed from: a */
    public final void m6119a(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        if (this.f12535d == 0.0f) {
            return;
        }
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        PaintUtil paintUtil = PaintUtil.f12664a;
        float f11 = this.f12535d;
        paintUtil.getClass();
        int iM6138a = PaintUtil.m6138a(f11);
        Paint paint = this.f12539h;
        paint.setAlpha(iM6138a);
        paint.setColor(this.f12536e);
        canvas.drawRect(0.0f, 0.0f, width, height, paint);
        if (this.f12534c) {
            int iM6138a2 = PaintUtil.m6138a(this.f12535d);
            Paint paint2 = this.f12541j;
            paint2.setAlpha(iM6138a2);
            paint2.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, height, this.f12538g, new float[]{0.59f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, width, height, paint2);
            return;
        }
        if (this.f12533b) {
            int iM6138a3 = PaintUtil.m6138a(this.f12535d * this.f12542k);
            Paint paint3 = this.f12540i;
            paint3.setAlpha(iM6138a3);
            float f12 = (1.0f - this.f12543l) * height;
            paint3.setShader(new LinearGradient(0.0f, f12, 0.0f, f12 + height, this.f12537f, new float[]{0.0f, 0.55f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, width, height, paint3);
        }
    }
}
