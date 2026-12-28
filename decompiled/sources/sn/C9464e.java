package sn;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import bd.C1106b;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.samsung.android.sdk.scs.p071ai.text.TextConstants;
import com.samsung.android.sdk.scs.p071ai.translation.C3058g;
import java.util.Map;
import mn.AbstractC7286a;
import p306m8.C7238b;
import p312n1.C7441d;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p348on.C7884b;
import p348on.C7886d;
import p427rn.AbstractC8963f;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11950y8;
import p556xn.AbstractC12035a;
import p556xn.AbstractC12036b;
import p610zc.C13113q;
import tn.C9810a;
import tn.C9811b;
import tn.InterfaceC9813d;

/* JADX INFO: renamed from: sn.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9464e extends AbstractC11950y8 {

    /* JADX INFO: renamed from: a */
    public final C1106b f38900a = new C1106b("DeviceRegistration");

    /* JADX INFO: renamed from: b */
    public final C9463d f38901b;

    public C9464e(C9463d c9463d) {
        this.f38901b = c9463d;
    }

    @Override // p545x9.AbstractC11950y8
    /* JADX INFO: renamed from: a */
    public final void mo18612a() throws C7886d {
        C13113q c13113qM18609a;
        String str;
        C7568f c7568f;
        C1106b c1106b = this.f38900a;
        c1106b.m2770e(ScpmApiContract.Method.REGISTER);
        if (!AbstractC12036b.m21477d((CharSequence) AbstractC9469j.f38908a.f38919e.get())) {
            c1106b.m2770e("Already device registered.");
            return;
        }
        C9463d c9463d = this.f38901b;
        C7884b c7884b = c9463d.f38895c;
        String str2 = AbstractC8963f.m18253a(c7884b).f37273b + "/identity/v2/" + c9463d.f38897e + "/register?deviceCurrentTime=" + System.currentTimeMillis();
        switch (c9463d.f38899g) {
            case 1:
                c9463d.m18610b(c7884b);
                ((C7238b) c7884b.f32792c).getClass();
                throw null;
            default:
                Map mapM18610b = c9463d.m18610b(c7884b);
                C13113q c13113q = new C13113q();
                switch (c9463d.f38899g) {
                    case 1:
                        c13113qM18609a = c9463d.m18609a();
                        c9463d.f38896d.getClass();
                        break;
                    default:
                        c13113qM18609a = c9463d.m18609a();
                        break;
                }
                c13113q.m22590v("app", c13113qM18609a);
                Context contextM15613a = AbstractC7286a.m15613a();
                C13113q c13113q2 = new C13113q();
                Context contextM15613a2 = AbstractC7286a.m15613a();
                C1106b c1106b2 = AbstractC12035a.f45835a;
                c13113q2.m22593y("osType", contextM15613a2.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "wearos" : "android");
                c13113q2.m22593y("osVersion", Integer.toString(Build.VERSION.SDK_INT));
                c13113q2.m22593y("platformVersion", (String) AbstractC11099hg.m20404a(new C7441d(27), "0.0.0", false).f31666d);
                if (AbstractC7286a.m15613a().getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                    str = "watch";
                } else {
                    String strM21472h = AbstractC12035a.m21472h("ro.product.system.name", null);
                    if (strM21472h == null || !strM21472h.contains("xrvst")) {
                        String strM21472h2 = AbstractC12035a.m21472h("ro.build.characteristics", null);
                        str = (strM21472h2 == null || !strM21472h2.contains(EternalContract.DEVICE_TYPE_TABLET)) ? EternalContract.DEVICE_TYPE_PHONE : EternalContract.DEVICE_TYPE_TABLET;
                    } else {
                        str = "vst";
                    }
                }
                c13113q2.m22593y("type", str);
                c13113q2.m22593y("countryCode", (String) AbstractC11099hg.m20404a(new C7441d(26), "KOR", false).f31666d);
                c13113q2.m22593y("modelName", Build.MODEL);
                c13113q2.m22593y("alias", AbstractC12035a.m21466b(contextM15613a));
                c13113q2.m22593y("osUserId", Integer.toString(Process.myUid() / TextConstants.MAX_INPUT_LENGTH));
                try {
                    c13113q2.m22593y("osUserInfoFlag", Integer.toString(AbstractC12035a.m21473i()));
                    break;
                } catch (Throwable th2) {
                    AbstractC7563a.m16099a(th2);
                }
                try {
                    c7568f = new C7568f(AbstractC12035a.m21472h("ril.product_code", ""));
                    break;
                } catch (Throwable th3) {
                    th3.printStackTrace();
                    c7568f = new C7568f("", AbstractC7563a.m16099a(th3));
                }
                String str3 = (String) c7568f.f31666d;
                if (!AbstractC12036b.m21477d(str3)) {
                    c13113q2.m22593y("modelCode", str3);
                }
                String strM21470f = AbstractC12035a.m21470f(contextM15613a);
                if (!AbstractC12036b.m21477d(strM21470f)) {
                    c13113q2.m22593y("simMcc", strM21470f);
                }
                String strM21471g = AbstractC12035a.m21471g(contextM15613a);
                if (!AbstractC12036b.m21477d(strM21471g)) {
                    c13113q2.m22593y("simMnc", strM21471g);
                }
                String strM21465a = AbstractC12035a.m21465a();
                if (!AbstractC12036b.m21477d(strM21465a)) {
                    c13113q2.m22593y("csc", strM21465a);
                }
                c13113q.m22590v("device", c13113q2);
                String string = c13113q.toString();
                C9810a c9810a = new C9810a(mapM18610b, str2, EternalContract.ONEUI_6_0_0, c7884b.f32790a);
                c9810a.f40252g = c9463d.f38893a;
                c9810a.m19048a(string);
                ((InterfaceC9813d) c7884b.f32795f).mo19050g(new C9811b(c9810a), new C3058g(c9463d, mapM18610b, c13113q, 6));
                return;
        }
    }
}
