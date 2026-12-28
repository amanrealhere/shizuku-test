package com.samsung.android.app.smartcapture.screenshot;

import android.R;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.widget.Toast;
import com.samsung.android.app.smartcapture.baseutil.DeleteAfterSharingCheckHandler;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.BaseNotification;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;

/* JADX INFO: loaded from: classes.dex */
public class DeleteAfterSharingCheckboxReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "com.android.intentresolver.action.DELETE_AFTER_SHARING".equals(intent.getAction())) {
            boolean booleanExtra = intent.getBooleanExtra("checked_value", false);
            ComponentName componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
            String packageName = componentName != null ? componentName.getPackageName() : null;
            Log.m6504d("DeleteAfterSharingCheckboxReceiver", "onReceive() : isDeleteAfterSharingChecked : " + booleanExtra + " chosenPackageName : " + packageName);
            Bundle extras = intent.getExtras();
            if (extras == null) {
                Log.m6502b("DeleteAfterSharingCheckboxReceiver", "bundle is null");
                return;
            }
            boolean zEquals = "com.samsung.android.app.memory".equals(packageName);
            if (booleanExtra || zEquals) {
                String string = extras.getString("originalImageFilePath");
                if (TextUtils.isEmpty(string)) {
                    Log.m6502b("DeleteAfterSharingCheckboxReceiver", "onReceive() : Image file path is empty");
                } else if (FileUtils.m6407i(context, string)) {
                    BaseNotification.m6546b(context);
                    Log.m6504d("DeleteAfterSharingCheckboxReceiver", "onReceive() : File delete success");
                } else {
                    Log.m6502b("DeleteAfterSharingCheckboxReceiver", "onReceive() : File delete failure");
                }
            } else {
                boolean z9 = extras.getBoolean("isSharingFromNotification", false);
                boolean z11 = DeviceUtils.m6315g0(context) && !PackageUtils.m6556b(context, "com.sec.android.gallery3d");
                if (!z9 && !z11) {
                    Toast.makeText(new ContextThemeWrapper(context, R.style.Theme.DeviceDefault.DayNight), context.getResources().getString(com.samsung.android.app.smartcapture.R.string.save_in_gallery_noti_ticker), 0).show();
                }
            }
            new DeleteAfterSharingCheckHandler(context).m6183a(booleanExtra);
        }
    }
}
