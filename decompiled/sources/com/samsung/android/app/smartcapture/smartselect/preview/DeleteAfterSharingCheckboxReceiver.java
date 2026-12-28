package com.samsung.android.app.smartcapture.smartselect.preview;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.samsung.android.app.smartcapture.baseutil.DeleteAfterSharingCheckHandler;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.setting.SmartCaptureSettingsUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeleteAfterSharingCheckboxReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "com.android.intentresolver.action.DELETE_AFTER_SHARING".equals(intent.getAction())) {
            boolean booleanExtra = intent.getBooleanExtra("checked_value", false);
            boolean booleanExtra2 = intent.getBooleanExtra("share_text_only", false);
            String stringExtra = intent.getStringExtra("from");
            if (stringExtra != null && stringExtra.equals("smart_select_text_without_ocr") && booleanExtra2) {
                boolean z9 = SmartCaptureSettingsUtils.m6695a(context, 0, "delete_shared_screenshots") == 1;
                Log.m6501a("DeleteAfterSharingCheckboxReceiver", "Capture shares text. So, the operation to delete screenshot after sharing will be operated with setting value");
                booleanExtra = z9;
            }
            ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
            String packageName = componentName != null ? componentName.getPackageName() : null;
            Log.m6504d("DeleteAfterSharingCheckboxReceiver", "onReceive() : isDeleteAfterSharingChecked : " + booleanExtra + " chosenPackageName : " + packageName);
            PreviewActivity previewActivity = PreviewActivity.f15897b3;
            if (previewActivity != null) {
                previewActivity.m7696u(packageName);
                PreviewActivity.m7688c();
                if (booleanExtra || "com.samsung.android.app.memory".equals(packageName)) {
                    previewActivity.m7691g(true);
                } else {
                    previewActivity.m7695q(Boolean.TRUE);
                }
            } else {
                Log.m6502b("DeleteAfterSharingCheckboxReceiver", "PreviewActivity instance is null.");
            }
            new DeleteAfterSharingCheckHandler(context).m6183a(booleanExtra);
        }
    }
}
