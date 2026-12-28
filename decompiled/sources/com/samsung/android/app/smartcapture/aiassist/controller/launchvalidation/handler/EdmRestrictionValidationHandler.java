package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import android.os.Bundle;
import android.os.UserHandle;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.knox.SemEnterpriseDeviceManager;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/EdmRestrictionValidationHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EdmRestrictionValidationHandler extends ValidationHandler {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.ValidationHandler
    /* JADX INFO: renamed from: a */
    public final LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        Bundle bundle;
        SemEnterpriseDeviceManager semEnterpriseDeviceManager = SemEnterpriseDeviceManager.getInstance(aiAssistSmartSelectActivity.getApplicationContext());
        Bundle applicationRestrictions = semEnterpriseDeviceManager != null ? semEnterpriseDeviceManager.getApplicationRestrictions("com.samsung.android.knox.galaxyai", UserHandle.semGetMyUserId()) : null;
        if (applicationRestrictions == null || applicationRestrictions.isEmpty() || !applicationRestrictions.containsKey("key_smart_select") || (bundle = applicationRestrictions.getBundle("key_smart_select")) == null || !bundle.getBoolean("grayout")) {
            return m5825b(aiAssistSmartSelectActivity);
        }
        this.f11405b.mo6510b("Restricted by KNOX security policy. (edm)", new Object[0]);
        String string = aiAssistSmartSelectActivity.getResources().getString(R.string.knox_feature_disabled_toast);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new LaunchValidatorParams(2, 4, string, true);
    }
}
