package p303m5;

import android.widget.CompoundButton;
import androidx.preference.CheckBoxPreference;
import androidx.preference.SwitchPreference;
import androidx.preference.SwitchPreferenceCompat;
import androidx.preference.TwoStatePreference;

/* JADX INFO: renamed from: m5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C7160a implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TwoStatePreference f30446b;

    public /* synthetic */ C7160a(TwoStatePreference twoStatePreference, int i11) {
        this.f30445a = i11;
        this.f30446b = twoStatePreference;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z9) {
        switch (this.f30445a) {
            case 0:
                CheckBoxPreference checkBoxPreference = (CheckBoxPreference) this.f30446b;
                checkBoxPreference.m1642a(Boolean.valueOf(z9));
                checkBoxPreference.m1666G(z9);
                break;
            case 1:
                SwitchPreference switchPreference = (SwitchPreference) this.f30446b;
                switchPreference.m1642a(Boolean.valueOf(z9));
                switchPreference.m1666G(z9);
                break;
            default:
                SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) this.f30446b;
                switchPreferenceCompat.m1642a(Boolean.valueOf(z9));
                switchPreferenceCompat.m1666G(z9);
                break;
        }
    }
}
