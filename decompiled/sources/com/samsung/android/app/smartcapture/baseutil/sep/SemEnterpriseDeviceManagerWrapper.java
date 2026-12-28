package com.samsung.android.app.smartcapture.baseutil.sep;

import android.content.Context;
import android.os.Bundle;
import com.samsung.android.knox.SemEnterpriseDeviceManager;

/* JADX INFO: loaded from: classes.dex */
public class SemEnterpriseDeviceManagerWrapper {

    /* JADX INFO: renamed from: a */
    public final SemEnterpriseDeviceManager f13385a;

    public SemEnterpriseDeviceManagerWrapper(Context context) {
        this.f13385a = SemEnterpriseDeviceManager.getInstance(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m6627a() {
        SemEnterpriseDeviceManager semEnterpriseDeviceManager = this.f13385a;
        if (semEnterpriseDeviceManager == null) {
            return null;
        }
        Bundle applicationRestrictions = semEnterpriseDeviceManager.getApplicationRestrictions("com.android.settings");
        return applicationRestrictions == null ? Bundle.EMPTY : applicationRestrictions;
    }
}
