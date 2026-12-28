package p267ks;

import ht.C5470a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import ms.C7306c;
import p021ay.AbstractC0878d0;
import p021ay.C0921r1;
import p077ct.C3540a;
import p077ct.C3548i;
import p355os.C7973b0;
import p355os.C7983g0;
import p355os.C7990n;
import p355os.C7991o;
import p355os.C7997u;
import p355os.InterfaceC7996t;
import p474u9.AbstractC10225p5;
import p474u9.AbstractC10295w5;
import p545x9.AbstractC11690d0;
import rs.AbstractC9154f;

/* JADX INFO: renamed from: ks.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6431d implements InterfaceC7996t {

    /* JADX INFO: renamed from: a */
    public final C7973b0 f28186a = new C7973b0();

    /* JADX INFO: renamed from: b */
    public C7997u f28187b = C7997u.f33902b;

    /* JADX INFO: renamed from: c */
    public final C7990n f28188c = new C7990n(0);

    /* JADX INFO: renamed from: d */
    public Object f28189d = C7306c.f30887a;

    /* JADX INFO: renamed from: e */
    public C0921r1 f28190e = AbstractC0878d0.m2363e();

    /* JADX INFO: renamed from: f */
    public final C3548i f28191f = new C3548i();

    @Override // p355os.InterfaceC7996t
    /* JADX INFO: renamed from: a */
    public final C7990n mo12331a() {
        return this.f28188c;
    }

    /* JADX INFO: renamed from: b */
    public final C6432e m14316b() {
        C7983g0 c7983g0M17046b = this.f28186a.m17046b();
        C7997u c7997u = this.f28187b;
        C7991o c7991o = new C7991o((Map) this.f28188c.f4851b);
        Object obj = this.f28189d;
        AbstractC9154f abstractC9154f = obj instanceof AbstractC9154f ? (AbstractC9154f) obj : null;
        if (abstractC9154f != null) {
            return new C6432e(c7983g0M17046b, c7997u, c7991o, abstractC9154f, this.f28190e, this.f28191f);
        }
        throw new IllegalStateException(("No request transformation found: " + this.f28189d).toString());
    }

    /* JADX INFO: renamed from: c */
    public final void m14317c(C5470a c5470a) {
        C3548i c3548i = this.f28191f;
        if (c5470a != null) {
            c3548i.m10778f(AbstractC6435h.f28218a, c5470a);
            return;
        }
        C3540a key = AbstractC6435h.f28218a;
        c3548i.getClass();
        AbstractC6405j.m14278f(key, "key");
        c3548i.m10776d().remove(key);
    }

    /* JADX INFO: renamed from: d */
    public final void m14318d(C6431d builder) {
        AbstractC6405j.m14278f(builder, "builder");
        this.f28190e = builder.f28190e;
        this.f28187b = builder.f28187b;
        this.f28189d = builder.f28189d;
        C3548i c3548i = builder.f28191f;
        m14317c((C5470a) c3548i.m10777e(AbstractC6435h.f28218a));
        C7973b0 c7973b0 = builder.f28186a;
        C7973b0 c7973b1 = this.f28186a;
        AbstractC11690d0.m20972d(c7973b1, c7973b0);
        List list = c7973b1.f33856h;
        AbstractC6405j.m14278f(list, "<set-?>");
        c7973b1.f33856h = list;
        AbstractC10295w5.m19554a(this.f28188c, builder.f28188c);
        AbstractC10225p5.m19488a(this.f28191f, c3548i);
    }
}
