package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import android.app.KeyguardManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/DeviceLockedValidationHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class DeviceLockedValidationHandler extends ValidationHandler {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.ValidationHandler
    /* JADX INFO: renamed from: a */
    public final LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        CommonUtil.f12429a.getClass();
        Object systemService = aiAssistSmartSelectActivity.getSystemService("keyguard");
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        if (!((KeyguardManager) systemService).isKeyguardLocked()) {
            return m5825b(aiAssistSmartSelectActivity);
        }
        this.f11405b.mo6510b("Device is locked", new Object[0]);
        String string = aiAssistSmartSelectActivity.getResources().getString(Rune.f13062g0 ? R.string.ai_select_blocked_security_policy : R.string.policy_not_allowed);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new LaunchValidatorParams(1, 4, string, true);
    }
}
