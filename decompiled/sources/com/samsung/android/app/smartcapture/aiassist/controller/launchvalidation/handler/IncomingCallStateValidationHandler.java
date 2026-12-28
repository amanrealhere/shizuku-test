package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import android.telephony.TelephonyManager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.lib.episode.EternalContract;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/IncomingCallStateValidationHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class IncomingCallStateValidationHandler extends ValidationHandler {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.ValidationHandler
    /* JADX INFO: renamed from: a */
    public final LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        Object systemService = aiAssistSmartSelectActivity.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        if (((TelephonyManager) systemService).getCallState() != 1) {
            return m5825b(aiAssistSmartSelectActivity);
        }
        this.f11405b.mo6511c("Finish due to incoming call", new Object[0]);
        String string = aiAssistSmartSelectActivity.getResources().getString(Rune.f13062g0 ? R.string.toast_ai_select_not_usable : R.string.incoming_call_not_allowed);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new LaunchValidatorParams(4, 4, string, true);
    }
}
