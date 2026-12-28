package com.samsung.android.aidrawing.saccount;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/saccount/AiFeatureController;", "", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiFeatureController {

    /* JADX INFO: renamed from: a */
    public static final AiFeatureController f9390a = new AiFeatureController();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f9391b;

    static {
        Logger.f8663a.getClass();
        f9391b = Logger.Companion.m4849a("AiFeatureController");
    }

    private AiFeatureController() {
    }

    /* JADX INFO: renamed from: a */
    public static String m4993a(Context context) throws IOException {
        Object systemService;
        if (context != null) {
            try {
                systemService = context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            } catch (Exception e2) {
                f9391b.m4852c(AbstractC10177l0.m19440f(e2, "getIsoCountryCode: "), new Object[0]);
            }
        } else {
            systemService = null;
        }
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        String simCountryIso = telephonyManager.getSimCountryIso();
        if (simCountryIso == null || simCountryIso.length() == 0) {
            simCountryIso = telephonyManager.getNetworkCountryIso();
        }
        String iSO3Country = new Locale("", simCountryIso).getISO3Country();
        AbstractC6405j.m14275c(iSO3Country);
        if (iSO3Country.length() > 0) {
            return iSO3Country;
        }
        String iSO3Country2 = Locale.getDefault().getISO3Country();
        AbstractC6405j.m14277e(iSO3Country2, "getISO3Country(...)");
        return iSO3Country2;
    }

    /* JADX INFO: renamed from: b */
    public static String m4994b(Context context, String str) throws IOException {
        AbstractC6405j.m14278f(context, "context");
        String strConcat = "&applicationRegion=".concat(m4993a(context));
        String strM8492i = AbstractC2834b.m8492i("&language=", Locale.getDefault().getISO3Language());
        String strM4993a = m4993a(context);
        String strM8494k = AbstractC2834b.m8494k("https://policies.account.samsung.com/terms?appKey=lfgffucau8", strConcat, strM8492i, "&region=".concat(strM4993a), (str.equals("PN") && strM4993a.equals("KOR")) ? "&type=PDP" : "&type=".concat(str));
        f9391b.m4850a(AbstractC2834b.m8492i("getSamsungAccountURI = ", strM8494k), new Object[0]);
        return strM8494k;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4995c(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "ai_info_confirmed", 0) == 1 || m4996d(context);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4996d(Context context) throws IOException {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "shopdemo", 0) == 1;
        } catch (SecurityException e2) {
            f9391b.m4852c(String.valueOf(e2.getMessage()), new Object[0]);
            return false;
        }
    }
}
