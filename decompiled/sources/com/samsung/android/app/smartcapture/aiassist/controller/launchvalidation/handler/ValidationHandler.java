package com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.handler;

import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.launchvalidation.LaunchValidatorParams;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchvalidation/handler/ValidationHandler;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ValidationHandler {

    /* JADX INFO: renamed from: a */
    public ValidationHandler f11404a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11405b;

    public ValidationHandler() {
        Logger.f13199a.getClass();
        this.f11405b = Logger.Companion.m6513b("LaunchValidator");
    }

    /* JADX INFO: renamed from: a */
    public abstract LaunchValidatorParams mo5824a(AiAssistSmartSelectActivity aiAssistSmartSelectActivity);

    /* JADX INFO: renamed from: b */
    public final LaunchValidatorParams m5825b(AiAssistSmartSelectActivity aiAssistSmartSelectActivity) {
        ValidationHandler validationHandler = this.f11404a;
        if (validationHandler != null) {
            return validationHandler.mo5824a(aiAssistSmartSelectActivity);
        }
        return null;
    }
}
