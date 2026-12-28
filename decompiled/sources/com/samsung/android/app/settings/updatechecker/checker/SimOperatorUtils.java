package com.samsung.android.app.settings.updatechecker.checker;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.samsung.android.lib.episode.EternalContract;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/settings/updatechecker/checker/SimOperatorUtils;", "", "<init>", "()V", "SmartCapture-6.3.51.8_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SimOperatorUtils {

    /* JADX INFO: renamed from: a */
    public static final SimOperatorUtils f10115a = new SimOperatorUtils();

    private SimOperatorUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m5539a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        f10115a.getClass();
        Object systemService = context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String simCountryIso = ((TelephonyManager) systemService).getSimCountryIso();
        AbstractC6405j.m14275c(simCountryIso);
        Locale locale = Locale.getDefault();
        AbstractC6405j.m14277e(locale, "getDefault(...)");
        String upperCase = simCountryIso.toUpperCase(locale);
        AbstractC6405j.m14277e(upperCase, "toUpperCase(...)");
        return upperCase.equals("CN");
    }
}
