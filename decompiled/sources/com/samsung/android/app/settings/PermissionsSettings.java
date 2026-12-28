package com.samsung.android.app.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.SeslSwitchBar;
import com.samsung.android.app.smartcapture.R;
import p303m5.AbstractC7191v;

/* JADX INFO: loaded from: classes.dex */
public class PermissionsSettings extends AbstractC7191v {
    @Override // p303m5.AbstractC7191v
    /* JADX INFO: renamed from: i */
    public final void mo5030i(String str) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        SeslSwitchBar seslSwitchBar;
        super.onActivityCreated(bundle);
        PreferenceSettingsActivity preferenceSettingsActivity = (PreferenceSettingsActivity) getActivity();
        if (preferenceSettingsActivity == null || (seslSwitchBar = preferenceSettingsActivity.f9970w2) == null) {
            return;
        }
        if (seslSwitchBar.getVisibility() == 0) {
            seslSwitchBar.setVisibility(8);
            seslSwitchBar.f1105b.setOnCheckedChangeListener(null);
        }
        seslSwitchBar.f1113k2.f42113a = " ";
        seslSwitchBar.f1112j2 = null;
    }

    @Override // p303m5.AbstractC7191v, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.settings_permissions_layout, viewGroup, false);
        viewInflate.setFocusable(false);
        return viewInflate;
    }
}
