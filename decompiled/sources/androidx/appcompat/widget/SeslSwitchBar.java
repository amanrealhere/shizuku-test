package androidx.appcompat.widget;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import androidx.appcompat.widget.SeslSwitchBar;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p205i.AbstractC5542a;
import p491v.C10535h3;
import p491v.C10545j3;
import p491v.C10550k3;
import p491v.InterfaceC10540i3;
import p491v.ViewOnClickListenerC10498b;
import p545x9.AbstractC11782k8;

/* JADX INFO: loaded from: classes.dex */
public class SeslSwitchBar extends LinearLayout implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: H */
    public final int f1099H;

    /* JADX INFO: renamed from: L */
    public final int f1100L;

    /* JADX INFO: renamed from: M */
    public final int f1101M;

    /* JADX INFO: renamed from: Q */
    public final int f1102Q;

    /* JADX INFO: renamed from: V1 */
    public final LinearLayout f1103V1;

    /* JADX INFO: renamed from: a */
    public final ArrayList f1104a;

    /* JADX INFO: renamed from: b */
    public final SeslToggleSwitch f1105b;

    /* JADX INFO: renamed from: c */
    public final SeslProgressBar f1106c;

    /* JADX INFO: renamed from: d */
    public final TextView f1107d;

    /* JADX INFO: renamed from: e */
    public String f1108e;

    /* JADX INFO: renamed from: f */
    public final int f1109f;

    /* JADX INFO: renamed from: h2 */
    public ValueAnimator f1110h2;

    /* JADX INFO: renamed from: i2 */
    public ValueAnimator f1111i2;

    /* JADX INFO: renamed from: j2 */
    public String f1112j2;

    /* JADX INFO: renamed from: k2 */
    public final C10550k3 f1113k2;

    /* JADX INFO: renamed from: l2 */
    public boolean f1114l2;

    /* JADX INFO: renamed from: s */
    public final int f1115s;

    public SeslSwitchBar(Context context) {
        this(context, null);
    }

    private String getActivityTitle() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                CharSequence title = ((Activity) context).getTitle();
                return title != null ? title.toString() : "";
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSwitchBarBackgroundColor(int i11) {
        LinearLayout linearLayout = this.f1103V1;
        if (linearLayout != null) {
            Drawable drawableMutate = linearLayout.getBackground().mutate().mutate();
            if (!(drawableMutate instanceof SeslRecoilDrawable)) {
                drawableMutate.setTintList(ColorStateList.valueOf(i11));
                return;
            }
            SeslRecoilDrawable seslRecoilDrawable = (SeslRecoilDrawable) drawableMutate;
            if (seslRecoilDrawable.getNumberOfLayers() > 0) {
                Drawable drawable = seslRecoilDrawable.getDrawable(0);
                if (drawable instanceof GradientDrawable) {
                    ((GradientDrawable) drawable).setColor(i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m695c(InterfaceC10540i3 interfaceC10540i3) {
        ArrayList arrayList = this.f1104a;
        if (arrayList.contains(interfaceC10540i3)) {
            throw new IllegalStateException("Cannot add twice the same OnSwitchChangeListener");
        }
        arrayList.add(interfaceC10540i3);
    }

    /* JADX INFO: renamed from: d */
    public final void m696d() {
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        int i11 = this.f1109f;
        Integer numValueOf = Integer.valueOf(i11);
        int i12 = this.f1115s;
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(argbEvaluator, numValueOf, Integer.valueOf(i12));
        this.f1110h2 = valueAnimatorOfObject;
        valueAnimatorOfObject.setDuration(350L);
        ValueAnimator valueAnimator = this.f1110h2;
        PathInterpolator pathInterpolator = AbstractC5542a.f25414c;
        valueAnimator.setInterpolator(pathInterpolator);
        final int i13 = 0;
        this.f1110h2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v.g3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SeslSwitchBar f42061b;

            {
                this.f42061b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i14 = i13;
                SeslSwitchBar seslSwitchBar = this.f42061b;
                switch (i14) {
                    case 0:
                        seslSwitchBar.setSwitchBarBackgroundColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                        break;
                    default:
                        seslSwitchBar.setSwitchBarBackgroundColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i12), Integer.valueOf(i11));
        this.f1111i2 = valueAnimatorOfObject2;
        valueAnimatorOfObject2.setDuration(350L);
        this.f1111i2.setInterpolator(pathInterpolator);
        final int i14 = 1;
        this.f1111i2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v.g3

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SeslSwitchBar f42061b;

            {
                this.f42061b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i15 = i14;
                SeslSwitchBar seslSwitchBar = this.f42061b;
                switch (i15) {
                    case 0:
                        seslSwitchBar.setSwitchBarBackgroundColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                        break;
                    default:
                        seslSwitchBar.setSwitchBarBackgroundColor(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m697e(boolean z9, boolean z11) {
        this.f1108e = getResources().getString(z9 ? this.f1101M : this.f1102Q);
        if (z11) {
            if (this.f1110h2 == null || this.f1111i2 == null) {
                m696d();
            }
            if (z9) {
                if (this.f1111i2.isRunning()) {
                    this.f1111i2.cancel();
                }
                this.f1110h2.start();
            } else {
                if (this.f1110h2.isRunning()) {
                    this.f1110h2.cancel();
                }
                this.f1111i2.start();
            }
        } else {
            setSwitchBarBackgroundColor(z9 ? this.f1115s : this.f1109f);
        }
        TextView textView = this.f1107d;
        if (textView == null) {
            return;
        }
        textView.setTextColor(z9 ? this.f1099H : this.f1100L);
        if (isEnabled()) {
            textView.setAlpha(1.0f);
        } else if (AbstractC11782k8.m21089a(getContext()) && z9) {
            textView.setAlpha(0.55f);
        } else {
            textView.setAlpha(0.4f);
        }
        String str = this.f1108e;
        if (str == null || !str.contentEquals(textView.getText())) {
            textView.setText(this.f1108e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m698f() {
        if (getVisibility() != 0) {
            setVisibility(0);
            this.f1105b.setOnCheckedChangeListener(this);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f1112j2);
        C10550k3 c10550k3 = this.f1113k2;
        if (zIsEmpty) {
            c10550k3.f42113a = getActivityTitle();
        } else {
            c10550k3.f42113a = this.f1112j2;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeslSwitchBar.class.getName();
    }

    public final SeslToggleSwitch getSwitch() {
        return this.f1105b;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        ArrayList arrayList = this.f1104a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((InterfaceC10540i3) arrayList.get(i11)).mo569a(z9);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f1110h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.f1111i2;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C10545j3 c10545j3 = (C10545j3) parcelable;
        super.onRestoreInstanceState(c10545j3.getSuperState());
        boolean z9 = c10545j3.f42090a;
        SeslToggleSwitch seslToggleSwitch = this.f1105b;
        seslToggleSwitch.setCheckedInternal(z9);
        m697e(c10545j3.f42090a, false);
        setVisibility(c10545j3.f42091b ? 0 : 8);
        seslToggleSwitch.setOnCheckedChangeListener(c10545j3.f42091b ? this : null);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C10545j3 c10545j3 = new C10545j3(super.onSaveInstanceState());
        c10545j3.f42090a = this.f1105b.isChecked();
        c10545j3.f42091b = getVisibility() == 0;
        return c10545j3;
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.f1105b.performClick();
    }

    public void setChecked(boolean z9) {
        m697e(z9, false);
        this.f1105b.setChecked(z9);
    }

    public void setCheckedInternal(boolean z9) {
        m697e(z9, false);
        this.f1105b.setCheckedInternal(z9);
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        super.setEnabled(z9);
        this.f1107d.setEnabled(z9);
        SeslToggleSwitch seslToggleSwitch = this.f1105b;
        seslToggleSwitch.setEnabled(z9);
        this.f1103V1.setEnabled(z9);
        m697e(seslToggleSwitch.isChecked(), false);
    }

    public void setProgressBarVisible(boolean z9) {
        try {
            this.f1106c.setVisibility(z9 ? 0 : 8);
        } catch (IndexOutOfBoundsException e2) {
            Log.i("SetProgressBarVisible", "Invalid argument" + e2);
        }
    }

    public void setSessionDescription(String str) {
        this.f1112j2 = str;
        this.f1113k2.f42113a = str;
    }

    public void setTextViewLabel(boolean z9) {
        String string = getResources().getString(z9 ? this.f1101M : this.f1102Q);
        this.f1108e = string;
        this.f1107d.setText(string);
    }

    public SeslSwitchBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seslSwitchBarStyle);
    }

    public SeslSwitchBar(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslSwitchBar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f1104a = new ArrayList();
        this.f1112j2 = null;
        this.f1114l2 = false;
        LayoutInflater.from(context).inflate(R.layout.sesl_switchbar, this);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24280x, i11, i12);
        this.f1109f = typedArrayObtainStyledAttributes.getColor(1, resources.getColor(R.color.sesl_switchbar_off_background_color_light));
        this.f1115s = typedArrayObtainStyledAttributes.getColor(0, resources.getColor(R.color.sesl_switchbar_on_background_color_light));
        this.f1099H = typedArrayObtainStyledAttributes.getColor(2, resources.getColor(R.color.sesl_switchbar_on_text_color_light));
        this.f1100L = typedArrayObtainStyledAttributes.getColor(3, resources.getColor(R.color.sesl_switchbar_on_text_color_light));
        typedArrayObtainStyledAttributes.recycle();
        this.f1106c = (SeslProgressBar) findViewById(R.id.sesl_switchbar_progress);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.sesl_switchbar_container);
        this.f1103V1 = linearLayout;
        linearLayout.setOnClickListener(new ViewOnClickListenerC10498b(1, this));
        m696d();
        this.f1101M = R.string.sesl_switchbar_on_text;
        this.f1102Q = R.string.sesl_switchbar_off_text;
        TextView textView = (TextView) findViewById(R.id.sesl_switchbar_text);
        this.f1107d = textView;
        ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMarginStart((int) resources.getDimension(R.dimen.sesl_switchbar_margin_start));
        SeslToggleSwitch seslToggleSwitch = (SeslToggleSwitch) findViewById(R.id.sesl_switchbar_switch);
        this.f1105b = seslToggleSwitch;
        seslToggleSwitch.setSaveEnabled(false);
        seslToggleSwitch.setFocusable(false);
        seslToggleSwitch.setClickable(false);
        seslToggleSwitch.setOnCheckedChangeListener(this);
        int i13 = this.f1101M;
        int i14 = this.f1102Q;
        this.f1101M = i13;
        this.f1102Q = i14;
        m697e(seslToggleSwitch.isChecked(), false);
        m695c(new C10535h3(this));
        ((ViewGroup.MarginLayoutParams) seslToggleSwitch.getLayoutParams()).setMarginEnd((int) resources.getDimension(R.dimen.sesl_switchbar_margin_end));
        C10550k3 c10550k3 = new C10550k3();
        c10550k3.f42113a = "";
        c10550k3.f42115c = (TextView) findViewById(R.id.sesl_switchbar_text);
        c10550k3.f42114b = (SeslToggleSwitch) findViewById(R.id.sesl_switchbar_switch);
        this.f1113k2 = c10550k3;
        AbstractC3898n0.m11322h(linearLayout, c10550k3);
        setSessionDescription(getActivityTitle());
    }
}
