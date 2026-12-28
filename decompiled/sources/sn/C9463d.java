package sn;

import bd.C1106b;
import com.samsung.android.app.C2115b;
import java.util.HashMap;
import java.util.Map;
import mn.AbstractC7286a;
import p191hb.C5374f;
import p234j5.C6099a;
import p306m8.C7238b;
import p324nn.C7567e;
import p348on.C7884b;
import p348on.C7886d;
import p522w9.AbstractC11099hg;
import p556xn.AbstractC12035a;
import p556xn.AbstractC12036b;
import p610zc.C13113q;

/* JADX INFO: renamed from: sn.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9463d {

    /* JADX INFO: renamed from: a */
    public final String f38893a;

    /* JADX INFO: renamed from: b */
    public final C1106b f38894b;

    /* JADX INFO: renamed from: c */
    public final C7884b f38895c;

    /* JADX INFO: renamed from: d */
    public final C7238b f38896d;

    /* JADX INFO: renamed from: e */
    public final String f38897e;

    /* JADX INFO: renamed from: f */
    public final C5374f f38898f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f38899g;

    public C9463d(C7884b c7884b, String str, int i11) {
        this.f38899g = i11;
        String simpleName = getClass().getSimpleName();
        this.f38893a = simpleName;
        this.f38894b = new C1106b(simpleName);
        this.f38898f = new C5374f(17);
        this.f38895c = c7884b;
        this.f38896d = (C7238b) c7884b.f32792c;
        this.f38897e = str;
    }

    /* JADX INFO: renamed from: d */
    private final void m18608d(Map map) {
    }

    /* JADX INFO: renamed from: a */
    public final C13113q m18609a() {
        C13113q c13113q = new C13113q();
        c13113q.m22593y("version", (String) ((C7567e) this.f38896d.f30699d).get());
        c13113q.m22593y("sdkVersion", (String) this.f38895c.f32794e);
        return c13113q;
    }

    /* JADX INFO: renamed from: b */
    public final Map m18610b(C7884b c7884b) throws C7886d {
        HashMap map = new HashMap();
        map.put("User-Agent", (String) c7884b.f32793d);
        map.put("x-sc-app-id", (String) ((C7238b) c7884b.f32792c).f30697b);
        C5374f c5374f = this.f38898f;
        c5374f.getClass();
        C9470k c9470k = AbstractC9469j.f38908a;
        String str = (String) c9470k.f38910L.get();
        if (AbstractC12036b.m21477d(str)) {
            str = (String) AbstractC11099hg.m20404a(new C2115b(12, c5374f, (String) AbstractC12035a.f45838d.apply(AbstractC7286a.m15613a())), null, false).f31666d;
            if (!AbstractC12036b.m21477d(str)) {
                c9470k.f38910L.accept(str);
            }
        }
        if (AbstractC12036b.m21477d(str)) {
            throw new C7886d(70000000, "There is no cdid.");
        }
        map.put("x-sc-cdid", str);
        String str2 = (String) AbstractC11099hg.m20404a(new C2115b(9, this, c7884b), null, true).f31666d;
        if (!AbstractC12036b.m21477d(str2)) {
            map.put("x-sc-pdid", str2);
        }
        String str3 = (String) AbstractC11099hg.m20404a(new C6099a(15, c5374f), null, false).f31666d;
        if (!AbstractC12036b.m21477d(str3)) {
            map.put("x-sc-ssdid", str3);
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public final void m18611c(C13113q c13113q) {
        AbstractC9469j.f38908a.f38914X.accept(c13113q.m22587A("version").mo3828t());
    }
}
