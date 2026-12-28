package p339o8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import p334o2.C7783n;
import p370p8.AbstractC8186a;
import p370p8.AbstractC8200o;
import p370p8.AbstractC8202q;
import p370p8.AbstractC8203r;
import p370p8.AbstractC8204s;
import p370p8.AbstractC8207v;
import p370p8.C8187b;
import p370p8.C8188c;
import p370p8.C8189d;
import p370p8.C8190e;
import p370p8.C8191f;
import p370p8.C8192g;
import p370p8.C8193h;
import p370p8.C8194i;
import p370p8.C8195j;
import p370p8.C8196k;
import p370p8.C8197l;
import p370p8.C8199n;
import p370p8.EnumC8205t;
import p370p8.EnumC8206u;
import p389q8.C8540a;
import p418r8.InterfaceC8923h;
import p504vm.C10762a;
import p524wc.C11439d;
import p577y8.InterfaceC12294a;

/* JADX INFO: renamed from: o8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7834b implements InterfaceC8923h {

    /* JADX INFO: renamed from: a */
    public final C7783n f32647a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f32648b;

    /* JADX INFO: renamed from: c */
    public final Context f32649c;

    /* JADX INFO: renamed from: d */
    public final URL f32650d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12294a f32651e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC12294a f32652f;

    /* JADX INFO: renamed from: g */
    public final int f32653g;

    public C7834b(Context context, InterfaceC12294a interfaceC12294a, InterfaceC12294a interfaceC12294a2) {
        C11439d c11439d = new C11439d();
        C8188c c8188c = C8188c.f34579a;
        c11439d.mo15555e(AbstractC8200o.class, c8188c);
        c11439d.mo15555e(C8194i.class, c8188c);
        C8191f c8191f = C8191f.f34592a;
        c11439d.mo15555e(AbstractC8204s.class, c8191f);
        c11439d.mo15555e(C8197l.class, c8191f);
        C8189d c8189d = C8189d.f34581a;
        c11439d.mo15555e(AbstractC8202q.class, c8189d);
        c11439d.mo15555e(C8195j.class, c8189d);
        C8187b c8187b = C8187b.f34566a;
        c11439d.mo15555e(AbstractC8186a.class, c8187b);
        c11439d.mo15555e(C8193h.class, c8187b);
        C8190e c8190e = C8190e.f34584a;
        c11439d.mo15555e(AbstractC8203r.class, c8190e);
        c11439d.mo15555e(C8196k.class, c8190e);
        C8192g c8192g = C8192g.f34600a;
        c11439d.mo15555e(AbstractC8207v.class, c8192g);
        c11439d.mo15555e(C8199n.class, c8192g);
        c11439d.f44350d = true;
        this.f32647a = new C7783n(c11439d);
        this.f32649c = context;
        this.f32648b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f32650d = m16564b(C7833a.f32642c);
        this.f32651e = interfaceC12294a2;
        this.f32652f = interfaceC12294a;
        this.f32653g = 40000;
    }

    /* JADX INFO: renamed from: b */
    public static URL m16564b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException(AbstractC2834b.m8492i("Invalid url: ", str), e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C8540a m16565a(C8540a c8540a) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.f32648b.getActiveNetworkInfo();
        C10762a c10762aM17635c = c8540a.m17635c();
        int i11 = Build.VERSION.SDK_INT;
        HashMap map = (HashMap) c10762aM17635c.f42939s;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("sdk-version", String.valueOf(i11));
        c10762aM17635c.m20102w("model", Build.MODEL);
        c10762aM17635c.m20102w("hardware", Build.HARDWARE);
        c10762aM17635c.m20102w("device", Build.DEVICE);
        c10762aM17635c.m20102w("product", Build.PRODUCT);
        c10762aM17635c.m20102w("os-uild", Build.ID);
        c10762aM17635c.m20102w(EternalContract.EXTRA_MANUFACTURER, Build.MANUFACTURER);
        c10762aM17635c.m20102w("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map2 = (HashMap) c10762aM17635c.f42939s;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("tz-offset", String.valueOf(offset));
        int iM17307b = activeNetworkInfo == null ? EnumC8206u.NONE.m17307b() : activeNetworkInfo.getType();
        HashMap map3 = (HashMap) c10762aM17635c.f42939s;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("net-type", String.valueOf(iM17307b));
        int i12 = -1;
        if (activeNetworkInfo == null) {
            subtype = EnumC8205t.UNKNOWN_MOBILE_SUBTYPE.m17305b();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = EnumC8205t.COMBINED.m17305b();
            } else if (EnumC8205t.m17304a(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = (HashMap) c10762aM17635c.f42939s;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        c10762aM17635c.m20102w(TextConst.KEY_PARAM_COUNTRY, Locale.getDefault().getCountry());
        c10762aM17635c.m20102w("locale", Locale.getDefault().getLanguage());
        Context context = this.f32649c;
        c10762aM17635c.m20102w("mcc_mnc", ((TelephonyManager) context.getSystemService(EternalContract.DEVICE_TYPE_PHONE)).getSimOperator());
        try {
            i12 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Unable to find version code for package", e2);
        }
        c10762aM17635c.m20102w("application_build", Integer.toString(i12));
        return c10762aM17635c.m20103x();
    }
}
