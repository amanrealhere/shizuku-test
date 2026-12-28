package com.samsung.android.app.sdk.deepsky.textextraction.util;

import android.os.Build;
import android.os.UserHandle;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.util.sep.SemFloatingFeatureWrapper;
import com.samsung.android.feature.SemFloatingFeature;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslator;
import com.samsung.android.vexfwk.sdk.imagetranslator.VexFwkImageTranslatorV2;
import com.samsung.android.vexfwk.sdk.ocr.VexFwkImageOcrV2;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import p127eq.C4291c;
import p344og.C7879b;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0016\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0012R\u001b\u0010 \u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001f\u0010\u0012R\u001b\u0010#\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\"\u0010\u0012R\u001b\u0010&\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b%\u0010\u0012R\u001b\u0010)\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\f\u001a\u0004\b(\u0010\u0012R\u001b\u0010,\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\f\u001a\u0004\b+\u0010\u0012R\u001b\u0010/\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b.\u0010\u0012R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R(\u00105\u001a\b\u0012\u0004\u0012\u000201048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001b\u0010=\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b<\u0010\u0012R\u001b\u0010@\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b?\u0010\u0012R\u001b\u0010C\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\bB\u0010\u0012R\u001b\u0010F\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\bE\u0010\u0012R\"\u0010G\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010\u0018\u001a\u0004\bH\u0010\u0012\"\u0004\bI\u0010JR\"\u0010K\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u0018\u001a\u0004\bL\u0010\u0012\"\u0004\bM\u0010JR\"\u0010N\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010\u0018\u001a\u0004\bO\u0010\u0012\"\u0004\bP\u0010JR\u0013\u0010S\u001a\u0004\u0018\u0001018F¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0011\u0010U\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bT\u0010\u0012¨\u0006V"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/util/Rune;", "", "<init>", "()V", "Lcom/samsung/android/feature/SemFloatingFeature;", "", "isSupportDisabledMenuK05", "(Lcom/samsung/android/feature/SemFloatingFeature;)Z", "", "semPlatformInt", "I", "FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION$delegate", "Lkotlin/Lazy;", "getFEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION", "()I", "FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION", "FEATURE_DISABLE_NATIVE_AI$delegate", "getFEATURE_DISABLE_NATIVE_AI", "()Z", "FEATURE_DISABLE_NATIVE_AI", "FEATURE_CONFIG_AI_VERSION$delegate", "getFEATURE_CONFIG_AI_VERSION", "FEATURE_CONFIG_AI_VERSION", "SUPPORT_AFTER_ONE_UI_4_1_1", "Z", "SUPPORT_AFTER_ONE_UI_6_1", "CONFIG_AI_VERSION_OVER_20242", "CONFIG_AI_VERSION_OVER_20271", "SUPPORT_AFTER_ONE_UI_9_5", "getSUPPORT_AFTER_ONE_UI_9_5", "SUPPORT_FOLDABLE_TYPE_FOLD$delegate", "getSUPPORT_FOLDABLE_TYPE_FOLD", "SUPPORT_FOLDABLE_TYPE_FOLD", "SUPPORT_OCR$delegate", "getSUPPORT_OCR", "SUPPORT_OCR", "SUPPORT_CAPSULE$delegate", "getSUPPORT_CAPSULE", "SUPPORT_CAPSULE", "SUPPORT_TRANSLATION$delegate", "getSUPPORT_TRANSLATION", "SUPPORT_TRANSLATION", "SUPPORT_IMAGE_IN_PAINTING$delegate", "getSUPPORT_IMAGE_IN_PAINTING", "SUPPORT_IMAGE_IN_PAINTING", "SUPPORT_VEX_IMAGE_TRANSLATION$delegate", "getSUPPORT_VEX_IMAGE_TRANSLATION", "SUPPORT_VEX_IMAGE_TRANSLATION", "", "", "CHINA_COUNTRY_VALUES", "Ljava/util/Set;", "Lkotlin/Function0;", "countryCodeProvider", "Lkotlin/jvm/functions/Function0;", "getCountryCodeProvider$deepsky_sdk_textextraction_9_5_40_release", "()Lkotlin/jvm/functions/Function0;", "setCountryCodeProvider$deepsky_sdk_textextraction_9_5_40_release", "(Lkotlin/jvm/functions/Function0;)V", "SUPPORT_VEX_IMAGE_TRANSLATION_V2$delegate", "getSUPPORT_VEX_IMAGE_TRANSLATION_V2", "SUPPORT_VEX_IMAGE_TRANSLATION_V2", "SUPPORT_VEX$delegate", "getSUPPORT_VEX", "SUPPORT_VEX", "SUPPORT_MULTI_SELECT$delegate", "getSUPPORT_MULTI_SELECT", "SUPPORT_MULTI_SELECT", "SUPPORT_VIEW_TABLE$delegate", "getSUPPORT_VIEW_TABLE", "SUPPORT_VIEW_TABLE", "SHOW_PRIVACY_LOG_FOR_DEBUG", "getSHOW_PRIVACY_LOG_FOR_DEBUG", "setSHOW_PRIVACY_LOG_FOR_DEBUG", "(Z)V", "FORCE_ONBOARDING_FOR_DEBUG", "getFORCE_ONBOARDING_FOR_DEBUG", "setFORCE_ONBOARDING_FOR_DEBUG", "SUPPORT_DISABLED_MENU_K05", "getSUPPORT_DISABLED_MENU_K05", "setSUPPORT_DISABLED_MENU_K05", "getCOUNTRY_CODE", "()Ljava/lang/String;", "COUNTRY_CODE", "getIS_CHINA_DEVICE", "IS_CHINA_DEVICE", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Rune {
    private static final Set<String> CHINA_COUNTRY_VALUES;
    private static final boolean CONFIG_AI_VERSION_OVER_20242;
    private static final boolean CONFIG_AI_VERSION_OVER_20271;

    /* JADX INFO: renamed from: FEATURE_CONFIG_AI_VERSION$delegate, reason: from kotlin metadata */
    private static final Lazy FEATURE_CONFIG_AI_VERSION;

    /* JADX INFO: renamed from: FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION$delegate, reason: from kotlin metadata */
    private static final Lazy FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION;

    /* JADX INFO: renamed from: FEATURE_DISABLE_NATIVE_AI$delegate, reason: from kotlin metadata */
    private static final Lazy FEATURE_DISABLE_NATIVE_AI;
    private static volatile boolean FORCE_ONBOARDING_FOR_DEBUG;
    public static final Rune INSTANCE;
    private static volatile boolean SHOW_PRIVACY_LOG_FOR_DEBUG;
    private static final boolean SUPPORT_AFTER_ONE_UI_4_1_1;
    private static final boolean SUPPORT_AFTER_ONE_UI_6_1;
    private static final boolean SUPPORT_AFTER_ONE_UI_9_5;

    /* JADX INFO: renamed from: SUPPORT_CAPSULE$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_CAPSULE;
    private static boolean SUPPORT_DISABLED_MENU_K05;

    /* JADX INFO: renamed from: SUPPORT_FOLDABLE_TYPE_FOLD$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_FOLDABLE_TYPE_FOLD;

    /* JADX INFO: renamed from: SUPPORT_IMAGE_IN_PAINTING$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_IMAGE_IN_PAINTING;

    /* JADX INFO: renamed from: SUPPORT_MULTI_SELECT$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_MULTI_SELECT;

    /* JADX INFO: renamed from: SUPPORT_OCR$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_OCR;

    /* JADX INFO: renamed from: SUPPORT_TRANSLATION$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_TRANSLATION;

    /* JADX INFO: renamed from: SUPPORT_VEX$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VEX;

    /* JADX INFO: renamed from: SUPPORT_VEX_IMAGE_TRANSLATION$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VEX_IMAGE_TRANSLATION;

    /* JADX INFO: renamed from: SUPPORT_VEX_IMAGE_TRANSLATION_V2$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VEX_IMAGE_TRANSLATION_V2;

    /* JADX INFO: renamed from: SUPPORT_VIEW_TABLE$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VIEW_TABLE;
    private static Function0 countryCodeProvider;
    private static final int semPlatformInt;

    static {
        Object objM20541a;
        Rune rune = new Rune();
        INSTANCE = rune;
        int i11 = Build.VERSION.SEM_PLATFORM_INT;
        LibLogger.m5344i("Rune", "SEM_PLATFORM_INT: " + i11);
        semPlatformInt = i11;
        FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION = AbstractC11248pe.m20529b(new C4291c(29));
        FEATURE_DISABLE_NATIVE_AI = AbstractC11248pe.m20529b(new C7879b(8));
        FEATURE_CONFIG_AI_VERSION = AbstractC11248pe.m20529b(new C7879b(9));
        SUPPORT_AFTER_ONE_UI_4_1_1 = i11 >= 130500;
        SUPPORT_AFTER_ONE_UI_6_1 = i11 >= 150100;
        CONFIG_AI_VERSION_OVER_20242 = rune.getFEATURE_CONFIG_AI_VERSION() >= 20242;
        CONFIG_AI_VERSION_OVER_20271 = rune.getFEATURE_CONFIG_AI_VERSION() >= 20271;
        SUPPORT_AFTER_ONE_UI_9_5 = i11 >= 180500;
        SUPPORT_FOLDABLE_TYPE_FOLD = AbstractC11248pe.m20529b(new C7879b(10));
        SUPPORT_OCR = AbstractC11248pe.m20529b(new C7879b(11));
        SUPPORT_CAPSULE = AbstractC11248pe.m20529b(new C7879b(12));
        SUPPORT_TRANSLATION = AbstractC11248pe.m20529b(new C7879b(0));
        SUPPORT_IMAGE_IN_PAINTING = AbstractC11248pe.m20529b(new C7879b(1));
        SUPPORT_VEX_IMAGE_TRANSLATION = AbstractC11248pe.m20529b(new C7879b(2));
        CHINA_COUNTRY_VALUES = AbstractC7329l.m15683Q(new String[]{"CHINA", "CN"});
        countryCodeProvider = new C7879b(3);
        SUPPORT_VEX_IMAGE_TRANSLATION_V2 = AbstractC11248pe.m20529b(new C7879b(4));
        SUPPORT_VEX = AbstractC11248pe.m20529b(new C7879b(5));
        SUPPORT_MULTI_SELECT = AbstractC11248pe.m20529b(new C7879b(6));
        SUPPORT_VIEW_TABLE = AbstractC11248pe.m20529b(new C7879b(7));
        try {
            SemFloatingFeature semFloatingFeature = SemFloatingFeature.getInstance();
            AbstractC6405j.m14277e(semFloatingFeature, "getInstance(...)");
            objM20541a = Boolean.valueOf(rune.isSupportDisabledMenuK05(semFloatingFeature));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        SUPPORT_DISABLED_MENU_K05 = ((Boolean) objM20541a).booleanValue();
    }

    private Rune() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FEATURE_CONFIG_AI_VERSION_delegate$lambda$9() {
        Object objM20541a;
        try {
            String string = SemFloatingFeature.getInstance().getString("SEC_FLOATING_FEATURE_COMMON_CONFIG_AI_VERSION");
            AbstractC6405j.m14277e(string, "getString(...)");
            int i11 = Integer.parseInt(string);
            LibLogger.m5344i("Rune", "FEATURE_CONFIG_AI_VERSION: " + i11);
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
    /* JADX INFO: renamed from: FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION_delegate$lambda$3 */
    public static final int m5447x4793c19() {
        Object objM20541a;
        try {
            int i11 = SemFloatingFeature.getInstance().getInt("SEC_FLOATING_FEATURE_VISION_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION");
            LibLogger.m5344i("Rune", "FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION: " + i11);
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
    public static final boolean FEATURE_DISABLE_NATIVE_AI_delegate$lambda$6() {
        Object objM20541a;
        try {
            boolean z9 = SemFloatingFeature.getInstance().getBoolean("SEC_FLOATING_FEATURE_COMMON_DISABLE_NATIVE_AI");
            LibLogger.m5344i("Rune", "FEATURE_DISABLE_NATIVE_AI: " + z9);
            objM20541a = Boolean.valueOf(z9);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        Boolean bool = (Boolean) objM20541a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_FOLDABLE_TYPE_FOLD_delegate$lambda$10() {
        Boolean bool = SemFloatingFeatureWrapper.INSTANCE.getBoolean("SEC_FLOATING_FEATURE_FRAMEWORK_SUPPORT_FOLDABLE_TYPE_FOLD");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_IMAGE_IN_PAINTING_delegate$lambda$14() {
        return INSTANCE.getFEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION() >= 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_TRANSLATION_delegate$lambda$13() {
        return !INSTANCE.getFEATURE_DISABLE_NATIVE_AI() && SUPPORT_AFTER_ONE_UI_6_1 && CONFIG_AI_VERSION_OVER_20242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VEX_IMAGE_TRANSLATION_V2_delegate$lambda$19() {
        return VexFwkImageTranslatorV2.INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VEX_IMAGE_TRANSLATION_delegate$lambda$15() {
        return VexFwkImageTranslator.INSTANCE.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VEX_delegate$lambda$20() {
        return semPlatformInt >= 180500 && VexFwkImageOcrV2.INSTANCE.isAvailable();
    }

    private final int getFEATURE_CONFIG_AI_VERSION() {
        return ((Number) FEATURE_CONFIG_AI_VERSION.getValue()).intValue();
    }

    private final int getFEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION() {
        return ((Number) FEATURE_CONFIG_IMAGE_TRANSLATION_OVERLAY_VERSION.getValue()).intValue();
    }

    private final boolean getFEATURE_DISABLE_NATIVE_AI() {
        return ((Boolean) FEATURE_DISABLE_NATIVE_AI.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0014  */
    private final boolean isSupportDisabledMenuK05(SemFloatingFeature semFloatingFeature) {
        boolean z9;
        Object objM20541a;
        boolean z11 = semFloatingFeature.getBoolean("SEC_FLOATING_FEATURE_COMMON_SUPPORT_DISABLED_MENU_K05");
        if (z11) {
            try {
                if (UserHandle.semGetMyUserId() >= 10) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objM20541a = Boolean.valueOf(z9);
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
        } else {
            z9 = false;
            objM20541a = Boolean.valueOf(z9);
        }
        Object objValueOf = Boolean.valueOf(z11);
        if (objM20541a instanceof C6864m) {
            objM20541a = objValueOf;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    public final String getCOUNTRY_CODE() {
        Object objM20541a;
        try {
            objM20541a = (String) countryCodeProvider.invoke();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        return (String) objM20541a;
    }

    public final boolean getFORCE_ONBOARDING_FOR_DEBUG() {
        return FORCE_ONBOARDING_FOR_DEBUG;
    }

    public final boolean getIS_CHINA_DEVICE() {
        String country_code = getCOUNTRY_CODE();
        if (country_code != null) {
            String upperCase = country_code.toUpperCase(Locale.ROOT);
            AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
            if (CHINA_COUNTRY_VALUES.contains(upperCase)) {
                return true;
            }
        }
        return false;
    }

    public final boolean getSHOW_PRIVACY_LOG_FOR_DEBUG() {
        return SHOW_PRIVACY_LOG_FOR_DEBUG;
    }

    public final boolean getSUPPORT_AFTER_ONE_UI_9_5() {
        return SUPPORT_AFTER_ONE_UI_9_5;
    }

    public final boolean getSUPPORT_CAPSULE() {
        return ((Boolean) SUPPORT_CAPSULE.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_DISABLED_MENU_K05() {
        return SUPPORT_DISABLED_MENU_K05;
    }

    public final boolean getSUPPORT_FOLDABLE_TYPE_FOLD() {
        return ((Boolean) SUPPORT_FOLDABLE_TYPE_FOLD.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_IMAGE_IN_PAINTING() {
        return ((Boolean) SUPPORT_IMAGE_IN_PAINTING.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_MULTI_SELECT() {
        return ((Boolean) SUPPORT_MULTI_SELECT.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_OCR() {
        return ((Boolean) SUPPORT_OCR.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_TRANSLATION() {
        return ((Boolean) SUPPORT_TRANSLATION.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VEX() {
        return ((Boolean) SUPPORT_VEX.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VEX_IMAGE_TRANSLATION() {
        return ((Boolean) SUPPORT_VEX_IMAGE_TRANSLATION.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VEX_IMAGE_TRANSLATION_V2() {
        return ((Boolean) SUPPORT_VEX_IMAGE_TRANSLATION_V2.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VIEW_TABLE() {
        return ((Boolean) SUPPORT_VIEW_TABLE.getValue()).booleanValue();
    }
}
