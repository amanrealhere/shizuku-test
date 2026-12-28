package p192hc;

import java.util.Arrays;
import p257k3.AbstractC6317a;
import p342oc.C7869q;
import p342oc.C7870r;
import p342oc.C7872t;

/* JADX INFO: renamed from: hc.p */
/* JADX INFO: loaded from: classes.dex */
public final class C5409p {

    /* JADX INFO: renamed from: a */
    public final C5410q f25056a;

    /* JADX INFO: renamed from: b */
    public final C5410q f25057b;

    /* JADX INFO: renamed from: c */
    public final String f25058c;

    /* JADX INFO: renamed from: d */
    public final C5411r f25059d;

    /* JADX INFO: renamed from: e */
    public final C7869q f25060e;

    public C5409p(C5410q c5410q, C5410q c5410q2, String str, C5411r c5411r) {
        if (c5410q2 == null || str == null) {
            throw null;
        }
        this.f25056a = c5410q;
        this.f25057b = c5410q2;
        this.f25058c = str;
        this.f25059d = c5411r;
        this.f25060e = new C7869q(c5410q.f25074c, new C7870r(new C7872t(str), new C7872t(m12930a(false))));
    }

    /* JADX INFO: renamed from: a */
    public final String m12930a(boolean z9) {
        StringBuilder sb2 = new StringBuilder("(");
        if (z9) {
            sb2.append(this.f25056a.f25072a);
        }
        for (C5410q c5410q : this.f25059d.f25075a) {
            sb2.append(c5410q.f25072a);
        }
        sb2.append(")");
        sb2.append(this.f25057b.f25072a);
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5409p)) {
            return false;
        }
        C5409p c5409p = (C5409p) obj;
        return c5409p.f25056a.equals(this.f25056a) && c5409p.f25058c.equals(this.f25058c) && c5409p.f25059d.equals(this.f25059d) && c5409p.f25057b.equals(this.f25057b);
    }

    public final int hashCode() {
        return this.f25057b.f25072a.hashCode() + ((Arrays.hashCode(this.f25059d.f25075a) + AbstractC6317a.m14159c(AbstractC6317a.m14159c(527, 31, this.f25056a.f25072a), 31, this.f25058c)) * 31);
    }

    public final String toString() {
        return this.f25056a + "." + this.f25058c + "(" + this.f25059d + ")";
    }
}
