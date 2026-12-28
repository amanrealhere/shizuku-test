package p427rn;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import bd.C1106b;
import com.samsung.android.lib.episode.EternalContract;
import java.util.HashMap;
import p234j5.C6099a;
import p312n1.C7441d;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p348on.C7884b;
import p522w9.AbstractC11099hg;
import p556xn.AbstractC12035a;
import tn.C9810a;
import tn.C9811b;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: rn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8959b {

    /* JADX INFO: renamed from: b */
    public static final Object f37275b = new Object();

    /* JADX INFO: renamed from: a */
    public final C1106b f37276a = new C1106b("ScspErs");

    /* JADX INFO: renamed from: a */
    public final void m18252a(Context context, C7884b c7884b, String str, String str2) {
        C7568f c7568f;
        C7568f c7568f2;
        HashMap map = new HashMap();
        map.put("x-sc-app-id", str);
        C1106b c1106b = AbstractC12035a.f45835a;
        map.put("x-sc-device-model", Build.MODEL);
        map.put("x-sc-os-type", "android");
        map.put("x-sc-os-version", Build.VERSION.SDK_INT + "");
        AbstractC12035a.f45835a.m2770e(" : getNetworkMnc()");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            c7568f = new C7568f(telephonyManager == null ? "" : AbstractC12035a.m21469e(telephonyManager.getNetworkOperator()));
        } catch (Throwable th2) {
            th2.printStackTrace();
            c7568f = new C7568f("", AbstractC7563a.m16099a(th2));
        }
        map.put("x-sc-network-mnc", (String) c7568f.f31666d);
        AbstractC12035a.f45835a.m2770e("getNetworkMcc");
        try {
            TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE);
            c7568f2 = new C7568f(telephonyManager2 == null ? "" : AbstractC12035a.m21468d(telephonyManager2.getNetworkOperator()));
        } catch (Throwable th3) {
            th3.printStackTrace();
            c7568f2 = new C7568f("", AbstractC7563a.m16099a(th3));
        }
        map.put("x-sc-network-mcc", (String) c7568f2.f31666d);
        map.put("x-sc-device-csc", AbstractC12035a.m21465a());
        map.put("x-sc-device-cc", (String) AbstractC11099hg.m20404a(new C7441d(26), "KOR", false).f31666d);
        map.put("User-Agent", (String) c7884b.f32793d);
        C9810a c9810a = new C9810a(map, str2, EternalContract.ONEUI_6_0_0, false);
        c9810a.f40252g = "ScspErs";
        ((InterfaceC9813d) c7884b.f32795f).mo19049a(new C9811b(c9810a), new C6099a(13, this));
    }
}
