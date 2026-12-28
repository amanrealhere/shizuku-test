package sn;

import bd.C1106b;
import com.samsung.android.app.C2115b;
import mn.AbstractC7286a;
import p141f7.AbstractC4628f;
import p306m8.C7238b;
import p324nn.AbstractC7563a;
import p324nn.C7568f;
import p348on.AbstractC7883a;
import p348on.C7886d;
import p522w9.AbstractC11099hg;
import p545x9.AbstractC11663a9;
import p556xn.AbstractC12036b;

/* JADX INFO: renamed from: sn.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C9465f {

    /* JADX INFO: renamed from: a */
    public final C1106b f38902a = new C1106b(getClass().getSimpleName());

    /* JADX INFO: renamed from: b */
    public final AbstractC4628f f38903b;

    /* JADX INFO: renamed from: c */
    public final boolean f38904c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f38905d;

    public C9465f(AbstractC4628f abstractC4628f, boolean z9, int i11) {
        this.f38905d = i11;
        this.f38903b = abstractC4628f;
        this.f38904c = z9;
    }

    /* JADX INFO: renamed from: a */
    public final String m18613a() {
        int i11 = this.f38905d;
        C1106b c1106b = this.f38902a;
        switch (i11) {
            case 0:
                c1106b.m2770e("Get token");
                String strM18614b = m18614b();
                if (AbstractC12036b.m21477d(strM18614b)) {
                    c1106b.m2770e("DeviceToken is empty");
                    AbstractC11663a9.m20950a(false).mo18607c();
                    return m18614b();
                }
                if (((Long) AbstractC9469j.f38908a.f38920f.get()).longValue() <= System.currentTimeMillis()) {
                    c1106b.m2770e("DeviceToken is expired");
                    return m18616d(strM18614b);
                }
                c1106b.m2770e("DeviceToken is valid");
                return strM18614b;
            default:
                c1106b.m2770e("Get token");
                C7238b c7238b = AbstractC7883a.f32789a;
                AbstractC9469j.f38908a.m18618X0();
                throw new C7886d(80000000, "Not support your feature when accountInfo is not valid");
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m18614b() {
        switch (this.f38905d) {
            case 0:
                return (String) AbstractC9469j.f38908a.f38919e.get();
            default:
                return (String) AbstractC9469j.f38908a.f38917c.get();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C7568f m18615c(C2115b c2115b) {
        C7568f c7568fM20404a = AbstractC11099hg.m20404a(c2115b, null, false);
        if (c7568fM20404a.f31668b != 40001001) {
            return c7568fM20404a;
        }
        AbstractC11663a9.m20950a(this.f38904c).mo18607c();
        try {
            return new C7568f(m18614b());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return new C7568f(null, AbstractC7563a.m16099a(th2));
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m18616d(String str) throws C7886d {
        C7568f c7568fM18615c;
        this.f38902a.m2770e("Renew token");
        C2115b c2115b = new C2115b(10, this, str);
        switch (this.f38905d) {
            case 1:
                c7568fM18615c = m18615c(c2115b);
                if (c7568fM18615c.f31668b == 40100001) {
                    if (AbstractC7286a.m15613a() == null) {
                        throw new C7886d(80000000, "SDK is not set up. please check if Scsp.setUp has been called.");
                    }
                    AbstractC9475p.f38930a.mo18605a();
                    throw null;
                }
                break;
            default:
                c7568fM18615c = m18615c(c2115b);
                break;
        }
        if (c7568fM18615c.f31667a) {
            return (String) c7568fM18615c.f31666d;
        }
        throw new C7886d(c7568fM18615c.f31668b, c7568fM18615c.f31669c);
    }
}
