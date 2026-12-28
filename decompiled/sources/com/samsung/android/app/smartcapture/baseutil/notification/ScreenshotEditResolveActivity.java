package com.samsung.android.app.smartcapture.baseutil.notification;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Parcelable;
import android.provider.Settings;
import android.widget.Toast;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.baseutil.analytics.SamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.analytics.SmartCaptureSamsungAnalyticsUtils;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.pkg.PackageUtils;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ScreenshotEditResolveActivity extends BaseActivity {
    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: a */
    public void mo6541a() {
        Log.m6501a(mo6543c(), "doAction()");
        BaseNotification.m6546b(this);
        Intent intent = new Intent("android.intent.action.EDIT");
        intent.setFlags(268435456);
        intent.setDataAndType(this.f13274b, this.f13276d);
        Intent intentCreateChooser = Intent.createChooser(intent, null);
        intentCreateChooser.setFlags(268435456);
        intentCreateChooser.addFlags(1);
        intentCreateChooser.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        PackageManager packageManager = getPackageManager();
        if (packageManager != null) {
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
                if (resolveInfo.activityInfo.packageName != null) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                }
            }
        }
        intentCreateChooser.putParcelableArrayListExtra("extra_chooser_droplist", arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (PackageUtils.m6555a(this, 0, "com.dama.paperartist")) {
            Intent intent2 = new Intent("android.intent.action.EDIT");
            intent2.setComponent(new ComponentName("com.dama.paperartist", "com.dama.paperartist.PaperArtistActivity"));
            intent2.setDataAndType(this.f13274b, this.f13276d);
            intent2.setFlags(268435456);
            intent2.addFlags(1);
            intent2.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
            intent2.putExtra("android.intent.extra.STREAM", this.f13274b);
            arrayList2.add(intent2);
        }
        if (PackageUtils.m6555a(this, 0, ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME)) {
            Intent intent3 = new Intent("android.intent.action.EDIT");
            intent3.setComponent(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, ServiceManagerUtil.PHOTO_EDIT_ACTIVITY_CLASS_NAME));
            intent3.setDataAndType(this.f13274b, this.f13276d);
            intent3.setFlags(268435456);
            intent3.addFlags(1);
            intent3.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
            intent3.putExtra("android.intent.extra.STREAM", this.f13274b);
            intent3.putExtra(ServiceManagerUtil.PHOTO_EDIT_EXTRA_SERVICE_KEY, "spe_crop");
            grantUriPermission(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, this.f13274b, 3);
            arrayList2.add(intent3);
        }
        if (PackageUtils.m6555a(this, 0, "air.com.adobe.pstouch.oem1")) {
            Intent intent4 = new Intent("android.intent.action.EDIT");
            intent4.setComponent(new ComponentName("air.com.adobe.pstouch.oem1", "air.com.adobe.pstouch.oem1.AppEntry"));
            intent4.setDataAndType(this.f13274b, this.f13276d);
            intent4.setFlags(268435456);
            intent4.addFlags(1);
            intent4.addFlags(SpenSettingSelectionInfo.FIND_TYPE_LINK);
            intent4.putExtra("android.intent.extra.STREAM", this.f13274b);
            arrayList2.add(intent4);
        }
        try {
            int size = arrayList2.size();
            Log.m6501a("ScreenshotEditResolveActivity", "size = " + size);
            if (size == 1) {
                Intent intent5 = (Intent) arrayList2.get(0);
                Log.m6501a("ScreenshotEditResolveActivity", "launchImageEditor : Single image edit app - " + intent5.getComponent().getPackageName());
                startActivity(intent5);
            } else {
                if (size <= 1) {
                    Log.m6502b("ScreenshotEditResolveActivity", "launchImageEditor() No edit app? count = " + size);
                    throw new ActivityNotFoundException();
                }
                Intent[] intentArr = new Intent[size];
                for (int i11 = 0; i11 < size; i11++) {
                    intentArr[i11] = new Intent((Intent) arrayList2.get(i11));
                }
                intentCreateChooser.putExtra("android.intent.extra.ALTERNATE_INTENTS", intentArr);
                startActivity(intentCreateChooser);
            }
        } catch (ActivityNotFoundException e2) {
            Log.m6502b("ScreenshotEditResolveActivity", "launchImageEditor() ActivityNotFoundException occured. " + e2);
            HashMap map = DeviceUtils.f12964a;
            if (Settings.System.getInt(getContentResolver(), "minimal_battery_use", 0) != 1) {
                Toast.makeText(this, getString(R.string.cant_open_ps, getString(R.string.photo_editor)), 0).show();
            } else if (DeviceUtils.m6327m0(this)) {
                Toast.makeText(this, getString(R.string.cant_open_photo_editor_in_ps, getString(R.string.reserve_battery_mode)), 0).show();
            } else if (DeviceUtils.m6292Q()) {
                Toast.makeText(this, getString(R.string.cant_open_photo_editor_in_ps, getString(R.string.maximum_power_saving_mode)), 0).show();
            } else {
                Toast.makeText(this, getString(R.string.unable_to_open_ps_in_upsm, getString(R.string.photo_editor)), 0).show();
            }
        }
        finish();
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: c */
    public String mo6543c() {
        return "ScreenshotEditResolveActivity";
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.notification.BaseActivity
    /* JADX INFO: renamed from: d */
    public final void mo6544d() {
        switch (this.f13273a) {
            case 5756:
                HashMap map = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3423", "Smart select");
                break;
            case 5757:
                HashMap map2 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3423", "Screen write");
                break;
            case 5758:
                HashMap map3 = SamsungAnalyticsUtils.f12841a;
                SmartCaptureSamsungAnalyticsUtils.m6200f("342");
                SmartCaptureSamsungAnalyticsUtils.m6196b("342", "3423", "Screen capture");
                break;
        }
    }
}
