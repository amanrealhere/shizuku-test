package com.samsung.android.smartcapture.edge;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.UserHandle;
import com.samsung.android.app.SemDualAppManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper$Build$VERSION;

/* JADX INFO: loaded from: classes2.dex */
public class StarterActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        try {
            int iM6330o = DeviceUtils.m6330o(getApplicationContext());
            Log.m6501a("StarterActivity", "focusedUserId : " + iM6330o);
            if (SemDualAppManager.isDualAppId(iM6330o)) {
                iM6330o = 0;
            }
            if (SepWrapper$Build$VERSION.m6645a() >= 110500) {
                SharedPreferences.Editor editorEdit = getApplicationContext().getSharedPreferences("ai_assist_edge_panel_help_layout", 0).edit();
                editorEdit.putBoolean("doNotShowAgainPopup", true);
                editorEdit.apply();
            }
            UserHandle userHandleM6673b = SepWrapper.UserHandle.m6673b(iM6330o);
            if (userHandleM6673b == null) {
                userHandleM6673b = UserHandle.SEM_CURRENT;
            }
            Intent intent2 = new Intent();
            intent2.setClassName("com.samsung.android.app.smartcapture", "com.samsung.android.app.smartcapture.smartselect.SmartClipMainService");
            intent2.addFlags(268697600);
            Bundle bundle2 = new Bundle();
            Bundle extras = intent.getExtras();
            if (extras != null) {
                bundle2.putString("select_mode", extras.getString("select_mode"));
                bundle2.putBoolean("isPreviewVisible", extras.getBoolean("isPreviewVisible"));
                bundle2.putBoolean("isKeyguardLocked", DeviceUtils.m6301Z(getApplicationContext()));
            }
            bundle2.putBoolean("startFromEdge", true);
            intent2.putExtras(bundle2);
            semStartServiceAsUser(intent2, userHandleM6673b);
        } catch (Exception e2) {
            Log.m6502b("StarterActivity", e2.toString());
        }
        finish();
    }
}
