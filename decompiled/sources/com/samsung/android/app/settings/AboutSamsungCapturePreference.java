package com.samsung.android.app.settings;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/settings/AboutSamsungCapturePreference;", "Landroidx/preference/Preference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AboutSamsungCapturePreference extends Preference {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AboutSamsungCapturePreference(Context context) {
        this(context, null, 0, 6, null);
        AbstractC6405j.m14278f(context, "context");
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder holder) {
        AbstractC6405j.m14278f(holder, "holder");
        super.mo1620o(holder);
        TextView textView = (TextView) holder.f2861a.findViewById(R.id.about_samsung_capture_title);
        textView.setText(textView.getContext().getString(R.string.about_samsung_capture));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AboutSamsungCapturePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC6405j.m14278f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AboutSamsungCapturePreference(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC6405j.m14278f(context, "context");
        this.f2589y2 = R.layout.about_samsung_capture_preference_layout;
    }

    public /* synthetic */ AboutSamsungCapturePreference(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
