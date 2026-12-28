package com.samsung.android.app.settings;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.service.quicksettings.TileService;
import android.text.TextUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import java.util.HashMap;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
public class RetailResetReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null && "com.samsung.sea.rm.DEMO_RESET_STARTED".equals(action)) {
            HashMap map = DeviceUtils.f12964a;
            String strM6632a = "";
            try {
                strM6632a = SemSystemPropertiesWrapper.m6632a("ro.csc.sales_code");
                if (TextUtils.isEmpty(strM6632a)) {
                    strM6632a = SemSystemPropertiesWrapper.m6632a("ril.sales_code");
                }
            } catch (Exception e2) {
                AbstractC6317a.m14175s(e2, "getSalesCode : e=", "DeviceUtils");
            }
            Log.m6501a("DeviceUtils", "getSalesCode : salesCode = " + strM6632a);
            boolean z9 = true;
            boolean z11 = "PAP".equals(strM6632a) || "FOP".equals(strM6632a) || "LDU".equals(strM6632a);
            boolean z12 = Settings.Secure.getInt(context.getContentResolver(), "shopdemo", 0) == 1;
            boolean z13 = "VZW".equals(strM6632a) && Settings.Secure.getInt(context.getContentResolver(), "verizonwireless_store_demo_mode", 0) != 0;
            if (!z11 && !z12 && !z13) {
                z9 = false;
            }
            if (z9) {
                Log.m6501a("DeviceUtils", "isExhibitionMode : ldu = " + z11 + ", shop = " + z12 + ", vzwShop = " + z13);
            }
            if (z9) {
                Log.m6501a("RetailResetReceiver", "onReceive : ACTION_DEMO_RESET_START");
                SettingsUtils.m5502e(context);
                TileService.requestListeningState(context, new ComponentName(context.getApplicationContext(), "com.samsung.android.app.screenrecorder.view.RecordScreenTile"));
            }
        }
    }
}
