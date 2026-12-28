package p442s7;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p417r7.C8914b;
import p472u7.C10050d;

/* JADX INFO: renamed from: s7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C9422i implements Comparable {

    /* JADX INFO: renamed from: H */
    public boolean f38799H;

    /* JADX INFO: renamed from: L */
    public boolean f38800L;

    /* JADX INFO: renamed from: M */
    public boolean f38801M;

    /* JADX INFO: renamed from: a */
    public String f38802a;

    /* JADX INFO: renamed from: b */
    public String f38803b;

    /* JADX INFO: renamed from: c */
    public C9422i f38804c;

    /* JADX INFO: renamed from: d */
    public ArrayList f38805d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList f38806e = null;

    /* JADX INFO: renamed from: f */
    public C10050d f38807f;

    /* JADX INFO: renamed from: s */
    public boolean f38808s;

    public C9422i(String str, String str2, C10050d c10050d) {
        this.f38802a = str;
        this.f38803b = str2;
        this.f38807f = c10050d;
    }

    /* JADX INFO: renamed from: f */
    public static C9422i m18550f(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C9422i c9422i = (C9422i) it.next();
            if (c9422i.f38802a.equals(str)) {
                return c9422i;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m18551a(int i11, C9422i c9422i) throws C8914b {
        m18554d(c9422i.f38802a);
        c9422i.f38804c = this;
        ((ArrayList) m18557h()).add(i11 - 1, c9422i);
    }

    /* JADX INFO: renamed from: b */
    public final void m18552b(C9422i c9422i) throws C8914b {
        m18554d(c9422i.f38802a);
        c9422i.f38804c = this;
        ((ArrayList) m18557h()).add(c9422i);
    }

    /* JADX INFO: renamed from: c */
    public final void m18553c(C9422i c9422i) throws C8914b {
        String str = c9422i.f38802a;
        if (!"[]".equals(str) && m18550f(str, this.f38806e) != null) {
            throw new C8914b(AbstractC2834b.m8493j("Duplicate '", str, "' qualifier"), 203);
        }
        c9422i.f38804c = this;
        c9422i.m18559j().m19314e(32, true);
        m18559j().m19314e(16, true);
        if ("xml:lang".equals(c9422i.f38802a)) {
            this.f38807f.m19314e(64, true);
            ((ArrayList) m18560k()).add(0, c9422i);
        } else {
            if (!"rdf:type".equals(c9422i.f38802a)) {
                ((ArrayList) m18560k()).add(c9422i);
                return;
            }
            this.f38807f.m19314e(128, true);
            ((ArrayList) m18560k()).add(this.f38807f.m19313c(64) ? 1 : 0, c9422i);
        }
    }

    public final Object clone() {
        return m18555e();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return m18559j().m19313c(Integer.MIN_VALUE) ? this.f38803b.compareTo(((C9422i) obj).f38803b) : this.f38802a.compareTo(((C9422i) obj).f38802a);
    }

    /* JADX INFO: renamed from: d */
    public final void m18554d(String str) throws C8914b {
        if (!"[]".equals(str) && m18550f(str, m18557h()) != null) {
            throw new C8914b(AbstractC2834b.m8493j("Duplicate property or field node '", str, "'"), 203);
        }
    }

    /* JADX INFO: renamed from: e */
    public final C9422i m18555e() {
        C10050d c10050d;
        try {
            c10050d = new C10050d(m18559j().f41088a);
        } catch (C8914b unused) {
            c10050d = new C10050d();
        }
        C9422i c9422i = new C9422i(this.f38802a, this.f38803b, c10050d);
        try {
            Iterator itM18565p = m18565p();
            while (itM18565p.hasNext()) {
                C9422i c9422iM18555e = ((C9422i) itM18565p.next()).m18555e();
                if (c9422iM18555e != null) {
                    c9422i.m18552b(c9422iM18555e);
                }
            }
            Iterator itM18566q = m18566q();
            while (itM18566q.hasNext()) {
                C9422i c9422iM18555e2 = ((C9422i) itM18566q.next()).m18555e();
                if (c9422iM18555e2 != null) {
                    c9422i.m18553c(c9422iM18555e2);
                }
            }
        } catch (C8914b unused2) {
        }
        return c9422i;
    }

    /* JADX INFO: renamed from: g */
    public final C9422i m18556g(int i11) {
        return (C9422i) ((ArrayList) m18557h()).get(i11 - 1);
    }

    /* JADX INFO: renamed from: h */
    public final List m18557h() {
        if (this.f38805d == null) {
            this.f38805d = new ArrayList(0);
        }
        return this.f38805d;
    }

    /* JADX INFO: renamed from: i */
    public final int m18558i() {
        ArrayList arrayList = this.f38805d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public final C10050d m18559j() {
        if (this.f38807f == null) {
            this.f38807f = new C10050d();
        }
        return this.f38807f;
    }

    /* JADX INFO: renamed from: k */
    public final List m18560k() {
        if (this.f38806e == null) {
            this.f38806e = new ArrayList(0);
        }
        return this.f38806e;
    }

    /* JADX INFO: renamed from: l */
    public final C9422i m18561l(int i11) {
        return (C9422i) ((ArrayList) m18560k()).get(i11 - 1);
    }

    /* JADX INFO: renamed from: m */
    public final int m18562m() {
        ArrayList arrayList = this.f38806e;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m18563n() {
        ArrayList arrayList = this.f38805d;
        return arrayList != null && arrayList.size() > 0;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m18564o() {
        ArrayList arrayList = this.f38806e;
        return arrayList != null && arrayList.size() > 0;
    }

    /* JADX INFO: renamed from: p */
    public final Iterator m18565p() {
        return this.f38805d != null ? ((ArrayList) m18557h()).iterator() : Collections.EMPTY_LIST.listIterator();
    }

    /* JADX INFO: renamed from: q */
    public final Iterator m18566q() {
        return this.f38806e != null ? new C9421h(0, ((ArrayList) m18560k()).iterator()) : Collections.EMPTY_LIST.iterator();
    }

    /* JADX INFO: renamed from: r */
    public final void m18567r(C9422i c9422i) {
        C10050d c10050dM18559j = m18559j();
        if ("xml:lang".equals(c9422i.f38802a)) {
            c10050dM18559j.m19314e(64, false);
        } else if ("rdf:type".equals(c9422i.f38802a)) {
            c10050dM18559j.m19314e(128, false);
        }
        ((ArrayList) m18560k()).remove(c9422i);
        if (this.f38806e.isEmpty()) {
            c10050dM18559j.m19314e(16, false);
            this.f38806e = null;
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m18568s() {
        if (m18564o()) {
            C9422i[] c9422iArr = (C9422i[]) ((ArrayList) m18560k()).toArray(new C9422i[m18562m()]);
            int i11 = 0;
            while (c9422iArr.length > i11 && ("xml:lang".equals(c9422iArr[i11].f38802a) || "rdf:type".equals(c9422iArr[i11].f38802a))) {
                c9422iArr[i11].m18568s();
                i11++;
            }
            Arrays.sort(c9422iArr, i11, c9422iArr.length);
            ListIterator listIterator = this.f38806e.listIterator();
            for (int i12 = 0; i12 < c9422iArr.length; i12++) {
                listIterator.next();
                listIterator.set(c9422iArr[i12]);
                c9422iArr[i12].m18568s();
            }
        }
        if (m18563n()) {
            if (!m18559j().m19313c(512)) {
                Collections.sort(this.f38805d);
            }
            Iterator itM18565p = m18565p();
            while (itM18565p.hasNext()) {
                ((C9422i) itM18565p.next()).m18568s();
            }
        }
    }
}
