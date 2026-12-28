package lb;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import p117ea.AbstractC4220a;
import p474u9.AbstractC10248r8;
import p545x9.AbstractC11902u8;

/* JADX INFO: renamed from: lb.o */
/* JADX INFO: loaded from: classes.dex */
public final class C6682o {

    /* JADX INFO: renamed from: A */
    public ColorStateList f29178A;

    /* JADX INFO: renamed from: B */
    public Typeface f29179B;

    /* JADX INFO: renamed from: a */
    public final int f29180a;

    /* JADX INFO: renamed from: b */
    public final int f29181b;

    /* JADX INFO: renamed from: c */
    public final int f29182c;

    /* JADX INFO: renamed from: d */
    public final TimeInterpolator f29183d;

    /* JADX INFO: renamed from: e */
    public final TimeInterpolator f29184e;

    /* JADX INFO: renamed from: f */
    public final TimeInterpolator f29185f;

    /* JADX INFO: renamed from: g */
    public final Context f29186g;

    /* JADX INFO: renamed from: h */
    public final TextInputLayout f29187h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f29188i;

    /* JADX INFO: renamed from: j */
    public int f29189j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f29190k;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f29191l;

    /* JADX INFO: renamed from: m */
    public final float f29192m;

    /* JADX INFO: renamed from: n */
    public int f29193n;

    /* JADX INFO: renamed from: o */
    public int f29194o;

    /* JADX INFO: renamed from: p */
    public CharSequence f29195p;

    /* JADX INFO: renamed from: q */
    public boolean f29196q;

    /* JADX INFO: renamed from: r */
    public AppCompatTextView f29197r;

    /* JADX INFO: renamed from: s */
    public CharSequence f29198s;

    /* JADX INFO: renamed from: t */
    public int f29199t;

    /* JADX INFO: renamed from: u */
    public int f29200u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f29201v;

    /* JADX INFO: renamed from: w */
    public CharSequence f29202w;

    /* JADX INFO: renamed from: x */
    public boolean f29203x;

    /* JADX INFO: renamed from: y */
    public AppCompatTextView f29204y;

    /* JADX INFO: renamed from: z */
    public int f29205z;

    public C6682o(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f29186g = context;
        this.f29187h = textInputLayout;
        this.f29192m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f29180a = AbstractC11902u8.m21296c(context, R.attr.motionDurationShort4, 217);
        this.f29181b = AbstractC11902u8.m21296c(context, R.attr.motionDurationMedium4, 167);
        this.f29182c = AbstractC11902u8.m21296c(context, R.attr.motionDurationShort4, 167);
        this.f29183d = AbstractC11902u8.m21297d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC4220a.f21342d);
        LinearInterpolator linearInterpolator = AbstractC4220a.f21339a;
        this.f29184e = AbstractC11902u8.m21297d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f29185f = AbstractC11902u8.m21297d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    /* JADX INFO: renamed from: a */
    public final void m14800a(AppCompatTextView appCompatTextView, int i11) {
        if (this.f29188i == null && this.f29190k == null) {
            Context context = this.f29186g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f29188i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f29188i;
            TextInputLayout textInputLayout = this.f29187h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f29190k = new FrameLayout(context);
            this.f29188i.addView(this.f29190k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                m14801b();
            }
        }
        if (i11 == 0 || i11 == 1) {
            this.f29190k.setVisibility(0);
            this.f29190k.addView(appCompatTextView);
        } else {
            this.f29188i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f29188i.setVisibility(0);
        this.f29189j++;
    }

    /* JADX INFO: renamed from: b */
    public final void m14801b() {
        if (this.f29188i != null) {
            TextInputLayout textInputLayout = this.f29187h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f29186g;
                boolean zM19520c = AbstractC10248r8.m19520c(context);
                LinearLayout linearLayout = this.f29188i;
                int paddingStart = editText.getPaddingStart();
                if (zM19520c) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zM19520c) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zM19520c) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m14802c() {
        AnimatorSet animatorSet = this.f29191l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m14803d(ArrayList arrayList, boolean z9, AppCompatTextView appCompatTextView, int i11, int i12, int i13) {
        if (appCompatTextView == null || !z9) {
            return;
        }
        if (i11 == i13 || i11 == i12) {
            boolean z11 = i13 == i11;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
            int i14 = this.f29182c;
            objectAnimatorOfFloat.setDuration(z11 ? this.f29181b : i14);
            objectAnimatorOfFloat.setInterpolator(z11 ? this.f29184e : this.f29185f);
            if (i11 == i13 && i12 != 0) {
                objectAnimatorOfFloat.setStartDelay(i14);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i13 != i11 || i12 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.f29192m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f29180a);
            objectAnimatorOfFloat2.setInterpolator(this.f29183d);
            objectAnimatorOfFloat2.setStartDelay(i14);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final TextView m14804e(int i11) {
        if (i11 == 1) {
            return this.f29197r;
        }
        if (i11 != 2) {
            return null;
        }
        return this.f29204y;
    }

    /* JADX INFO: renamed from: f */
    public final void m14805f() {
        this.f29195p = null;
        m14802c();
        if (this.f29193n == 1) {
            if (!this.f29203x || TextUtils.isEmpty(this.f29202w)) {
                this.f29194o = 0;
            } else {
                this.f29194o = 2;
            }
        }
        m14808i(this.f29193n, this.f29194o, m14807h(this.f29197r, ""));
    }

    /* JADX INFO: renamed from: g */
    public final void m14806g(AppCompatTextView appCompatTextView, int i11) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f29188i;
        if (linearLayout == null) {
            return;
        }
        if ((i11 == 0 || i11 == 1) && (frameLayout = this.f29190k) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i12 = this.f29189j - 1;
        this.f29189j = i12;
        LinearLayout linearLayout2 = this.f29188i;
        if (i12 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14807h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f29187h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f29194o == this.f29193n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m14808i(int i11, int i12, boolean z9) {
        TextView textViewM14804e;
        TextView textViewM14804e2;
        C6682o c6682o = this;
        if (i11 == i12) {
            return;
        }
        if (z9) {
            AnimatorSet animatorSet = new AnimatorSet();
            c6682o.f29191l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c6682o.m14803d(arrayList, c6682o.f29203x, c6682o.f29204y, 2, i11, i12);
            c6682o.m14803d(arrayList, c6682o.f29196q, c6682o.f29197r, 1, i11, i12);
            int size = arrayList.size();
            long jMax = 0;
            for (int i13 = 0; i13 < size; i13++) {
                Animator animator = (Animator) arrayList.get(i13);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            C6681n c6681n = new C6681n(this, i12, m14804e(i11), i11, c6682o.m14804e(i12));
            c6682o = this;
            animatorSet.addListener(c6681n);
            animatorSet.start();
        } else if (i11 != i12) {
            if (i12 != 0 && (textViewM14804e2 = c6682o.m14804e(i12)) != null) {
                textViewM14804e2.setVisibility(0);
                textViewM14804e2.setAlpha(1.0f);
            }
            if (i11 != 0 && (textViewM14804e = m14804e(i11)) != null) {
                textViewM14804e.setVisibility(4);
                if (i11 == 1) {
                    textViewM14804e.setText((CharSequence) null);
                }
            }
            c6682o.f29193n = i12;
        }
        TextInputLayout textInputLayout = c6682o.f29187h;
        textInputLayout.m3783t();
        textInputLayout.m3786w(z9, false);
        textInputLayout.m3789z();
    }
}
