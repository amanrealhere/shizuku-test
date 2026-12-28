package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import androidx.appcompat.widget.SwitchCompat;
import com.samsung.android.app.smartcapture.R;
import java.util.WeakHashMap;
import p083d4.AbstractC3898n0;
import p228j.ViewOnClickListenerC5926a;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7171f0;
import p303m5.C7160a;

/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: V2 */
    public final C7160a f2620V2;

    /* JADX INFO: renamed from: W2 */
    public final String f2621W2;

    /* JADX INFO: renamed from: X2 */
    public final String f2622X2;

    /* JADX INFO: renamed from: Y2 */
    public int f2623Y2;

    /* JADX INFO: renamed from: Z2 */
    public int f2624Z2;

    /* JADX INFO: renamed from: a3 */
    public final ViewOnClickListenerC5926a f2625a3;

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchPreference(Context context, AttributeSet attributeSet) {
        int iM14599b = AbstractC6550b.m14599b(context, R.attr.switchPreferenceStyle, android.R.attr.switchPreferenceStyle);
        super(context, attributeSet, iM14599b, 0);
        this.f2620V2 = new C7160a(this, 1);
        this.f2624Z2 = 0;
        this.f2625a3 = new ViewOnClickListenerC5926a(3, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30485l, iM14599b, 0);
        this.f2623Y2 = 0;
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
        this.f2621W2 = string3 == null ? typedArrayObtainStyledAttributes.getString(3) : string3;
        mo1624k();
        String string4 = typedArrayObtainStyledAttributes.getString(8);
        this.f2622X2 = string4 == null ? typedArrayObtainStyledAttributes.getString(4) : string4;
        mo1624k();
        this.f2636U2 = typedArrayObtainStyledAttributes.getBoolean(5, typedArrayObtainStyledAttributes.getBoolean(2, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I */
    public final void m1664I(View view) {
        boolean z9 = view instanceof SwitchCompat;
        if (z9) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f2632Q2);
        }
        if (z9) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f2621W2);
            switchCompat.setTextOff(this.f2622X2);
            switchCompat.setOnCheckedChangeListener(this.f2620V2);
            if (switchCompat.isClickable()) {
                switchCompat.setOnClickListener(this.f2625a3);
            }
            if (m1650j()) {
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                switchCompat.setBackground(null);
                switchCompat.setClickable(false);
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        if (this.f2623Y2 != 1) {
            m1664I(preferenceViewHolder.m1662q(android.R.id.switch_widget));
        }
        m1667H(preferenceViewHolder.m1662q(android.R.id.summary));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: w */
    public final void mo1621w(View view) {
        super.mo1621w(view);
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f2565a.getSystemService("accessibility");
        if (accessibilityManager == null || accessibilityManager.isEnabled()) {
            if (this.f2623Y2 != 1) {
                m1664I(view.findViewById(android.R.id.switch_widget));
            }
            if (m1650j()) {
                return;
            }
            m1667H(view.findViewById(android.R.id.summary));
        }
    }
}
