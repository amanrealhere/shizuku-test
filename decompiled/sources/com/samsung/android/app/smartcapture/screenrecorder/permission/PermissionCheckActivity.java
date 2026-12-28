package com.samsung.android.app.smartcapture.screenrecorder.permission;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog;
import com.samsung.android.app.smartcapture.screenrecorder.util.Log;
import com.samsung.android.app.smartcapture.screenrecorder.util.ScreenRecorderSharePreference;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public class PermissionCheckActivity extends Activity {

    /* JADX INFO: renamed from: d */
    public String[] f14077d;

    /* JADX INFO: renamed from: a */
    public boolean f14074a = true;

    /* JADX INFO: renamed from: b */
    public boolean f14075b = false;

    /* JADX INFO: renamed from: c */
    public boolean f14076c = false;

    /* JADX INFO: renamed from: e */
    public final ArrayList f14078e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public boolean f14079f = false;

    /* JADX INFO: renamed from: s */
    public final BroadcastReceiver f14080s = new BroadcastReceiver() { // from class: com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionCheckActivity.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (intent != null) {
                String action = intent.getAction();
                Log.m7178d("PermissionCheckActivity", "onReceive : action is " + action);
                if (action != null && action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                    String stringExtra = intent.getStringExtra("reason");
                    if ("recentapps".equals(stringExtra) || "homekey".equals(stringExtra)) {
                        PermissionCheckActivity.this.finishAndRemoveTask();
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: H */
    public final PermissionManager.PermissionCheckAbortRequestListener f14073H = new C23992();

    /* JADX INFO: renamed from: com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionCheckActivity$2 */
    public class C23992 implements PermissionManager.PermissionCheckAbortRequestListener {
        public C23992() {
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.m7175a("PermissionCheckActivity", "onCreate");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        registerReceiver(this.f14080s, intentFilter, 4);
        Intent intent = getIntent();
        boolean z9 = false;
        if (intent != null) {
            this.f14075b = intent.getBooleanExtra("recordAudioOnly", false);
        }
        ArrayList arrayList = new ArrayList();
        if (!this.f14075b) {
            arrayList.add("android.permission.CAMERA");
        }
        String strM7191d = ScreenRecorderSharePreference.f14444c.m7191d(this, "record_sound", "media_sound");
        if ("media_sound".equals(strM7191d) || "all_sounds_with_mic".equals(strM7191d)) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        this.f14077d = strArr;
        int length = strArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                z9 = true;
                break;
            } else if (checkSelfPermission(strArr[i11]) == -1) {
                break;
            } else {
                i11++;
            }
        }
        this.f14074a = z9;
        if (z9) {
            finish();
        } else {
            requestPermissions(this.f14077d, 100);
            PermissionManager.f14086c = this.f14073H;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        Log.m7175a("PermissionCheckActivity", "onDestroy");
        if (this.f14079f) {
            Log.m7176b("PermissionCheckActivity", "invokePermissionResultHandlerOfService : Already invoked");
        } else {
            this.f14079f = true;
            boolean z9 = this.f14074a;
            boolean z11 = this.f14076c;
            Log.m7175a("PermissionManager", "onPermissionResult, hasPermission is " + z9);
            PermissionManager.ResultHandler resultHandler = PermissionManager.f14085b;
            if (resultHandler != null) {
                resultHandler.mo7038a(z9, z11);
            }
        }
        try {
            unregisterReceiver(this.f14080s);
        } catch (IllegalArgumentException e2) {
            Log.m7176b("PermissionCheckActivity", e2.toString());
        }
        PermissionManager.f14086c = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "onRequestPermissionsResult requestCode : ", " /  grantResults.length : ");
        sbM19444j.append(iArr.length);
        Log.m7175a("PermissionCheckActivity", sbM19444j.toString());
        if (i11 == 100 && iArr.length == this.f14077d.length) {
            for (int i12 : iArr) {
                if (i12 != 0) {
                    int i13 = 0;
                    while (true) {
                        int length = iArr.length;
                        ArrayList<String> arrayList = this.f14078e;
                        if (i13 >= length) {
                            if (arrayList.isEmpty()) {
                                this.f14074a = true;
                                finish();
                                return;
                            }
                            ScrollView scrollView = (ScrollView) View.inflate(this, R.layout.permission_popup, null);
                            ((TextView) scrollView.findViewById(R.id.description)).setText(Html.fromHtml(getString(R.string.permission_popup_body, "<B>" + getString(R.string.screen_recorder) + "</B>"), 0));
                            LinearLayout contentView = (LinearLayout) scrollView.findViewById(R.id.contents);
                            PermissionAlertDialog.Builder builder = new PermissionAlertDialog.Builder(this);
                            for (String permission : arrayList) {
                                AbstractC6405j.m14278f(permission, "permission");
                                builder.f13316b.add(permission);
                            }
                            builder.f13319e = scrollView;
                            AbstractC6405j.m14278f(contentView, "contentView");
                            builder.f13320f = contentView;
                            builder.f13317c = R.style.DialogAlertTheme;
                            String title = getString(R.string.permission_popup_title);
                            AbstractC6405j.m14278f(title, "title");
                            builder.f13318d = title;
                            builder.f13321g = new PermissionAlertDialog.ButtonListener() { // from class: com.samsung.android.app.smartcapture.screenrecorder.permission.PermissionCheckActivity.3
                                @Override // com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog.ButtonListener
                                /* JADX INFO: renamed from: a */
                                public final void mo6559a() {
                                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                    intent.addCategory("android.intent.category.DEFAULT");
                                    StringBuilder sb2 = new StringBuilder("package:");
                                    PermissionCheckActivity permissionCheckActivity = PermissionCheckActivity.this;
                                    sb2.append(permissionCheckActivity.getApplicationContext().getPackageName());
                                    intent.setData(Uri.parse(sb2.toString()));
                                    intent.setFlags(343932928);
                                    intent.putExtra("hideInfoButton", true);
                                    permissionCheckActivity.startActivity(intent);
                                    permissionCheckActivity.finish();
                                }

                                @Override // com.samsung.android.app.smartcapture.baseutil.pkg.PermissionAlertDialog.ButtonListener
                                /* JADX INFO: renamed from: b */
                                public final void mo6560b() {
                                    PermissionCheckActivity.this.finish();
                                }
                            };
                            builder.m6558b().f13314a.show();
                            this.f14076c = true;
                            return;
                        }
                        String str = strArr[i13];
                        if (iArr[i13] != 0) {
                            str.getClass();
                            switch (str) {
                                case "android.permission.BLUETOOTH_CONNECT":
                                    Log.m7175a("PermissionCheckActivity", "handlePermissionResult, BLUETOOTH_CONNECT permission is denied");
                                    arrayList.add("android.permission.BLUETOOTH_CONNECT");
                                    break;
                                case "android.permission.CAMERA":
                                    Log.m7175a("PermissionCheckActivity", "handlePermissionResult, CAMERA permission is denied");
                                    arrayList.add("android.permission.CAMERA");
                                    break;
                                case "android.permission.RECORD_AUDIO":
                                    if (!this.f14075b) {
                                        Log.m7175a("PermissionCheckActivity", "handlePermissionResult, RECORD_AUDIO permission is denied");
                                        ScreenRecorderSharePreference screenRecorderSharePreference = ScreenRecorderSharePreference.f14444c;
                                        String strM7191d = screenRecorderSharePreference.m7191d(this, "record_sound", "media_sound");
                                        if ("media_sound".equals(strM7191d) || "all_sounds_with_mic".equals(strM7191d)) {
                                            screenRecorderSharePreference.m7194g(this, "record_sound", "mute");
                                        }
                                        break;
                                    } else {
                                        Log.m7175a("PermissionCheckActivity", "handlePermissionResult, showPermissionPopup (audio only case)");
                                        arrayList.add("android.permission.RECORD_AUDIO");
                                        break;
                                    }
                                    break;
                            }
                        }
                        i13++;
                    }
                }
            }
            this.f14074a = true;
            finish();
        }
    }
}
