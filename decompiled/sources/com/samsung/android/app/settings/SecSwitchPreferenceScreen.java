package com.samsung.android.app.settings;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SeslSwitchPreferenceScreen;

/* JADX INFO: loaded from: classes.dex */
public class SecSwitchPreferenceScreen extends SeslSwitchPreferenceScreen {

    /* JADX INFO: renamed from: c3 */
    public boolean f10000c3;

    /* JADX INFO: renamed from: d3 */
    public boolean f10001d3;

    /* JADX INFO: renamed from: e3 */
    public View f10002e3;

    public SecSwitchPreferenceScreen(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f10000c3 = false;
        this.f10001d3 = true;
    }

    /* JADX INFO: renamed from: J */
    public static void m5490J(View view) {
        if (view == null) {
            return;
        }
        view.setTooltipText(null);
        view.setContentDescription(null);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                m5490J(viewGroup.getChildAt(i11));
            }
        }
    }

    @Override // androidx.preference.SeslSwitchPreferenceScreen, androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        View view = preferenceViewHolder.f2861a;
        TextView textView = (TextView) view.findViewById(R.id.summary);
        this.f10002e3 = view.findViewById(R.id.switch_widget);
        if (this.f10000c3) {
            if (textView != null) {
                textView.setTextColor(textView.getContext().getResources().getColor(com.samsung.android.app.smartcapture.R.color.settings_switch_bar_text_on));
            }
        } else if (textView != null) {
            Context context = textView.getContext();
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true);
            if (typedValue.resourceId > 0) {
                textView.setTextColor(context.getResources().getColorStateList(typedValue.resourceId));
            }
        }
        textView.setAlpha(this.f10001d3 ? 1.0f : 0.4f);
        this.f10002e3.setEnabled(this.f10001d3);
        this.f10002e3.setClickable(this.f10001d3);
        m5490J(view);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final void mo1657y(boolean z9) {
        this.f10001d3 = z9;
        super.mo1657y(z9);
    }

    public SecSwitchPreferenceScreen(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f10000c3 = false;
        this.f10001d3 = true;
    }

    public SecSwitchPreferenceScreen(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11, 0);
        this.f10000c3 = false;
        this.f10001d3 = true;
    }

    public SecSwitchPreferenceScreen(Context context) {
        super(context, null);
        this.f10000c3 = false;
        this.f10001d3 = true;
    }
}
