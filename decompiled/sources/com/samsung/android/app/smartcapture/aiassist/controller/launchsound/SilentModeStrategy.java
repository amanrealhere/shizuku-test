package com.samsung.android.app.smartcapture.aiassist.controller.launchsound;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchsound/SilentModeStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchsound/SoundStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SilentModeStrategy implements SoundStrategy {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchsound.SoundStrategy
    /* JADX INFO: renamed from: a */
    public final void mo5823a(Context context, ScreenshotCaptureSound captureSound, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(captureSound, "captureSound");
        if (z9) {
            captureSound.m6692d(0, true);
        }
    }
}
