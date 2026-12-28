package p474u9;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import android.text.TextUtils;
import androidx.fragment.app.C0436e0;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import com.samsung.context.sdk.samsunganalytics.internal.sender.EnumC3293b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import p124en.AbstractC4276c;
import p124en.EnumC4277d;
import p143f9.C4678k;
import p359ow.C8055d;
import p522w9.AbstractC11358vd;
import p528wm.AbstractC11459a;
import p578y9.AbstractC12344cc;

/* JADX INFO: renamed from: u9.q7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10237q7 {

    /* JADX INFO: renamed from: a */
    public static AbstractC4276c f41292a;

    /* JADX INFO: renamed from: a */
    public static void m19498a(Context context, ContentValues contentValues, C4678k c4678k) {
        HashMap map = new HashMap();
        map.put("av", AbstractC11358vd.m20605b(context));
        map.put("uv", (String) c4678k.f22895e);
        map.put("v", "6.05.079");
        EnumC4277d enumC4277d = EnumC4277d.ONE_DEPTH;
        contentValues.put("appCommon_data", m19503f(map, enumC4277d));
        if (TextUtils.isEmpty(null)) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("auid", null);
        map2.put("at", String.valueOf(c4678k.f22894d));
        contentValues.put("appCommon_did", m19503f(map2, enumC4277d));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19499b(int i11, Long l11) {
        return System.currentTimeMillis() > (((long) i11) * SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS) + l11.longValue();
    }

    /* JADX INFO: renamed from: c */
    public static long m19500c() {
        return TimeUnit.MILLISECONDS.toMinutes(((long) TimeZone.getDefault().getRawOffset()) + ((long) android.icu.util.TimeZone.getDefault().getDSTSavings()));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m19501d(Context context, String str) {
        String strM20605b = AbstractC11358vd.m20605b(context);
        String string = AbstractC10227p7.m19491b(context).getString(str, "");
        if (TextUtils.isEmpty(string)) {
            AbstractC10227p7.m19491b(context).edit().putString(str, strM20605b).apply();
            return false;
        }
        if (string.equals(strM20605b) || TextUtils.isEmpty(strM20605b)) {
            return false;
        }
        AbstractC10227p7.m19491b(context).edit().putString(str, strM20605b).apply();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m19502e(Context context) {
        return 712601000 > AbstractC11358vd.m20604a(context);
    }

    /* JADX INFO: renamed from: f */
    public static String m19503f(Map map, EnumC4277d enumC4277d) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(enumC4277d.m11736a());
            }
            sb2.append((String) entry.getKey());
            sb2.append(enumC4277d.m11737b());
            sb2.append((String) entry.getValue());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static void m19504g(Context context, C4678k c4678k) {
        int iMo10005c;
        Uri uriInsert;
        Trace.beginSection("PropertyLogSender sendLog");
        boolean zM17122C = ((C8055d) c4678k.f22892b).m17122C();
        if (710000000 > AbstractC11358vd.m20604a(context) && !zM17122C) {
            AbstractC10217o7.m19475a("user do not agree Property");
        } else {
            Map<String, ?> all = context.getSharedPreferences(AbstractC10227p7.m19490a("SAProperties"), 0).getAll();
            if (all != null) {
                all.remove("guid");
            }
            if (all == null || all.isEmpty()) {
                AbstractC10217o7.m19476b("PropertyLogBuildClient", "No Property log");
            } else {
                String strM19503f = m19503f(AbstractC11459a.m20699b(all), EnumC4277d.TWO_DEPTH);
                String strM19473a = AbstractC10206n7.m19473a(strM19503f);
                String string = AbstractC10227p7.m19491b(context).getString("property_data", "");
                long j11 = AbstractC10227p7.m19491b(context).getLong("property_sent_date", 0L);
                if (!string.equals(strM19473a) || m19499b(1, Long.valueOf(j11))) {
                    AbstractC10227p7.m19491b(context).edit().putString("property_data", strM19473a).apply();
                    AbstractC10227p7.m19491b(context).edit().putLong("property_sent_date", System.currentTimeMillis()).apply();
                    AbstractC10217o7.m19480f("update property, send it");
                    AbstractC10217o7.m19480f("Send Property Log");
                    HashMap map = new HashMap();
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    map.put("ts", strValueOf);
                    map.put("t", "pp");
                    map.put("cp", strM19503f);
                    int i11 = AbstractC12344cc.f46649a;
                    if (i11 >= 3) {
                        map.put("v", "6.05.079");
                        map.put("tz", String.valueOf(m19500c()));
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("tcType", (Integer) 0);
                        contentValues.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
                        contentValues.put("logType", EnumC3293b.UIX.m10008a());
                        contentValues.put("timeStamp", strValueOf);
                        contentValues.put("agree", Integer.valueOf(zM17122C ? 1 : 0));
                        contentValues.put("body", m19503f(map, EnumC4277d.ONE_DEPTH));
                        if (!m19502e(context)) {
                            m19498a(context, contentValues, c4678k);
                        }
                        if (!m19502e(context)) {
                            contentValues.put("networkType", (Integer) (-1));
                        }
                        try {
                            uriInsert = context.getContentResolver().insert(Uri.parse("content://com.sec.android.log.diagmonagent.sa/log"), contentValues);
                        } catch (IllegalArgumentException e2) {
                            AbstractC10217o7.m19481g("failed to send properties" + e2.getMessage());
                            uriInsert = null;
                        }
                        if (uriInsert == null) {
                            AbstractC10217o7.m19475a("Property send fail");
                        } else {
                            iMo10005c = Integer.parseInt(uriInsert.getLastPathSegment());
                        }
                    } else {
                        iMo10005c = AbstractC3294c.m10009b(context, i11, c4678k).mo10005c(map);
                    }
                    AbstractC10217o7.m19480f("Send Property Log Result = " + iMo10005c);
                } else {
                    AbstractC10217o7.m19475a("do not send property < 1day");
                }
            }
        }
        Trace.endSection();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static void m19505h(Context context, C4678k c4678k) {
        ArrayList arrayList;
        int i11;
        int i12;
        String strValueOf;
        boolean z9;
        int i13;
        Uri uriInsert;
        int i14;
        Trace.beginSection("SettingLogSender sendLog");
        boolean zM17122C = ((C8055d) c4678k.f22892b).m17122C();
        if (710000000 > AbstractC11358vd.m20604a(context) && !zM17122C) {
            AbstractC10217o7.m19475a("user do not agree setting");
        } else {
            int i15 = 1;
            if (m19499b(1, Long.valueOf(AbstractC10227p7.m19491b(context).getLong("status_sent_date", 0L)))) {
                Set<String> stringSet = AbstractC10227p7.m19491b(context).getStringSet("AppPrefs", new HashSet());
                EnumC4277d enumC4277d = EnumC4277d.TWO_DEPTH;
                String strM11737b = enumC4277d.m11737b();
                String strM11736a = enumC4277d.m11736a();
                String strM11736a2 = EnumC4277d.THREE_DEPTH.m11736a();
                int i16 = 2;
                int i17 = 0;
                if (stringSet.isEmpty()) {
                    i11 = 1;
                    i12 = 0;
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    Iterator<String> it = stringSet.iterator();
                    String strM19441g = "";
                    while (it.hasNext()) {
                        int i18 = i15;
                        String next = it.next();
                        Map<String, ?> all = context.getSharedPreferences(next, i17).getAll();
                        int i19 = i17;
                        TreeMap treeMap = new TreeMap();
                        Iterator<String> it2 = AbstractC10227p7.m19491b(context).getStringSet(next, new HashSet()).iterator();
                        while (it2.hasNext()) {
                            String[] strArrSplit = it2.next().split(strM11736a2, i16);
                            Iterator<String> it3 = it;
                            treeMap.put(strArrSplit[i19], strArrSplit.length == i16 ? strArrSplit[i18] : "");
                            it = it3;
                        }
                        Iterator<String> it4 = it;
                        for (Map.Entry entry : treeMap.entrySet()) {
                            Object obj = all.get(entry.getKey());
                            if (obj == null) {
                                strValueOf = (String) entry.getValue();
                            } else if (obj instanceof Set) {
                                String strM19441g2 = "";
                                for (String str : (Set) obj) {
                                    if (!TextUtils.isEmpty(strM19441g2)) {
                                        strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, strM11736a2);
                                    }
                                    strM19441g2 = AbstractC10177l0.m19441g(strM19441g2, str);
                                    if (strM19441g2.length() >= 1024) {
                                        break;
                                    }
                                }
                                strValueOf = strM19441g2;
                            } else {
                                strValueOf = String.valueOf(obj);
                            }
                            String strM19442h = AbstractC10177l0.m19442h(AbstractC11459a.m20698a(100, (String) entry.getKey()), strM11737b, AbstractC11459a.m20698a(SpenSettingSelectionInfo.FIND_TYPE_FORMULA, strValueOf));
                            if (!TextUtils.isEmpty(strM19441g)) {
                                if (strM19442h.length() + strM19441g.length() > 512) {
                                    arrayList.add(strM19441g);
                                    strM19441g = "";
                                } else {
                                    strM19441g = AbstractC10177l0.m19441g(strM19441g, strM11736a);
                                }
                            }
                            strM19441g = AbstractC10177l0.m19441g(strM19441g, strM19442h);
                            i16 = 2;
                        }
                        i17 = i19;
                        i15 = i18;
                        it = it4;
                    }
                    i11 = i15;
                    i12 = i17;
                    if (!strM19441g.isEmpty()) {
                        arrayList.add(strM19441g);
                    }
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    AbstractC10217o7.m19476b("Setting Sender", "No status log");
                } else {
                    AbstractC10217o7.m19475a("Send Setting Log");
                    int i21 = AbstractC12344cc.f46649a;
                    if (i21 == 3) {
                        String strValueOf2 = String.valueOf(System.currentTimeMillis());
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("tcType", Integer.valueOf(i12));
                        contentValues.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
                        contentValues.put("logType", EnumC3293b.UIX.m10008a());
                        contentValues.put("timeStamp", strValueOf2);
                        contentValues.put("agree", Integer.valueOf(((C8055d) c4678k.f22892b).m17122C() ? 1 : 0));
                        if (!m19502e(context)) {
                            m19498a(context, contentValues, c4678k);
                        }
                        if (!m19502e(context)) {
                            contentValues.put("networkType", (Integer) (-1));
                        }
                        HashMap map = new HashMap();
                        map.put("ts", strValueOf2);
                        map.put("t", "st");
                        map.put("v", "6.05.079");
                        map.put("tz", String.valueOf(m19500c()));
                        Uri uri = Uri.parse("content://com.sec.android.log.diagmonagent.sa/log");
                        Iterator it5 = arrayList.iterator();
                        while (true) {
                            if (it5.hasNext()) {
                                map.put("sti", (String) it5.next());
                                contentValues.put("body", m19503f(map, EnumC4277d.ONE_DEPTH));
                                try {
                                    uriInsert = context.getContentResolver().insert(uri, contentValues);
                                } catch (IllegalArgumentException e2) {
                                    AbstractC10217o7.m19482h("failed to send setting log" + e2.getMessage());
                                    uriInsert = null;
                                }
                                if (uriInsert == null || ((i14 = Integer.parseInt(uriInsert.getLastPathSegment())) != 0 && i14 != 2)) {
                                    i13 = i12;
                                    z9 = i13;
                                }
                            } else {
                                i13 = i11;
                                z9 = i13;
                            }
                        }
                    } else if (i21 == 2 || i21 == 0) {
                        String strValueOf3 = String.valueOf(System.currentTimeMillis());
                        HashMap map2 = new HashMap();
                        map2.put("ts", strValueOf3);
                        map2.put("t", "st");
                        Iterator it6 = arrayList.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                map2.put("sti", (String) it6.next());
                                if (AbstractC3294c.m10009b(context, AbstractC12344cc.f46649a, c4678k).mo10005c(map2) != 0) {
                                    i13 = i12;
                                    z9 = i13;
                                }
                            } else {
                                i13 = i11;
                                z9 = i13;
                            }
                        }
                    } else {
                        AbstractC10217o7.m19482h("Sender type is invalid : " + i21);
                        z9 = i12;
                    }
                    if (z9 != 0) {
                        AbstractC10227p7.m19491b(context).edit().putLong("status_sent_date", System.currentTimeMillis()).apply();
                    } else {
                        AbstractC10227p7.m19491b(context).edit().putLong("status_sent_date", 0L).apply();
                    }
                    AbstractC10217o7.m19475a("Send Setting Log Result = " + z9);
                }
            } else {
                AbstractC10217o7.m19475a("do not send setting < 1day");
            }
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: i */
    public static void m19506i(String str) {
        if (!Build.TYPE.equals("user")) {
            throw new C0436e0(str, 13);
        }
        AbstractC10217o7.m19477c(str);
    }
}
