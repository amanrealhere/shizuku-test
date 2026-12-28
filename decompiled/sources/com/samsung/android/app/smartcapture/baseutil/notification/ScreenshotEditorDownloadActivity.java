package com.samsung.android.app.smartcapture.baseutil.notification;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.log.Log;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotEditorDownloadActivity extends Activity {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f13298b = 0;

    /* JADX INFO: renamed from: a */
    public AlertDialog f13299a;

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditorDownloadActivity$4 */
    class DialogInterfaceOnClickListenerC23454 implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i11) {
            dialogInterface.dismiss();
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        AlertDialog alertDialog = this.f13299a;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f13299a.dismiss();
        }
        super.finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m6501a("ScreenshotEditorDownloadActivity", "onCreate()");
        BaseNotification.m6546b(getBaseContext());
        Log.m6501a("ScreenshotEditorDownloadActivity", "showPhotoEditorDownloadDialog()");
        String str = String.format(getString(R.string.download_ps), getString(R.string.photo_editor_app_name));
        String str2 = String.format(getString(R.string.to_use_this_function_download_ps), getString(R.string.photo_editor_app_name));
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(str).setMessage(str2).setNegativeButton(R.string.download_popup_button_cancel, new DialogInterfaceOnClickListenerC23454()).setPositiveButton(R.string.download_popup_button_download, new DialogInterface.OnClickListener() { // from class: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditorDownloadActivity.3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                ScreenshotEditorDownloadActivity screenshotEditorDownloadActivity = ScreenshotEditorDownloadActivity.this;
                int i12 = ScreenshotEditorDownloadActivity.f13298b;
                Intent intent = new Intent();
                intent.setClassName("com.sec.android.app.samsungapps", "com.sec.android.app.samsungapps.Main");
                intent.putExtra("directcall", true);
                intent.putExtra("callerType", 1);
                intent.putExtra("GUID", ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME);
                intent.addFlags(335544352);
                try {
                    screenshotEditorDownloadActivity.startActivity(intent);
                } catch (ActivityNotFoundException e2) {
                    Log.m6502b("ScreenshotEditorDownloadActivity", "ActivityNotFoundException occured : " + e2);
                }
                dialogInterface.dismiss();
            }
        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditorDownloadActivity.2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 1) {
                    return false;
                }
                if (i11 != 3 && i11 != 4) {
                    return false;
                }
                ScreenshotEditorDownloadActivity.this.onKeyUp(i11, keyEvent);
                dialogInterface.dismiss();
                return true;
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.f13299a = alertDialogCreate;
        alertDialogCreate.show();
        this.f13299a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditorDownloadActivity.5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i11 = ScreenshotEditorDownloadActivity.f13298b;
                Handler handler = new Handler(Looper.getMainLooper());
                final ScreenshotEditorDownloadActivity screenshotEditorDownloadActivity = ScreenshotEditorDownloadActivity.this;
                handler.postDelayed(new Runnable() { // from class: com.samsung.android.app.smartcapture.baseutil.notification.ScreenshotEditorDownloadActivity.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ScreenshotEditorDownloadActivity screenshotEditorDownloadActivity2 = ScreenshotEditorDownloadActivity.this;
                        screenshotEditorDownloadActivity2.finish();
                        screenshotEditorDownloadActivity2.overridePendingTransition(0, 0);
                    }
                }, 330L);
            }
        });
    }
}
