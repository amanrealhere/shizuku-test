package p240jc;

import nc.C7531k;
import nc.C7532l;
import nc.C7536p;
import p392qc.C8561b;

/* JADX INFO: renamed from: jc.l */
/* JADX INFO: loaded from: classes.dex */
public final class C6135l extends AbstractC6130g {

    /* JADX INFO: renamed from: e */
    public C6144u[] f27424e;

    public C6135l(C7536p c7536p, C7532l c7532l) {
        super(AbstractC6133j.f27341b, c7536p, c7532l);
        if (c7532l.f36185b.length == 0) {
            throw new IllegalArgumentException("registers.size() == 0");
        }
        this.f27424e = null;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: a */
    public final String mo13900a() {
        return null;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: b */
    public final int mo13908b() {
        m13918k();
        int iMo13908b = 0;
        for (C6144u c6144u : this.f27424e) {
            iMo13908b += c6144u.mo13908b();
        }
        return iMo13908b;
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: e */
    public final String mo13901e() {
        C7532l c7532l = this.f27252d;
        int length = c7532l.f36185b.length;
        StringBuffer stringBuffer = new StringBuffer(100);
        int iM16058c = 0;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = (C7531k) c7532l.m17672d(i11);
            C6144u c6144uM13907f = AbstractC6130g.m13907f(C7536p.f31616a, C7531k.m16056d(iM16058c, c7531k.f31436b.getType()), c7531k);
            if (i11 != 0) {
                stringBuffer.append('\n');
            }
            stringBuffer.append(c6144uM13907f.mo13901e());
            iM16058c += c7531k.m16058c();
        }
        return stringBuffer.toString();
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: g */
    public final AbstractC6130g mo13903g(C6132i c6132i) {
        throw new RuntimeException("unsupported");
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: h */
    public final AbstractC6130g mo13911h(int i11) {
        return mo13902i(this.f27252d.m16065k(i11));
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: i */
    public final AbstractC6130g mo13902i(C7532l c7532l) {
        return new C6135l(this.f27251c, c7532l);
    }

    @Override // p240jc.AbstractC6130g
    /* JADX INFO: renamed from: j */
    public final void mo13912j(C8561b c8561b) {
        m13918k();
        for (C6144u c6144u : this.f27424e) {
            c6144u.mo13912j(c8561b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m13918k() {
        if (this.f27424e != null) {
            return;
        }
        C7532l c7532l = this.f27252d;
        int length = c7532l.f36185b.length;
        this.f27424e = new C6144u[length];
        int iM16058c = 0;
        for (int i11 = 0; i11 < length; i11++) {
            C7531k c7531k = (C7531k) c7532l.m17672d(i11);
            this.f27424e[i11] = AbstractC6130g.m13907f(C7536p.f31616a, C7531k.m16056d(iM16058c, c7531k.f31436b.getType()), c7531k);
            iM16058c += c7531k.m16058c();
        }
    }
}
