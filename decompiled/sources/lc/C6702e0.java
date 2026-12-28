package lc;

import p342oc.C7872t;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6702e0 extends AbstractC6716o implements Comparable {

    /* JADX INFO: renamed from: b */
    public final C7872t f29271b;

    /* JADX INFO: renamed from: c */
    public C6700d0 f29272c;

    public C6702e0(C7872t c7872t) {
        if (c7872t == null) {
            throw new NullPointerException("value == null");
        }
        this.f29271b = c7872t;
        this.f29272c = null;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        if (this.f29272c == null) {
            C6726y c6726y = c6703f.f29276d;
            C6700d0 c6700d0 = new C6700d0(this.f29271b);
            this.f29272c = c6700d0;
            c6726y.m14865k(c6700d0);
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_STRING_ID_ITEM;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 4;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f29271b.compareTo(((C6702e0) obj).f29271b);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        String str;
        int iM14868f = this.f29272c.m14868f();
        if (c8561b.m17661d()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m14858f());
            sb2.append(' ');
            String strMo13896a = this.f29271b.mo13896a();
            if (strMo13896a.length() <= 98) {
                str = "";
            } else {
                strMo13896a = strMo13896a.substring(0, 95);
                str = "...";
            }
            sb2.append("\"" + strMo13896a + str + '\"');
            c8561b.m17659b(0, sb2.toString());
            c8561b.m17659b(4, "  string_data_off: ".concat(AbstractC11828o6.m21130c(iM14868f)));
        }
        c8561b.m17666j(iM14868f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6702e0) {
            return this.f29271b.equals(((C6702e0) obj).f29271b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29271b.f32744a.hashCode();
    }
}
