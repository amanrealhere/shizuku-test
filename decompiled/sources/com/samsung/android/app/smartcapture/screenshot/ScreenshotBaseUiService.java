package com.samsung.android.app.smartcapture.screenshot;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.sep.SepWrapper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ScreenshotBaseUiService extends Service {

    /* JADX INFO: renamed from: a */
    public final Binder f14761a = new Binder();

    @Override // android.app.Service
    public void onDestroy() {
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        HashMap map = DeviceUtils.f12964a;
        SepWrapper.ActivityManager.m6638b(activityManager, this.f14761a, Process.myPid(), false);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i11, int i12) {
        int iOnStartCommand = super.onStartCommand(intent, i11, i12);
        ActivityManager activityManager = (ActivityManager) getSystemService("activity");
        HashMap map = DeviceUtils.f12964a;
        SepWrapper.ActivityManager.m6638b(activityManager, this.f14761a, Process.myPid(), true);
        return iOnStartCommand;
    }
}
