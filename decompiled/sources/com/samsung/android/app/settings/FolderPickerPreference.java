package com.samsung.android.app.settings;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaSaveUtil;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes.dex */
public abstract class FolderPickerPreference extends Preference {

    /* JADX INFO: renamed from: Q2 */
    public final Context f9962Q2;

    /* JADX INFO: renamed from: R2 */
    public View f9963R2;

    /* JADX INFO: renamed from: S2 */
    public TextView f9964S2;

    /* JADX INFO: renamed from: T2 */
    public MediaSaveUtil.MediaSaveInfo f9965T2;

    public FolderPickerPreference(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2589y2 = R.layout.folder_picker_preference;
        this.f9962Q2 = context;
    }

    /* JADX INFO: renamed from: G */
    public boolean mo5480G(Uri uri, String str) {
        MediaSaveUtil.MediaSaveInfo mediaSaveInfo;
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        Log.m6504d("FolderPickerPreference", "uri : " + uri);
        String strSubstring4 = uri.getPath().substring(1);
        String str2 = MediaSaveUtil.f13104a;
        if (strSubstring4 == null) {
            mediaSaveInfo = new MediaSaveUtil.MediaSaveInfo(str);
        } else {
            if (strSubstring4.startsWith("device_storage/")) {
                strSubstring = strSubstring4.substring(15);
                strSubstring2 = "external_primary";
            } else if (strSubstring4.startsWith("external/storage/")) {
                strSubstring = strSubstring4.substring(17);
                strSubstring2 = null;
            } else {
                mediaSaveInfo = new MediaSaveUtil.MediaSaveInfo(str);
            }
            int iIndexOf = strSubstring.indexOf(File.separator);
            if (iIndexOf == -1) {
                if (strSubstring2 != null) {
                    strSubstring = strSubstring2;
                }
                strSubstring3 = "";
            } else {
                if (strSubstring2 == null) {
                    strSubstring2 = strSubstring.substring(0, iIndexOf);
                }
                String str3 = strSubstring2;
                strSubstring3 = strSubstring.substring(iIndexOf + 1);
                strSubstring = str3;
            }
            MediaSaveUtil.MediaSaveInfo mediaSaveInfo2 = new MediaSaveUtil.MediaSaveInfo();
            mediaSaveInfo2.f13106a = strSubstring;
            mediaSaveInfo2.f13107b = strSubstring3;
            mediaSaveInfo = mediaSaveInfo2;
        }
        String strM6418a = MediaSaveUtil.m6418a(mediaSaveInfo);
        File file = new File(new File(strM6418a), ".smart_capture_path_test");
        try {
            if (!file.createNewFile()) {
                Log.m6502b("MediaSaveUtil", "checkInvalidPath: file could not be created at " + strM6418a);
                Context context = this.f9962Q2;
                Toast.makeText(context, context.getString(R.string.invalid_resource_path_specified), 0).show();
                return false;
            }
            file.delete();
            this.f9965T2 = mediaSaveInfo;
            Log.m6504d("FolderPickerPreference", "mCurrentSaveInfo : " + this.f9965T2);
            m5482I();
            return true;
        } catch (Exception e2) {
            Log.m6503c("MediaSaveUtil", "checkInvalidPath: failed to create file at " + strM6418a, e2);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m5481H(boolean z9) {
        mo1657y(z9);
        View view = this.f9963R2;
        if (view != null) {
            view.setEnabled(z9);
            TextView textView = this.f9964S2;
            if (textView != null) {
                textView.setEnabled(z9);
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m5482I() {
        if (this.f9964S2 != null) {
            MediaSaveUtil.MediaSaveInfo mediaSaveInfo = this.f9965T2;
            boolean zEquals = mediaSaveInfo.f13106a.equals("external_primary");
            Context context = this.f9962Q2;
            String string = zEquals ? context.getString(R.string.settings_folder_picker_internal_storage_text) : context.getString(R.string.settings_folder_pikcer_sd_card_text);
            if (!mediaSaveInfo.f13107b.isEmpty()) {
                StringBuilder sbM170v = AbstractC0073a.m170v(string);
                sbM170v.append(File.separator);
                sbM170v.append(mediaSaveInfo.f13107b);
                string = sbM170v.toString();
            }
            if (DeviceUtils.m6311e0(context)) {
                List listAsList = Arrays.asList(string.split("/"));
                Collections.reverse(listAsList);
                string = String.join("/", listAsList);
            }
            this.f9964S2.setText(string);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e */
    public final Context mo1646e() {
        return this.f9962Q2;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: o */
    public void mo1620o(PreferenceViewHolder preferenceViewHolder) {
        super.mo1620o(preferenceViewHolder);
        View view = preferenceViewHolder.f2861a;
        this.f9963R2 = view.findViewById(R.id.folder_picker_container);
        this.f9964S2 = (TextView) view.findViewById(R.id.folder_picker_pref_path);
        m5482I();
    }

    public FolderPickerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }
}
