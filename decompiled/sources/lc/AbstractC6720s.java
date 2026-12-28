package lc;

import p342oc.AbstractC7868p;
import p342oc.C7870r;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6720s extends AbstractC6715n {

    /* JADX INFO: renamed from: c */
    public final AbstractC7868p f29304c;

    public AbstractC6720s(AbstractC7868p abstractC7868p) {
        super(abstractC7868p.f32737a);
        this.f29304c = abstractC7868p;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 8;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        C6696b0 c6696b0 = c6703f.f29278f;
        C6696b0 c6696b1 = c6703f.f29277e;
        AbstractC7868p abstractC7868p = this.f29304c;
        C7870r c7870r = abstractC7868p.f32738b;
        int iM14834m = c6696b0.m14834m(this.f29298b);
        int iM14833l = c6696b1.m14833l(c7870r.f32741a);
        int iMo14853h = mo14853h(c6703f);
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, m14858f() + ' ' + abstractC7868p.mo13896a());
            c8561b.m17659b(2, "  class_idx: ".concat(AbstractC11828o6.m21129b(iM14834m)));
            c8561b.m17659b(2, String.format("  %-10s %s", mo14854i().concat(":"), AbstractC11828o6.m21129b(iMo14853h)));
            c8561b.m17659b(4, "  name_idx:  ".concat(AbstractC11828o6.m21130c(iM14833l)));
        }
        c8561b.m17667k(iM14834m);
        c8561b.m17667k(iMo14853h);
        c8561b.m17666j(iM14833l);
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo14853h(C6703f c6703f);

    /* JADX INFO: renamed from: i */
    public abstract String mo14854i();
}
