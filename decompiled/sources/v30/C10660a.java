package v30;

import androidx.datastore.preferences.protobuf.C0371k;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import p410qz.C8783q;
import p474u9.C10205n6;
import p578y9.AbstractC12485ka;
import p578y9.AbstractC12503la;
import r50.C8886s;

/* JADX INFO: renamed from: v30.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10660a implements Serializable {

    /* JADX INFO: renamed from: H */
    public final TreeMap f42562H;

    /* JADX INFO: renamed from: L */
    public int f42563L;

    /* JADX INFO: renamed from: M */
    public final transient int f42564M;

    /* JADX INFO: renamed from: a */
    public final transient C10205n6 f42565a;

    /* JADX INFO: renamed from: b */
    public final int f42566b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f42567c;

    /* JADX INFO: renamed from: d */
    public final int f42568d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f42569e;

    /* JADX INFO: renamed from: f */
    public final TreeMap f42570f;

    /* JADX INFO: renamed from: s */
    public final Stack f42571s;

    public C10660a(C10205n6 c10205n6, int i11, int i12, int i13) {
        this.f42565a = c10205n6;
        this.f42566b = i11;
        this.f42564M = i13;
        this.f42568d = i12;
        if (i12 <= i11 && i12 >= 2) {
            int i14 = i11 - i12;
            if (i14 % 2 == 0) {
                this.f42569e = new ArrayList();
                this.f42570f = new TreeMap();
                this.f42571s = new Stack();
                this.f42567c = new ArrayList();
                for (int i15 = 0; i15 < i14; i15++) {
                    this.f42567c.add(new C10662c(i15));
                }
                this.f42562H = new TreeMap();
                this.f42563L = 0;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    /* JADX INFO: renamed from: a */
    public final void m20004a(byte[] bArr, byte[] bArr2, C10670k c10670k) {
        C10670k c10670k2;
        int i11;
        C10670k c10670k3 = c10670k;
        long j11 = c10670k3.f42604b;
        int i12 = c10670k3.f42603a;
        C10668i c10668i = new C10668i(0);
        c10668i.f42605c = i12;
        c10668i.f42604b = j11;
        C10669j c10669j = new C10669j(c10668i);
        C10666g c10666g = new C10666g();
        c10666g.f42605c = i12;
        c10666g.f42604b = j11;
        C10667h c10667h = new C10667h(c10666g);
        int i13 = 0;
        while (true) {
            int i14 = this.f42566b;
            int i15 = 1 << i14;
            Stack stack = this.f42571s;
            if (i13 >= i15) {
                return;
            }
            C10668i c10668i2 = new C10668i(1);
            c10668i2.f42605c = c10670k3.f42603a;
            c10668i2.f42604b = c10670k3.f42604b;
            c10668i2.f42592e = i13;
            c10668i2.f42593f = c10670k3.f42599f;
            c10668i2.f42594g = c10670k3.f42600g;
            c10668i2.f42606d = c10670k3.f42606d;
            C10670k c10670k4 = new C10670k(c10668i2);
            C10205n6 c10205n6 = this.f42565a;
            c10205n6.m19472d(c10205n6.m19471c(bArr2, c10670k4), bArr);
            C8886s c8886sM19470b = c10205n6.m19470b(c10670k4);
            C10668i c10668i3 = new C10668i(0);
            c10668i3.f42605c = c10669j.f42603a;
            c10668i3.f42604b = c10669j.f42604b;
            c10668i3.f42592e = i13;
            c10668i3.f42593f = c10669j.f42596f;
            c10668i3.f42594g = c10669j.f42597g;
            c10668i3.f42606d = c10669j.f42606d;
            c10669j = new C10669j(c10668i3);
            C10677r c10677rM21992a = AbstractC12485ka.m21992a(c10205n6, c8886sM19470b, c10669j);
            C10666g c10666g2 = new C10666g();
            c10666g2.f42605c = c10667h.f42603a;
            c10666g2.f42604b = c10667h.f42604b;
            c10666g2.f42589f = i13;
            c10666g2.f42606d = c10667h.f42606d;
            c10667h = new C10667h(c10666g2);
            while (!stack.isEmpty()) {
                int i16 = ((C10677r) stack.peek()).f42633a;
                int i17 = c10677rM21992a.f42633a;
                if (i16 != i17) {
                    break;
                }
                int i18 = i13 / (1 << i17);
                if (i18 == 1) {
                    this.f42569e.add(c10677rM21992a);
                }
                int i19 = this.f42568d;
                if (i18 == 3) {
                    if (i17 < i14 - i19) {
                        C10662c c10662c = (C10662c) this.f42567c.get(i17);
                        c10662c.f42574a = c10677rM21992a;
                        c10662c.f42576c = i17;
                        c10670k2 = c10670k4;
                        if (i17 == c10662c.f42575b) {
                            c10662c.f42579f = true;
                        }
                    } else {
                        c10670k2 = c10670k4;
                    }
                    i11 = 3;
                } else {
                    c10670k2 = c10670k4;
                    i11 = 3;
                }
                if (i18 >= i11 && (i18 & 1) == 1 && i17 >= i14 - i19 && i17 <= i14 - 2) {
                    Integer numValueOf = Integer.valueOf(i17);
                    TreeMap treeMap = this.f42570f;
                    if (treeMap.get(numValueOf) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(c10677rM21992a);
                        treeMap.put(Integer.valueOf(i17), linkedList);
                    } else {
                        ((LinkedList) treeMap.get(Integer.valueOf(i17))).add(c10677rM21992a);
                    }
                }
                C10666g c10666g3 = new C10666g();
                c10666g3.f42605c = c10667h.f42603a;
                c10666g3.f42604b = c10667h.f42604b;
                c10666g3.f42588e = c10667h.f42590e;
                c10666g3.f42589f = (c10667h.f42591f - 1) / 2;
                c10666g3.f42606d = c10667h.f42606d;
                C10667h c10667h2 = new C10667h(c10666g3);
                C10677r c10677rM21993b = AbstractC12485ka.m21993b(c10205n6, (C10677r) stack.pop(), c10677rM21992a, c10667h2);
                c10677rM21992a = new C10677r(c10677rM21993b.f42633a + 1, AbstractC12503la.m22010b(c10677rM21993b.f42634b));
                C10666g c10666g4 = new C10666g();
                c10666g4.f42605c = c10667h2.f42603a;
                c10666g4.f42604b = c10667h2.f42604b;
                c10666g4.f42588e = c10667h2.f42590e + 1;
                c10666g4.f42589f = c10667h2.f42591f;
                c10666g4.f42606d = c10667h2.f42606d;
                c10667h = new C10667h(c10666g4);
                c10670k4 = c10670k2;
            }
            stack.push(c10677rM21992a);
            i13++;
            c10670k3 = c10670k4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX INFO: renamed from: b */
    public final void m20005b(byte[] bArr, byte[] bArr2, C10670k c10670k) {
        int i11;
        boolean z9;
        C10670k c10670k2;
        int i12;
        int i13;
        int i14;
        long j11;
        Stack stack;
        int i15;
        int i16;
        int i17;
        byte[] bArr3 = bArr;
        byte[] bArr4 = bArr2;
        C10670k c10670k3 = c10670k;
        long j12 = c10670k3.f42604b;
        int i18 = c10670k3.f42603a;
        int i19 = this.f42563L;
        if (i19 > this.f42564M - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int i21 = 0;
        int i22 = 0;
        while (true) {
            i11 = this.f42566b;
            if (i22 >= i11) {
                i22 = 0;
                break;
            } else if (((i19 >> i22) & 1) == 0) {
                break;
            } else {
                i22++;
            }
        }
        int i23 = (this.f42563L >> (i22 + 1)) & 1;
        TreeMap treeMap = this.f42562H;
        ArrayList arrayList = this.f42569e;
        if (i23 == 0 && i22 < i11 - 1) {
            treeMap.put(Integer.valueOf(i22), (C10677r) arrayList.get(i22));
        }
        ArrayList<C10662c> arrayList2 = this.f42567c;
        int i24 = this.f42568d;
        boolean z11 = true;
        C10205n6 c10205n6 = this.f42565a;
        if (i22 == 0) {
            C10668i c10668i = new C10668i(1);
            c10668i.f42605c = i18;
            c10668i.f42604b = j12;
            c10668i.f42592e = this.f42563L;
            c10668i.f42593f = c10670k3.f42599f;
            c10668i.f42594g = c10670k3.f42600g;
            c10668i.f42606d = c10670k3.f42606d;
            c10670k3 = new C10670k(c10668i);
            c10205n6.m19472d(c10205n6.m19471c(bArr4, c10670k3), bArr3);
            C8886s c8886sM19470b = c10205n6.m19470b(c10670k3);
            C10668i c10668i2 = new C10668i(0);
            c10668i2.f42605c = i18;
            c10668i2.f42604b = j12;
            c10668i2.f42592e = this.f42563L;
            c10668i2.f42593f = 0;
            c10668i2.f42594g = 0;
            c10668i2.f42606d = 0;
            arrayList.set(0, AbstractC12485ka.m21992a(c10205n6, c8886sM19470b, new C10669j(c10668i2)));
        } else {
            C10666g c10666g = new C10666g();
            c10666g.f42605c = i18;
            c10666g.f42604b = j12;
            int i25 = i22 - 1;
            c10666g.f42588e = i25;
            c10666g.f42589f = this.f42563L >> i22;
            c10666g.f42606d = 0;
            C10667h c10667h = new C10667h(c10666g);
            c10205n6.m19472d(c10205n6.m19471c(bArr4, c10670k3), bArr3);
            C10677r c10677rM21993b = AbstractC12485ka.m21993b(c10205n6, (C10677r) arrayList.get(i25), (C10677r) treeMap.get(Integer.valueOf(i25)), c10667h);
            arrayList.set(i22, new C10677r(c10677rM21993b.f42633a + 1, AbstractC12503la.m22010b(c10677rM21993b.f42634b)));
            treeMap.remove(Integer.valueOf(i25));
            int i26 = 0;
            while (i26 < i22) {
                arrayList.set(i26, i26 < i11 - i24 ? ((C10662c) arrayList2.get(i26)).f42574a : (C10677r) ((LinkedList) this.f42570f.get(Integer.valueOf(i26))).removeFirst());
                i26++;
            }
            int iMin = Math.min(i22, i11 - i24);
            int i27 = 0;
            while (i27 < iMin) {
                int i28 = (((z11 ? 1 : 0) << i27) * 3) + this.f42563L + 1;
                if (i28 < ((z11 ? 1 : 0) << i11)) {
                    C10662c c10662c = (C10662c) arrayList2.get(i27);
                    c10662c.f42574a = null;
                    c10662c.f42576c = c10662c.f42575b;
                    c10662c.f42577d = i28;
                    z9 = z11 ? 1 : 0;
                    c10662c.f42578e = z9;
                    c10662c.f42579f = false;
                } else {
                    z9 = z11 ? 1 : 0;
                }
                i27++;
                z11 = z9;
            }
        }
        for (?? r11 = z11; i21 < ((i11 - i24) >> r11); r11 = 1) {
            C10662c c10662c2 = null;
            for (C10662c c10662c3 : arrayList2) {
                if (!c10662c3.f42579f && c10662c3.f42578e && (c10662c2 == null || c10662c3.m20008b() < c10662c2.m20008b() || (c10662c3.m20008b() == c10662c2.m20008b() && c10662c3.f42577d < c10662c2.f42577d))) {
                    c10662c2 = c10662c3;
                }
            }
            if (c10662c2 != null) {
                int i29 = c10662c2.f42575b;
                if (c10662c2.f42579f || !c10662c2.f42578e) {
                    throw new IllegalStateException("finished or not initialized");
                }
                C10668i c10668i3 = new C10668i(1);
                c10668i3.f42605c = c10670k3.f42603a;
                c10668i3.f42604b = c10670k3.f42604b;
                int i31 = c10662c2.f42577d;
                c10668i3.f42592e = i31;
                c10668i3.f42593f = c10670k3.f42599f;
                c10668i3.f42594g = c10670k3.f42600g;
                c10668i3.f42606d = c10670k3.f42606d;
                C10670k c10670k4 = new C10670k(c10668i3);
                long j13 = c10670k4.f42604b;
                c10670k2 = c10670k3;
                C10668i c10668i4 = new C10668i(0);
                int i32 = c10670k4.f42603a;
                c10668i4.f42605c = i32;
                c10668i4.f42604b = j13;
                c10668i4.f42592e = i31;
                i13 = i11;
                C10669j c10669j = new C10669j(c10668i4);
                C10666g c10666g2 = new C10666g();
                c10666g2.f42605c = i32;
                c10666g2.f42604b = j13;
                c10666g2.f42589f = i31;
                C10667h c10667h2 = new C10667h(c10666g2);
                c10205n6.m19472d(c10205n6.m19471c(bArr4, c10670k4), bArr3);
                C10677r c10677rM21992a = AbstractC12485ka.m21992a(c10205n6, c10205n6.m19470b(c10670k4), c10669j);
                while (true) {
                    i14 = c10667h2.f42606d;
                    j11 = c10667h2.f42604b;
                    stack = this.f42571s;
                    boolean zIsEmpty = stack.isEmpty();
                    i15 = c10667h2.f42591f;
                    i16 = c10667h2.f42590e;
                    i17 = c10667h2.f42603a;
                    if (zIsEmpty || ((C10677r) stack.peek()).f42633a != c10677rM21992a.f42633a || ((C10677r) stack.peek()).f42633a == i29) {
                        break;
                    }
                    C10666g c10666g3 = new C10666g();
                    c10666g3.f42605c = i17;
                    c10666g3.f42604b = j11;
                    c10666g3.f42588e = i16;
                    c10666g3.f42589f = (i15 - 1) / 2;
                    c10666g3.f42606d = i14;
                    C10667h c10667h3 = new C10667h(c10666g3);
                    C10677r c10677rM21993b2 = AbstractC12485ka.m21993b(c10205n6, (C10677r) stack.pop(), c10677rM21992a, c10667h3);
                    c10677rM21992a = new C10677r(c10677rM21993b2.f42633a + 1, AbstractC12503la.m22010b(c10677rM21993b2.f42634b));
                    C10666g c10666g4 = new C10666g();
                    c10666g4.f42605c = c10667h3.f42603a;
                    c10666g4.f42604b = c10667h3.f42604b;
                    c10666g4.f42588e = c10667h3.f42590e + 1;
                    c10666g4.f42589f = c10667h3.f42591f;
                    c10666g4.f42606d = c10667h3.f42606d;
                    c10667h2 = new C10667h(c10666g4);
                }
                C10677r c10677r = c10662c2.f42574a;
                if (c10677r == null) {
                    c10662c2.f42574a = c10677rM21992a;
                    i12 = i21;
                } else {
                    i12 = i21;
                    if (c10677r.f42633a == c10677rM21992a.f42633a) {
                        C10666g c10666g5 = new C10666g();
                        c10666g5.f42605c = i17;
                        c10666g5.f42604b = j11;
                        c10666g5.f42588e = i16;
                        c10666g5.f42589f = (i15 - 1) / 2;
                        c10666g5.f42606d = i14;
                        c10677rM21992a = new C10677r(c10662c2.f42574a.f42633a + 1, AbstractC12503la.m22010b(AbstractC12485ka.m21993b(c10205n6, c10677r, c10677rM21992a, new C10667h(c10666g5)).f42634b));
                        c10662c2.f42574a = c10677rM21992a;
                    } else {
                        stack.push(c10677rM21992a);
                    }
                }
                if (c10662c2.f42574a.f42633a == i29) {
                    c10662c2.f42579f = true;
                } else {
                    c10662c2.f42576c = c10677rM21992a.f42633a;
                    c10662c2.f42577d++;
                }
            } else {
                c10670k2 = c10670k3;
                i12 = i21;
                i13 = i11;
            }
            i21 = i12 + 1;
            bArr3 = bArr;
            bArr4 = bArr2;
            c10670k3 = c10670k2;
            i11 = i13;
        }
        this.f42563L++;
    }

    public C10660a(C10660a c10660a) {
        this.f42565a = new C10205n6((C0371k) c10660a.f42565a.f41256a);
        this.f42566b = c10660a.f42566b;
        this.f42568d = c10660a.f42568d;
        ArrayList arrayList = new ArrayList();
        this.f42569e = arrayList;
        arrayList.addAll(c10660a.f42569e);
        this.f42570f = new TreeMap();
        for (Integer num : c10660a.f42570f.keySet()) {
            this.f42570f.put(num, (LinkedList) ((LinkedList) c10660a.f42570f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f42571s = stack;
        stack.addAll(c10660a.f42571s);
        this.f42567c = new ArrayList();
        Iterator it = c10660a.f42567c.iterator();
        while (it.hasNext()) {
            this.f42567c.add(((C10662c) it.next()).clone());
        }
        this.f42562H = new TreeMap((Map) c10660a.f42562H);
        this.f42563L = c10660a.f42563L;
        this.f42564M = c10660a.f42564M;
    }

    public C10660a(C10660a c10660a, C8783q c8783q, int i11) {
        this.f42565a = new C10205n6(i11 > 0 ? new C0371k(i11, c8783q) : new C0371k(c8783q));
        this.f42566b = c10660a.f42566b;
        this.f42568d = c10660a.f42568d;
        ArrayList arrayList = new ArrayList();
        this.f42569e = arrayList;
        arrayList.addAll(c10660a.f42569e);
        this.f42570f = new TreeMap();
        for (Integer num : c10660a.f42570f.keySet()) {
            this.f42570f.put(num, (LinkedList) ((LinkedList) c10660a.f42570f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f42571s = stack;
        stack.addAll(c10660a.f42571s);
        this.f42567c = new ArrayList();
        Iterator it = c10660a.f42567c.iterator();
        while (it.hasNext()) {
            this.f42567c.add(((C10662c) it.next()).clone());
        }
        this.f42562H = new TreeMap((Map) c10660a.f42562H);
        int i12 = c10660a.f42563L;
        this.f42563L = i12;
        this.f42564M = c10660a.f42564M;
        if (this.f42569e == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.f42570f == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.f42571s == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.f42567c == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (!AbstractC12503la.m22015g(this.f42566b, i12)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    public C10660a(C10660a c10660a, byte[] bArr, byte[] bArr2, C10670k c10670k) {
        this.f42565a = new C10205n6((C0371k) c10660a.f42565a.f41256a);
        this.f42566b = c10660a.f42566b;
        this.f42568d = c10660a.f42568d;
        ArrayList arrayList = new ArrayList();
        this.f42569e = arrayList;
        arrayList.addAll(c10660a.f42569e);
        this.f42570f = new TreeMap();
        for (Integer num : c10660a.f42570f.keySet()) {
            this.f42570f.put(num, (LinkedList) ((LinkedList) c10660a.f42570f.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f42571s = stack;
        stack.addAll(c10660a.f42571s);
        this.f42567c = new ArrayList();
        Iterator it = c10660a.f42567c.iterator();
        while (it.hasNext()) {
            this.f42567c.add(((C10662c) it.next()).clone());
        }
        this.f42562H = new TreeMap((Map) c10660a.f42562H);
        this.f42563L = c10660a.f42563L;
        this.f42564M = c10660a.f42564M;
        m20005b(bArr, bArr2, c10670k);
    }

    public C10660a(C10678s c10678s, byte[] bArr, byte[] bArr2, C10670k c10670k) {
        C10205n6 c10205n6 = new C10205n6(c10678s.f42643h);
        int i11 = c10678s.f42637b;
        this(c10205n6, i11, c10678s.f42638c, (1 << i11) - 1);
        m20004a(bArr, bArr2, c10670k);
    }
}
