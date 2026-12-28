package com.samsung.android.app.smartcapture.smartselect.util;

import android.content.Context;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;

/* JADX INFO: loaded from: classes.dex */
public class SmartSelectToastManager {

    /* JADX INFO: renamed from: a */
    public final Context f16142a;

    /* JADX INFO: renamed from: b */
    public boolean f16143b = true;

    public SmartSelectToastManager(Context context) {
        this.f16142a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m7752a() {
        Log.d("SmartSelectToastManager", "Visibility is changed : false");
        this.f16143b = false;
    }

    /* JADX INFO: renamed from: b */
    public final void m7753b(boolean z9) {
        if (!this.f16143b) {
            Log.d("SmartSelectToastManager", "Already showing close with discard Toast = " + z9);
            return;
        }
        m7752a();
        Log.d("SmartSelectToastManager", "show Toast with discard, fromPreview? = " + z9);
        int i11 = Rune.f13062g0 ? R.string.ai_select_closed : R.string.smart_select_closed_and_selection_discarded;
        Context context = this.f16142a;
        Toast.makeText(new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.Light), context.getResources().getString(i11), 0).show();
    }
}
