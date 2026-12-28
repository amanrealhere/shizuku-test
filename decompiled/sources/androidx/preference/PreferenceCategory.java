package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;

/* JADX INFO: loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.preferenceCategoryStyle, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: D */
    public final boolean mo1625D() {
        return !super.mo1649i();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: i */
    public final boolean mo1649i() {
        return false;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        preferenceViewHolder.f2861a.setAccessibilityHeading(true);
    }
}
