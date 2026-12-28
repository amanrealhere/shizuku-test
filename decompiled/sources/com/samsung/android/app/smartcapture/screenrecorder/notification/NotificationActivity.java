package com.samsung.android.app.smartcapture.screenrecorder.notification;

import af.DialogInterfaceOnClickListenerC0245c;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.device.DexUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p309mj.DialogInterfaceOnClickListenerC7283d;
import p309mj.DialogInterfaceOnDismissListenerC7281b;
import p309mj.RunnableC7280a;

/* JADX INFO: loaded from: classes.dex */
public class NotificationActivity extends Activity {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f13993f = 0;

    /* JADX INFO: renamed from: a */
    public String f13994a;

    /* JADX INFO: renamed from: b */
    public Uri f13995b;

    /* JADX INFO: renamed from: c */
    public final Handler f13996c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public boolean f13997d = false;

    /* JADX INFO: renamed from: e */
    public boolean f13998e = false;

    /* JADX INFO: renamed from: a */
    public final void m7047a() {
        Log.m7178d("NotificationActivity", "cancelNotification");
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        notificationManager.cancel(1334);
        notificationManager.cancel(1332);
    }

    /* JADX INFO: renamed from: b */
    public final void m7048b() {
        this.f13996c.post(new RunnableC7280a(this, 0));
        m7047a();
        finish();
    }

    /* JADX INFO: renamed from: c */
    public final void m7049c(String str, String str2) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.DialogAlertTheme).setMessage(String.format(getString(R.string.request_to_open_settings), str2)).setPositiveButton(R.string.settings, new DialogInterfaceOnClickListenerC0245c(6, this, str)).setNegativeButton(R.string.noti_cancel, new DialogInterfaceOnClickListenerC0256a(4)).create();
        alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC7281b(this, 3));
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: d */
    public final void m7050d(String str) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.DialogAlertTheme).setTitle(String.format(getString(R.string.download_ps), str)).setMessage(getString(R.string.to_use_this_function_download_ps, str)).setPositiveButton(R.string.download_popup_button_download, new DialogInterfaceOnClickListenerC7283d(this, 0)).setNegativeButton(R.string.download_popup_button_cancel, new DialogInterfaceOnClickListenerC0256a(3)).create();
        alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC7281b(this, 2));
        alertDialogCreate.show();
    }

    /* JADX INFO: renamed from: e */
    public final void m7051e(int i11, int i12, Intent intent) {
        AlertDialog alertDialogCreate = new AlertDialog.Builder(this, R.style.DialogAlertTheme).setTitle(i11).setMessage(i12).setPositiveButton(R.string.search, new DialogInterfaceOnClickListenerC0245c(5, this, intent)).setNegativeButton(R.string.noti_cancel, new DialogInterfaceOnClickListenerC0256a(2)).create();
        alertDialogCreate.setOnDismissListener(new DialogInterfaceOnDismissListenerC7281b(this, 1));
        alertDialogCreate.show();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.f13994a = intent.getAction();
        this.f13997d = DexUtils.m6360i(getBaseContext().getDisplay());
        Log.m7178d("NotificationActivity", "onCreate, action = " + this.f13994a);
        this.f13995b = (Uri) intent.getParcelableExtra("uri");
        String stringExtra = intent.getStringExtra("absoluteFilePath");
        if (this.f13995b == null) {
            Log.m7175a("NotificationActivity", "onCreate, mUri is null. finish! ");
            m7048b();
            return;
        }
        if (stringExtra == null || FileUtils.m6414p(stringExtra)) {
            if (!this.f13997d || this.f13998e) {
                return;
            }
            this.f13998e = true;
            new Thread(new RunnableC7280a(this, 1)).start();
            return;
        }
        Log.m7175a("NotificationActivity", "onCreate(): " + stringExtra + " is not exist.");
        m7048b();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        this.f13996c.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onEnterAnimationComplete() {
        super.onEnterAnimationComplete();
        if (this.f13997d || this.f13998e) {
            return;
        }
        this.f13998e = true;
        new Thread(new RunnableC7280a(this, 1)).start();
    }
}
