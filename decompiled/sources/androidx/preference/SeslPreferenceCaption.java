package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.samsung.android.app.smartcapture.R;
import p276l3.AbstractC6550b;

/* JADX INFO: loaded from: classes.dex */
public class SeslPreferenceCaption extends PreferenceCategory {
    public SeslPreferenceCaption(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, AbstractC6550b.m14599b(context, R.attr.seslPreferenceCaptionStyle, android.R.attr.preferenceCategoryStyle), 0);
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        preferenceViewHolder.f2861a.setAccessibilityHeading(false);
    }
}
