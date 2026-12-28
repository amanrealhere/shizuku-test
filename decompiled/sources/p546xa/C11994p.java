package p546xa;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewParent;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3902p;
import p297m.InterfaceC7031a;
import p310n.C7424a;
import p310n.C7425b;
import p310n.C7427d;
import p315n4.C7476g;
import p331o.C7708a;
import p331o.C7709b;
import p331o.C7711d;
import p434ry.C9275a1;
import p484uq.C10397c;
import p491v.C10604v2;
import p527wj.RunnableC11458c;
import p545x9.AbstractC11782k8;
import p578y9.AbstractC12308ac;
import p578y9.AbstractC12415gb;
import p578y9.AbstractC12614rd;
import q00.AbstractC8471a;
import ua.C10332d;
import va.C10745b;

/* JADX INFO: renamed from: xa.p */
/* JADX INFO: loaded from: classes.dex */
public final class C11994p extends View implements InterfaceC7031a {

    /* JADX INFO: renamed from: H */
    public C11964a f45617H;

    /* JADX INFO: renamed from: L */
    public int f45618L;

    /* JADX INFO: renamed from: M */
    public Boolean f45619M;

    /* JADX INFO: renamed from: Q */
    public float f45620Q;

    /* JADX INFO: renamed from: V1 */
    public final C10332d f45621V1;

    /* JADX INFO: renamed from: a */
    public final C10745b f45622a;

    /* JADX INFO: renamed from: b */
    public int f45623b;

    /* JADX INFO: renamed from: c */
    public AbstractC12415gb f45624c;

    /* JADX INFO: renamed from: d */
    public Drawable f45625d;

    /* JADX INFO: renamed from: e */
    public Function1 f45626e;

    /* JADX INFO: renamed from: f */
    public Rect f45627f;

    /* JADX INFO: renamed from: h2 */
    public final Handler f45628h2;

    /* JADX INFO: renamed from: i2 */
    public RunnableC11458c f45629i2;

    /* JADX INFO: renamed from: j2 */
    public final SpringAnimation f45630j2;

    /* JADX INFO: renamed from: k2 */
    public final SpringAnimation f45631k2;

