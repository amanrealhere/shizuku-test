package p192hc;

import java.security.cert.CertSelector;
import java.security.cert.PKIXParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import nc.AbstractC7526f;
import nc.AbstractC7535o;
import nc.C7528h;
import nc.C7529i;
import nc.C7531k;
import nc.C7532l;
import nc.C7534n;
import nc.C7536p;
import nc.C7537q;
import p342oc.C7862j;
import p373pc.C8216a;
import p373pc.C8217b;
import p373pc.C8218c;
import p522w9.AbstractC11235p1;
import y10.C12240m;
import y10.C12242o;

/* JADX INFO: renamed from: hc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C5395b {

    /* JADX INFO: renamed from: a */
    public final ArrayList f25013a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f25014b;

    /* JADX INFO: renamed from: c */
    public boolean f25015c;

    /* JADX INFO: renamed from: d */
    public final Object f25016d;

    /* JADX INFO: renamed from: e */
    public final Object f25017e;

    /* JADX INFO: renamed from: f */
    public final Object f25018f;

    /* JADX INFO: renamed from: g */
    public Object f25019g;

    /* JADX INFO: renamed from: h */
    public final Object f25020h;

    /* JADX INFO: renamed from: i */
    public final Object f25021i;

    /* JADX INFO: renamed from: j */
    public Object f25022j;

    public C5395b(PKIXParameters pKIXParameters) {
        this.f25013a = new ArrayList();
        this.f25020h = new HashMap();
        this.f25014b = new ArrayList();
        this.f25021i = new HashMap();
        this.f25016d = (PKIXParameters) pKIXParameters.clone();
        CertSelector targetCertConstraints = pKIXParameters.getTargetCertConstraints();
        if (targetCertConstraints != null) {
            this.f25019g = new C12240m((CertSelector) targetCertConstraints.clone());
        }
        Date date = pKIXParameters.getDate();
        this.f25017e = date;
        this.f25018f = date == null ? new Date() : date;
        this.f25015c = pKIXParameters.isRevocationEnabled();
        this.f25022j = pKIXParameters.getTrustAnchors();
    }

    /* JADX INFO: renamed from: d */
    public static void m12915d(C5408o c5408o, C5410q c5410q) {
        if (c5408o.f25053b.equals(c5410q)) {
            return;
        }
        throw new IllegalArgumentException("requested " + c5410q + " but was " + c5408o.f25053b);
    }

    /* JADX INFO: renamed from: a */
    public void m12916a(AbstractC7526f abstractC7526f, C5407n c5407n) {
        C5407n c5407n2 = (C5407n) this.f25019g;
        if (c5407n2 == null || !c5407n2.f25047c) {
            throw new IllegalStateException("no current label");
        }
        c5407n2.f25045a.add(abstractC7526f);
        int i11 = abstractC7526f.f31427a.f31444e;
        if (i11 == 1) {
            if (c5407n == null) {
                return;
            }
            throw new IllegalArgumentException("unexpected branch: " + c5407n);
        }
        if (i11 == 2) {
            if (c5407n == null) {
                this.f25019g = null;
                return;
            } else {
                throw new IllegalArgumentException("unexpected branch: " + c5407n);
            }
        }
        if (i11 == 3) {
            if (c5407n == null) {
                throw new IllegalArgumentException("branch == null");
            }
            ((C5407n) this.f25019g).f25049e = c5407n;
            this.f25019g = null;
            return;
        }
        if (i11 == 4) {
            if (c5407n == null) {
                throw new IllegalArgumentException("branch == null");
            }
            List list = Collections.EMPTY_LIST;
            C5407n c5407n3 = new C5407n();
            m12917b(c5407n3);
            C5407n c5407n4 = (C5407n) this.f25019g;
            c5407n4.f25049e = c5407n3;
            c5407n4.f25050f = c5407n;
            c5407n4.f25048d = list;
            this.f25019g = c5407n3;
            c5407n3.f25047c = true;
            return;
        }
        if (i11 != 6) {
            throw new IllegalArgumentException();
        }
        if (c5407n != null) {
            throw new IllegalArgumentException("unexpected branch: " + c5407n);
        }
        ArrayList arrayList = new ArrayList((ArrayList) this.f25018f);
        C5407n c5407n5 = new C5407n();
        m12917b(c5407n5);
        C5407n c5407n6 = (C5407n) this.f25019g;
        c5407n6.f25049e = c5407n5;
        c5407n6.f25050f = null;
        c5407n6.f25048d = arrayList;
        this.f25019g = c5407n5;
        c5407n5.f25047c = true;
    }

    /* JADX INFO: renamed from: b */
    public void m12917b(C5407n c5407n) {
        C5395b c5395b = c5407n.f25046b;
        if (c5395b == this) {
            return;
        }
        if (c5395b != null) {
            throw new IllegalArgumentException("Cannot adopt label; it belongs to another Code");
        }
        c5407n.f25046b = this;
        this.f25013a.add(c5407n);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bb  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r7 == 7) goto L27;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m12918c(C5408o c5408o, C5408o c5408o2) {
        int iM17323d;
        int iM17323d2;
        C7534n c7534n;
        C8218c c8218c = c5408o2.f25053b.f25073b;
        int i11 = c8218c.f34721b;
        Object obj = this.f25021i;
        if (i11 == 9) {
            m12916a(new C7537q(AbstractC7535o.f31482L1, (C7536p) obj, C7532l.m16061h(c5408o2.m12929a()), (C8217b) this.f25022j, c5408o.f25053b.f25074c), null);
            m12924j(c5408o, true);
            return;
        }
        C8218c c8218c2 = c5408o.f25053b.f25073b;
        if (i11 != 6) {
            C7534n c7534n2 = AbstractC7535o.f31525a;
            iM17323d = c8218c2.m17323d();
            iM17323d2 = c8218c.m17323d();
            if (iM17323d2 != 4) {
                if (iM17323d2 != 5) {
                    if (iM17323d2 != 6) {
                        if (iM17323d != 4) {
                            c7534n = AbstractC7535o.f31508U0;
                        } else if (iM17323d != 5) {
                            c7534n = AbstractC7535o.f31499R0;
                        } else if (iM17323d != 7) {
                            c7534n = AbstractC7535o.f31490O0;
                        }
                    }
                    if (iM17323d != 4) {
                        c7534n = AbstractC7535o.f31511V0;
                    } else if (iM17323d != 5) {
                        c7534n = AbstractC7535o.f31502S0;
                    } else if (iM17323d != 6) {
                        c7534n = AbstractC7535o.f31481L0;
                    }
                }
                if (iM17323d != 4) {
                    c7534n = AbstractC7535o.f31514W0;
                } else if (iM17323d != 6) {
                    c7534n = AbstractC7535o.f31484M0;
                } else if (iM17323d != 7) {
                    c7534n = AbstractC7535o.f31493P0;
                }
            }
            if (iM17323d != 5) {
                c7534n = AbstractC7535o.f31505T0;
            } else {
                if (iM17323d != 6) {
                    if (iM17323d == 7) {
                        c7534n = AbstractC7535o.f31496Q0;
                    }
                    throw new IllegalArgumentException("bad types: " + C8217b.m17318h(c8218c2, c8218c));
                }
                c7534n = AbstractC7535o.f31487N0;
            }
        } else {
            int i12 = c8218c2.f34721b;
            if (i12 == 2) {
                c7534n = AbstractC7535o.f31517X0;
            } else if (i12 == 3) {
                c7534n = AbstractC7535o.f31520Y0;
            } else if (i12 != 8) {
                C7534n c7534n3 = AbstractC7535o.f31525a;
                iM17323d = c8218c2.m17323d();
                iM17323d2 = c8218c.m17323d();
                if (iM17323d2 != 4) {
                    if (iM17323d2 != 5) {
                        if (iM17323d2 != 6) {
                            if (iM17323d != 4) {
                                c7534n = AbstractC7535o.f31508U0;
                            } else if (iM17323d != 5) {
                                c7534n = AbstractC7535o.f31499R0;
                            } else if (iM17323d != 7) {
                                c7534n = AbstractC7535o.f31490O0;
                            }
                        }
                        if (iM17323d != 4) {
                            c7534n = AbstractC7535o.f31511V0;
                        } else if (iM17323d != 5) {
                            c7534n = AbstractC7535o.f31502S0;
                        } else if (iM17323d != 6) {
                            c7534n = AbstractC7535o.f31481L0;
                        }
                    }
                    if (iM17323d != 4) {
                        c7534n = AbstractC7535o.f31514W0;
                    } else if (iM17323d != 6) {
                        c7534n = AbstractC7535o.f31484M0;
                    } else if (iM17323d != 7) {
                        c7534n = AbstractC7535o.f31493P0;
                    }
                }
                if (iM17323d != 5) {
                    c7534n = AbstractC7535o.f31505T0;
                } else {
                    if (iM17323d != 6) {
                        if (iM17323d == 7) {
                            c7534n = AbstractC7535o.f31496Q0;
                        }
                        throw new IllegalArgumentException("bad types: " + C8217b.m17318h(c8218c2, c8218c));
                    }
                    c7534n = AbstractC7535o.f31487N0;
                }
            } else {
                c7534n = AbstractC7535o.f31523Z0;
            }
        }
        m12916a(new C7529i(c7534n, (C7536p) obj, c5408o.m12929a(), C7532l.m16061h(c5408o2.m12929a())), null);
    }

    /* JADX INFO: renamed from: e */
    public C5408o m12919e(int i11, C5410q c5410q) {
        if (((C5408o) this.f25020h) != null) {
            i11++;
        }
        C5408o c5408o = (C5408o) this.f25014b.get(i11);
        m12915d(c5408o, c5410q);
        return c5408o;
    }

    /* JADX INFO: renamed from: f */
    public void m12920f() {
        C7534n c7534n;
        if (this.f25015c) {
            throw new AssertionError();
        }
        this.f25015c = true;
        int iM17324e = 0;
        for (C5408o c5408o : (ArrayList) this.f25017e) {
            c5408o.f25054c = iM17324e;
            C5410q c5410q = c5408o.f25053b;
            c5408o.f25055d = C7531k.m16056d(iM17324e, c5410q.f25073b);
            iM17324e += c5410q.f25073b.m17324e();
        }
        ArrayList arrayList = new ArrayList();
        int iM17324e2 = iM17324e;
        for (C5408o c5408o2 : this.f25014b) {
            C7862j c7862jM16608i = C7862j.m16608i(iM17324e2 - iM17324e);
            c5408o2.f25054c = iM17324e2;
            C5410q c5410q2 = c5408o2.f25053b;
            c5408o2.f25055d = C7531k.m16056d(iM17324e2, c5410q2.f25073b);
            iM17324e2 += c5410q2.f25073b.m17324e();
            C8218c c8218c = c5410q2.f25073b;
            C7534n c7534n2 = AbstractC7535o.f31525a;
            int iM17323d = c8218c.m17323d();
            if (iM17323d == 4) {
                c7534n = AbstractC7535o.f31561j;
            } else if (iM17323d == 5) {
                c7534n = AbstractC7535o.f31557i;
            } else if (iM17323d == 6) {
                c7534n = AbstractC7535o.f31549g;
            } else if (iM17323d == 7) {
                c7534n = AbstractC7535o.f31553h;
            } else {
                if (iM17323d != 9) {
                    AbstractC7535o.m16069b(c8218c);
                    throw null;
                }
                c7534n = AbstractC7535o.f31565k;
            }
            arrayList.add(new C7528h(c7534n, (C7536p) this.f25021i, c5408o2.m12929a(), C7532l.f31437c, c7862jM16608i));
        }
        ((C5407n) this.f25013a.get(0)).f25045a.addAll(0, arrayList);
    }

    /* JADX INFO: renamed from: g */
    public void m12921g(C7534n c7534n, C5409p c5409p, C5408o c5408o, C5408o c5408o2, C5408o... c5408oArr) {
        C7536p c7536p = (C7536p) this.f25021i;
        int i11 = c5408o2 != null ? 1 : 0;
        C7532l c7532l = new C7532l(c5408oArr.length + i11);
        if (c5408o2 != null) {
            c7532l.m17673e(0, c5408o2.m12929a());
        }
        for (int i12 = 0; i12 < c5408oArr.length; i12++) {
            c7532l.m17673e(i12 + i11, c5408oArr[i12].m12929a());
        }
        m12916a(new C7537q(c7534n, c7536p, c7532l, (C8217b) this.f25022j, c5409p.f25060e), null);
        if (c5408o != null) {
            m12924j(c5408o, false);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m12922h(C5409p c5409p, C5408o c5408o, C5408o c5408o2, C5408o... c5408oArr) {
        C8216a c8216aM17313c = C8216a.m17313c(c5409p.m12930a(true));
        C7534n c7534n = AbstractC7535o.f31525a;
        m12921g(new C7534n(51, c8216aM17313c.m17316b(), C8217b.f34656M), c5409p, c5408o, c5408o2, c5408oArr);
    }

    /* JADX INFO: renamed from: i */
    public void m12923i(C5408o c5408o, Integer num) {
        C7534n c7534n;
        if (num == null) {
            c7534n = AbstractC7535o.f31586q;
        } else {
            C8218c c8218c = c5408o.f25053b.f25073b;
            C7534n c7534n2 = AbstractC7535o.f31525a;
            c8218c.getClass();
            if (c8218c == C8218c.f34700h2) {
                c7534n = AbstractC7535o.f31586q;
            } else {
                int iM17323d = c8218c.m17323d();
                if (iM17323d == 4) {
                    c7534n = AbstractC7535o.f31580o;
                } else if (iM17323d == 5) {
                    c7534n = AbstractC7535o.f31577n;
                } else if (iM17323d == 6) {
                    c7534n = AbstractC7535o.f31569l;
                } else if (iM17323d == 7) {
                    c7534n = AbstractC7535o.f31573m;
                } else {
                    if (iM17323d != 9) {
                        AbstractC7535o.m16069b(c8218c);
                        throw null;
                    }
                    c7534n = AbstractC7535o.f31583p;
                }
            }
        }
        C7534n c7534n3 = c7534n;
        int i11 = c7534n3.f31444e;
        Object obj = this.f25021i;
        if (i11 == 1) {
            m12916a(new C7528h(c7534n3, (C7536p) obj, c5408o.m12929a(), C7532l.f31437c, AbstractC11235p1.m20522a(num)), null);
        } else {
            m12916a(new C7537q(c7534n3, (C7536p) obj, C7532l.f31437c, (C8217b) this.f25022j, AbstractC11235p1.m20522a(num)), null);
            m12924j(c5408o, true);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m12924j(C5408o c5408o, boolean z9) {
        C7534n c7534n;
        if (z9) {
            C8218c c8218c = c5408o.f25053b.f25073b;
            C7534n c7534n2 = AbstractC7535o.f31525a;
            c8218c.getClass();
            c7534n = new C7534n(56, c8218c, C8217b.f34662c, null);
        } else {
            C8218c c8218c2 = c5408o.f25053b.f25073b;
            C7534n c7534n3 = AbstractC7535o.f31525a;
            c8218c2.getClass();
            c7534n = new C7534n(55, c8218c2, C8217b.f34662c, null);
        }
        m12916a(new C7529i(c7534n, (C7536p) this.f25021i, c5408o.m12929a(), C7532l.f31437c), null);
    }

    /* JADX INFO: renamed from: k */
    public C5408o m12925k(C5410q c5410q) {
        if (this.f25015c) {
            throw new IllegalStateException("Cannot allocate locals after adding instructions");
        }
        C5408o c5408o = new C5408o(this, c5410q);
        ((ArrayList) this.f25017e).add(c5408o);
        return c5408o;
    }

    /* JADX INFO: renamed from: l */
    public void m12926l(C5408o c5408o) {
        C7534n c7534n;
        C5410q c5410q = c5408o.f25053b;
        C5409p c5409p = (C5409p) this.f25016d;
        if (!c5410q.equals(c5409p.f25057b)) {
            throw new IllegalArgumentException("declared " + c5409p.f25057b + " but returned " + c5410q);
        }
        C8218c c8218c = c5410q.f25073b;
        C7534n c7534n2 = AbstractC7535o.f31525a;
        int iM17323d = c8218c.m17323d();
        if (iM17323d == 0) {
            c7534n = AbstractC7535o.f31527a1;
        } else if (iM17323d == 9) {
            c7534n = AbstractC7535o.f31547f1;
        } else if (iM17323d == 4) {
            c7534n = AbstractC7535o.f31543e1;
        } else if (iM17323d == 5) {
            c7534n = AbstractC7535o.f31539d1;
        } else if (iM17323d == 6) {
            c7534n = AbstractC7535o.f31531b1;
        } else {
            if (iM17323d != 7) {
                AbstractC7535o.m16069b(c8218c);
                throw null;
            }
            c7534n = AbstractC7535o.f31535c1;
        }
        m12916a(new C7529i(c7534n, (C7536p) this.f25021i, null, C7532l.m16061h(c5408o.m12929a())), null);
    }

    /* JADX INFO: renamed from: m */
    public void m12927m() {
        C5409p c5409p = (C5409p) this.f25016d;
        if (c5409p.f25057b.equals(C5410q.f25069l)) {
            m12916a(new C7529i(AbstractC7535o.f31527a1, (C7536p) this.f25021i, null, C7532l.f31437c), null);
            return;
        }
        throw new IllegalArgumentException("declared " + c5409p.f25057b + " but returned void");
    }

    public C5395b(C12242o c12242o) {
        this.f25013a = new ArrayList();
        this.f25020h = new HashMap();
        this.f25014b = new ArrayList();
        this.f25021i = new HashMap();
        this.f25016d = c12242o.f46436a;
        this.f25017e = c12242o.f46438c;
        this.f25018f = c12242o.f46439d;
        this.f25019g = c12242o.f46437b;
        this.f25013a = new ArrayList(c12242o.f46440e);
        this.f25020h = new HashMap(c12242o.f46441f);
        this.f25014b = new ArrayList(c12242o.f46442s);
        this.f25021i = new HashMap(c12242o.f46433H);
        this.f25015c = c12242o.f46434L;
        this.f25022j = c12242o.f46435M;
    }

    public C5395b(C5404k c5404k) {
        this.f25013a = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f25014b = arrayList;
        this.f25017e = new ArrayList();
        this.f25021i = C7536p.f31616a;
        new ArrayList();
        this.f25018f = new ArrayList();
        this.f25022j = C8217b.f34662c;
        C5409p c5409p = c5404k.f25031a;
        this.f25016d = c5409p;
        if ((c5404k.f25032b & 8) != 0) {
            this.f25020h = null;
        } else {
            C5408o c5408o = new C5408o(this, c5409p.f25056a);
            this.f25020h = c5408o;
            arrayList.add(c5408o);
        }
        C5410q[] c5410qArr = c5409p.f25059d.f25075a;
        for (C5410q c5410q : c5410qArr) {
            this.f25014b.add(new C5408o(this, c5410q));
        }
        C5407n c5407n = new C5407n();
        this.f25019g = c5407n;
        m12917b(c5407n);
        ((C5407n) this.f25019g).f25047c = true;
    }
}
