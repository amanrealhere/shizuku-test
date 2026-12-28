package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.C10844u;
import p511vw.InterfaceC10845v;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: pw.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8323o extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35199b;

    /* JADX INFO: renamed from: c */
    public int f35200c;

    /* JADX INFO: renamed from: d */
    public List f35201d;

    public /* synthetic */ C8323o(int i11) {
        this.f35199b = i11;
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        switch (this.f35199b) {
            case 0:
                C8325p c8325pM17434f = m17434f();
                if (c8325pM17434f.mo17391b()) {
                    return c8325pM17434f;
                }
                throw new C0436e0();
            case 1:
                C8322n0 c8322n0M17435g = m17435g();
                if (c8322n0M17435g.mo17391b()) {
                    return c8322n0M17435g;
                }
                throw new C0436e0();
            case 2:
                C8307g1 c8307g1M17437k = m17437k();
                c8307g1M17437k.mo17391b();
                return c8307g1M17437k;
            default:
                C8324o0 c8324o0M17436i = m17436i();
                c8324o0M17436i.mo17391b();
                return c8324o0M17436i;
        }
    }

    public final Object clone() {
        switch (this.f35199b) {
            case 0:
                C8323o c8323o = new C8323o(0);
                c8323o.f35201d = Collections.EMPTY_LIST;
                c8323o.m17438m(m17434f());
                return c8323o;
            case 1:
                C8323o c8323o2 = new C8323o(1);
                c8323o2.f35201d = Collections.EMPTY_LIST;
                c8323o2.m17439n(m17435g());
                return c8323o2;
            case 2:
                C8323o c8323o3 = new C8323o(2);
                c8323o3.f35201d = Collections.EMPTY_LIST;
                c8323o3.m17441p(m17437k());
                return c8323o3;
            default:
                C8323o c8323o4 = new C8323o(3);
                c8323o4.f35201d = C10844u.f43169b;
                c8323o4.m17440o(m17436i());
                return c8323o4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0020  */
    /* JADX WARN: Code duplicated, block: B:30:0x003f  */
    /* JADX WARN: Code duplicated, block: B:44:0x005e  */
    /* JADX WARN: Code duplicated, block: B:58:0x007d  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        switch (this.f35199b) {
            case 0:
                C8325p c8325p = null;
                try {
                    try {
                        C8325p.f35209f.getClass();
                        m17438m(new C8325p(c10819e, c10823g));
                        return this;
                    } catch (Throwable th2) {
                        th = th2;
                        if (c8325p != null) {
                            m17438m(c8325p);
                        }
                        throw th;
                    }
                } catch (C10843t e2) {
                    C8325p c8325p2 = (C8325p) e2.f43168a;
                    try {
                        throw e2;
                    } catch (Throwable th3) {
                        th = th3;
                        c8325p = c8325p2;
                        if (c8325p != null) {
                            m17438m(c8325p);
                        }
                        throw th;
                    }
                }
            case 1:
                C8322n0 c8322n0 = null;
                try {
                    try {
                        C8322n0.f35194f.getClass();
                        m17439n(new C8322n0(c10819e, c10823g));
                        return this;
                    } catch (Throwable th4) {
                        th = th4;
                        if (c8322n0 != null) {
                            m17439n(c8322n0);
                        }
                        throw th;
                    }
                } catch (C10843t e11) {
                    C8322n0 c8322n1 = (C8322n0) e11.f43168a;
                    try {
                        throw e11;
                    } catch (Throwable th5) {
                        th = th5;
                        c8322n0 = c8322n1;
                        if (c8322n0 != null) {
                            m17439n(c8322n0);
                        }
                        throw th;
                    }
                }
            case 2:
                C8307g1 c8307g1 = null;
                try {
                    try {
                        C8307g1.f35023f.getClass();
                        m17441p(new C8307g1(c10819e, c10823g));
                        return this;
                    } catch (Throwable th6) {
                        th = th6;
                        if (c8307g1 != null) {
                            m17441p(c8307g1);
                        }
                        throw th;
                    }
                } catch (C10843t e12) {
                    C8307g1 c8307g2 = (C8307g1) e12.f43168a;
                    try {
                        throw e12;
                    } catch (Throwable th7) {
                        th = th7;
                        c8307g1 = c8307g2;
                        if (c8307g1 != null) {
                            m17441p(c8307g1);
                        }
                        throw th;
                    }
                }
            default:
                C8324o0 c8324o0 = null;
                try {
                    try {
                        C8324o0.f35203f.getClass();
                        m17440o(new C8324o0(c10819e));
                        return this;
                    } catch (C10843t e13) {
                        C8324o0 c8324o1 = (C8324o0) e13.f43168a;
                        try {
                            throw e13;
                        } catch (Throwable th8) {
                            th = th8;
                            c8324o0 = c8324o1;
                            if (c8324o0 != null) {
                                m17440o(c8324o0);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    if (c8324o0 != null) {
                        m17440o(c8324o0);
                    }
                    throw th;
                }
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        switch (this.f35199b) {
            case 0:
                m17438m((C8325p) abstractC10839p);
                break;
            case 1:
                m17439n((C8322n0) abstractC10839p);
                break;
            case 2:
                m17441p((C8307g1) abstractC10839p);
                break;
            default:
                m17440o((C8324o0) abstractC10839p);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C8325p m17434f() {
        C8325p c8325p = new C8325p(this);
        if ((this.f35200c & 1) == 1) {
            this.f35201d = Collections.unmodifiableList(this.f35201d);
            this.f35200c &= -2;
        }
        c8325p.f35211b = this.f35201d;
        return c8325p;
    }

    /* JADX INFO: renamed from: g */
    public C8322n0 m17435g() {
        C8322n0 c8322n0 = new C8322n0(this);
        if ((this.f35200c & 1) == 1) {
            this.f35201d = Collections.unmodifiableList(this.f35201d);
            this.f35200c &= -2;
        }
        c8322n0.f35196b = this.f35201d;
        return c8322n0;
    }

    /* JADX INFO: renamed from: i */
    public C8324o0 m17436i() {
        C8324o0 c8324o0 = new C8324o0(this);
        if ((this.f35200c & 1) == 1) {
            this.f35201d = ((InterfaceC10845v) this.f35201d).mo20193d();
            this.f35200c &= -2;
        }
        c8324o0.f35205b = (InterfaceC10845v) this.f35201d;
        return c8324o0;
    }

    /* JADX INFO: renamed from: k */
    public C8307g1 m17437k() {
        C8307g1 c8307g1 = new C8307g1(this);
        if ((this.f35200c & 1) == 1) {
            this.f35201d = Collections.unmodifiableList(this.f35201d);
            this.f35200c &= -2;
        }
        c8307g1.f35025b = this.f35201d;
        return c8307g1;
    }

    /* JADX INFO: renamed from: m */
    public void m17438m(C8325p c8325p) {
        if (c8325p == C8325p.f35208e) {
            return;
        }
        if (!c8325p.f35211b.isEmpty()) {
            if (this.f35201d.isEmpty()) {
                this.f35201d = c8325p.f35211b;
                this.f35200c &= -2;
            } else {
                if ((this.f35200c & 1) != 1) {
                    this.f35201d = new ArrayList(this.f35201d);
                    this.f35200c |= 1;
                }
                this.f35201d.addAll(c8325p.f35211b);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8325p.f35210a);
    }

    /* JADX INFO: renamed from: n */
    public void m17439n(C8322n0 c8322n0) {
        if (c8322n0 == C8322n0.f35193e) {
            return;
        }
        if (!c8322n0.f35196b.isEmpty()) {
            if (this.f35201d.isEmpty()) {
                this.f35201d = c8322n0.f35196b;
                this.f35200c &= -2;
            } else {
                if ((this.f35200c & 1) != 1) {
                    this.f35201d = new ArrayList(this.f35201d);
                    this.f35200c |= 1;
                }
                this.f35201d.addAll(c8322n0.f35196b);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8322n0.f35195a);
    }

    /* JADX INFO: renamed from: o */
    public void m17440o(C8324o0 c8324o0) {
        if (c8324o0 == C8324o0.f35202e) {
            return;
        }
        if (!c8324o0.f35205b.isEmpty()) {
            if (((InterfaceC10845v) this.f35201d).isEmpty()) {
                this.f35201d = c8324o0.f35205b;
                this.f35200c &= -2;
            } else {
                if ((this.f35200c & 1) != 1) {
                    this.f35201d = new C10844u((InterfaceC10845v) this.f35201d);
                    this.f35200c |= 1;
                }
                ((InterfaceC10845v) this.f35201d).addAll(c8324o0.f35205b);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8324o0.f35204a);
    }

    /* JADX INFO: renamed from: p */
    public void m17441p(C8307g1 c8307g1) {
        if (c8307g1 == C8307g1.f35022e) {
            return;
        }
        if (!c8307g1.f35025b.isEmpty()) {
            if (this.f35201d.isEmpty()) {
                this.f35201d = c8307g1.f35025b;
                this.f35200c &= -2;
            } else {
                if ((this.f35200c & 1) != 1) {
                    this.f35201d = new ArrayList(this.f35201d);
                    this.f35200c |= 1;
                }
                this.f35201d.addAll(c8307g1.f35025b);
            }
        }
        this.f43155a = this.f43155a.m20157f(c8307g1.f35024a);
    }
}