    /* JADX INFO: renamed from: s */
    public ObjectAnimator f45632s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11994p(Context context, C10745b blurElevationPolicy) {
        super(context, null, 0);
        AbstractC6405j.m14278f(blurElevationPolicy, "blurElevationPolicy");
        this.f45622a = blurElevationPolicy;
        this.f45623b = 2;
        this.f45626e = new C10397c(15);
        this.f45627f = new Rect();
        this.f45617H = new C11964a();
        this.f45620Q = -1.0f;
        C10332d c10332d = new C10332d(100.0f);
        c10332d.f41458h.m19588e(Float.valueOf(this.f45617H.f45512f), Float.valueOf(this.f45617H.f45513g));
        c10332d.f41452b = new C9275a1(8, this);
        this.f45621V1 = c10332d;
        this.f45628h2 = new Handler(Looper.getMainLooper());
        this.f45630j2 = new SpringAnimation(this, DynamicAnimation.f1756o);
        this.f45631k2 = new SpringAnimation(this, DynamicAnimation.f1757p);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, new C10604v2("SeslProjectionBGView", 1), getAlpha());
        AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
        this.f45632s = objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: a */
    public final void m21401a(Rect rect) {
        this.f45627f = rect;
        this.f45621V1.m19589a(new RectF(rect));
        if (this.f45617H.mo21374a()) {
            m21404d();
            C11964a c11964a = this.f45617H;
            C7476g c7476g = new C7476g(c11964a.f45514h);
            c7476g.m16001a(c11964a.f45515i);
            c7476g.m16002b(c11964a.f45516j);
            SpringAnimation springAnimation = this.f45630j2;
            springAnimation.f1774u = c7476g;
            SpringAnimation springAnimation2 = this.f45631k2;
            springAnimation2.f1774u = c7476g;
            springAnimation.m1240h(1.0f);
            springAnimation2.m1240h(1.0f);
            springAnimation.m1243k();
            springAnimation2.m1243k();
            RunnableC11458c runnableC11458c = new RunnableC11458c(2, this, c11964a);
            this.f45629i2 = runnableC11458c;
            this.f45628h2.postDelayed(runnableC11458c, c11964a.f45517k);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m21402b(Context context) {
        AbstractC12415gb c7711d;
        C3902p curveParameter = this.f45622a.m20077a(context, getElevation());
        AbstractC6405j.m14278f(curveParameter, "curveParameter");
        Context context2 = getContext();
        AbstractC6405j.m14277e(context2, "getContext(...)");
        float dimension = context2.getResources().getDimension(R.dimen.sesl_projection_bg_radius);
        int i11 = this.f45623b;
        C7425b c7425b = new C7425b();
        Drawable drawable = this.f45625d;
        Drawable drawable2 = drawable != null ? drawable : null;
        Float fValueOf = Float.valueOf(dimension);
        C7708a c7708a = new C7708a(curveParameter);
        if (i11 == 0) {
            c7711d = new C7711d(i11, fValueOf, c7708a, c7425b, drawable2);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException(AbstractC8471a.m17546g(i11, "blurMode(", ") is not supported. support mode: BLUR_MODE_CANVAS, BLUR_MODE_WINDOW"));
            }
            c7711d = new C7709b(i11, c7708a, c7425b, drawable2);
        }
        AbstractC6405j.m14277e(getContext(), "getContext(...)");
        AbstractC12415gb abstractC12415gb = this.f45624c;
        if (abstractC12415gb != null) {
            abstractC12415gb.mo16259b(this);
        }
        this.f45624c = null;
        this.f45624c = c7711d.mo16258a(this) ? c7711d : null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m21403c(Context context) {
        AbstractC6405j.m14278f(context, "context");
        int iIntValue = new C7424a(new C7427d(R.drawable.sesl_floating_appbar_round_background_light, R.drawable.sesl_floating_appbar_round_background_dark), new C7427d(R.drawable.sesl_floating_appbar_round_background_for_theme, R.drawable.sesl_floating_appbar_round_background_dark_for_theme)).m15949a(context).intValue();
        boolean zM21089a = AbstractC11782k8.m21089a(context);
        if (iIntValue == this.f45618L && Boolean.valueOf(zM21089a).equals(this.f45619M)) {
            return false;
        }
        this.f45618L = iIntValue;
        this.f45619M = Boolean.valueOf(zM21089a);
        setBackground(getResources().getDrawable(iIntValue, context.getTheme()));
        AbstractC12614rd.m22143a(this, context, getResources().getDimension(R.dimen.sesl_projection_bg_radius), zM21089a);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m21404d() {
        RunnableC11458c runnableC11458c = this.f45629i2;
        if (runnableC11458c != null) {
            this.f45628h2.removeCallbacks(runnableC11458c);
        }
        this.f45629i2 = null;
        this.f45630j2.mo1236c();
        this.f45631k2.mo1236c();
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    /* JADX INFO: renamed from: e */
    public final void m21405e(int i11, String tag) {
        AbstractC6405j.m14278f(tag, "tag");
        setTag(tag);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, new C10604v2(tag, 2), getAlpha());
        AbstractC6405j.m14277e(objectAnimatorOfFloat, "ofFloat(...)");
        this.f45632s = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.f45617H.f45509c);
        this.f45632s.setInterpolator(this.f45617H.f45510d);
        setId(i11);
        m21403c(getContext());
        setElevation(getResources().getDimension(R.dimen.sesl_floating_toolbar_projection_background_elevation));
    }

    @Override // p297m.InterfaceC7031a
    /* JADX INFO: renamed from: f */
    public final boolean mo3746f() {
        return this.f45624c != null;
    }

    /* JADX INFO: renamed from: g */
    public final void m21406g(boolean z9, boolean z11) {
        AbstractC11977g0 safeParentFloatingLayout;
        long j11;
        float f11 = z9 ? 1.0f : 0.0f;
        if (getAlpha() != f11 || (this.f45632s.isStarted() && this.f45620Q != f11)) {
            if (getParent() instanceof C12006v) {
                ViewParent parent = getParent();
                AbstractC6405j.m14276d(parent, "null cannot be cast to non-null type com.google.android.material.oneui.floatingactioncontainer.FloatingCapsuleContainer");
                safeParentFloatingLayout = ((C12006v) parent).getSafeParentFloatingLayout();
            } else {
                safeParentFloatingLayout = null;
            }
            if (!z11 || (safeParentFloatingLayout != null && safeParentFloatingLayout.getSkipAnimation$material_release())) {
                if (this.f45632s.isStarted()) {
                    this.f45632s.cancel();
                }
                this.f45620Q = f11;
                setAlpha(f11);
                return;
            }
            if (this.f45632s.isStarted()) {
                if (this.f45620Q == f11) {
                    return;
                } else {
                    this.f45632s.cancel();
                }
            }
            this.f45620Q = f11;
            this.f45632s.setFloatValues(getAlpha(), f11);
            ObjectAnimator objectAnimator = this.f45632s;
            if (safeParentFloatingLayout != null) {
                j11 = this.f45617H.f45509c;
                if (safeParentFloatingLayout.f45538B2) {
                    j11 = 0;
                }
            } else {
                j11 = this.f45617H.f45509c;
            }
            objectAnimator.setDuration(j11);
            ObjectAnimator objectAnimator2 = this.f45632s;
            if (z9) {
                this.f45617H.getClass();
            }
            objectAnimator2.setStartDelay(0L);
            this.f45632s.start();
        }
    }

    public final C10332d getAnim() {
        return this.f45621V1;
    }

    @Override // p297m.InterfaceC7031a
    public /* bridge */ /* synthetic */ View getBlurTargetView() {
        return null;
    }

    public final int getDefaultBgId() {
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        return new C7424a(new C7427d(R.drawable.sesl_floating_appbar_round_background_light, R.drawable.sesl_floating_appbar_round_background_dark), new C7427d(R.drawable.sesl_floating_appbar_round_background_for_theme, R.drawable.sesl_floating_appbar_round_background_dark_for_theme)).m15949a(context).intValue();
    }

    public final Rect getLastFinalRect() {
        return this.f45627f;
    }

    public final void setAnimationConfig(C11964a config) {
        AbstractC6405j.m14278f(config, "config");
        this.f45617H = config;
        this.f45632s.setInterpolator(config.f45510d);
        this.f45621V1.f41458h.m19588e(Float.valueOf(config.f45512f), Float.valueOf(config.f45513g));
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.f45625d = drawable;
    }

    @Override // p297m.InterfaceC7031a
    public void setBlurMode(int i11) {
        this.f45623b = i11;
        Context context = getContext();
        AbstractC6405j.m14277e(context, "getContext(...)");
        m21402b(context);
    }

    public final void setFinalPosition(Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        this.f45627f = rect;
        C10332d c10332d = this.f45621V1;
        c10332d.f41458h.m19586c();
        AbstractC12308ac.m21838b(rect, this);
        c10332d.m19591c(new RectF(rect));
        m21404d();
    }

    public final void setLastFinalRect(Rect rect) {
        AbstractC6405j.m14278f(rect, "<set-?>");
        this.f45627f = rect;
    }

    public final void setOnResizeUpdate(Function1 onResizeUpdate) {
        AbstractC6405j.m14278f(onResizeUpdate, "onResizeUpdate");
        this.f45626e = onResizeUpdate;
    }
}
