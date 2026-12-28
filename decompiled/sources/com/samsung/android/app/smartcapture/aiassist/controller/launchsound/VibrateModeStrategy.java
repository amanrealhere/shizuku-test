package com.samsung.android.app.smartcapture.aiassist.controller.launchsound;

import android.content.Context;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import com.samsung.android.app.smartcapture.baseutil.device.HapticFeedbackUtils;
import com.samsung.android.app.smartcapture.baseutil.setting.ScreenshotCaptureSound;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/launchsound/VibrateModeStrategy;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/launchsound/SoundStrategy;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class VibrateModeStrategy implements SoundStrategy {
    @Override // com.samsung.android.app.smartcapture.aiassist.controller.launchsound.SoundStrategy
    /* JADX INFO: renamed from: a */
    public final void mo5823a(Context context, ScreenshotCaptureSound captureSound, boolean z9) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(captureSound, "captureSound");
        if (z9) {
            captureSound.m6692d(0, true);
            return;
        }
        VibrationAttributes vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(18).semAddTag("ALLOWED_IN_BACKGROUND_PROCESS").build();
        AbstractC6405j.m14277e(vibrationAttributesBuild, "build(...)");
        HapticFeedbackUtils.m6372c(context, VibrationEffect.SemMagnitudeType.TYPE_TOUCH, 4, vibrationAttributesBuild);
    }
}
