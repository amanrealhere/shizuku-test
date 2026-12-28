package p141f7;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import aq.C0726b0;
import bd.C1106b;
import ca.ExecutorC1614l;
import com.samsung.android.lib.episode.EternalContract;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import mn.AbstractC7286a;
import mu.AbstractC7332o;
import p004a3.AbstractC0073a;
import p008a7.RunnableC0129f;
import p306m8.C7238b;
import p312n1.C7441d;
import p324nn.AbstractC7563a;
import p324nn.C7567e;
import p324nn.C7568f;
import p324nn.InterfaceC7565c;
import p348on.AbstractC7883a;
import p348on.C7884b;
import p348on.C7886d;
import p427rn.AbstractC8963f;
import p427rn.C8958a;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11950y8;
import p556xn.AbstractC12035a;
import p556xn.AbstractC12036b;
import p610zc.C13113q;
import sn.AbstractC9469j;
import sn.C9462c;
import sn.C9465f;
import sn.C9470k;
import tn.C9810a;
import tn.C9811b;

/* JADX INFO: renamed from: f7.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4628f {

    /* JADX INFO: renamed from: a */
    public final Object f22783a;

    /* JADX INFO: renamed from: b */
    public final Object f22784b;

    /* JADX INFO: renamed from: c */
    public Object f22785c;

    /* JADX INFO: renamed from: d */
    public Object f22786d;

    /* JADX INFO: renamed from: e */
    public Object f22787e;

    public AbstractC4628f(boolean z9) {
        this.f22783a = new C1106b(getClass().getSimpleName());
        this.f22784b = new C7884b("com.samsung.scsp.framework.core", "1.2.0002", z9, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m12083a(C13113q c13113q, C9462c c9462c) {
        String str = c9462c.f38892c;
        String str2 = c9462c.f38891b;
        String str3 = c9462c.f38890a;
        if (str3 == null && str2 == null && str == null) {
            return;
        }
        C13113q c13113q2 = new C13113q();
        if (str != null) {
            c13113q2.m22593y("alias", str);
        }
        if (str3 != null) {
            c13113q2.m22593y("simMcc", str3);
        }
        if (str2 != null) {
            c13113q2.m22593y("simMnc", str2);
        }
        c13113q.m22590v("device", c13113q2);
    }

    /* JADX INFO: renamed from: f */
    public static void m12084f(C9462c c9462c) {
        String str = c9462c.f38890a;
        if (str != null) {
            AbstractC9469j.f38908a.f38915Y.accept(str);
        }
        String str2 = c9462c.f38891b;
        if (str2 != null) {
            AbstractC9469j.f38908a.f38916Z.accept(str2);
        }
        String str3 = c9462c.f38892c;
        if (str3 != null) {
            AbstractC9469j.f38908a.f38921h2.accept(str3);
        }
    }

    /* JADX INFO: renamed from: b */
    public C9811b m12085b(C13113q c13113q) throws C7886d {
        HashMap map = new HashMap();
        C7884b c7884b = (C7884b) this.f22785c;
        map.put("User-Agent", (String) c7884b.f32793d);
        try {
            map.put("Authorization", (String) ((InterfaceC7565c) this.f22787e).get());
            C8958a c8958aM18253a = AbstractC8963f.m18253a(c7884b);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c8958aM18253a.f37273b);
            sb2.append("/identity/v2/");
            C9810a c9810a = new C9810a(map, AbstractC0073a.m167s(sb2, (String) this.f22786d, "/update"), EternalContract.ONEUI_6_0_0, c7884b.f32790a);
            c9810a.f40252g = (String) this.f22783a;
            c9810a.m19048a(c13113q.toString());
            return new C9811b(c9810a);
        } catch (Throwable unused) {
            throw new C7886d(70000000, "Authorization is invalid.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00dc  */
    /* JADX INFO: renamed from: c */
    public void mo12086c() {
        C7568f c7568f;
        String str = (String) ((C7567e) AbstractC7883a.f32789a.f30699d).get();
        if (AbstractC12036b.m21477d(str) || AbstractC12036b.m21475b((CharSequence) AbstractC9469j.f38908a.f38914X.get(), str)) {
            String string = Integer.toString(Build.VERSION.SDK_INT);
            if (AbstractC12036b.m21477d(string) || AbstractC12036b.m21475b((CharSequence) AbstractC9469j.f38908a.f38913V1.get(), string)) {
                C1106b c1106b = AbstractC12035a.f45835a;
                boolean z9 = false;
                String str2 = (String) AbstractC11099hg.m20404a(new C7441d(27), "0.0.0", false).f31666d;
                if (AbstractC12036b.m21477d(str2) || AbstractC12036b.m21475b((CharSequence) AbstractC9469j.f38908a.f38922i2.get(), str2)) {
                    AbstractC7286a.m15613a();
                    String str3 = (String) AbstractC11099hg.m20404a(new C7441d(26), "KOR", false).f31666d;
                    if (AbstractC12036b.m21477d(str3) || AbstractC12036b.m21475b((CharSequence) AbstractC9469j.f38908a.f38923j2.get(), str3)) {
                        if (AbstractC12036b.m21477d((String) AbstractC9469j.f38908a.f38909H.get())) {
                            try {
                                Context contextM15613a = AbstractC7286a.m15613a();
                                ((C7238b) ((C7884b) this.f22784b).f32792c).getClass();
                                c7568f = new C7568f(AbstractC12035a.m21467c(contextM15613a));
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                c7568f = new C7568f(null, AbstractC7563a.m16099a(th2));
                            }
                            z9 = !AbstractC12036b.m21477d((String) c7568f.f31666d);
                        }
                        if (z9) {
                            ((C1106b) this.f22783a).m2770e("Re-register is required due to property change");
                            ((SharedPreferences) AbstractC9469j.f38908a.f4851b).edit().clear().apply();
                        }
                    } else {
                        ((C1106b) this.f22783a).m2770e("Re-register is required due to property change");
                        ((SharedPreferences) AbstractC9469j.f38908a.f4851b).edit().clear().apply();
                    }
                } else {
                    ((C1106b) this.f22783a).m2770e("Re-register is required due to property change");
                    ((SharedPreferences) AbstractC9469j.f38908a.f4851b).edit().clear().apply();
                }
            } else {
                ((C1106b) this.f22783a).m2770e("Re-register is required due to property change");
                ((SharedPreferences) AbstractC9469j.f38908a.f4851b).edit().clear().apply();
            }
        } else {
            ((C1106b) this.f22783a).m2770e("Re-register is required due to property change");
            ((SharedPreferences) AbstractC9469j.f38908a.f4851b).edit().clear().apply();
        }
        ((AbstractC11950y8) this.f22785c).mo18612a();
        ((C9465f) this.f22786d).m18613a();
    }

    /* JADX INFO: renamed from: d */
    public Map mo12087d(C7884b c7884b) {
        HashMap map = new HashMap();
        map.put("User-Agent", (String) c7884b.f32793d);
        map.put("x-sc-app-id", (String) ((C7238b) c7884b.f32792c).f30697b);
        map.put("x-sc-app-version", (String) ((C7567e) ((C7238b) this.f22786d).f30699d).get());
        C9470k c9470k = AbstractC9469j.f38908a;
        String str = (String) c9470k.f38924k2.get();
        if (AbstractC12036b.m21477d(str)) {
            ((SharedPreferences) c9470k.f4851b).edit().clear().apply();
            throw new C7886d(70000000, "There is no dvcId. Registration is needed.");
        }
        map.put("x-sc-dvc-id", str);
        return map;
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo12079e();

    /* JADX INFO: renamed from: g */
    public abstract void mo12088g(long j11, String str);

    /* JADX INFO: renamed from: h */
    public void m12089h(Object obj) {
        synchronized (this.f22785c) {
            Object obj2 = this.f22786d;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f22786d = obj;
                ((ExecutorC1614l) ((C0726b0) this.f22783a).f3522e).execute(new RunnableC0129f(16, AbstractC7332o.m15762v0((LinkedHashSet) this.f22787e), this));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo12080i();

    /* JADX INFO: renamed from: j */
    public abstract void mo12081j();

    public AbstractC4628f(C7884b c7884b, String str, InterfaceC7565c interfaceC7565c) {
        String simpleName = getClass().getSimpleName();
        this.f22783a = simpleName;
        this.f22784b = new C1106b(simpleName);
        this.f22785c = c7884b;
        this.f22786d = str;
        this.f22787e = interfaceC7565c;
    }

    public AbstractC4628f(Context context, C0726b0 c0726b0) {
        this.f22783a = c0726b0;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.f22784b = applicationContext;
        this.f22785c = new Object();
        this.f22787e = new LinkedHashSet();
    }

    public AbstractC4628f(C7884b c7884b, String str) {
        String simpleName = getClass().getSimpleName();
        this.f22783a = simpleName;
        this.f22784b = new C1106b(simpleName);
        this.f22785c = c7884b;
        this.f22786d = (C7238b) c7884b.f32792c;
        this.f22787e = str;
    }
}
