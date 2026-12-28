package p240jc;

import nc.C7531k;
import nc.C7532l;
import nc.C7536p;
import p392qc.C8561b;
import p545x9.AbstractC11828o6;

/* JADX INFO: renamed from: jc.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6130g {

    /* JADX INFO: renamed from: a */
    public int f27249a;

    /* JADX INFO: renamed from: b */
    public final C6132i f27250b;

    /* JADX INFO: renamed from: c */
    public final C7536p f27251c;

    /* JADX INFO: renamed from: d */
    public final C7532l f27252d;

    public AbstractC6130g(C6132i c6132i, C7536p c7536p, C7532l c7532l) {
        if (c6132i == null) {
            throw new NullPointerException("opcode == null");
        }
        if (c7536p == null) {
            throw new NullPointerException("position == null");
        }
        if (c7532l == null) {
            throw new NullPointerException("registers == null");
        }
        this.f27249a = -1;
        this.f27250b = c6132i;
        this.f27251c = c7536p;
        this.f27252d = c7532l;
    }

    /* JADX INFO: renamed from: f */
    public static C6144u m13907f(C7536p c7536p, C7531k c7531k, C7531k c7531k2) {
        C6132i c6132i;
        boolean z9 = c7531k.m16058c() == 1;
        boolean z11 = c7531k.f31436b.getType().f34721b == 9;
        int i11 = c7531k.f31435a;
        if ((c7531k2.f31435a | i11) < 16) {
            if (z11) {
                c6132i = AbstractC6133j.f27372j;
            } else {
                c6132i = z9 ? AbstractC6133j.f27349d : AbstractC6133j.f27361g;
            }
        } else if (i11 < 256) {
            if (z11) {
                c6132i = AbstractC6133j.f27375k;
            } else {
                c6132i = z9 ? AbstractC6133j.f27353e : AbstractC6133j.f27365h;
            }
        } else if (z11) {
            c6132i = AbstractC6133j.f27378l;
        } else {
            c6132i = z9 ? AbstractC6133j.f27357f : AbstractC6133j.f27369i;
        }
        return new C6144u(c6132i, c7536p, C7532l.m16062i(c7531k, c7531k2));
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo13900a();

    /* JADX INFO: renamed from: b */
    public abstract int mo13908b();

    /* JADX INFO: renamed from: c */
    public final int m13909c() {
        int i11 = this.f27249a;
        if (i11 >= 0) {
            return i11;
        }
        throw new RuntimeException("address not yet known");
    }

    /* JADX INFO: renamed from: d */
    public final String m13910d() {
        int i11 = this.f27249a;
        return i11 != -1 ? String.format("%04x", Integer.valueOf(i11)) : AbstractC11828o6.m21130c(System.identityHashCode(this));
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo13901e();

    /* JADX INFO: renamed from: g */
    public abstract AbstractC6130g mo13903g(C6132i c6132i);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC6130g mo13911h(int i11);

    /* JADX INFO: renamed from: i */
    public abstract AbstractC6130g mo13902i(C7532l c7532l);

    /* JADX INFO: renamed from: j */
    public abstract void mo13912j(C8561b c8561b);

    public final String toString() {
        boolean z9;
        StringBuffer stringBuffer = new StringBuffer(100);
        stringBuffer.append(m13910d());
        stringBuffer.append(' ');
        stringBuffer.append(this.f27251c);
        stringBuffer.append(": ");
        stringBuffer.append(this.f27250b.m13915a());
        C7532l c7532l = this.f27252d;
        if (c7532l.f36185b.length != 0) {
            z9 = true;
            stringBuffer.append(c7532l.m17674f(" ", null, true));
        } else {
            z9 = false;
        }
        String strMo13900a = mo13900a();
        if (strMo13900a != null) {
            if (z9) {
                stringBuffer.append(',');
            }
            stringBuffer.append(' ');
            stringBuffer.append(strMo13900a);
        }
        return stringBuffer.toString();
    }
}
