package com.google.protobuf;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.m4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1902m4 {

    /* JADX INFO: renamed from: a */
    public AbstractC1902m4 f7817a;

    /* JADX INFO: renamed from: b */
    public volatile C1875k1 f7818b;

    /* JADX INFO: renamed from: b */
    public final C1875k1 m4305b() {
        if (this.f7818b == null && (mo3898c().m4262l() == EnumC1814f0.EDITION_PROTO2 || mo3898c().m4262l() == EnumC1814f0.EDITION_PROTO3)) {
            mo3898c().m4264o();
        }
        return this.f7818b;
    }

    /* JADX INFO: renamed from: c */
    public abstract C1890l4 mo3898c();

    /* JADX INFO: renamed from: d */
    public abstract String mo3899d();

    /* JADX INFO: renamed from: e */
    public abstract String mo3900e();

    /* JADX INFO: renamed from: f */
    public boolean mo4197f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public C1875k1 mo4198g() {
        return C1875k1.f7694X;
    }

    /* JADX INFO: renamed from: h */
    public final void m4306h(C1875k1 c1875k1) {
        C1791d1 c1791d1M4183U;
        if (this.f7817a != null && c1875k1.equals(C1875k1.f7694X) && !mo4197f()) {
            this.f7818b = this.f7817a.f7818b;
            mo4199j();
            return;
        }
        boolean z9 = false;
        boolean z11 = false;
        for (C1878k4 c1878k4 : c1875k1.f8317c.m4342g().keySet()) {
            int i11 = c1878k4.f7734d.f8154e;
            C1868j6 c1868j6 = AbstractC1833g7.f7594a;
            if (i11 == c1868j6.m4164b().f7734d.f8154e && c1878k4 != c1868j6.m4164b()) {
                z11 = true;
            }
        }
        if (!c1875k1.f7740b.f7467a.isEmpty()) {
            if (c1875k1.f7740b.f7467a.containsKey(Integer.valueOf(AbstractC1833g7.f7594a.m4164b().f7734d.f8154e))) {
                z9 = true;
            }
        }
        if (z11 || z9) {
            C1758a5 c1758a5 = new C1758a5();
            c1758a5.m3910b(AbstractC1833g7.f7594a);
            try {
                c1875k1 = (C1875k1) C1875k1.f7695Y.mo3895a(c1875k1.mo3949i(), c1758a5);
            } catch (C1760a7 e2) {
                C1794d4 c1794d4 = new C1794d4(this, "Failed to parse features with Java feature extension registry.");
                c1794d4.initCause(e2);
                throw c1794d4;
            }
        }
        AbstractC1902m4 abstractC1902m4 = this.f7817a;
        if (abstractC1902m4 == null) {
            EnumC1814f0 enumC1814f0M4262l = mo3898c().m4262l();
            Logger logger = AbstractC1950q4.f7989a;
            C1947q1 c1947q1 = C1947q1.f7971H;
            C1757a4 c1757a4 = AbstractC2045y3.f8280a;
            C1868j6 c1868j7 = AbstractC1833g7.f7594a;
            if (AbstractC1950q4.f7997i == null) {
                synchronized (AbstractC1950q4.class) {
                    if (AbstractC1950q4.f7997i == null) {
                        try {
                            C1758a5 c1758a6 = new C1758a5();
                            c1758a6.m3910b(AbstractC1833g7.f7594a);
                            AbstractC1950q4.f7997i = (C1947q1) C1947q1.f7972L.m4024g("\n\u001d\u0018\u0084\u0007\"\u0003Ê>\u0000*\u0013\b\u0001\u0010\u0002\u0018\u0002 \u0003(\u00010\u0002Ê>\u0004\b\u0001\u0010\u0001\n\u001d\u0018ç\u0007\"\u0003Ê>\u0000*\u0013\b\u0002\u0010\u0001\u0018\u0001 \u0002(\u00010\u0001Ê>\u0004\b\u0000\u0010\u0001\n\u001d\u0018è\u0007\"\u0013\b\u0001\u0010\u0001\u0018\u0001 \u0002(\u00010\u0001Ê>\u0004\b\u0000\u0010\u0001*\u0003Ê>\u0000 æ\u0007(è\u0007".getBytes(AbstractC2048y6.f8319b), c1758a6);
                        } catch (Exception e11) {
                            throw new AssertionError(e11);
                        }
                    }
                }
            }
            C1947q1 c1947q2 = AbstractC1950q4.f7997i;
            int iMo3888a = enumC1814f0M4262l.mo3888a();
            EnumC1814f0 enumC1814f0M4026b = EnumC1814f0.m4026b(c1947q2.f7975e);
            if (enumC1814f0M4026b == null) {
                enumC1814f0M4026b = EnumC1814f0.EDITION_UNKNOWN;
            }
            if (iMo3888a < enumC1814f0M4026b.mo3888a()) {
                StringBuilder sb2 = new StringBuilder("Edition ");
                sb2.append(enumC1814f0M4262l);
                sb2.append(" is lower than the minimum supported edition ");
                EnumC1814f0 enumC1814f0M4026b2 = EnumC1814f0.m4026b(c1947q2.f7975e);
                if (enumC1814f0M4026b2 == null) {
                    enumC1814f0M4026b2 = EnumC1814f0.EDITION_UNKNOWN;
                }
                sb2.append(enumC1814f0M4026b2);
                sb2.append("!");
                throw new IllegalArgumentException(sb2.toString());
            }
            int iMo3888a2 = enumC1814f0M4262l.mo3888a();
            EnumC1814f0 enumC1814f0M4026b3 = EnumC1814f0.m4026b(c1947q2.f7976f);
            if (enumC1814f0M4026b3 == null) {
                enumC1814f0M4026b3 = EnumC1814f0.EDITION_UNKNOWN;
            }
            if (iMo3888a2 > enumC1814f0M4026b3.mo3888a()) {
                StringBuilder sb3 = new StringBuilder("Edition ");
                sb3.append(enumC1814f0M4262l);
                sb3.append(" is greater than the maximum supported edition ");
                EnumC1814f0 enumC1814f0M4026b4 = EnumC1814f0.m4026b(c1947q2.f7976f);
                if (enumC1814f0M4026b4 == null) {
                    enumC1814f0M4026b4 = EnumC1814f0.EDITION_UNKNOWN;
                }
                sb3.append(enumC1814f0M4026b4);
                sb3.append("!");
                throw new IllegalArgumentException(sb3.toString());
            }
            C1935p1 c1935p1 = null;
            for (C1935p1 c1935p2 : c1947q2.f7974d) {
                EnumC1814f0 enumC1814f0M4026b5 = EnumC1814f0.m4026b(c1935p2.f7918d);
                if (enumC1814f0M4026b5 == null) {
                    enumC1814f0M4026b5 = EnumC1814f0.EDITION_UNKNOWN;
                }
                if (enumC1814f0M4026b5.mo3888a() > enumC1814f0M4262l.mo3888a()) {
                    break;
                } else {
                    c1935p1 = c1935p2;
                }
            }
            if (c1935p1 == null) {
                throw new IllegalArgumentException("Edition " + enumC1814f0M4262l + " does not have a valid default FeatureSet!");
            }
            C1791d1 c1791d1M4183U2 = c1935p1.m4415N().mo3883d();
            c1791d1M4183U2.m3982l0(c1935p1.m4416O());
            c1791d1M4183U = c1791d1M4183U2.mo3874z().mo3883d();
        } else {
            c1791d1M4183U = abstractC1902m4.f7818b.mo3883d();
        }
        c1791d1M4183U.m3982l0(mo4198g());
        c1791d1M4183U.m3982l0(c1875k1);
        C1875k1 c1875k1M3980j0 = c1791d1M4183U.mo3874z();
        C1875k1 c1875k2 = (C1875k1) AbstractC1950q4.f7996h.putIfAbsent(Integer.valueOf(c1875k1M3980j0.hashCode()), c1875k1M3980j0);
        if (c1875k2 != null) {
            c1875k1M3980j0 = c1875k2;
        }
        this.f7818b = c1875k1M3980j0;
        mo4199j();
    }

    /* JADX INFO: renamed from: i */
    public abstract AbstractC1777c mo3901i();

    /* JADX INFO: renamed from: j */
    public void mo4199j() {
    }
}
