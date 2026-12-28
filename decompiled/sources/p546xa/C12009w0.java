package p546xa;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.core.widget.C0332s;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import ng.C7551d;
import p083d4.C3902p;
import p104dv.AbstractC4040a;
import p297m.InterfaceC7031a;
import p310n.C7424a;
import p310n.C7425b;
import p310n.C7427d;
import p331o.C7708a;
import p331o.C7709b;
import p331o.C7711d;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11782k8;
import p578y9.AbstractC12415gb;
import p578y9.AbstractC12614rd;
import q00.AbstractC8471a;
import va.C10745b;

/* JADX INFO: renamed from: xa.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12009w0 extends ViewGroup implements InterfaceC7031a {

    /* JADX INFO: renamed from: H */
    public ValueAnimator f45770H;

    /* JADX INFO: renamed from: L */
    public Function0 f45771L;

    /* JADX INFO: renamed from: a */
    public int f45772a;

    /* JADX INFO: renamed from: b */
    public AbstractC12415gb f45773b;

    /* JADX INFO: renamed from: c */
    public final C6866o f45774c;

    /* JADX INFO: renamed from: d */
    public int f45775d;

    /* JADX INFO: renamed from: e */
    public Boolean f45776e;

    /* JADX INFO: renamed from: f */
    public final View f45777f;

    /* JADX INFO: renamed from: s */
    public float f45778s;

    public C12009w0(Context context) {
        super(context);
        this.f45772a = 2;
        this.f45774c = AbstractC11248pe.m20529b(new C7551d(context, 13));
        View view = new View(context);
        this.f45777f = view;
        this.f45778s = 1.0f;
        setClipChildren(false);
        setClipToPadding(false);
        addView(view);
        m21462c(getContext());
        setFillElevation$material_release(getResources().getDimension(R.dimen.sesl_floating_toolbar_projection_background_elevation));
    }

    private final C10745b getBlurElevationPolicy() {
        return (C10745b) this.f45774c.getValue();
    }

    public static /* synthetic */ void getFillView$material_release$annotations() {
    }

    /* JADX INFO: renamed from: a */
    public final void m21460a(float f11, long j11, long j12, TimeInterpolator interpolator, Function0 function0) {
        AbstractC6405j.m14278f(interpolator, "interpolator");
        m21463d();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f45778s, f11);
        valueAnimatorOfFloat.setStartDelay(j11);
        valueAnimatorOfFloat.setDuration(j12);
        valueAnimatorOfFloat.setInterpolator(interpolator);
        valueAnimatorOfFloat.addUpdateListener(new C0332s(21, this));
        valueAnimatorOfFloat.addListener(new C12007v0(this, function0));
        valueAnimatorOfFloat.start();
        this.f45770H = valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: b */
    public final void m21461b(Context context) {
        AbstractC12415gb c7711d;
        Drawable drawableMutate;
        C3902p curveParameter = getBlurElevationPolicy().m20077a(context, getFillElevation$material_release());
        AbstractC6405j.m14278f(curveParameter, "curveParameter");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        float dimension = context2.getResources().getDimension(R.dimen.sesl_projection_bg_radius);
        int i11 = this.f45772a;
        C7425b c7425b = new C7425b();
        View view = this.f45777f;
        Drawable background = view.getBackground();
        Drawable drawable = (background == null || (drawableMutate = background.mutate()) == null) ? null : drawableMutate;
        Float fValueOf = Float.valueOf(dimension);
        C7708a c7708a = new C7708a(curveParameter);
        if (i11 == 0) {
            c7711d = new C7711d(i11, fValueOf, c7708a, c7425b, drawable);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException(AbstractC8471a.m17546g(i11, "blurMode(", ") is not supported. support mode: BLUR_MODE_CANVAS, BLUR_MODE_WINDOW"));
            }
            c7711d = new C7709b(i11, c7708a, c7425b, drawable);
        }
        AbstractC6405j.m14277e(getContext(), "getContext(...)");
        AbstractC12415gb abstractC12415gb = this.f45773b;
        if (abstractC12415gb != null) {
            abstractC12415gb.mo16259b(view);
        }
        this.f45773b = null;
        this.f45773b = c7711d.mo16258a(view) ? c7711d : null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21462c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        int iIntValue = new C7424a(new C7427d(R.drawable.sesl_floating_appbar_round_background_light, R.drawable.sesl_floating_appbar_round_background_dark), new C7427d(R.drawable.sesl_floating_appbar_round_background_for_theme, R.drawable.sesl_floating_appbar_round_background_dark_for_theme)).m15949a(context).intValue();
        boolean zM21089a = AbstractC11782k8.m21089a(context);
        if (iIntValue == this.f45775d && Boolean.valueOf(zM21089a).equals(this.f45776e)) {
            return false;
        }
        this.f45775d = iIntValue;
        this.f45776e = Boolean.valueOf(zM21089a);
        Drawable drawable = getResources().getDrawable(iIntValue, context.getTheme());
        View view = this.f45777f;
        view.setBackground(drawable);
        AbstractC12614rd.m22143a(view, context, getResources().getDimension(R.dimen.sesl_projection_bg_radius), zM21089a);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m21463d() {
        ValueAnimator valueAnimator = this.f45770H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AbstractC6405j.m14278f(canvas, "canvas");
        float f11 = this.f45778s;
        if (f11 >= 1.0f) {
            super.dispatchDraw(canvas);
            return;
        }
        if (f11 <= 0.0f) {
            return;
        }
        float fillElevation$material_release = getFillElevation$material_release() * 3.0f;
        float f12 = -fillElevation$material_release;
        int iSaveLayerAlpha = canvas.saveLayerAlpha(f12, f12, getWidth() + fillElevation$material_release, getHeight() + fillElevation$material_release, AbstractC4040a.m11465b(this.f45778s * ScoverState.TYPE_NFC_SMART_COVER));
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSaveLayerAlpha);
    }

    @Override // p297m.InterfaceC7031a
    /* JADX INFO: renamed from: f */
    public final boolean mo3746f() {
        return this.f45773b != null;
    }

    @Override // android.view.View
    public float getAlpha() {
        return this.f45778s;
    }

    public final Function0 getAlphaUpdateListener$material_release() {
        return this.f45771L;
    }

    @Override // p297m.InterfaceC7031a
    public View getBlurTargetView() {
        return this.f45777f;
    }

    public final Drawable getFillBackground$material_release() {
        return this.f45777f.getBackground();
    }

    public final float getFillElevation$material_release() {
        return this.f45777f.getElevation();
    }

    public final View getFillView$material_release() {
        return this.f45777f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        this.f45777f.layout(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f45777f.layout(0, 0, i11, i12);
    }

    @Override // android.view.View
    public void setAlpha(float f11) {
        if (this.f45778s == f11) {
            return;
        }
        this.f45778s = f11;
        super.setAlpha(f11 > 0.0f ? 1.0f : 0.0f);
        invalidate();
    }

    public final void setAlphaUpdateListener$material_release(Function0 function0) {
        this.f45771L = function0;
    }

    public final void setBackgroundRadius$material_release(float f11) {
        View view = this.f45777f;
        Drawable background = view.getBackground();
        Drawable drawableMutate = background != null ? background.mutate() : null;
        GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(f11);
        }
        Drawable foreground = view.getForeground();
        SeslStrokeDrawable seslStrokeDrawable = foreground instanceof SeslStrokeDrawable ? (SeslStrokeDrawable) foreground : null;
        if (seslStrokeDrawable != null) {
            seslStrokeDrawable.m838p(f11);
        }
    }

    @Override // p297m.InterfaceC7031a
    public void setBlurMode(int i11) {
        this.f45772a = i11;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m21461b(context);
    }

    public final void setFillElevation$material_release(float f11) {
        this.f45777f.setElevation(f11);
    }
}
