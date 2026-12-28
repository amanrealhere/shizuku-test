package com.samsung.android.app.smartcapture.screenrecorder.util;

import android.content.Context;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.app.smartcapture.baseutil.sep.SemDvfsManagerWrapper;
import com.samsung.android.app.smartcapture.baseutil.sep.SemSystemPropertiesWrapper;
import com.samsung.android.os.SemDvfsManager;

/* JADX INFO: loaded from: classes.dex */
public class Booster {

    /* JADX INFO: renamed from: a */
    public final Context f14439a;

    /* JADX INFO: renamed from: b */
    public final SemDvfsManager f14440b;

    /* JADX INFO: renamed from: c */
    public final String f14441c;

    public Booster(ContextThemeWrapper contextThemeWrapper) {
        this.f14440b = null;
        this.f14439a = contextThemeWrapper;
        Log.m7178d("Booster", "prepareBooster");
        this.f14441c = SemSystemPropertiesWrapper.m6632a("ro.hardware.chipname").toLowerCase();
        Log.m7178d("Booster", "prepareBooster chipName is " + this.f14441c);
        SemDvfsManager semDvfsManagerM6626a = SemDvfsManagerWrapper.m6626a(contextThemeWrapper);
        this.f14440b = semDvfsManagerM6626a;
        if (semDvfsManagerM6626a.checkHintSupported(4912)) {
            Log.m7178d("Booster", "set hint");
            this.f14440b.setHint(4912);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7170a() {
        String str = this.f14441c;
        if (str != null && !str.startsWith("exynos")) {
            Log.m7178d("Booster", "send enable boost Broadcast for QC");
            Intent intent = new Intent("com.samsung.intent.action.SCREEN_RECORDER");
            intent.putExtra("type", "enable");
            this.f14439a.sendBroadcast(intent);
        }
        if (this.f14440b != null) {
            Log.m7178d("Booster", "mGPUMinBooster acquire");
            this.f14440b.acquire();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7171b() {
        String str = this.f14441c;
        if (str != null && !str.startsWith("exynos")) {
            Log.m7178d("Booster", "send disable boost Broadcast for QC");
            Intent intent = new Intent("com.samsung.intent.action.SCREEN_RECORDER");
            intent.putExtra("type", Constants.BixbyResponse.RESULT_DISABLE);
            this.f14439a.sendBroadcast(intent);
        }
        if (this.f14440b != null) {
            Log.m7178d("Booster", "mBooster release");
            this.f14440b.release();
        }
    }
}
