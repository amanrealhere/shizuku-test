package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;
import p303m5.AbstractC7191v;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* JADX INFO: renamed from: Y2 */
    public final boolean f2599Y2;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.preferenceScreenStyle, android.R.attr.preferenceScreenStyle), 0);
        this.f2599Y2 = true;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: p */
    public final void mo1622p() {
        AbstractC7191v abstractC7191v;
        if (this.f2564Z != null || this.f2561V1 != null || this.f2593S2.size() == 0 || (abstractC7191v = this.f2566b.f30463j) == null) {
            return;
        }
        for (Fragment parentFragment = abstractC7191v; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
        }
        abstractC7191v.getContext();
        abstractC7191v.getActivity();
    }
}
