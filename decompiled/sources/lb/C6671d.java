package lb;

import af.ViewOnClickListenerC0248f;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.samsung.android.app.smartcapture.R;
import fj.RunnableC4750h;
import p117ea.AbstractC4220a;
import p545x9.AbstractC11902u8;

/* JADX INFO: renamed from: lb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C6671d extends AbstractC6680m {

    /* JADX INFO: renamed from: e */
    public final int f29117e;

    /* JADX INFO: renamed from: f */
    public final int f29118f;

    /* JADX INFO: renamed from: g */
    public final TimeInterpolator f29119g;

    /* JADX INFO: renamed from: h */
    public final TimeInterpolator f29120h;

    /* JADX INFO: renamed from: i */
    public EditText f29121i;

    /* JADX INFO: renamed from: j */
    public final ViewOnClickListenerC0248f f29122j;

    /* JADX INFO: renamed from: k */
    public final ViewOnFocusChangeListenerC6668a f29123k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f29124l;

    /* JADX INFO: renamed from: m */
    public ValueAnimator f29125m;

    public C6671d(C6679l c6679l) {
        super(c6679l);
        this.f29122j = new ViewOnClickListenerC0248f(15, this);
        this.f29123k = new ViewOnFocusChangeListenerC6668a(this, 0);
        this.f29117e = AbstractC11902u8.m21296c(c6679l.getContext(), R.attr.motionDurationShort3, 100);
        this.f29118f = AbstractC11902u8.m21296c(c6679l.getContext(), R.attr.motionDurationShort3, 150);
        this.f29119g = AbstractC11902u8.m21297d(c6679l.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC4220a.f21339a);
        this.f29120h = AbstractC11902u8.m21297d(c6679l.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC4220a.f21342d);
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: a */
    public final void mo14763a() {
        if (this.f29170b.f29161k2 != null) {
            return;
        }
        m14773s(m14774t());
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: c */
    public final int mo14764c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: d */
    public final int mo14765d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: e */
    public final View.OnFocusChangeListener mo14766e() {
        return this.f29123k;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: f */
    public final View.OnClickListener mo14767f() {
        return this.f29122j;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: g */
    public final View.OnFocusChangeListener mo14768g() {
        return this.f29123k;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: l */
    public final void mo14769l(EditText editText) {
        this.f29121i = editText;
        this.f29169a.setEndIconVisible(m14774t());
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: o */
    public final void mo14770o(boolean z9) {
        if (this.f29170b.f29161k2 == null) {
            return;
        }
        m14773s(z9);
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: q */
    public final void mo14771q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f29120h);
        valueAnimatorOfFloat.setDuration(this.f29118f);
        final int i11 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lb.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6671d f29114b;

            {
                this.f29114b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i12 = i11;
                C6671d c6671d = this.f29114b;
                c6671d.getClass();
                switch (i12) {
                    case 0:
                        c6671d.f29172d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c6671d.f29172d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f29119g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i12 = this.f29117e;
        valueAnimatorOfFloat2.setDuration(i12);
        final int i13 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lb.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6671d f29114b;

            {
                this.f29114b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i14 = i13;
                C6671d c6671d = this.f29114b;
                c6671d.getClass();
                switch (i14) {
                    case 0:
                        c6671d.f29172d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c6671d.f29172d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f29124l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f29124l.addListener(new C6670c(this, i13));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i12);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: lb.b

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6671d f29114b;

            {
                this.f29114b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i14 = i13;
                C6671d c6671d = this.f29114b;
                c6671d.getClass();
                switch (i14) {
                    case 0:
                        c6671d.f29172d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = c6671d.f29172d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f29125m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new C6670c(this, i11));
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: r */
    public final void mo14772r() {
        EditText editText = this.f29121i;
        if (editText != null) {
            editText.post(new RunnableC4750h(19, this));
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m14773s(boolean z9) {
        boolean z11 = this.f29170b.m14786c() == z9;
        if (z9 && !this.f29124l.isRunning()) {
            this.f29125m.cancel();
            this.f29124l.start();
            if (z11) {
                this.f29124l.end();
                return;
            }
            return;
        }
        if (z9) {
            return;
        }
        this.f29124l.cancel();
        this.f29125m.start();
        if (z11) {
            this.f29125m.end();
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m14774t() {
        EditText editText = this.f29121i;
        if (editText != null) {
            return (editText.hasFocus() || this.f29172d.hasFocus()) && this.f29121i.getText().length() > 0;
        }
        return false;
    }
}
