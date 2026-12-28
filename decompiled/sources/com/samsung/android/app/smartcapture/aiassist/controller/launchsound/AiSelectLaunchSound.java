package com.samsung.android.app.smartcapture.aiassist.controller.launchsound;

import android.app.Activity;
import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchsound/AiSelectLaunchSound;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectLaunchSound {

    /* JADX INFO: renamed from: a */
    public final Context f11391a;

    /* JADX INFO: renamed from: b */
    public final LoggerBase f11392b;

    /* JADX INFO: renamed from: c */
    public final ScreenshotCaptureSound f11393c;

    public AiSelectLaunchSound(Activity context) {
        AbstractC6405j.m14278f(context, "context");
        this.f11391a = context;
        Logger.f13199a.getClass();
        this.f11392b = Logger.Companion.m6513b("AiSelectLaunchSound");
        ScreenshotCaptureSound screenshotCaptureSound = new ScreenshotCaptureSound(context);
        screenshotCaptureSound.m6689a(0);
        this.f11393c = screenshotCaptureSound;
    }
}
