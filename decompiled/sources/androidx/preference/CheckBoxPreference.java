package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.C7160a;

/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: V2 */
    public final C7160a f2522V2;

    /* JADX WARN: Illegal instructions before constructor call */
    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        int iM14599b = AbstractC6550b.m14599b(context, R.attr.checkBoxPreferenceStyle, android.R.attr.checkBoxPreferenceStyle);
        super(context, attributeSet, iM14599b, 0);
        this.f2522V2 = new C7160a(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30474a, iM14599b, 0);
        String string = typedArrayObtainStyledAttributes.getString(5);
        this.f2633R2 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f2632Q2) {
            mo1624k();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(4);
        this.f2634S2 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f2632Q2) {
            mo1624k();
        }
        this.f2636U2 = typedArrayObtainStyledAttributes.getBoolean(3, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final void m1619I(View view) {
        boolean z9 = view instanceof CompoundButton;
        if (z9) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f2632Q2);
        }
        if (z9) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f2522V2);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        m1619I(preferenceViewHolder.m1662q(android.R.id.checkbox));
        m1667H(preferenceViewHolder.m1662q(android.R.id.summary));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo1621w(View view) {
        super.mo1621w(view);
        if (((AccessibilityManager) this.f2565a.getSystemService("accessibility")).isEnabled()) {
            m1619I(view.findViewById(android.R.id.checkbox));
            if (m1650j()) {
                return;
            }
            m1667H(view.findViewById(android.R.id.summary));
        }
    }
}
