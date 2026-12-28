package com.google.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.t5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1987t5 extends AbstractC1752a {

    /* JADX INFO: renamed from: a */
    public InterfaceC1765b f8106a;

    /* JADX INFO: renamed from: b */
    public C2001u7 f8107b;

    /* JADX INFO: renamed from: c */
    public boolean f8108c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1882k8 f8109d = C1776ba.f7465b;

    public AbstractC1987t5(InterfaceC1765b interfaceC1765b) {
        this.f8106a = interfaceC1765b;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: B */
    public final void mo3856B() {
        this.f8106a = null;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: C */
    public AbstractC1752a mo3857C(C1878k4 c1878k4) {
        return C1856i6.m4131b(mo3889V(), c1878k4).mo279n(this);
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: E */
    public final C2039x9 mo3858E() {
        InterfaceC1882k8 interfaceC1882k8 = this.f8109d;
        if (interfaceC1882k8 instanceof C1776ba) {
            C2039x9 c2039x9M3946j = C1776ba.m3946j();
            c2039x9M3946j.m4748B((C1776ba) interfaceC1882k8);
            this.f8109d = c2039x9M3946j;
        }
        m4634Z();
        return (C2039x9) this.f8109d;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: F */
    public final void mo3859F() {
        this.f8108c = true;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: M */
    public AbstractC1752a mo3866M(C1878k4 c1878k4) {
        return C1856i6.m4131b(mo3889V(), c1878k4).mo272f();
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: P */
    public final void mo3868P(C2039x9 c2039x9) {
        this.f8109d = c2039x9;
        m4634Z();
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public AbstractC1987t5 mo3873w(C1878k4 c1878k4, Object obj) {
        C1856i6.m4131b(mo3889V(), c1878k4).mo277k(this, obj);
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public AbstractC1987t5 clone() {
        AbstractC1987t5 abstractC1987t5 = (AbstractC1987t5) mo3881a().mo3886q();
        abstractC1987t5.mo3863J(mo3894t());
        return abstractC1987t5;
    }

    /* JADX INFO: renamed from: T */
    public final TreeMap m4630T() {
        TreeMap treeMap = new TreeMap();
        List listM3905n = mo3889V().f7654a.m3905n();
        int i11 = 0;
        while (i11 < listM3905n.size()) {
            C1878k4 c1878k4Mo211d = (C1878k4) listM3905n.get(i11);
            C1926o4 c1926o4 = c1878k4Mo211d.f7730X;
            if (c1926o4 != null) {
                i11 += c1926o4.f7892H - 1;
                if (C1856i6.m4130a(mo3889V(), c1926o4).mo212e(this)) {
                    c1878k4Mo211d = C1856i6.m4130a(mo3889V(), c1926o4).mo211d(this);
                    treeMap.put(c1878k4Mo211d, mo4226o(c1878k4Mo211d));
                }
            } else if (c1878k4Mo211d.m4213y()) {
                List list = (List) mo4226o(c1878k4Mo211d);
                if (!list.isEmpty()) {
                    treeMap.put(c1878k4Mo211d, list);
                }
            } else if (mo4224e(c1878k4Mo211d)) {
                treeMap.put(c1878k4Mo211d, mo4226o(c1878k4Mo211d));
            }
            i11++;
        }
        return treeMap;
    }

    /* JADX INFO: renamed from: U */
    public final C2001u7 m4631U() {
        if (this.f8107b == null) {
            this.f8107b = new C2001u7(2, this);
        }
        return this.f8107b;
    }

    /* JADX INFO: renamed from: V */
    public abstract C1856i6 mo3889V();

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public AbstractC1987t5 mo3865L(C1776ba c1776ba) {
        C1776ba c1776ba2 = C1776ba.f7465b;
        if (c1776ba2.equals(c1776ba)) {
            return this;
        }
        if (c1776ba2.equals(this.f8109d)) {
            this.f8109d = c1776ba;
            m4634Z();
            return this;
        }
        mo3858E().m4748B(c1776ba);
        m4634Z();
        return this;
    }

    /* JADX INFO: renamed from: X */
    public final void m4632X(int i11, int i12) {
        mo3858E().m4749C(i11, i12);
    }

    /* JADX INFO: renamed from: Y */
    public final void m4633Y() {
        if (this.f8106a != null) {
            this.f8108c = true;
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m4634Z() {
        InterfaceC1765b interfaceC1765b;
        if (!this.f8108c || (interfaceC1765b = this.f8106a) == null) {
            return;
        }
        interfaceC1765b.mo3924a();
        this.f8108c = false;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public AbstractC1987t5 mo3867O(C1878k4 c1878k4, Object obj) {
        C1856i6.m4131b(mo3889V(), c1878k4).mo275i(this, obj);
        return this;
    }

    @Override // com.google.protobuf.AbstractC1752a
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public AbstractC1987t5 mo3869Q(C1776ba c1776ba) {
        this.f8109d = c1776ba;
        m4634Z();
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: e */
    public boolean mo4224e(C1878k4 c1878k4) {
        return C1856i6.m4131b(mo3889V(), c1878k4).mo271e(this);
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: n */
    public final C1776ba mo4225n() {
        InterfaceC1882k8 interfaceC1882k8 = this.f8109d;
        return interfaceC1882k8 instanceof C1776ba ? (C1776ba) interfaceC1882k8 : ((C2039x9) interfaceC1882k8).mo3874z();
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: o */
    public Object mo4226o(C1878k4 c1878k4) {
        Object objMo270d = C1856i6.m4131b(mo3889V(), c1878k4).mo270d(this);
        return c1878k4.m4213y() ? Collections.unmodifiableList((List) objMo270d) : objMo270d;
    }

    @Override // com.google.protobuf.InterfaceC1906m8
    /* JADX INFO: renamed from: u */
    public Map mo4227u() {
        return Collections.unmodifiableMap(m4630T());
    }
}
