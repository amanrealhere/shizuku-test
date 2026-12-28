package com.samsung.android.app.sdk.deepsky.barcode;

import android.os.Build;
import com.samsung.android.app.sdk.deepsky.barcode.logger.LibLogger;
import kotlin.Lazy;
import kotlin.Metadata;
import p127eq.C4291c;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0011\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\r¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/Rune;", "", "<init>", "()V", "", "semPlatformInt$delegate", "Lkotlin/Lazy;", "getSemPlatformInt", "()I", "semPlatformInt", "", "SUPPORT_AFTER_ONE_UI_9_5$delegate", "getSUPPORT_AFTER_ONE_UI_9_5", "()Z", "SUPPORT_AFTER_ONE_UI_9_5", "SUPPORT_VEX$delegate", "getSUPPORT_VEX", "SUPPORT_VEX", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class Rune {
    public static final Rune INSTANCE = new Rune();

    /* JADX INFO: renamed from: semPlatformInt$delegate, reason: from kotlin metadata */
    private static final Lazy semPlatformInt = AbstractC11248pe.m20529b(new C4291c(24));

    /* JADX INFO: renamed from: SUPPORT_AFTER_ONE_UI_9_5$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_AFTER_ONE_UI_9_5 = AbstractC11248pe.m20529b(new C4291c(25));

    /* JADX INFO: renamed from: SUPPORT_VEX$delegate, reason: from kotlin metadata */
    private static final Lazy SUPPORT_VEX = AbstractC11248pe.m20529b(new C4291c(26));

    private Rune() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_AFTER_ONE_UI_9_5_delegate$lambda$2() {
        return INSTANCE.getSemPlatformInt() >= 180500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SUPPORT_VEX_delegate$lambda$3() {
        return INSTANCE.getSUPPORT_AFTER_ONE_UI_9_5();
    }

    private final int getSemPlatformInt() {
        return ((Number) semPlatformInt.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int semPlatformInt_delegate$lambda$1() {
        int i11 = Build.VERSION.SEM_PLATFORM_INT;
        LibLogger.m5207i("Rune", "SEM_PLATFORM_INT: " + i11);
        return i11;
    }

    public final boolean getSUPPORT_AFTER_ONE_UI_9_5() {
        return ((Boolean) SUPPORT_AFTER_ONE_UI_9_5.getValue()).booleanValue();
    }

    public final boolean getSUPPORT_VEX() {
        return ((Boolean) SUPPORT_VEX.getValue()).booleanValue();
    }
}
