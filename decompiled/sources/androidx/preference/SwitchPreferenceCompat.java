package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p228j.ViewOnClickListenerC5926a;
import p303m5.AbstractC7171f0;
import p303m5.C7160a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: V2 */
    public final C7160a f2626V2;

    /* JADX INFO: renamed from: W2 */
    public final String f2627W2;

    /* JADX INFO: renamed from: X2 */
    public final String f2628X2;

    /* JADX INFO: renamed from: Y2 */
    public int f2629Y2;

    /* JADX INFO: renamed from: Z2 */
    public int f2630Z2;

    /* JADX INFO: renamed from: a3 */
    public final ViewOnClickListenerC5926a f2631a3;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2626V2 = new C7160a(this, 2);
        this.f2630Z2 = 0;
        this.f2631a3 = new ViewOnClickListenerC5926a(4, this);
        this.f2629Y2 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30486m, i11, i12);
        String string = typedArrayObtainStyledAttributes.getString(7);
        this.f2633R2 = string == null ? typedArrayObtainStyledAttributes.getString(0) : string;
        if (this.f2632Q2) {
            mo1624k();
        }
        String string2 = typedArrayObtainStyledAttributes.getString(6);
        this.f2634S2 = string2 == null ? typedArrayObtainStyledAttributes.getString(1) : string2;
        if (!this.f2632Q2) {
            mo1624k();
        }
        String string3 = typedArrayObtainStyledAttributes.getString(9);
        this.f2627W2 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        mo1624k();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f2628X2 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        mo1624k();
        this.f2636U2 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final void m1665I(View view) {
        boolean z9 = view instanceof SwitchCompat;
        if (z9) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f2632Q2);
        }
        if (z9) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f2627W2);
            switchCompat.setTextOff(this.f2628X2);
            switchCompat.setOnCheckedChangeListener(this.f2626V2);
            if (switchCompat.isClickable()) {
                switchCompat.setOnClickListener(this.f2631a3);
            }
            if (!m1650j() || (this instanceof SeslSwitchPreferenceScreen)) {
                return;
            }
            WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
            switchCompat.setBackground(null);
            switchCompat.setClickable(false);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        if (this.f2629Y2 != 1) {
            m1665I(preferenceViewHolder.m1662q(R.id.switch_widget));
        }
        m1667H(preferenceViewHolder.m1662q(R.id.summary));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo1621w(View view) {
        super.mo1621w(view);
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f2565a.getSystemService("accessibility");
        if (accessibilityManager == null || accessibilityManager.isEnabled()) {
            if (this.f2629Y2 != 1) {
                m1665I(view.findViewById(R.id.switch_widget));
            }
            if (m1650j()) {
                return;
            }
            m1667H(view.findViewById(R.id.summary));
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.switchPreferenceCompatStyle);
    }

    public SwitchPreferenceCompat(Context context) {
        this(context, null);
    }
}
