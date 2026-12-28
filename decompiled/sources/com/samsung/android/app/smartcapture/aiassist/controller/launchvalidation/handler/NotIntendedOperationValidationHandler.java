package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.aiassist.translate.contextual.ContextualTranslationActivity;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/NotIntendedOperationValidationHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class NotIntendedOperationValidationHandler extends ValidationHandler {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.ValidationHandler
    /* JADX INFO: renamed from: a */
    public final LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        boolean z9 = Rune.f13013L;
        LoggerBase loggerBase = this.f11405b;
        if (!z9) {
            loggerBase.mo6510b("AI Select is not supported.", new Object[0]);
            return new LaunchValidatorParams(0, 14, null, false);
        }
        if (!DeviceUtils.m6333p0(aiAssistSmartSelectActivity, "com.samsung.android.app.smartcapture.smartselect.SmartClipMainService")) {
            ContextualTranslationActivity.f12351W2.getClass();
            if (!ContextualTranslationActivity.f12352X2) {
                return m5825b(aiAssistSmartSelectActivity);
            }
        }
        loggerBase.mo6510b("Already open.", new Object[0]);
        String string = aiAssistSmartSelectActivity.getResources().getString(Rune.f13062g0 ? R.string.ai_select_already_open : R.string.smart_select_already_open);
        AbstractC6405j.m14277e(string, "getString(...)");
        return new LaunchValidatorParams(-1, 4, string, true);
    }
}
