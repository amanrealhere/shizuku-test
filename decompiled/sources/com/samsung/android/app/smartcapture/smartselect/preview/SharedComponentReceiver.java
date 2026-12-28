package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;

/* JADX INFO: loaded from: classes.dex */
public class SharedComponentReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "action_share_chosen_component".equals(intent.getAction())) {
            String packageName = ((ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT")).getPackageName();
            boolean booleanExtra = intent.getBooleanExtra("isFromExtractText", false);
            PreviewActivity previewActivity = PreviewActivity.f15897b3;
            if (previewActivity == null) {
                Log.m6502b("SharedComponentReceiver", "PreviewActivity instance is null.");
                return;
            }
            previewActivity.m7696u(packageName);
            if (SmartCaptureSettingsUtils.m6695a(context, 0, "delete_shared_screenshots") != 1 && !"com.samsung.android.app.memory".equals(packageName)) {
                PreviewActivity.m7688c();
                previewActivity.m7695q(Boolean.TRUE);
            } else {
                if (!booleanExtra) {
                    PreviewActivity.m7688c();
                }
                previewActivity.m7691g(true);
            }
        }
    }
}
