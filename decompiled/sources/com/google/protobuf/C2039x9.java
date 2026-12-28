package com.google.protobuf;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.x9 */
/* JADX INFO: loaded from: classes.dex */
public final class C2039x9 implements InterfaceC1858i8 {

    /* JADX INFO: renamed from: a */
    public TreeMap f8247a;

    /* JADX INFO: renamed from: A */
    public final boolean m4747A(int i11, AbstractC1957r abstractC1957r) throws C2060z6 {
        int i12 = i11 >>> 3;
        int i13 = i11 & 7;
        if (i13 == 0) {
            C2051y9 c2051y9M4751w = m4751w(i12);
            long jMo4383t = abstractC1957r.mo4383t();
            C2063z9 c2063z9 = c2051y9M4751w.f8324a;
            if (c2063z9.f8355a == null) {
                c2063z9.f8355a = new ArrayList();
            }
            c2051y9M4751w.f8324a.f8355a.add(Long.valueOf(jMo4383t));
            return true;
        }
        if (i13 == 1) {
            C2051y9 c2051y9M4751w2 = m4751w(i12);
            long jMo4379p = abstractC1957r.mo4379p();
            C2063z9 c2063z10 = c2051y9M4751w2.f8324a;
            if (c2063z10.f8357c == null) {
                c2063z10.f8357c = new ArrayList();
            }
            c2051y9M4751w2.f8324a.f8357c.add(Long.valueOf(jMo4379p));
            return true;
        }
        if (i13 == 2) {
            C2051y9 c2051y9M4751w3 = m4751w(i12);
            C1897m c1897mMo4375l = abstractC1957r.mo4375l();
            C2063z9 c2063z11 = c2051y9M4751w3.f8324a;
            if (c2063z11.f8358d == null) {
                c2063z11.f8358d = new ArrayList();
            }
            c2051y9M4751w3.f8324a.f8358d.add(c1897mMo4375l);
            return true;
        }
        if (i13 == 3) {
            C2039x9 c2039x9M3946j = C1776ba.m3946j();
            abstractC1957r.mo4381r(i12, c2039x9M3946j, C1758a5.f7415h);
            C2051y9 c2051y9M4751w4 = m4751w(i12);
            C1776ba c1776baMo3874z = c2039x9M3946j.mo3874z();
            C2063z9 c2063z12 = c2051y9M4751w4.f8324a;
            if (c2063z12.f8359e == null) {
                c2063z12.f8359e = new ArrayList();
            }
            c2051y9M4751w4.f8324a.f8359e.add(c1776baMo3874z);
            return true;
        }
        if (i13 == 4) {
            return false;
        }
        if (i13 != 5) {
            throw C1760a7.m3914d();
        }
        C2051y9 c2051y9M4751w5 = m4751w(i12);
        int iMo4378o = abstractC1957r.mo4378o();
        C2063z9 c2063z13 = c2051y9M4751w5.f8324a;
        if (c2063z13.f8356b == null) {
            c2063z13.f8356b = new ArrayList();
        }
        c2051y9M4751w5.f8324a.f8356b.add(Integer.valueOf(iMo4378o));
        return true;
    }

    /* JADX INFO: renamed from: B */
    public final void m4748B(C1776ba c1776ba) {
        if (c1776ba != C1776ba.f7465b) {
            for (Map.Entry entry : c1776ba.f7467a.entrySet()) {
                m4752z(((Integer) entry.getKey()).intValue(), (C2063z9) entry.getValue());
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m4749C(int i11, int i12) {
        if (i11 <= 0) {
            throw new IllegalArgumentException(i11 + " is not a valid field number.");
        }
        C2051y9 c2051y9M4751w = m4751w(i11);
        long j11 = i12;
        C2063z9 c2063z9 = c2051y9M4751w.f8324a;
        if (c2063z9.f8355a == null) {
            c2063z9.f8355a = new ArrayList();
        }
        c2051y9M4751w.f8324a.f8355a.add(Long.valueOf(j11));
    }

    @Override // com.google.protobuf.InterfaceC1882k8
    /* JADX INFO: renamed from: b */
    public final boolean mo3882b() {
        return true;
    }

    public final Object clone() {
        C2039x9 c2039x9M3946j = C1776ba.m3946j();
        for (Map.Entry entry : this.f8247a.entrySet()) {
            c2039x9M3946j.f8247a.put((Integer) entry.getKey(), ((C2051y9) entry.getValue()).clone());
        }
        return c2039x9M3946j;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C1776ba mo3874z() {
        TreeMap treeMap = this.f8247a;
        if (treeMap.isEmpty()) {
            return C1776ba.f7465b;
        }
        TreeMap treeMap2 = new TreeMap();
        for (Map.Entry entry : treeMap.entrySet()) {
            treeMap2.put((Integer) entry.getKey(), ((C2051y9) entry.getValue()).m4763a());
        }
        return new C1776ba(treeMap2);
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: r */
    public final InterfaceC1858i8 mo3871r(InterfaceC1870j8 interfaceC1870j8) {
        if (!(interfaceC1870j8 instanceof C1776ba)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        m4748B((C1776ba) interfaceC1870j8);
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: s */
    public final InterfaceC1858i8 mo3872s(AbstractC1957r abstractC1957r, C1795d5 c1795d5) {
        int iMo4358D;
        do {
            iMo4358D = abstractC1957r.mo4358D();
            if (iMo4358D == 0) {
                break;
            }
        } while (m4747A(iMo4358D, abstractC1957r));
        return this;
    }

    @Override // com.google.protobuf.InterfaceC1858i8
    /* JADX INFO: renamed from: t */
    public final InterfaceC1870j8 mo3894t() {
        return mo3874z();
    }

    /* JADX INFO: renamed from: w */
    public final C2051y9 m4751w(int i11) {
        TreeMap treeMap = this.f8247a;
        if (i11 == 0) {
            return null;
        }
        C2051y9 c2051y9 = (C2051y9) treeMap.get(Integer.valueOf(i11));
        if (c2051y9 != null) {
            return c2051y9;
        }
        int i12 = C2063z9.f8354f;
        C2051y9 c2051y10 = new C2051y9();
        treeMap.put(Integer.valueOf(i11), c2051y10);
        return c2051y10;
    }

    /* JADX INFO: renamed from: z */
    public final void m4752z(int i11, C2063z9 c2063z9) {
        TreeMap treeMap = this.f8247a;
        if (i11 <= 0) {
            throw new IllegalArgumentException(i11 + " is not a valid field number.");
        }
        if (treeMap.containsKey(Integer.valueOf(i11))) {
            m4751w(i11).m4765c(c2063z9);
            return;
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException(i11 + " is not a valid field number.");
        }
        Integer numValueOf = Integer.valueOf(i11);
        int i12 = C2063z9.f8354f;
        C2051y9 c2051y9 = new C2051y9();
        c2051y9.m4765c(c2063z9);
        treeMap.put(numValueOf, c2051y9);
    }
}
