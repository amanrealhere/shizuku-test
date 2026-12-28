package com.samsung.android.app.settings;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;

/* JADX INFO: loaded from: classes.dex */
public class ScreenRecorderFolderPickerPreference extends FolderPickerPreference {
    public ScreenRecorderFolderPickerPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f9965T2 = MediaSaveUtil.m6423f(context);
    }

    @Override // com.samsung.android.app.settings.FolderPickerPreference
    /* JADX INFO: renamed from: G */
    public final boolean mo5480G(Uri uri, String str) {
        if (!super.mo5480G(uri, str)) {
            return false;
        }
        MediaSaveUtil.MediaSaveInfo mediaSaveInfo = this.f9965T2;
        MediaSaveUtil.m6427j(this.f9962Q2, mediaSaveInfo.f13106a + ":" + mediaSaveInfo.f13107b);
        return true;
    }

    @Override // com.samsung.android.app.settings.FolderPickerPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public final void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        TextView textView = (TextView) preferenceViewHolder.f2861a.findViewById(R.id.folder_picker_pref_title);
        if (textView != null) {
            textView.setText(this.f9962Q2.getResources().getString(R.string.settings_folder_picker_screen_recordings_in));
        }
    }

    public ScreenRecorderFolderPickerPreference(Context context) {
        this(context, null);
    }

    public ScreenRecorderFolderPickerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScreenRecorderFolderPickerPreference(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }
}
