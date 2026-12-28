package com.samsung.android.app.smartcapture.aiassist.setting;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.lib.episode.EternalContract;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/setting/AiSelectSettingUtils;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class AiSelectSettingUtils {

    /* JADX INFO: renamed from: a */
    public static final AiSelectSettingUtils f12230a = new AiSelectSettingUtils();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12231b;

    static {
        Logger.f13199a.getClass();
        f12231b = Logger.Companion.m6513b("AiSelectSettingUtils");
    }

    private AiSelectSettingUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static String m6044a(Context context) {
        Object systemService;
        if (context != null) {
            try {
                systemService = context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            } catch (Exception e2) {
                f12231b.mo6510b(AbstractC10177l0.m19440f(e2, "getIsoCountryCode: "), new Object[0]);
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
}
