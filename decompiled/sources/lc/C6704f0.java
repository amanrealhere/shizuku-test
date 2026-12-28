package lc;

import p342oc.C7872t;
import p342oc.C7873u;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6704f0 extends AbstractC6715n {
    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6696b0 c6696b0 = c6703f.f29277e;
        C7873u c7873u = this.f29298b;
        if (c7873u.f32749b == null) {
            c7873u.f32749b = new C7872t(c7873u.f32748a.f34720a);
        }
        c6696b0.m14836o(c7873u.f32749b);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_TYPE_ID_ITEM;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 4;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        C7873u c7873u = this.f29298b;
        if (c7873u.f32749b == null) {
            c7873u.f32749b = new C7872t(c7873u.f32748a.f34720a);
        }
        C7872t c7872t = c7873u.f32749b;
        int iM14833l = c6703f.f29277e.m14833l(c7872t);
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, m14858f() + ' ' + c7872t.mo13896a());
            c8561b.m17659b(4, "  descriptor_idx: ".concat(AbstractC11828o6.m21130c(iM14833l)));
        }
        c8561b.m17666j(iM14833l);
    }
}
