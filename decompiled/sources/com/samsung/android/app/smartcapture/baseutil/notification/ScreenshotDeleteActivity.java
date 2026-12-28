package com.samsung.android.app.smartcapture.baseutil.notification;

import af.DialogInterfaceOnClickListenerC0246d;
import af.DialogInterfaceOnDismissListenerC0250h;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotDeleteActivity;
import java.util.HashMap;
import java.util.Locale;
import p013ah.DialogInterfaceOnClickListenerC0256a;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotDeleteActivity extends BaseActivity {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f13296H = 0;

    /* JADX INFO: renamed from: s */
    public AlertDialog f13297s;

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: a */
    public final void mo6541a() {
        Log.m6501a("ScreenshotDeleteActivity", "doAction()");
        Resources resources = getResources();
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.DialogAlertTheme).setTitle((CharSequence) null).setMessage(String.format(Locale.getDefault(), resources.getQuantityString(R.plurals.move_to_trash_file, 1), 1)).setPositiveButton(getText(R.string.notification_move_to_trash), new DialogInterfaceOnClickListenerC0246d(6, this)).setNegativeButton(resources.getString(R.string.cancel), new DialogInterfaceOnClickListenerC0256a(8)).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: yi.a
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                int i12 = ScreenshotDeleteActivity.f13296H;
                ScreenshotDeleteActivity screenshotDeleteActivity = this.f47381a;
                screenshotDeleteActivity.getClass();
                if (keyEvent.getAction() != 1) {
                    return false;
                }
                if (i11 != 3 && i11 != 4) {
                    return false;
                }
                screenshotDeleteActivity.onKeyUp(i11, keyEvent);
                dialogInterface.dismiss();
                return true;
            }
        }).create();
        this.f13297s = alertDialogCreate;
        if (alertDialogCreate == null) {
            Log.m6502b("ScreenshotDeleteActivity", "showDeletePopup() Failed to create alert dialog!");
            finish();
        } else {
            alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(9, this));
            this.f13297s.show();
        }
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: c */
    public final String mo6543c() {
        return "ScreenshotDeleteActivity";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: d */
    public final void mo6544d() {
        switch (this.f13273a) {
            case 5756:
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3424", "Smart select");
                break;
            case 5757:
                HashMap map2 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3424", "Screen write");
                break;
            case 5758:
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3424", "Screen capture");
                break;
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        AlertDialog alertDialog = this.f13297s;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f13297s.dismiss();
        }
        super.finish();
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.m6501a("ScreenshotDeleteActivity", "onCreate()");
        super.onCreate(bundle);
    }
}
