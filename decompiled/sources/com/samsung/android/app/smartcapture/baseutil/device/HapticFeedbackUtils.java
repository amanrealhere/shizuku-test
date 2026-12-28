package com.samsung.android.app.smartcapture.baseutil.device;

import android.content.Context;
import android.media.AudioAttributes;
import android.os.Parcelable;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.HapticFeedbackConstants;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/device/HapticFeedbackUtils;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class HapticFeedbackUtils {

    /* JADX INFO: renamed from: a */
    public static final HapticFeedbackUtils f12976a = new HapticFeedbackUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12977b;

    /* JADX INFO: renamed from: c */
    public static Vibrator f12978c;

    /* JADX INFO: renamed from: d */
    public static int f12979d;

    static {
        Logger.f13199a.getClass();
        f12977b = Logger.Companion.m6513b("HapticFeedbackUtils");
        f12979d = -1;
    }

    private HapticFeedbackUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static void m6370a(Context context) {
        if (f12978c == null || f12979d == -1) {
            Object systemService = context.getSystemService("vibrator_manager");
            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.os.VibratorManager");
            Vibrator defaultVibrator = ((VibratorManager) systemService).getDefaultVibrator();
            AbstractC6405j.m14277e(defaultVibrator, "getDefaultVibrator(...)");
            f12978c = defaultVibrator;
            f12979d = defaultVibrator.semGetSupportedVibrationType();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m6371b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        f12976a.getClass();
        m6370a(context);
        int i11 = f12979d;
        if (i11 <= 1) {
            f12977b.mo6510b(AbstractC8471a.m17545f(i11, "Linear Actuator not supported, type = "), new Object[0]);
        } else {
            VibrationAttributes vibrationAttributesBuild = new VibrationAttributes.Builder().setUsage(18).semAddTag("ALLOWED_IN_BACKGROUND_PROCESS").build();
            AbstractC6405j.m14277e(vibrationAttributesBuild, "build(...)");
            m6372c(context, VibrationEffect.SemMagnitudeType.TYPE_TOUCH, 41, vibrationAttributesBuild);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m6372c(Context context, VibrationEffect.SemMagnitudeType magnitudeType, int i11, Parcelable parcelable) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(magnitudeType, "magnitudeType");
        LoggerBase loggerBase = f12977b;
        loggerBase.m6514d("Vibration " + magnitudeType + ArcCommonLog.TAG_COMMA + i11 + ArcCommonLog.TAG_COMMA + parcelable, new Object[0]);
        f12976a.getClass();
        m6370a(context);
        int i12 = f12979d;
        if (i12 < 1) {
            loggerBase.mo6510b("Vibration not supported", new Object[0]);
            return;
        }
        Pair pair = (Rune.f13093w && i12 == 1) ? new Pair(100, VibrationEffect.SemMagnitudeType.TYPE_TOUCH) : new Pair(Integer.valueOf(i11), magnitudeType);
        VibrationEffect vibrationEffectSemCreateWaveform = VibrationEffect.semCreateWaveform(HapticFeedbackConstants.semGetVibrationIndex(((Number) pair.f28131a).intValue()), -1, (VibrationEffect.SemMagnitudeType) pair.f28132b);
        AbstractC6405j.m14277e(vibrationEffectSemCreateWaveform, "let(...)");
        if (parcelable instanceof AudioAttributes) {
            Vibrator vibrator = f12978c;
            if (vibrator != null) {
                vibrator.vibrate(vibrationEffectSemCreateWaveform, (AudioAttributes) parcelable);
                return;
            } else {
                AbstractC6405j.m14283k("vibrator");
                throw null;
            }
        }
        if (parcelable instanceof VibrationAttributes) {
            Vibrator vibrator2 = f12978c;
            if (vibrator2 != null) {
                vibrator2.vibrate(vibrationEffectSemCreateWaveform, (VibrationAttributes) parcelable);
                return;
            } else {
                AbstractC6405j.m14283k("vibrator");
                throw null;
            }
        }
        Vibrator vibrator3 = f12978c;
        if (vibrator3 != null) {
            vibrator3.vibrate(vibrationEffectSemCreateWaveform);
        } else {
            AbstractC6405j.m14283k("vibrator");
            throw null;
        }
    }
}
