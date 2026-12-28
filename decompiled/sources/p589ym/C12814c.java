package p589ym;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import bn.C1143a;
import com.samsung.android.lvmmanager.p065ai.direct.SCSConfiguration;
import com.samsung.android.lvmmanager.utils.DeviceUtils;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import com.samsung.context.sdk.samsunganalytics.internal.sender.EnumC3293b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import p004a3.C0080h;
import p016an.C0275a;
import p088d9.C3977g;
import p124en.EnumC4277d;
import p143f9.C4678k;
import p257k3.AbstractC6317a;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p504vm.C10762a;
import p522w9.AbstractC11358vd;
import p578y9.AbstractC12344cc;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ym.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C12814c extends AbstractC3292a {

    /* JADX INFO: renamed from: e */
    public final C10762a f47404e;

    public C12814c(Context context, C4678k c4678k) {
        super(context, c4678k);
        this.f47404e = C10762a.m20086E(context);
    }

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a
    /* JADX INFO: renamed from: c */
    public final int mo10005c(Map map) {
        C0275a c0275a = (C0275a) this.f18770c;
        Context context = (Context) this.f18768a;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        int i11 = -4;
        int type = (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? -4 : activeNetworkInfo.getType();
        if (type == -4) {
            AbstractC10217o7.m19476b("DLS Sender", "Network unavailable.");
        } else if (AbstractC12344cc.m21875b(context)) {
            AbstractC10217o7.m19476b("DLS Sender", "policy expired. request policy");
            i11 = -6;
        } else {
            i11 = 0;
        }
        if (i11 != 0) {
            m10004b(map);
            if (i11 == -6) {
                AbstractC12344cc.m21876c(context, (C4678k) this.f18769b, (C3977g) this.f18771d, this.f47404e, null);
                if (c0275a.f811b) {
                    ((C1143a) ((C0080h) c0275a.f812c).f202b).getWritableDatabase().delete("logs_v2", AbstractC8471a.m17547h(System.currentTimeMillis() - (((long) 5) * SCSConfiguration.LVM_SCS_ENDPOINT_READ_EXPIRED_TIME_MS), "timestamp <= "), null);
                }
            }
            return i11;
        }
        C12813b c12813b = new C12813b(this, type);
        long j11 = Long.parseLong((String) map.get("ts"));
        mo10006d(map);
        int iM22306g = m22306g(type, new C3295d(j11, AbstractC10237q7.m19503f(map, EnumC4277d.ONE_DEPTH), AbstractC3292a.m10003a(map)), c12813b);
        if (iM22306g == -1) {
            return iM22306g;
        }
        LinkedBlockingQueue linkedBlockingQueueM587j = c0275a.m587j(200);
        if (c0275a.f811b) {
            m22305f(type, EnumC3293b.UIX, linkedBlockingQueueM587j, c12813b);
            m22305f(type, EnumC3293b.DEVICE, linkedBlockingQueueM587j, c12813b);
            return iM22306g;
        }
        while (!linkedBlockingQueueM587j.isEmpty() && (iM22306g = m22306g(type, (C3295d) linkedBlockingQueueM587j.poll(), c12813b)) != -1) {
        }
        return iM22306g;
    }

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a
    /* JADX INFO: renamed from: d */
    public final Map mo10006d(Map map) {
        C4678k c4678k = (C4678k) this.f18769b;
        C10762a c10762a = this.f47404e;
        map.put("la", (String) c10762a.f42934b);
        if (!TextUtils.isEmpty((String) c10762a.f42938f)) {
            map.put(DeviceUtils.HEADER_MOBILE_COUNTRY_CODE_KEY, (String) c10762a.f42938f);
        }
        if (!TextUtils.isEmpty((String) c10762a.f42939s)) {
            map.put("mnc", (String) c10762a.f42939s);
        }
        map.put("dm", (String) c10762a.f42936d);
        c4678k.getClass();
        map.put("auid", null);
        map.put("do", (String) c10762a.f42935c);
        map.put("av", AbstractC11358vd.m20605b((Context) this.f18768a));
        map.put("uv", (String) c4678k.f22895e);
        map.put("v", "6.05.079");
        map.put("at", String.valueOf(c4678k.f22894d));
        map.put("fv", (String) c10762a.f42937e);
        map.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
        map.put("tz", String.valueOf(AbstractC10237q7.m19500c()));
        return map;
    }

    /* JADX INFO: renamed from: f */
    public final void m22305f(int i11, EnumC3293b enumC3293b, LinkedBlockingQueue linkedBlockingQueue, C12813b c12813b) {
        int i12;
        int i13;
        Context context = (Context) this.f18768a;
        C0275a c0275a = (C0275a) this.f18770c;
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
            SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
            int length = 0;
            if (i11 == 1) {
                i13 = sharedPreferencesM19491b.getInt("dq-w", 0);
                i12 = sharedPreferencesM19491b.getInt("wifi_used", 0);
            } else if (i11 == 0) {
                i13 = sharedPreferencesM19491b.getInt("dq-3g", 0);
                i12 = sharedPreferencesM19491b.getInt("data_used", 0);
            } else {
                i12 = 0;
                i13 = 0;
            }
            int iMin = Math.min(51200, i13 - i12);
            while (it.hasNext()) {
                C3295d c3295d = (C3295d) it.next();
                if (c3295d.f18777d == enumC3293b) {
                    if (c3295d.f18776c.getBytes().length + length > iMin) {
                        break;
                    }
                    length += c3295d.f18776c.getBytes().length;
                    linkedBlockingQueue2.add(c3295d);
                    it.remove();
                    arrayList.add(c3295d.f18774a);
                    if (linkedBlockingQueue.isEmpty()) {
                        c0275a.m591o(arrayList);
                        linkedBlockingQueue = c0275a.m587j(200);
                        it = linkedBlockingQueue.iterator();
                    }
                }
            }
            if (linkedBlockingQueue2.isEmpty()) {
                return;
            }
            c0275a.m591o(arrayList);
            AbstractC12344cc.m21877d(context, i11, length);
            C3977g c3977g = (C3977g) this.f18771d;
            ((C4678k) this.f18769b).getClass();
            C12812a c12812a = new C12812a(enumC3293b, linkedBlockingQueue2, c12813b);
            c3977g.getClass();
            C3977g.m11414h(c12812a);
            AbstractC10217o7.m19476b("DLSLogSender", "send packet : num(" + linkedBlockingQueue2.size() + ") size(" + length + ")");
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m22306g(int i11, C3295d c3295d, C12813b c12813b) {
        int i12;
        int i13;
        int i14;
        int i15;
        Context context = (Context) this.f18768a;
        if (c3295d == null) {
            return -100;
        }
        int length = c3295d.f18776c.getBytes().length;
        SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context);
        if (i11 == 1) {
            i13 = sharedPreferencesM19491b.getInt("dq-w", 0);
            i14 = sharedPreferencesM19491b.getInt("wifi_used", 0);
            i12 = sharedPreferencesM19491b.getInt("oq-w", 0);
        } else if (i11 == 0) {
            i13 = sharedPreferencesM19491b.getInt("dq-3g", 0);
            i14 = sharedPreferencesM19491b.getInt("data_used", 0);
            i12 = sharedPreferencesM19491b.getInt("oq-3g", 0);
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        StringBuilder sbM8502s = AbstractC2834b.m8502s("Quota : ", "/ Uploaded : ", "/ limit : ", i13, i14);
        sbM8502s.append(i12);
        sbM8502s.append("/ size : ");
        sbM8502s.append(length);
        AbstractC10217o7.m19478d(sbM8502s.toString());
        if (i13 < i14 + length) {
            StringBuilder sbM8502s2 = AbstractC2834b.m8502s("send result fail : Over daily quota (quota: ", "/ uploaded: ", "/ size: ", i13, i14);
            sbM8502s2.append(length);
            sbM8502s2.append(")");
            AbstractC10217o7.m19476b("DLS Sender", sbM8502s2.toString());
            i15 = -1;
        } else if (i12 < length) {
            AbstractC10217o7.m19476b("DLS Sender", AbstractC6317a.m14167k("send result fail : Over once quota (limit: ", "/ size: ", ")", i12, length));
            i15 = -11;
        } else {
            i15 = 0;
        }
        if (i15 != 0) {
            return i15;
        }
        AbstractC12344cc.m21877d(context, i11, length);
        ((C4678k) this.f18769b).getClass();
        C12812a c12812a = new C12812a(c3295d, c12813b);
        ((C3977g) this.f18771d).getClass();
        C3977g.m11414h(c12812a);
        return 0;
    }
}
