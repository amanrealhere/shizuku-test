package p517w1;

import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p003a2.InterfaceC0052r;
import p005a4.C0099k;
import p042c2.AbstractC1426f;
import p042c2.AbstractC1440j1;
import p042c2.AbstractC1450n;
import p042c2.InterfaceC1479w1;
import p135f1.AbstractC4518k;
import p274l1.C6518c;
import p334o2.C7783n;
import p492v0.C10629d;
import p600z.C12955v;
import t00.C9699a;

/* JADX INFO: renamed from: w1.f */
/* JADX INFO: loaded from: classes.dex */
public final class C10901f extends C7783n {

    /* JADX INFO: renamed from: H */
    public boolean f43457H;

    /* JADX INFO: renamed from: L */
    public boolean f43458L;

    /* JADX INFO: renamed from: b */
    public final AbstractC4518k f43459b;

    /* JADX INFO: renamed from: c */
    public final C0099k f43460c;

    /* JADX INFO: renamed from: d */
    public final LongSparseArray f43461d;

    /* JADX INFO: renamed from: e */
    public AbstractC1440j1 f43462e;

    /* JADX INFO: renamed from: f */
    public C10902g f43463f;

    /* JADX INFO: renamed from: s */
    public boolean f43464s;

    public C10901f(AbstractC4518k abstractC4518k) {
        super(20);
        this.f43459b = abstractC4518k;
        C0099k c0099k = new C0099k(12, false);
        c0099k.f268c = new long[2];
        this.f43460c = c0099k;
        this.f43461d = new LongSparseArray(2);
        this.f43457H = true;
        this.f43458L = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r8v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: P */
    public final void m20293P() {
        C10629d c10629d = (C10629d) this.f32546a;
        int i11 = c10629d.f42457c;
        if (i11 > 0) {
            Object[] objArr = c10629d.f42455a;
            int i12 = 0;
            do {
                ((C10901f) objArr[i12]).m20293P();
                i12++;
            } while (i12 < i11);
        }
        ?? M3121f = this.f43459b;
        ?? c10629d2 = 0;
        while (M3121f != 0) {
            if (M3121f instanceof InterfaceC1479w1) {
                ((InterfaceC1479w1) M3121f).mo3099r();
            } else if ((M3121f.f22176c & 16) != 0 && (M3121f instanceof AbstractC1450n)) {
                AbstractC4518k abstractC4518k = ((AbstractC1450n) M3121f).f5839V1;
                int i13 = 0;
                c10629d2 = c10629d2;
                M3121f = M3121f;
                while (abstractC4518k != null) {
                    if ((abstractC4518k.f22176c & 16) != 0) {
                        i13++;
                        c10629d2 = c10629d2;
                        if (i13 == 1) {
                            M3121f = abstractC4518k;
                        } else {
                            if (c10629d2 == 0) {
                                c10629d2 = new C10629d(new AbstractC4518k[16]);
                            }
                            if (M3121f != 0) {
                                c10629d2.m19930b(M3121f);
                                M3121f = 0;
                            }
                            c10629d2.m19930b(abstractC4518k);
                        }
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                    c10629d2 = c10629d2;
                    M3121f = M3121f;
                }
                if (i13 == 1) {
                }
            }
            M3121f = AbstractC1426f.m3121f(c10629d2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX INFO: renamed from: Q */
    public final boolean m20294Q(C9699a c9699a) {
        C10629d c10629d;
        int i11;
        LongSparseArray longSparseArray = this.f43461d;
        boolean z9 = false;
        int i12 = 0;
        z9 = false;
        if (!longSparseArray.isEmpty()) {
            AbstractC4518k abstractC4518k = this.f43459b;
            if (abstractC4518k.f22173Y) {
                C10902g c10902g = this.f43463f;
                AbstractC6405j.m14275c(c10902g);
                AbstractC1440j1 abstractC1440j1 = this.f43462e;
                AbstractC6405j.m14275c(abstractC1440j1);
                long j11 = abstractC1440j1.f106c;
                ?? M3121f = abstractC4518k;
                ?? c10629d2 = 0;
                while (M3121f != 0) {
                    if (M3121f instanceof InterfaceC1479w1) {
                        ((InterfaceC1479w1) M3121f).mo3092c0(c10902g, EnumC10903h.Final, j11);
                    } else if ((M3121f.f22176c & 16) != 0 && (M3121f instanceof AbstractC1450n)) {
                        AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                        int i13 = 0;
                        M3121f = M3121f;
                        c10629d2 = c10629d2;
                        while (abstractC4518k2 != null) {
                            if ((abstractC4518k2.f22176c & 16) != 0) {
                                i13++;
                                c10629d2 = c10629d2;
                                if (i13 == 1) {
                                    M3121f = abstractC4518k2;
                                } else {
                                    if (c10629d2 == 0) {
                                        c10629d2 = new C10629d(new AbstractC4518k[16]);
                                    }
                                    if (M3121f != 0) {
                                        c10629d2.m19930b(M3121f);
                                        M3121f = 0;
                                    }
                                    c10629d2.m19930b(abstractC4518k2);
                                }
                            }
                            abstractC4518k2 = abstractC4518k2.f22179f;
                            M3121f = M3121f;
                            c10629d2 = c10629d2;
                        }
                        if (i13 == 1) {
                        }
                    }
                    M3121f = AbstractC1426f.m3121f(c10629d2);
                }
                if (abstractC4518k.f22173Y && (i11 = (c10629d = (C10629d) this.f32546a).f42457c) > 0) {
                    Object[] objArr = c10629d.f42455a;
                    do {
                        ((C10901f) objArr[i12]).m20294Q(c9699a);
                        i12++;
                    } while (i12 < i11);
                }
                z9 = true;
            }
        }
        mo16476l(c9699a);
        longSparseArray.clear();
        this.f43462e = null;
        return z9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v3, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: R */
    public final boolean m20295R(C9699a c9699a, boolean z9) {
        C10629d c10629d;
        int i11;
        if (!this.f43461d.isEmpty()) {
            ?? M3121f = this.f43459b;
            if (M3121f.f22173Y) {
                C10902g c10902g = this.f43463f;
                AbstractC6405j.m14275c(c10902g);
                AbstractC1440j1 abstractC1440j1 = this.f43462e;
                AbstractC6405j.m14275c(abstractC1440j1);
                long j11 = abstractC1440j1.f106c;
                ?? M3121f2 = M3121f;
                ?? c10629d2 = 0;
                while (M3121f2 != 0) {
                    if (M3121f2 instanceof InterfaceC1479w1) {
                        ((InterfaceC1479w1) M3121f2).mo3092c0(c10902g, EnumC10903h.Initial, j11);
                    } else if ((M3121f2.f22176c & 16) != 0 && (M3121f2 instanceof AbstractC1450n)) {
                        AbstractC4518k abstractC4518k = ((AbstractC1450n) M3121f2).f5839V1;
                        int i12 = 0;
                        M3121f2 = M3121f2;
                        c10629d2 = c10629d2;
                        while (abstractC4518k != null) {
                            if ((abstractC4518k.f22176c & 16) != 0) {
                                i12++;
                                c10629d2 = c10629d2;
                                if (i12 == 1) {
                                    M3121f2 = abstractC4518k;
                                } else {
                                    if (c10629d2 == 0) {
                                        c10629d2 = new C10629d(new AbstractC4518k[16]);
                                    }
                                    if (M3121f2 != 0) {
                                        c10629d2.m19930b(M3121f2);
                                        M3121f2 = 0;
                                    }
                                    c10629d2.m19930b(abstractC4518k);
                                }
                            }
                            abstractC4518k = abstractC4518k.f22179f;
                            M3121f2 = M3121f2;
                            c10629d2 = c10629d2;
                        }
                        if (i12 == 1) {
                        }
                    }
                    M3121f2 = AbstractC1426f.m3121f(c10629d2);
                }
                if (M3121f.f22173Y && (i11 = (c10629d = (C10629d) this.f32546a).f42457c) > 0) {
                    Object[] objArr = c10629d.f42455a;
                    int i13 = 0;
                    do {
                        C10901f c10901f = (C10901f) objArr[i13];
                        AbstractC6405j.m14275c(this.f43462e);
                        c10901f.m20295R(c9699a, z9);
                        i13++;
                    } while (i13 < i11);
                }
                if (M3121f.f22173Y) {
                    ?? c10629d3 = 0;
                    while (M3121f != 0) {
                        if (M3121f instanceof InterfaceC1479w1) {
                            ((InterfaceC1479w1) M3121f).mo3092c0(c10902g, EnumC10903h.Main, j11);
                        } else if ((M3121f.f22176c & 16) != 0 && (M3121f instanceof AbstractC1450n)) {
                            AbstractC4518k abstractC4518k2 = ((AbstractC1450n) M3121f).f5839V1;
                            int i14 = 0;
                            M3121f = M3121f;
                            c10629d3 = c10629d3;
                            while (abstractC4518k2 != null) {
                                if ((abstractC4518k2.f22176c & 16) != 0) {
                                    i14++;
                                    c10629d3 = c10629d3;
                                    if (i14 == 1) {
                                        M3121f = abstractC4518k2;
                                    } else {
                                        if (c10629d3 == 0) {
                                            c10629d3 = new C10629d(new AbstractC4518k[16]);
                                        }
                                        if (M3121f != 0) {
                                            c10629d3.m19930b(M3121f);
                                            M3121f = 0;
                                        }
                                        c10629d3.m19930b(abstractC4518k2);
                                    }
                                }
                                abstractC4518k2 = abstractC4518k2.f22179f;
                                M3121f = M3121f;
                                c10629d3 = c10629d3;
                            }
                            if (i14 == 1) {
                            }
                        }
                        M3121f = AbstractC1426f.m3121f(c10629d3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    public final void m20296S(long j11, C12955v c12955v) {
        C0099k c0099k = this.f43460c;
        int i11 = 0;
        if (c0099k.m317n(j11)) {
            Object[] objArr = c12955v.f47913a;
            int i12 = c12955v.f47914b;
            int i13 = 0;
            while (true) {
                if (i13 >= i12) {
                    i13 = -1;
                    break;
                } else if (equals(objArr[i13])) {
                    break;
                } else {
                    i13++;
                }
            }
            if (!(i13 >= 0)) {
                int i14 = c0099k.f267b;
                for (int i15 = 0; i15 < i14; i15++) {
                    if (j11 == ((long[]) c0099k.f268c)[i15]) {
                        c0099k.m328y(i15);
                        break;
                    }
                }
                this.f43461d.remove(j11);
            }
        }
        C10629d c10629d = (C10629d) this.f32546a;
        int i16 = c10629d.f42457c;
        if (i16 > 0) {
            Object[] objArr2 = c10629d.f42455a;
            do {
                ((C10901f) objArr2[i11]).m20296S(j11, c12955v);
                i11++;
            } while (i11 < i16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x025e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v1, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23, types: [f1.k] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [v0.d] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [v0.d] */
    @Override // p334o2.C7783n
    /* JADX INFO: renamed from: k */
    public final boolean mo16475k(LongSparseArray longSparseArray, InterfaceC0052r interfaceC0052r, C9699a c9699a, boolean z9) {
        LongSparseArray longSparseArray2;
        C0099k c0099k;
        Object obj;
        boolean z11;
        boolean z12;
        C10902g c10902g;
        int i11;
        boolean z13;
        boolean zMo16475k = super.mo16475k(longSparseArray, interfaceC0052r, c9699a, z9);
        ?? M3121f = this.f43459b;
        boolean z14 = true;
        if (!M3121f.f22173Y) {
            return true;
        }
        ?? c10629d = 0;
        while (M3121f != 0) {
            if (M3121f instanceof InterfaceC1479w1) {
                this.f43462e = AbstractC1426f.m3135t((InterfaceC1479w1) M3121f, 16);
            } else if ((M3121f.f22176c & 16) != 0 && (M3121f instanceof AbstractC1450n)) {
                AbstractC4518k abstractC4518k = ((AbstractC1450n) M3121f).f5839V1;
                int i12 = 0;
                M3121f = M3121f;
                c10629d = c10629d;
                while (abstractC4518k != null) {
                    if ((abstractC4518k.f22176c & 16) != 0) {
                        i12++;
                        c10629d = c10629d;
                        if (i12 == 1) {
                            M3121f = abstractC4518k;
                        } else {
                            if (c10629d == 0) {
                                c10629d = new C10629d(new AbstractC4518k[16]);
                            }
                            if (M3121f != 0) {
                                c10629d.m19930b(M3121f);
                                M3121f = 0;
                            }
                            c10629d.m19930b(abstractC4518k);
                        }
                    }
                    abstractC4518k = abstractC4518k.f22179f;
                    M3121f = M3121f;
                    c10629d = c10629d;
                }
                if (i12 == 1) {
                }
            }
            M3121f = AbstractC1426f.m3121f(c10629d);
        }
        int size = longSparseArray.size();
        int i13 = 0;
        while (true) {
            longSparseArray2 = this.f43461d;
            c0099k = this.f43460c;
            if (i13 >= size) {
                break;
            }
            long jKeyAt = longSparseArray.keyAt(i13);
            C10909n c10909n = (C10909n) longSparseArray.valueAt(i13);
            if (c0099k.m317n(jKeyAt)) {
                boolean z15 = z14;
                long j11 = c10909n.f43476g;
                List list = c10909n.f43480k;
                long j12 = c10909n.f43472c;
                if (C6518c.m14524f(j11) && C6518c.m14524f(j12)) {
                    z13 = z15;
                    C7339v c7339v = C7339v.f30921a;
                    ArrayList arrayList = new ArrayList((list == null ? c7339v : list).size());
                    if (list == null) {
                        list = c7339v;
                    }
                    int size2 = list.size();
                    int i14 = 0;
                    while (i14 < size2) {
                        int i15 = size2;
                        C10898c c10898c = (C10898c) list.get(i14);
                        long j13 = jKeyAt;
                        List list2 = list;
                        long j14 = c10898c.f43448b;
                        if (C6518c.m14524f(j14)) {
                            long j15 = c10898c.f43447a;
                            AbstractC1440j1 abstractC1440j1 = this.f43462e;
                            AbstractC6405j.m14275c(abstractC1440j1);
                            arrayList.add(new C10898c(j15, abstractC1440j1.m3218J0(interfaceC0052r, j14), c10898c.f43449c));
                        }
                        i14++;
                        list = list2;
                        size2 = i15;
                        jKeyAt = j13;
                        c10909n = c10909n;
                    }
                    AbstractC1440j1 abstractC1440j2 = this.f43462e;
                    AbstractC6405j.m14275c(abstractC1440j2);
                    long jM3218J0 = abstractC1440j2.m3218J0(interfaceC0052r, j11);
                    AbstractC1440j1 abstractC1440j3 = this.f43462e;
                    AbstractC6405j.m14275c(abstractC1440j3);
                    C10909n c10909n2 = new C10909n(c10909n.f43470a, c10909n.f43471b, abstractC1440j3.m3218J0(interfaceC0052r, j12), c10909n.f43473d, c10909n.f43474e, c10909n.f43475f, jM3218J0, c10909n.f43477h, c10909n.f43478i, arrayList, c10909n.f43479j, c10909n.f43481l);
                    c10909n2.f43482m = c10909n.f43482m;
                    longSparseArray2.put(jKeyAt, c10909n2);
                } else {
                    z13 = z15;
                }
            } else {
                z13 = z14;
            }
            i13++;
            z14 = z13;
            zMo16475k = zMo16475k;
            size = size;
        }
        boolean z16 = zMo16475k;
        boolean z17 = z14;
        if (longSparseArray2.isEmpty()) {
            c0099k.f267b = 0;
            ((C10629d) this.f32546a).m19935h();
            return z17;
        }
        int i16 = c0099k.f267b;
        while (true) {
            i16--;
            if (-1 >= i16) {
                break;
            }
            if (!longSparseArray.containsKey(((long[]) c0099k.f268c)[i16])) {
                c0099k.m328y(i16);
            }
        }
        ArrayList arrayList2 = new ArrayList(longSparseArray2.size());
        int size3 = longSparseArray2.size();
        for (int i17 = 0; i17 < size3; i17++) {
            arrayList2.add(longSparseArray2.valueAt(i17));
        }
        C10902g c10902g2 = new C10902g(arrayList2, c9699a);
        int size4 = arrayList2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size4) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i18);
            if (c9699a.m18987w0(((C10909n) obj).f43470a)) {
                break;
            }
            i18++;
        }
        C10909n c10909n3 = (C10909n) obj;
        if (c10909n3 != null) {
            boolean z18 = c10909n3.f43473d;
            if (z9) {
                z11 = false;
                if (!this.f43457H && (z18 || c10909n3.f43477h)) {
                    AbstractC1440j1 abstractC1440j4 = this.f43462e;
                    AbstractC6405j.m14275c(abstractC1440j4);
                    this.f43457H = !AbstractC10914s.m20303c(c10909n3, abstractC1440j4.f106c);
                }
            } else {
                z11 = false;
                this.f43457H = false;
            }
            boolean z19 = this.f43457H;
            boolean z21 = this.f43464s;
            if (z19 == z21 || !((i11 = c10902g2.f43466b) == 3 || i11 == 4 || i11 == 5)) {
                int i19 = c10902g2.f43466b;
                if (i19 == 4 && z21 && !this.f43458L) {
                    c10902g2.f43466b = 3;
                } else if (i19 == 5 && z19 && z18) {
                    c10902g2.f43466b = 3;
                }
            } else {
                c10902g2.f43466b = z19 ? 4 : 5;
            }
        } else {
            z11 = false;
        }
        if (!z16 && c10902g2.f43466b == 3 && (c10902g = this.f43463f) != null) {
            ?? r1 = c10902g.f43465a;
            int size5 = r1.size();
            ?? r5 = c10902g2.f43465a;
            if (size5 != r5.size()) {
                z12 = z17;
                break;
            }
            int size6 = r5.size();
            ?? r11 = z11;
            while (true) {
                if (r11 >= size6) {
                    z12 = z11;
                    break;
                }
                if (!C6518c.m14520b(((C10909n) r1.get(r11)).f43472c, ((C10909n) r5.get(r11)).f43472c)) {
                    z12 = z17;
                    break;
                }
                r11++;
            }
        } else {
            z12 = z17;
            break;
        }
        this.f43463f = c10902g2;
        return z12;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // p334o2.C7783n
    /* JADX INFO: renamed from: l */
    public final void mo16476l(C9699a c9699a) {
        super.mo16476l(c9699a);
        C10902g c10902g = this.f43463f;
        if (c10902g == null) {
            return;
        }
        this.f43464s = this.f43457H;
        ?? r1 = c10902g.f43465a;
        int size = r1.size();
        for (int i11 = 0; i11 < size; i11++) {
            C10909n c10909n = (C10909n) r1.get(i11);
            boolean z9 = c10909n.f43473d;
            long j11 = c10909n.f43470a;
            boolean zM18987w0 = c9699a.m18987w0(j11);
            boolean z11 = this.f43457H;
            if ((!z9 && !zM18987w0) || (!z9 && !z11)) {
                C0099k c0099k = this.f43460c;
                int i12 = c0099k.f267b;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (j11 == ((long[]) c0099k.f268c)[i13]) {
                        c0099k.m328y(i13);
                        break;
                    }
                }
            }
        }
        this.f43457H = false;
        this.f43458L = c10902g.f43466b == 5;
    }

    public final String toString() {
        return "Node(pointerInputFilter=" + this.f43459b + ", children=" + ((C10629d) this.f32546a) + ", pointerIds=" + this.f43460c + ')';
    }
}
