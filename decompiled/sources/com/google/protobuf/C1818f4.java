package com.google.protobuf;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.protobuf.f4 */
/* JADX INFO: loaded from: classes.dex */
public final class C1818f4 extends AbstractC1902m4 implements InterfaceC2000u6 {

    /* JADX INFO: renamed from: H */
    public final int f7560H;

    /* JADX INFO: renamed from: L */
    public HashMap f7561L = null;

    /* JADX INFO: renamed from: M */
    public ReferenceQueue f7562M = null;

    /* JADX INFO: renamed from: c */
    public final C1886l0 f7563c;

    /* JADX INFO: renamed from: d */
    public final String f7564d;

    /* JADX INFO: renamed from: e */
    public final C1890l4 f7565e;

    /* JADX INFO: renamed from: f */
    public final C1842h4[] f7566f;

    /* JADX INFO: renamed from: s */
    public final C1842h4[] f7567s;

    public C1818f4(C1886l0 c1886l0, C1890l4 c1890l4, C1757a4 c1757a4) throws C1794d4 {
        if (c1757a4 == null) {
            this.f7817a = c1890l4;
        } else {
            this.f7817a = c1757a4;
        }
        this.f7563c = c1886l0;
        this.f7564d = AbstractC1950q4.m4488a(c1890l4, c1757a4, c1886l0.m4241N());
        this.f7565e = c1890l4;
        if (c1886l0.f7759e.size() == 0) {
            throw new C1794d4(this, "Enums must contain at least one value.");
        }
        this.f7566f = new C1842h4[c1886l0.f7759e.size()];
        int i11 = 0;
        for (int i12 = 0; i12 < c1886l0.f7759e.size(); i12++) {
            this.f7566f[i12] = new C1842h4((C1958r0) c1886l0.f7759e.get(i12), c1890l4, this);
        }
        C1842h4[] c1842h4Arr = (C1842h4[]) this.f7566f.clone();
        this.f7567s = c1842h4Arr;
        Arrays.sort(c1842h4Arr, C1842h4.f7612f);
        for (int i13 = 1; i13 < c1886l0.f7759e.size(); i13++) {
            C1842h4[] c1842h4Arr2 = this.f7567s;
            C1842h4 c1842h4 = c1842h4Arr2[i11];
            C1842h4 c1842h5 = c1842h4Arr2[i13];
            if (c1842h4.f7613c.f8028e != c1842h5.f7613c.f8028e) {
                i11++;
                c1842h4Arr2[i11] = c1842h5;
            }
        }
        int i14 = i11 + 1;
        this.f7560H = i14;
        Arrays.fill(this.f7567s, i14, c1886l0.f7759e.size(), (Object) null);
        c1890l4.f7788M.m584f(this);
    }

    /* JADX INFO: renamed from: k */
    public static void m4032k(C1818f4 c1818f4) {
        c1818f4.m4306h(c1818f4.f7563c.m4242O().m4390P());
        for (C1842h4 c1842h4 : c1818f4.f7566f) {
            c1842h4.m4306h(c1842h4.f7613c.m4548O().m4650Q());
        }
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: c */
    public final C1890l4 mo3898c() {
        return this.f7565e;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: d */
    public final String mo3899d() {
        return this.f7564d;
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: e */
    public final String mo3900e() {
        return this.f7563c.m4241N();
    }

    @Override // com.google.protobuf.AbstractC1902m4
    /* JADX INFO: renamed from: i */
    public final AbstractC1777c mo3901i() {
        return this.f7563c;
    }

    /* JADX INFO: renamed from: l */
    public final C1842h4 m4033l(int i11) {
        int i12 = this.f7560H - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) / 2;
            C1842h4 c1842h4 = this.f7567s[i14];
            int i15 = c1842h4.f7613c.f8028e;
            if (i11 < i15) {
                i12 = i14 - 1;
            } else {
                if (i11 <= i15) {
                    return c1842h4;
                }
                i13 = i14 + 1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final C1842h4 m4034m(int i11) {
        C1842h4 c1842h4;
        C1842h4 c1842h4M4033l = m4033l(i11);
        if (c1842h4M4033l != null) {
            return c1842h4M4033l;
        }
        synchronized (this) {
            try {
                if (this.f7562M == null) {
                    this.f7562M = new ReferenceQueue();
                    this.f7561L = new HashMap();
                } else {
                    while (true) {
                        C1806e4 c1806e4 = (C1806e4) this.f7562M.poll();
                        if (c1806e4 == null) {
                            break;
                        }
                        this.f7561L.remove(Integer.valueOf(c1806e4.f7551a));
                    }
                }
                WeakReference weakReference = (WeakReference) this.f7561L.get(Integer.valueOf(i11));
                c1842h4 = weakReference == null ? null : (C1842h4) weakReference.get();
                if (c1842h4 == null) {
                    c1842h4 = new C1842h4(this, Integer.valueOf(i11));
                    this.f7561L.put(Integer.valueOf(i11), new C1806e4(i11, c1842h4));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1842h4;
    }
}
