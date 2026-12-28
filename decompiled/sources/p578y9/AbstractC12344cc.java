package p578y9;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.connection.EnumC3288a;
import java.util.HashMap;
import p010a9.C0179d;
import p088d9.C3977g;
import p124en.AbstractC4274a;
import p143f9.C4678k;
import p359ow.C8056e;
import p474u9.AbstractC10206n7;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p504vm.C10762a;

/* JADX INFO: renamed from: y9.cc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12344cc {

    /* JADX INFO: renamed from: a */
    public static int f46649a = -1;

    /* JADX INFO: renamed from: a */
    public static String m21874a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e2) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("failed to get system properties : ", str, ", error : ");
            sbM8501r.append(e2.getMessage());
            AbstractC10217o7.m19482h(sbM8501r.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21875b(Context context) {
        SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
        if (AbstractC10237q7.m19499b(1, Long.valueOf(sharedPreferencesM19491b.getLong("quota_reset_date", 0L)))) {
            sharedPreferencesM19491b.edit().putLong("quota_reset_date", System.currentTimeMillis()).putInt("data_used", 0).putInt("wifi_used", 0).apply();
        }
        return AbstractC10237q7.m19499b(sharedPreferencesM19491b.getInt("rint", 1), Long.valueOf(sharedPreferencesM19491b.getLong("policy_received_date", 0L)));
    }

    /* JADX INFO: renamed from: c */
    public static void m21876c(Context context, C4678k c4678k, C3977g c3977g, C10762a c10762a, C8056e c8056e) {
        StringBuilder sb2 = new StringBuilder("Build policy client, trid: 414-399, uv: ");
        c4678k.getClass();
        sb2.append((String) c4678k.f22895e);
        AbstractC10217o7.m19478d(sb2.toString());
        SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
        EnumC3288a enumC3288a = EnumC3288a.GET_POLICY;
        HashMap map = new HashMap();
        map.put("pkn", context.getPackageName());
        map.put("dm", (String) c10762a.f42936d);
        if (!TextUtils.isEmpty((String) c10762a.f42938f)) {
            map.put(DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY, (String) c10762a.f42938f);
        }
        if (!TextUtils.isEmpty((String) c10762a.f42939s)) {
            map.put("mnc", (String) c10762a.f42939s);
        }
        map.put("uv", (String) c4678k.f22895e);
        map.put("sv", "6.05.079");
        map.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
        String strValueOf = String.valueOf(System.currentTimeMillis());
        map.put("ts", strValueOf);
        map.put("hc", AbstractC10206n7.m19473a("414-399-1005648" + strValueOf + AbstractC4274a.f21534a));
        String strM21874a = m21874a("ro.csc.sales_code");
        if (!TextUtils.isEmpty(strM21874a)) {
            map.put("csc", strM21874a);
        }
        String strM21874a2 = m21874a("ro.csc.countryiso_code");
        if (!TextUtils.isEmpty(strM21874a2)) {
            map.put("cc", strM21874a2);
        }
        C0179d c0179d = new C0179d(enumC3288a, map, sharedPreferencesM19491b, c8056e);
        c3977g.getClass();
        C3977g.m11414h(c0179d);
    }

    /* JADX INFO: renamed from: d */
    public static void m21877d(Context context, int i11, int i12) {
        SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
        if (i11 == 1) {
            sharedPreferencesM19491b.edit().putInt("wifi_used", sharedPreferencesM19491b.getInt("wifi_used", 0) + i12).apply();
        } else if (i11 == 0) {
            sharedPreferencesM19491b.edit().putInt("data_used", AbstractC10227p7.m19491b(context).getInt("data_used", 0) + i12).apply();
        }
    }
}
