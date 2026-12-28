package p427rn;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import mn.AbstractC7286a;
import mn.AbstractC7287b;
import p008a7.C0157t;
import p008a7.RunnableC0139k;
import p162g.C4938a;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p348on.AbstractC7883a;
import p348on.C7884b;
import p522w9.AbstractC11099hg;

/* JADX INFO: renamed from: rn.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8963f {

    /* JADX INFO: renamed from: a */
    public static final C4938a f37283a = new C4938a();

    /* JADX INFO: renamed from: a */
    public static C8958a m18253a(C7884b c7884b) {
        C7568f c7568f;
        Context contextM15613a = AbstractC7286a.m15613a();
        C4938a c4938a = f37283a;
        if (c4938a.f23426a == null) {
            Uri uri = AbstractC7287b.f30821a;
            boolean zBooleanValue = false;
            if ("7d0c5d6752ae6c77f730eb67179c4066c11a6523011a8b00d7b5d36240268d38".equals((String) AbstractC11099hg.m20404a(new C0157t(contextM15613a, 2), "", true).f31666d)) {
                Boolean bool = Boolean.FALSE;
                try {
                    Bundle bundleCall = contextM15613a.getContentResolver().call(AbstractC7287b.f30821a, "get", "ENABLE_STAGE_SERVER", new Bundle());
                    c7568f = new C7568f(bundleCall != null ? Boolean.valueOf(bundleCall.getBoolean("ENABLE_STAGE_SERVER", false)) : Boolean.FALSE);
                } catch (Throwable th2) {
                    c7568f = new C7568f(bool, AbstractC7563a.m16099a(th2));
                }
                zBooleanValue = ((Boolean) c7568f.f31666d).booleanValue();
            }
            c4938a.f23426a = Boolean.valueOf(zBooleanValue);
        }
        if (((Boolean) c4938a.f23426a).booleanValue()) {
            C8958a c8958a = new C8958a();
            c8958a.f37273b = "https://stg-play.samsungcloud.com";
            c8958a.f37272a = "https://stg-api.samsungcloud.com";
            c8958a.f37274c = "https://stg-kc1z-api.samsungcloud.com";
            return c8958a;
        }
        C8961d c8961d = AbstractC8960c.f37277a;
        if (((Long) c8961d.f37281f.get()).longValue() < System.currentTimeMillis()) {
            C8959b c8959b = AbstractC8962e.f37282a;
            String str = (String) AbstractC7883a.f32789a.f30697b;
            c8959b.getClass();
            Thread thread = new Thread(new RunnableC0139k(c8959b, contextM15613a, c7884b, str, 7));
            thread.start();
            try {
                thread.join();
            } catch (Throwable th3) {
                th3.printStackTrace();
                AbstractC7563a.m16099a(th3);
            }
        }
        C8958a c8958a2 = new C8958a();
        c8958a2.f37273b = (String) c8961d.f37279d.get();
        c8958a2.f37272a = (String) c8961d.f37278c.get();
        c8958a2.f37274c = (String) c8961d.f37280e.get();
        return c8958a2;
    }
}
