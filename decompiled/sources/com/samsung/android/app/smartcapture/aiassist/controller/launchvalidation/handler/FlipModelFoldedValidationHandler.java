package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/FlipModelFoldedValidationHandler;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class FlipModelFoldedValidationHandler extends ValidationHandler {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler.ValidationHandler
    /* JADX INFO: renamed from: a */
    public final LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        if (!DeviceUtils.m6296U(aiAssistSmartSelectActivity)) {
            return m5825b(aiAssistSmartSelectActivity);
        }
        String string = aiAssistSmartSelectActivity.getResources().getString(Rune.f13062g0 ? R.string.toast_ai_select_not_usable_this_screen : R.string.toast_smart_select_not_usable_this_screen);
        AbstractC6405j.m14277e(string, "getString(...)");
        this.f11405b.mo6510b(string.concat(" (cover display)"), new Object[0]);
        return new LaunchValidatorParams(5, 4, string, true);
    }
}
