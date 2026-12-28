package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import com.samsung.android.app.smartcapture.R;
import p303m5.C7164c;
import p491v.C10569o2;

/* JADX INFO: loaded from: classes.dex */
public class DropDownPreference extends ListPreference {

    /* JADX INFO: renamed from: b3 */
    public final C10569o2 f2529b3;

    /* JADX INFO: renamed from: c3 */
    public AppCompatSpinner f2530c3;

    /* JADX INFO: renamed from: d3 */
    public final C7164c f2531d3;

    public DropDownPreference(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: J */
    public final void m1623J(int i11) {
        m1633I(this.f2534X2[i11].toString());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: k */
    public final void mo1624k() {
        super.mo1624k();
        C10569o2 c10569o2 = this.f2529b3;
        if (c10569o2 != null) {
            c10569o2.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        int length;
        AppCompatSpinner appCompatSpinner = (AppCompatSpinner) preferenceViewHolder.f2861a.findViewById(R.id.spinner);
        this.f2530c3 = appCompatSpinner;
        appCompatSpinner.setSoundEffectsEnabled(false);
        SpinnerAdapter adapter = this.f2530c3.getAdapter();
        C10569o2 c10569o2 = this.f2529b3;
        if (!c10569o2.equals(adapter)) {
            this.f2530c3.setAdapter((SpinnerAdapter) c10569o2);
        }
        this.f2530c3.setOnItemSelectedListener(this.f2531d3);
        AppCompatSpinner appCompatSpinner2 = this.f2530c3;
        String str = this.f2535Y2;
        CharSequence[] charSequenceArr = this.f2534X2;
        if (str == null || charSequenceArr == null) {
            length = -1;
        } else {
            length = charSequenceArr.length - 1;
            while (length >= 0) {
                if (!TextUtils.equals(charSequenceArr[length].toString(), str)) {
                    length--;
                }
            }
            length = -1;
        }
        appCompatSpinner2.setSelection(length);
        super.mo1620o(preferenceViewHolder);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public final void mo1622p() {
        this.f2530c3.performClick();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.dropdownPreferenceStyle);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2531d3 = new C7164c(this);
        C10569o2 c10569o2 = new C10569o2(context, R.layout.support_simple_spinner_dropdown_item);
        this.f2529b3 = c10569o2;
        c10569o2.clear();
        CharSequence[] charSequenceArr = this.f2533W2;
        if (charSequenceArr != null) {
            for (CharSequence charSequence : charSequenceArr) {
                c10569o2.add(charSequence.toString());
            }
        }
    }
}
