package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import p261kb.ViewOnKeyListenerC6351k;
import p303m5.AbstractC7171f0;
import p303m5.ViewOnKeyListenerC7177i0;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;

/* JADX INFO: loaded from: classes.dex */
public class SeslSwitchPreferenceScreen extends SwitchPreferenceCompat {

    /* JADX INFO: renamed from: b3 */
    public final ViewOnKeyListenerC6351k f2619b3;

    public SeslSwitchPreferenceScreen(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2619b3 = new ViewOnKeyListenerC6351k(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7171f0.f30479f, i11, i12);
        String string = typedArrayObtainStyledAttributes.getString(13);
        if (string == null || string.equals("")) {
            Log.w("SwitchPreferenceScreen", "SwitchPreferenceScreen should getfragment property. Fragment property does not exsit in SwitchPreferenceScreen");
        }
        this.f2589y2 = R.layout.sesl_preference_switch_screen;
        this.f2590z2 = R.layout.sesl_switch_preference_screen_widget_divider;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: b */
    public final void mo1643b() {
    }

    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        View view = preferenceViewHolder.f2861a;
        view.setOnKeyListener(this.f2619b3);
        TextView textView = (TextView) preferenceViewHolder.m1662q(android.R.id.title);
        View viewM1662q = preferenceViewHolder.m1662q(android.R.id.switch_widget);
        View viewM1662q2 = preferenceViewHolder.m1662q(R.id.switch_widget);
        if (textView != null && viewM1662q != null && viewM1662q2 != null) {
            AbstractC12522mb.m22035f(viewM1662q, AbstractC12685vc.m22200a());
            viewM1662q.setContentDescription(textView.getText().toString());
            viewM1662q2.setContentDescription(textView.getText().toString());
        }
        if (viewM1662q != null) {
            viewM1662q.setOnKeyListener(new ViewOnKeyListenerC7177i0(0, view));
        }
        if (viewM1662q2 == null) {
            return;
        }
        viewM1662q2.setOnKeyListener(new ViewOnKeyListenerC7177i0(0, view));
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public final void mo1622p() {
    }

    public SeslSwitchPreferenceScreen(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchPreferenceStyle, 0);
    }
}
