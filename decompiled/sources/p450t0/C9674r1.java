package p450t0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p031b8.C1080c;
import p042c2.C1474v;
import p600z.C12949p;
import p600z.C12955v;

/* JADX INFO: renamed from: t0.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9674r1 {

    /* JADX INFO: renamed from: a */
    public final C9668p1 f39954a;

    /* JADX INFO: renamed from: b */
    public int[] f39955b;

    /* JADX INFO: renamed from: c */
    public Object[] f39956c;

    /* JADX INFO: renamed from: d */
    public ArrayList f39957d;

    /* JADX INFO: renamed from: e */
    public HashMap f39958e;

    /* JADX INFO: renamed from: f */
    public C12949p f39959f;

    /* JADX INFO: renamed from: g */
    public int f39960g;

    /* JADX INFO: renamed from: h */
    public int f39961h;

    /* JADX INFO: renamed from: i */
    public int f39962i;

    /* JADX INFO: renamed from: j */
    public int f39963j;

    /* JADX INFO: renamed from: k */
    public int f39964k;

    /* JADX INFO: renamed from: l */
    public int f39965l;

    /* JADX INFO: renamed from: m */
    public int f39966m;

    /* JADX INFO: renamed from: n */
    public int f39967n;

    /* JADX INFO: renamed from: o */
    public int f39968o;

    /* JADX INFO: renamed from: p */
    public final C1474v f39969p;

    /* JADX INFO: renamed from: q */
    public final C1474v f39970q;

    /* JADX INFO: renamed from: r */
    public final C1474v f39971r;

    /* JADX INFO: renamed from: s */
    public C12949p f39972s;

    /* JADX INFO: renamed from: t */
    public int f39973t;

    /* JADX INFO: renamed from: u */
    public int f39974u;

    /* JADX INFO: renamed from: v */
    public int f39975v;

    /* JADX INFO: renamed from: w */
    public boolean f39976w;

    /* JADX INFO: renamed from: x */
    public C1080c f39977x;

    public C9674r1(C9668p1 c9668p1) {
        this.f39954a = c9668p1;
        int[] iArr = c9668p1.f39943a;
        this.f39955b = iArr;
        Object[] objArr = c9668p1.f39945c;
        this.f39956c = objArr;
        this.f39957d = c9668p1.f39940H;
        this.f39958e = c9668p1.f39941L;
        this.f39959f = c9668p1.f39942M;
        int i11 = c9668p1.f39944b;
        this.f39960g = i11;
        this.f39961h = (iArr.length / 5) - i11;
        int i12 = c9668p1.f39946d;
        this.f39964k = i12;
        this.f39965l = objArr.length - i12;
        this.f39966m = i11;
        this.f39969p = new C1474v(1, false);
        this.f39970q = new C1474v(1, false);
        this.f39971r = new C1474v(1, false);
        this.f39974u = i11;
        this.f39975v = -1;
    }

    /* JADX INFO: renamed from: h */
    public static int m18902h(int i11, int i12, int i13, int i14) {
        return i11 > i12 ? -(((i14 - i13) - i11) + 1) : i11;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m18903A() {
        C9625c c9625cM18911I;
        if (this.f39967n != 0) {
            C9629d.m18778s("Cannot remove group while inserting");
            throw null;
        }
        int i11 = this.f39973t;
        int i12 = this.f39962i;
        int iM18920f = m18920f(m18929p(i11), this.f39955b);
        int iM18929p = m18929p(this.f39973t);
        int iM18767h = C9629d.m18767h(iM18929p, this.f39955b) + this.f39973t;
        this.f39973t = iM18767h;
        this.f39962i = m18920f(m18929p(iM18767h), this.f39955b);
        int iM18772m = C9629d.m18770k(iM18929p, this.f39955b) ? 1 : C9629d.m18772m(iM18929p, this.f39955b);
        int i13 = this.f39975v;
        HashMap map = this.f39958e;
        if (map != null && (c9625cM18911I = m18911I(i13)) != null) {
        }
        C1080c c1080c = this.f39977x;
        if (c1080c != null) {
            ArrayList arrayList = c1080c.f4837a;
            while (!arrayList.isEmpty() && ((Number) AbstractC7332o.m15720H(arrayList)).intValue() >= i11) {
                c1080c.m2693g();
            }
        }
        boolean zM18904B = m18904B(i11, this.f39973t - i11);
        m18905C(iM18920f, this.f39962i - iM18920f, i11 - 1);
        this.f39973t = i11;
        this.f39962i = i12;
        this.f39968o -= iM18772m;
        return zM18904B;
    }

    /* JADX INFO: renamed from: B */
    public final boolean m18904B(int i11, int i12) {
        boolean z9 = false;
        if (i12 > 0) {
            ArrayList arrayList = this.f39957d;
            m18934u(i11);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f39958e;
                int i13 = i11 + i12;
                int iM18771l = C9629d.m18771l(this.f39957d, i13, m18926m() - this.f39961h);
                if (iM18771l >= this.f39957d.size()) {
                    iM18771l--;
                }
                int i14 = iM18771l + 1;
                int i15 = 0;
                while (iM18771l >= 0) {
                    C9625c c9625c = (C9625c) this.f39957d.get(iM18771l);
                    int iM18917c = m18917c(c9625c);
                    if (iM18917c < i11) {
                        break;
                    }
                    if (iM18917c < i13) {
                        c9625c.f39757a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i15 == 0) {
                            i15 = iM18771l + 1;
                        }
                        i14 = iM18771l;
                    }
                    iM18771l--;
                }
                z9 = i14 < i15;
                if (z9) {
                    this.f39957d.subList(i14, i15).clear();
                }
            }
            this.f39960g = i11;
            this.f39961h += i12;
            int i16 = this.f39966m;
            if (i16 > i11) {
                this.f39966m = Math.max(i11, i16 - i12);
            }
            int i17 = this.f39974u;
            if (i17 >= this.f39960g) {
                this.f39974u = i17 - i12;
            }
            int i18 = this.f39975v;
            if (i18 >= 0) {
                if (C9629d.m18765f(m18929p(i18), this.f39955b)) {
                    m18913K(i18);
                }
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: C */
    public final void m18905C(int i11, int i12, int i13) {
        if (i12 > 0) {
            int i14 = this.f39965l;
            int i15 = i11 + i12;
            m18935v(i15, i13);
            this.f39964k = i11;
            this.f39965l = i14 + i12;
            AbstractC7329l.m15700q(i11, i15, null, this.f39956c);
            int i16 = this.f39963j;
            if (i16 >= i11) {
                this.f39963j = i16 - i12;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m18906D() {
        int i11 = this.f39974u;
        this.f39973t = i11;
        this.f39962i = m18920f(m18929p(i11), this.f39955b);
    }

    /* JADX INFO: renamed from: E */
    public final int m18907E(int i11, int[] iArr) {
        if (i11 >= m18926m()) {
            return this.f39956c.length - this.f39965l;
        }
        int iM18775p = C9629d.m18775p(i11, iArr);
        return iM18775p < 0 ? (this.f39956c.length - this.f39965l) + iM18775p + 1 : iM18775p;
    }

    /* JADX INFO: renamed from: F */
    public final int m18908F(int i11, int i12) {
        int iM18907E = m18907E(m18929p(i11), this.f39955b);
        int i13 = iM18907E + i12;
        if (i13 >= iM18907E && i13 < m18920f(m18929p(i11 + 1), this.f39955b)) {
            return i13;
        }
        C9629d.m18778s("Write to an invalid slot index " + i12 + " for group " + i11);
        throw null;
    }

    /* JADX INFO: renamed from: G */
    public final void m18909G() {
        if (this.f39967n != 0) {
            C9629d.m18778s("Key must be supplied when inserting");
            throw null;
        }
        C9664o0 c9664o0 = C9654l.f39858a;
        m18910H(0, c9664o0, c9664o0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    public final void m18910H(int i11, Object obj, Object obj2, boolean z9) {
        int i12;
        HashMap map;
        C9625c c9625cM18911I;
        int i13 = this.f39975v;
        Object[] objArr = this.f39967n > 0;
        this.f39971r.m3307c(this.f39968o);
        C9664o0 c9664o0 = C9654l.f39858a;
        if (objArr == true) {
            int i14 = this.f39973t;
            int iM18920f = m18920f(m18929p(i14), this.f39955b);
            m18931r(1);
            this.f39962i = iM18920f;
            this.f39963j = iM18920f;
            int iM18929p = m18929p(i14);
            int i15 = obj != c9664o0 ? 1 : 0;
            int i16 = (z9 || obj2 == c9664o0) ? 0 : 1;
            int iM18902h = m18902h(iM18920f, this.f39964k, this.f39965l, this.f39956c.length);
            if (iM18902h >= 0 && this.f39966m < i14) {
                iM18902h = -(((this.f39956c.length - this.f39965l) - iM18902h) + 1);
            }
            int[] iArr = this.f39955b;
            int i17 = this.f39975v;
            int i18 = z9 ? 1073741824 : 0;
            int i19 = i15 != 0 ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : 0;
            int i21 = i16 != 0 ? 268435456 : 0;
            int i22 = iM18929p * 5;
            iArr[i22] = i11;
            iArr[i22 + 1] = i18 | i19 | i21;
            iArr[i22 + 2] = i17;
            iArr[i22 + 3] = 0;
            iArr[i22 + 4] = iM18902h;
            int i23 = (z9 ? 1 : 0) + i15 + i16;
            if (i23 > 0) {
                m18932s(i23, i14);
                Object[] objArr2 = this.f39956c;
                int i24 = this.f39962i;
                if (z9) {
                    objArr2[i24] = obj2;
                    i24++;
                }
                if (i15 != 0) {
                    objArr2[i24] = obj;
                    i24++;
                }
                if (i16 != 0) {
                    objArr2[i24] = obj2;
                    i24++;
                }
                this.f39962i = i24;
            }
            this.f39968o = 0;
            i12 = i14 + 1;
            this.f39975v = i14;
            this.f39973t = i12;
            if (i13 >= 0 && (map = this.f39958e) != null && (c9625cM18911I = m18911I(i13)) != null) {
            }
        } else {
            this.f39969p.m3307c(i13);
            this.f39970q.m3307c((m18926m() - this.f39961h) - this.f39974u);
            int i25 = this.f39973t;
            int iM18929p2 = m18929p(i25);
            if (!AbstractC6405j.m14274b(obj2, c9664o0)) {
                if (z9) {
                    m18914L(this.f39973t, obj2);
                } else {
                    m18912J(obj2);
                }
            }
            this.f39962i = m18907E(iM18929p2, this.f39955b);
            this.f39963j = m18920f(m18929p(this.f39973t + 1), this.f39955b);
            this.f39968o = C9629d.m18772m(iM18929p2, this.f39955b);
            this.f39975v = i25;
            this.f39973t = i25 + 1;
            i12 = i25 + this.f39955b[(iM18929p2 * 5) + 3];
        }
        this.f39974u = i12;
    }

    /* JADX INFO: renamed from: I */
    public final C9625c m18911I(int i11) {
        ArrayList arrayList;
        int iM18754L;
        if (i11 < 0 || i11 >= m18927n() || (iM18754L = C9629d.m18754L((arrayList = this.f39957d), i11, m18927n())) < 0) {
            return null;
        }
        return (C9625c) arrayList.get(iM18754L);
    }

    /* JADX INFO: renamed from: J */
    public final void m18912J(Object obj) {
        int iM18929p = m18929p(this.f39973t);
        if (!C9629d.m18768i(iM18929p, this.f39955b)) {
            C9629d.m18778s("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f39956c;
        int[] iArr = this.f39955b;
        int iM18920f = m18920f(iM18929p, iArr);
        int i11 = 1;
        switch (iArr[(iM18929p * 5) + 1] >> 29) {
            case 0:
                i11 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        objArr[m18921g(i11 + iM18920f)] = obj;
    }

    /* JADX INFO: renamed from: K */
    public final void m18913K(int i11) {
        if (i11 >= 0) {
            C1080c c1080c = this.f39977x;
            if (c1080c == null) {
                c1080c = new C1080c(1);
                this.f39977x = c1080c;
            }
            c1080c.m2687a(i11);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m18914L(int i11, Object obj) {
        int iM18929p = m18929p(i11);
        int[] iArr = this.f39955b;
        if (iM18929p < iArr.length && C9629d.m18770k(iM18929p, iArr)) {
            this.f39956c[m18921g(m18920f(iM18929p, this.f39955b))] = obj;
            return;
        }
        C9629d.m18778s("Updating the node of a group at " + i11 + " that was not created with as a node group");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final void m18915a(int i11) {
        boolean z9 = false;
        if (!(i11 >= 0)) {
            C9629d.m18778s("Cannot seek backwards");
            throw null;
        }
        if (!(this.f39967n <= 0)) {
            C9629d.m18757O("Cannot call seek() while inserting");
            throw null;
        }
        if (i11 == 0) {
            return;
        }
        int i12 = this.f39973t + i11;
        if (i12 >= this.f39975v && i12 <= this.f39974u) {
            z9 = true;
        }
        if (z9) {
            this.f39973t = i12;
            int iM18920f = m18920f(m18929p(i12), this.f39955b);
            this.f39962i = iM18920f;
            this.f39963j = iM18920f;
            return;
        }
        C9629d.m18778s("Cannot seek outside the current group (" + this.f39975v + '-' + this.f39974u + ')');
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final C9625c m18916b(int i11) {
        ArrayList arrayList = this.f39957d;
        int iM18754L = C9629d.m18754L(arrayList, i11, m18927n());
        if (iM18754L >= 0) {
            return (C9625c) arrayList.get(iM18754L);
        }
        if (i11 > this.f39960g) {
            i11 = -(m18927n() - i11);
        }
        C9625c c9625c = new C9625c(i11);
        arrayList.add(-(iM18754L + 1), c9625c);
        return c9625c;
    }

    /* JADX INFO: renamed from: c */
    public final int m18917c(C9625c c9625c) {
        int i11 = c9625c.f39757a;
        return i11 < 0 ? m18927n() + i11 : i11;
    }

    /* JADX INFO: renamed from: d */
    public final void m18918d() {
        int i11 = this.f39967n;
        this.f39967n = i11 + 1;
        if (i11 == 0) {
            this.f39970q.m3307c((m18926m() - this.f39961h) - this.f39974u);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m18919e(boolean z9) {
        this.f39976w = true;
        if (z9 && this.f39969p.f5948b == 0) {
            m18934u(m18927n());
            m18935v(this.f39956c.length - this.f39965l, this.f39960g);
            int i11 = this.f39964k;
            Arrays.fill(this.f39956c, i11, this.f39965l + i11, (Object) null);
            m18939z();
        }
        int[] iArr = this.f39955b;
        int i12 = this.f39960g;
        Object[] objArr = this.f39956c;
        int i13 = this.f39964k;
        ArrayList arrayList = this.f39957d;
        HashMap map = this.f39958e;
        C12949p c12949p = this.f39959f;
        C9668p1 c9668p1 = this.f39954a;
        if (!c9668p1.f39948f) {
            C9629d.m18756N("Unexpected writer close()");
            throw null;
        }
        c9668p1.f39948f = false;
        c9668p1.f39943a = iArr;
        c9668p1.f39944b = i12;
        c9668p1.f39945c = objArr;
        c9668p1.f39946d = i13;
        c9668p1.f39940H = arrayList;
        c9668p1.f39941L = map;
        c9668p1.f39942M = c12949p;
    }

    /* JADX INFO: renamed from: f */
    public final int m18920f(int i11, int[] iArr) {
        if (i11 >= m18926m()) {
            return this.f39956c.length - this.f39965l;
        }
        int iM18766g = C9629d.m18766g(i11, iArr);
        return iM18766g < 0 ? (this.f39956c.length - this.f39965l) + iM18766g + 1 : iM18766g;
    }

    /* JADX INFO: renamed from: g */
    public final int m18921g(int i11) {
        return i11 < this.f39964k ? i11 : i11 + this.f39965l;
    }

    /* JADX INFO: renamed from: i */
    public final void m18922i() {
        C12955v c12955v;
        boolean z9 = this.f39967n > 0;
        int i11 = this.f39973t;
        int i12 = this.f39974u;
        int i13 = this.f39975v;
        int iM18929p = m18929p(i13);
        int i14 = this.f39968o;
        int i15 = i11 - i13;
        boolean zM18770k = C9629d.m18770k(iM18929p, this.f39955b);
        C1474v c1474v = this.f39971r;
        if (z9) {
            C12949p c12949p = this.f39972s;
            if (c12949p != null && (c12955v = (C12955v) c12949p.m22453d(i13)) != null) {
                Object[] objArr = c12955v.f47913a;
                int i16 = c12955v.f47914b;
                for (int i17 = 0; i17 < i16; i17++) {
                    m18938y(objArr[i17]);
                }
            }
            C9629d.m18776q(iM18929p, i15, this.f39955b);
            C9629d.m18777r(iM18929p, i14, this.f39955b);
            int iM3306b = c1474v.m3306b();
            if (zM18770k) {
                i14 = 1;
            }
            this.f39968o = iM3306b + i14;
            int iM18937x = m18937x(i13, this.f39955b);
            this.f39975v = iM18937x;
            int iM18927n = iM18937x < 0 ? m18927n() : m18929p(iM18937x + 1);
            int iM18920f = iM18927n >= 0 ? m18920f(iM18927n, this.f39955b) : 0;
            this.f39962i = iM18920f;
            this.f39963j = iM18920f;
            return;
        }
        if (i11 != i12) {
            C9629d.m18778s("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f39955b;
        int i18 = iArr[(iM18929p * 5) + 3];
        int iM18772m = C9629d.m18772m(iM18929p, iArr);
        C9629d.m18776q(iM18929p, i15, this.f39955b);
        C9629d.m18777r(iM18929p, i14, this.f39955b);
        int iM3306b2 = this.f39969p.m3306b();
        this.f39974u = (m18926m() - this.f39961h) - this.f39970q.m3306b();
        this.f39975v = iM3306b2;
        int iM18937x2 = m18937x(i13, this.f39955b);
        int iM3306b3 = c1474v.m3306b();
        this.f39968o = iM3306b3;
        if (iM18937x2 == iM3306b2) {
            this.f39968o = iM3306b3 + (zM18770k ? 0 : i14 - iM18772m);
            return;
        }
        int i19 = i15 - i18;
        int i21 = zM18770k ? 0 : i14 - iM18772m;
        if (i19 != 0 || i21 != 0) {
            while (iM18937x2 != 0 && iM18937x2 != iM3306b2 && (i21 != 0 || i19 != 0)) {
                int iM18929p2 = m18929p(iM18937x2);
                if (i19 != 0) {
                    int[] iArr2 = this.f39955b;
                    C9629d.m18776q(iM18929p2, iArr2[(iM18929p2 * 5) + 3] + i19, iArr2);
                }
                if (i21 != 0) {
                    int[] iArr3 = this.f39955b;
                    C9629d.m18777r(iM18929p2, C9629d.m18772m(iM18929p2, iArr3) + i21, iArr3);
                }
                if (C9629d.m18770k(iM18929p2, this.f39955b)) {
                    i21 = 0;
                }
                iM18937x2 = m18937x(iM18937x2, this.f39955b);
            }
        }
        this.f39968o += i21;
    }

    /* JADX INFO: renamed from: j */
    public final void m18923j() {
        int i11 = this.f39967n;
        if (i11 <= 0) {
            C9629d.m18757O("Unbalanced begin/end insert");
            throw null;
        }
        int i12 = i11 - 1;
        this.f39967n = i12;
        if (i12 == 0) {
            if (this.f39971r.f5948b == this.f39969p.f5948b) {
                this.f39974u = (m18926m() - this.f39961h) - this.f39970q.m3306b();
            } else {
                C9629d.m18778s("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m18924k(int i11) {
        boolean z9 = false;
        if (!(this.f39967n <= 0)) {
            C9629d.m18778s("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i12 = this.f39975v;
        if (i12 != i11) {
            if (i11 >= i12 && i11 < this.f39974u) {
                z9 = true;
            }
            if (!z9) {
                C9629d.m18778s("Started group at " + i11 + " must be a subgroup of the group at " + i12);
                throw null;
            }
            int i13 = this.f39973t;
            int i14 = this.f39962i;
            int i15 = this.f39963j;
            this.f39973t = i11;
            m18909G();
            this.f39973t = i13;
            this.f39962i = i14;
            this.f39963j = i15;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m18925l(int i11, int i12, int i13) {
        if (i11 >= this.f39960g) {
            i11 = -((m18927n() - i11) + 2);
        }
        while (i13 < i12) {
            this.f39955b[(m18929p(i13) * 5) + 2] = i11;
            int i14 = this.f39955b[(m18929p(i13) * 5) + 3] + i13;
            m18925l(i13, i14, i13 + 1);
            i13 = i14;
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m18926m() {
        return this.f39955b.length / 5;
    }

    /* JADX INFO: renamed from: n */
    public final int m18927n() {
        return m18926m() - this.f39961h;
    }

    /* JADX INFO: renamed from: o */
    public final int m18928o() {
        return this.f39956c.length - this.f39965l;
    }

    /* JADX INFO: renamed from: p */
    public final int m18929p(int i11) {
        return i11 < this.f39960g ? i11 : i11 + this.f39961h;
    }

    /* JADX INFO: renamed from: q */
    public final int m18930q(int i11) {
        return C9629d.m18767h(m18929p(i11), this.f39955b);
    }

    /* JADX INFO: renamed from: r */
    public final void m18931r(int i11) {
        if (i11 > 0) {
            int i12 = this.f39973t;
            m18934u(i12);
            int i13 = this.f39960g;
            int i14 = this.f39961h;
            int[] iArr = this.f39955b;
            int length = iArr.length / 5;
            int i15 = length - i14;
            if (i14 < i11) {
                int iMax = Math.max(Math.max(length * 2, i15 + i11), 32);
                int[] iArr2 = new int[iMax * 5];
                int i16 = iMax - i15;
                AbstractC7329l.m15692i(0, 0, iArr, iArr2, i13 * 5);
                AbstractC7329l.m15692i((i13 + i16) * 5, (i14 + i13) * 5, iArr, iArr2, length * 5);
                this.f39955b = iArr2;
                i14 = i16;
            }
            int i17 = this.f39974u;
            if (i17 >= i13) {
                this.f39974u = i17 + i11;
            }
            int i18 = i13 + i11;
            this.f39960g = i18;
            this.f39961h = i14 - i11;
            int iM18902h = m18902h(i15 > 0 ? m18920f(m18929p(i12 + i11), this.f39955b) : 0, this.f39966m >= i13 ? this.f39964k : 0, this.f39965l, this.f39956c.length);
            for (int i19 = i13; i19 < i18; i19++) {
                this.f39955b[(i19 * 5) + 4] = iM18902h;
            }
            int i21 = this.f39966m;
            if (i21 >= i13) {
                this.f39966m = i21 + i11;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18932s(int i11, int i12) {
        if (i11 > 0) {
            m18935v(this.f39962i, i12);
            int i13 = this.f39964k;
            int i14 = this.f39965l;
            if (i14 < i11) {
                Object[] objArr = this.f39956c;
                int length = objArr.length;
                int i15 = length - i14;
                int iMax = Math.max(Math.max(length * 2, i15 + i11), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i16 = 0; i16 < iMax; i16++) {
                    objArr2[i16] = null;
                }
                int i17 = iMax - i15;
                AbstractC7329l.m15691h(0, 0, i13, objArr, objArr2);
                AbstractC7329l.m15691h(i13 + i17, i14 + i13, length, objArr, objArr2);
                this.f39956c = objArr2;
                i14 = i17;
            }
            int i18 = this.f39963j;
            if (i18 >= i13) {
                this.f39963j = i18 + i11;
            }
            this.f39964k = i13 + i11;
            this.f39965l = i14 - i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m18933t(C9668p1 c9668p1, int i11) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z9 = false;
        C9629d.m18753K(this.f39967n > 0);
        if (i11 == 0 && this.f39973t == 0 && this.f39954a.f39944b == 0) {
            int[] iArr = c9668p1.f39943a;
            int i12 = iArr[(i11 * 5) + 3];
            int i13 = c9668p1.f39944b;
            if (i12 == i13) {
                int[] iArr2 = this.f39955b;
                Object[] objArr3 = this.f39956c;
                ArrayList arrayList = this.f39957d;
                HashMap map = this.f39958e;
                C12949p c12949p = this.f39959f;
                Object[] objArr4 = c9668p1.f39945c;
                int i14 = c9668p1.f39946d;
                HashMap map2 = c9668p1.f39941L;
                C12949p c12949p2 = c9668p1.f39942M;
                this.f39955b = iArr;
                this.f39956c = objArr4;
                this.f39957d = c9668p1.f39940H;
                this.f39960g = i13;
                this.f39961h = (iArr.length / 5) - i13;
                this.f39964k = i14;
                this.f39965l = objArr4.length - i14;
                this.f39966m = i13;
                this.f39958e = map2;
                this.f39959f = c12949p2;
                c9668p1.f39943a = iArr2;
                c9668p1.f39944b = objArr2 == true ? 1 : 0;
                c9668p1.f39945c = objArr3;
                c9668p1.f39946d = objArr == true ? 1 : 0;
                c9668p1.f39940H = arrayList;
                c9668p1.f39941L = map;
                c9668p1.f39942M = c12949p;
                return;
            }
        }
        C9674r1 c9674r1M18901j = c9668p1.m18901j();
        try {
            C9629d.m18745C(c9674r1M18901j, i11, this, true, true, false);
        } finally {
            c9674r1M18901j.m18919e(z9);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f39973t + " end=" + this.f39974u + " size = " + m18927n() + " gap=" + this.f39960g + '-' + (this.f39960g + this.f39961h) + ')';
    }

    /* JADX INFO: renamed from: u */
    public final void m18934u(int i11) {
        C9625c c9625c;
        int i12;
        C9625c c9625c2;
        int i13;
        int i14;
        int i15 = this.f39961h;
        int i16 = this.f39960g;
        if (i16 != i11) {
            if (!this.f39957d.isEmpty()) {
                int iM18926m = m18926m() - this.f39961h;
                if (i16 < i11) {
                    for (int iM18771l = C9629d.m18771l(this.f39957d, i16, iM18926m); iM18771l < this.f39957d.size() && (i13 = (c9625c2 = (C9625c) this.f39957d.get(iM18771l)).f39757a) < 0 && (i14 = i13 + iM18926m) < i11; iM18771l++) {
                        c9625c2.f39757a = i14;
                    }
                } else {
                    for (int iM18771l2 = C9629d.m18771l(this.f39957d, i11, iM18926m); iM18771l2 < this.f39957d.size() && (i12 = (c9625c = (C9625c) this.f39957d.get(iM18771l2)).f39757a) >= 0; iM18771l2++) {
                        c9625c.f39757a = -(iM18926m - i12);
                    }
                }
            }
            if (i15 > 0) {
                int[] iArr = this.f39955b;
                int i17 = i11 * 5;
                int i18 = i15 * 5;
                int i19 = i16 * 5;
                if (i11 < i16) {
                    AbstractC7329l.m15692i(i18 + i17, i17, iArr, iArr, i19);
                } else {
                    AbstractC7329l.m15692i(i19, i19 + i18, iArr, iArr, i17 + i18);
                }
            }
            if (i11 < i16) {
                i16 = i11 + i15;
            }
            int iM18926m2 = m18926m();
            C9629d.m18753K(i16 < iM18926m2);
            while (i16 < iM18926m2) {
                int i21 = (i16 * 5) + 2;
                int i22 = this.f39955b[i21];
                int iM18927n = i22 > -2 ? i22 : (m18927n() + i22) - (-2);
                if (iM18927n >= i11) {
                    iM18927n = -((m18927n() - iM18927n) - (-2));
                }
                if (iM18927n != i22) {
                    this.f39955b[i21] = iM18927n;
                }
                i16++;
                if (i16 == i11) {
                    i16 += i15;
                }
            }
        }
        this.f39960g = i11;
    }

    /* JADX INFO: renamed from: v */
    public final void m18935v(int i11, int i12) {
        int i13 = this.f39965l;
        int i14 = this.f39964k;
        int i15 = this.f39966m;
        if (i14 != i11) {
            Object[] objArr = this.f39956c;
            if (i11 < i14) {
                AbstractC7329l.m15691h(i11 + i13, i11, i14, objArr, objArr);
            } else {
                AbstractC7329l.m15691h(i14, i14 + i13, i11 + i13, objArr, objArr);
            }
        }
        int iMin = Math.min(i12 + 1, m18927n());
        if (i15 != iMin) {
            int length = this.f39956c.length - i13;
            if (iMin < i15) {
                int iM18929p = m18929p(iMin);
                int iM18929p2 = m18929p(i15);
                int i16 = this.f39960g;
                while (iM18929p < iM18929p2) {
                    int[] iArr = this.f39955b;
                    int i17 = (iM18929p * 5) + 4;
                    int i18 = iArr[i17];
                    if (i18 < 0) {
                        C9629d.m18778s("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i17] = -((length - i18) + 1);
                    iM18929p++;
                    if (iM18929p == i16) {
                        iM18929p += this.f39961h;
                    }
                }
            } else {
                int iM18929p3 = m18929p(i15);
                int iM18929p4 = m18929p(iMin);
                while (iM18929p3 < iM18929p4) {
                    int[] iArr2 = this.f39955b;
                    int i19 = (iM18929p3 * 5) + 4;
                    int i21 = iArr2[i19];
                    if (i21 >= 0) {
                        C9629d.m18778s("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i19] = i21 + length + 1;
                    iM18929p3++;
                    if (iM18929p3 == this.f39960g) {
                        iM18929p3 += this.f39961h;
                    }
                }
            }
            this.f39966m = iMin;
        }
        this.f39964k = i11;
    }

    /* JADX INFO: renamed from: w */
    public final Object m18936w(int i11) {
        int iM18929p = m18929p(i11);
        if (C9629d.m18770k(iM18929p, this.f39955b)) {
            return this.f39956c[m18921g(m18920f(iM18929p, this.f39955b))];
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public final int m18937x(int i11, int[] iArr) {
        int iM18773n = C9629d.m18773n(m18929p(i11), iArr);
        return iM18773n > -2 ? iM18773n : (m18927n() + iM18773n) - (-2);
    }

    /* JADX INFO: renamed from: y */
    public final Object m18938y(Object obj) {
        if (this.f39967n > 0) {
            m18932s(1, this.f39975v);
        }
        Object[] objArr = this.f39956c;
        int i11 = this.f39962i;
        this.f39962i = i11 + 1;
        Object obj2 = objArr[m18921g(i11)];
        int i12 = this.f39962i;
        if (i12 <= this.f39963j) {
            this.f39956c[m18921g(i12 - 1)] = obj;
            return obj2;
        }
        C9629d.m18778s("Writing to an invalid slot");
        throw null;
    }

    /* JADX INFO: renamed from: z */
    public final void m18939z() {
        boolean z9;
        C1080c c1080c = this.f39977x;
        if (c1080c != null) {
            while (!c1080c.f4837a.isEmpty()) {
                int iM2693g = c1080c.m2693g();
                int iM18929p = m18929p(iM2693g);
                int iM18930q = iM2693g + 1;
                int iM18930q2 = m18930q(iM2693g) + iM2693g;
                while (true) {
                    if (iM18930q >= iM18930q2) {
                        z9 = false;
                        break;
                    } else {
                        if ((this.f39955b[(m18929p(iM18930q) * 5) + 1] & 201326592) != 0) {
                            z9 = true;
                            break;
                        }
                        iM18930q += m18930q(iM18930q);
                    }
                }
                if (C9629d.m18765f(iM18929p, this.f39955b) != z9) {
                    int[] iArr = this.f39955b;
                    int i11 = (iM18929p * 5) + 1;
                    if (z9) {
                        iArr[i11] = iArr[i11] | 67108864;
                    } else {
                        iArr[i11] = iArr[i11] & (-67108865);
                    }
                    int iM18937x = m18937x(iM2693g, iArr);
                    if (iM18937x >= 0) {
                        c1080c.m2687a(iM18937x);
                    }
                }
            }
        }
    }
}
