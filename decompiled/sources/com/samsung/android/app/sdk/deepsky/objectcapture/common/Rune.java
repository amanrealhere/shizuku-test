package com.samsung.android.app.sdk.deepsky.objectcapture.common;

import android.os.Build;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.feature.SemFloatingFeature;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p344og.C7879b;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b%\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0013\u0010\nR\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u001b\u0010\u0019\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001c\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010R\u001b\u0010\u001e\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\f\u001a\u0004\b\u001f\u0010\u0010R\u0010\u0010!\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b#\u0010\u0010R\u001b\u0010%\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b&\u0010\u0010R\u0011\u0010(\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0010R\u001b\u0010*\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\f\u001a\u0004\b+\u0010\u0010R\u001b\u0010-\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\f\u001a\u0004\b.\u0010\u0010R\u001b\u00100\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\f\u001a\u0004\b1\u0010\u0010¨\u00063"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/common/Rune;", "", "<init>", "()V", "TAG", "", "ONE_UI_9_5", "", "semPlatformInt", "getSemPlatformInt", "()I", "semPlatformInt$delegate", "Lkotlin/Lazy;", "SUPPORT_NATIVE_AI", "", "getSUPPORT_NATIVE_AI", "()Z", "SUPPORT_NATIVE_AI$delegate", "FEATURE_CONFIG_AI_VERSION", "getFEATURE_CONFIG_AI_VERSION", "FEATURE_CONFIG_AI_VERSION$delegate", "SUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER", "getSUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER", "SUPPORT_VIDEO_CLIPPER", "getSUPPORT_VIDEO_CLIPPER", "SUPPORT_VIDEO_CLIPPER_MODEL", "getSUPPORT_VIDEO_CLIPPER_MODEL", "SUPPORT_VIDEO_CLIPPER_MODEL$delegate", "SUPPORT_DETECT_VIDEO_CLIPPER", "getSUPPORT_DETECT_VIDEO_CLIPPER", "SUPPORT_SRIB_CLIPPER", "getSUPPORT_SRIB_CLIPPER", "SUPPORT_SRIB_CLIPPER$delegate", "SUPPORT_AFTER_ONEUI_7_0", "SUPPORT_AFTER_ONEUI_9_5", "getSUPPORT_AFTER_ONEUI_9_5", "SUPPORT_AFTER_ONEUI_9_5$delegate", "SUPPORT_C2PA", "getSUPPORT_C2PA", "SUPPORT_C2PA$delegate", "SUPPORT_MOTION_CLIPPER_VIA_IPSERVICE", "getSUPPORT_MOTION_CLIPPER_VIA_IPSERVICE", "SUPPORT_VEX", "getSUPPORT_VEX", "SUPPORT_VEX$delegate", "SUPPORT_WINDOW_BLUR", "getSUPPORT_WINDOW_BLUR", "SUPPORT_WINDOW_BLUR$delegate", "SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR", "getSUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR", "SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR$delegate", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Rune {

    /* JADX INFO: renamed from: FEATURE_CONFIG_AI_VERSION$delegate, reason: from kotlin metadata */
    private static final Lazy FEATURE_CONFIG_AI_VERSION;
    public static final Rune INSTANCE;
    private static final int ONE_UI_9_5 = 180500;
    public static final boolean SUPPORT_AFTER_ONEUI_7_0;

    /* JADX INFO: renamed from: SUPPORT_AFTER_ONEUI_9_5$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_AFTER_ONEUI_9_5;

    /* JADX INFO: renamed from: SUPPORT_C2PA$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_C2PA;
    private static final boolean SUPPORT_DETECT_VIDEO_CLIPPER;

    /* JADX INFO: renamed from: SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR;
    private static final boolean SUPPORT_MOTION_CLIPPER_VIA_IPSERVICE;

    /* JADX INFO: renamed from: SUPPORT_NATIVE_AI$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_NATIVE_AI;
    private static final boolean SUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER;

    /* JADX INFO: renamed from: SUPPORT_SRIB_CLIPPER$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_SRIB_CLIPPER;

    /* JADX INFO: renamed from: SUPPORT_VEX$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VEX;
    private static final boolean SUPPORT_VIDEO_CLIPPER;

    /* JADX INFO: renamed from: SUPPORT_VIDEO_CLIPPER_MODEL$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VIDEO_CLIPPER_MODEL;

    /* JADX INFO: renamed from: SUPPORT_WINDOW_BLUR$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_WINDOW_BLUR;
    private static final String TAG = "Rune";

    /* JADX INFO: renamed from: semPlatformInt$delegate, reason: from kotlin metadata */
    private static final Lazy semPlatformInt;

    static {
        Rune rune = new Rune();
        INSTANCE = rune;
        semPlatformInt = AbstractC11248pe.m20529b(new C7879b(19));
        SUPPORT_NATIVE_AI = AbstractC11248pe.m20529b(new C7879b(20));
        FEATURE_CONFIG_AI_VERSION = AbstractC11248pe.m20529b(new C7879b(21));
        SUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER = rune.getSUPPORT_NATIVE_AI();
        SUPPORT_VIDEO_CLIPPER = rune.getSUPPORT_NATIVE_AI();
        SUPPORT_VIDEO_CLIPPER_MODEL = AbstractC11248pe.m20529b(new C7879b(22));
        SUPPORT_DETECT_VIDEO_CLIPPER = rune.getSUPPORT_VIDEO_CLIPPER_MODEL();
        SUPPORT_SRIB_CLIPPER = AbstractC11248pe.m20529b(new C7879b(23));
        SUPPORT_AFTER_ONEUI_7_0 = true;
        SUPPORT_AFTER_ONEUI_9_5 = AbstractC11248pe.m20529b(new C7879b(24));
        SUPPORT_C2PA = AbstractC11248pe.m20529b(new C7879b(25));
        SUPPORT_MOTION_CLIPPER_VIA_IPSERVICE = rune.getSUPPORT_AFTER_ONEUI_9_5();
        SUPPORT_VEX = AbstractC11248pe.m20529b(new C7879b(26));
        SUPPORT_WINDOW_BLUR = AbstractC11248pe.m20529b(new C7879b(27));
        SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR = AbstractC11248pe.m20529b(new C7879b(28));
    }

    private Rune() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FEATURE_CONFIG_AI_VERSION_delegate$lambda$5() {
        Object objM20541a;
        try {
            String string = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_COMMON_CONFIG_AI_VERSION");
            AbstractC6405j.m14277e(string, "getString(...)");
            int i11 = Integer.parseInt(string);
            LibLogger.m5252i(TAG, "FEATURE_CONFIG_AI_VERSION: " + i11);
            objM20541a = Integer.valueOf(i11);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Integer num = (Integer) objM20541a;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_AFTER_ONEUI_9_5_delegate$lambda$8() {
        return INSTANCE.getSemPlatformInt() >= ONE_UI_9_5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_C2PA_delegate$lambda$9() {
        return INSTANCE.getSUPPORT_AFTER_ONEUI_9_5() && SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_GENAI_SUPPORT_C2PA");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR_delegate$lambda$12() {
        return INSTANCE.getFEATURE_CONFIG_AI_VERSION() >= 20271;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_NATIVE_AI_delegate$lambda$2() {
        return !SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_COMMON_DISABLE_NATIVE_AI");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_SRIB_CLIPPER_delegate$lambda$7() {
        String string = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_VIDEO_CONFIG_VIDEO_CLIPPING_MODE");
        AbstractC6405j.m14277e(string, "getString(...)");
        return AbstractC12165o.m21672s(string, "unifiedclipper", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VEX_delegate$lambda$10() {
        return INSTANCE.getSUPPORT_AFTER_ONEUI_9_5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VIDEO_CLIPPER_MODEL_delegate$lambda$6() {
        return !AbstractC6405j.m14274b(SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_VIDEO_CONFIG_VIDEO_CLIPPING_MODE"), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_WINDOW_BLUR_delegate$lambda$11() {
        return SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_GRAPHICS_SUPPORT_3D_SURFACE_TRANSITION_FLAG");
    }

    private final int getFEATURE_CONFIG_AI_VERSION() {
        return ((Number) FEATURE_CONFIG_AI_VERSION.getValue()).intValue();
    }

    private final boolean getSUPPORT_NATIVE_AI() {
        return ((Boolean) SUPPORT_NATIVE_AI.getValue()).booleanValue();
    }

    private final boolean getSUPPORT_VIDEO_CLIPPER_MODEL() {
        return ((Boolean) SUPPORT_VIDEO_CLIPPER_MODEL.getValue()).booleanValue();
    }

    private final int getSemPlatformInt() {
        return ((Number) semPlatformInt.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int semPlatformInt_delegate$lambda$1() {
        int i11 = Build.VERSION.SEM_PLATFORM_INT;
        LibLogger.m5252i(TAG, "SEM_PLATFORM_INT: " + i11);
        return i11;
    }

    public final boolean getSUPPORT_AFTER_ONEUI_9_5() {
        return ((Boolean) SUPPORT_AFTER_ONEUI_9_5.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_C2PA() {
        return ((Boolean) SUPPORT_C2PA.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_DETECT_VIDEO_CLIPPER() {
        return SUPPORT_DETECT_VIDEO_CLIPPER;
    }

    public final boolean getSUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR() {
        return ((Boolean) SUPPORT_GENERATE_STICKERS_ABOVE_TOOLBAR.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_MOTION_CLIPPER_VIA_IPSERVICE() {
        return SUPPORT_MOTION_CLIPPER_VIA_IPSERVICE;
    }

    public final boolean getSUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER() {
        return SUPPORT_SAVE_AS_STICKER_FROM_STICKER_CENTER;
    }

    public final boolean getSUPPORT_SRIB_CLIPPER() {
        return ((Boolean) SUPPORT_SRIB_CLIPPER.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VEX() {
        return ((Boolean) SUPPORT_VEX.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VIDEO_CLIPPER() {
        return SUPPORT_VIDEO_CLIPPER;
    }

    public final boolean getSUPPORT_WINDOW_BLUR() {
        return ((Boolean) SUPPORT_WINDOW_BLUR.getValue()).booleanValue();
    }
}
