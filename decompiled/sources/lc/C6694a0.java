package lc;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p342oc.C7872t;
import p373pc.C8216a;
import p373pc.C8217b;
import p373pc.C8218c;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: lc.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6694a0 extends AbstractC6716o {

    /* JADX INFO: renamed from: b */
    public final C8216a f29237b;

    /* JADX INFO: renamed from: c */
    public final C7872t f29238c;

    /* JADX INFO: renamed from: d */
    public C6706g0 f29239d;

    public C6694a0(C8216a c8216a) {
        if (c8216a == null) {
            throw new NullPointerException("prototype == null");
        }
        C8217b c8217b = c8216a.f34648c;
        Object[] objArr = c8217b.f36185b;
        this.f29237b = c8216a;
        int length = objArr.length;
        StringBuilder sb2 = new StringBuilder(length + 1);
        char cCharAt = c8216a.f34647b.f34720a.charAt(0);
        sb2.append(cCharAt == '[' ? 'L' : cCharAt);
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt2 = ((C8218c) c8217b.m17672d(i11)).f34720a.charAt(0);
            if (cCharAt2 == '[') {
                cCharAt2 = 'L';
            }
            sb2.append(cCharAt2);
        }
        this.f29238c = new C7872t(sb2.toString());
        this.f29239d = objArr.length == 0 ? null : new C6706g0(c8217b);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        C6696b0 c6696b0 = c6703f.f29277e;
        C6696b0 c6696b1 = c6703f.f29278f;
        C6726y c6726y = c6703f.f29274b;
        c6696b1.m14838q(this.f29237b.f34647b);
        c6696b0.m14836o(this.f29238c);
        C6706g0 c6706g0 = this.f29239d;
        if (c6706g0 != null) {
            this.f29239d = (C6706g0) c6726y.m14866l(c6706g0);
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_PROTO_ID_ITEM;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: c */
    public final int mo14823c() {
        return 12;
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: d */
    public final void mo14824d(C6703f c6703f, C8561b c8561b) {
        C6696b0 c6696b0 = c6703f.f29277e;
        C7872t c7872t = this.f29238c;
        int iM14833l = c6696b0.m14833l(c7872t);
        C6696b0 c6696b1 = c6703f.f29278f;
        C8216a c8216a = this.f29237b;
        C8218c c8218c = c8216a.f34647b;
        C8218c c8218c2 = c8216a.f34647b;
        int iM14835n = c6696b1.m14835n(c8218c);
        C6706g0 c6706g0 = this.f29239d;
        int iM14868f = c6706g0 == null ? 0 : c6706g0.m14868f();
        if (c8561b.m17661d()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c8218c2.mo13896a());
            sb2.append(" proto(");
            C8217b c8217b = c8216a.f34648c;
            int length = c8217b.f36185b.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 != 0) {
                    sb2.append(ArcCommonLog.TAG_COMMA);
                }
                sb2.append(((C8218c) c8217b.m17672d(i11)).mo13896a());
            }
            sb2.append(")");
            c8561b.m17659b(0, m14858f() + ' ' + sb2.toString());
            c8561b.m17659b(4, "  shorty_idx:      " + AbstractC11828o6.m21130c(iM14833l) + " // " + c7872t.m16613f());
            c8561b.m17659b(4, "  return_type_idx: " + AbstractC11828o6.m21130c(iM14835n) + " // " + c8218c2.mo13896a());
            c8561b.m17659b(4, "  parameters_off:  ".concat(AbstractC11828o6.m21130c(iM14868f)));
        }
        c8561b.m17666j(iM14833l);
        c8561b.m17666j(iM14835n);
        c8561b.m17666j(iM14868f);
    }
}
