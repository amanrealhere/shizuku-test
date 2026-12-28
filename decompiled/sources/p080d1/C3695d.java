package p080d1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.C7339v;
import p450t0.C9629d;
import p492v0.C10631f;
import p600z.AbstractC12936e0;
import p600z.C12958y;

/* JADX INFO: renamed from: d1.d */
/* JADX INFO: loaded from: classes.dex */
public class C3695d extends AbstractC3702h {

    /* JADX INFO: renamed from: n */
    public static final int[] f19800n = new int[0];

    /* JADX INFO: renamed from: e */
    public final Function1 f19801e;

    /* JADX INFO: renamed from: f */
    public final Function1 f19802f;

    /* JADX INFO: renamed from: g */
    public int f19803g;

    /* JADX INFO: renamed from: h */
    public C12958y f19804h;

    /* JADX INFO: renamed from: i */
    public ArrayList f19805i;

    /* JADX INFO: renamed from: j */
    public C3707m f19806j;

    /* JADX INFO: renamed from: k */
    public int[] f19807k;

    /* JADX INFO: renamed from: l */
    public int f19808l;

    /* JADX INFO: renamed from: m */
    public boolean f19809m;

    public C3695d(int i11, C3707m c3707m, Function1 function1, Function1 function2) {
        super(i11, c3707m);
        this.f19801e = function1;
        this.f19802f = function2;
        this.f19806j = C3707m.f19846e;
        this.f19807k = f19800n;
        this.f19808l = 1;
    }

    /* JADX INFO: renamed from: A */
    public void mo10927A(C12958y c12958y) {
        this.f19804h = c12958y;
    }

    /* JADX INFO: renamed from: B */
    public C3695d mo10920B(Function1 function1, Function1 function2) {
        C3697e c3697e;
        if (this.f19832c) {
            C9629d.m18756N("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f19809m && this.f19833d < 0) {
            C9629d.m18757O("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        m10940z(mo10943d());
        Object obj = AbstractC3709o.f19855b;
        synchronized (obj) {
            int i11 = AbstractC3709o.f19857d;
            AbstractC3709o.f19857d = i11 + 1;
            AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(i11);
            C3707m c3707mMo10944e = mo10944e();
            mo10946r(c3707mMo10944e.m10959k(i11));
            c3697e = new C3697e(i11, AbstractC3709o.m10964e(c3707mMo10944e, mo10943d() + 1, i11), AbstractC3709o.m10971l(function1, mo10929f(), true), AbstractC3709o.m10961b(function2, mo10932i()), this);
        }
        if (this.f19809m || this.f19832c) {
            return c3697e;
        }
        int iMo10943d = mo10943d();
        synchronized (obj) {
            int i12 = AbstractC3709o.f19857d;
            AbstractC3709o.f19857d = i12 + 1;
            mo10945q(i12);
            AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(mo10943d());
        }
        mo10946r(AbstractC3709o.m10964e(mo10944e(), iMo10943d + 1, mo10943d()));
        return c3697e;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: b */
    public final void mo10928b() {
        AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10956f(mo10943d()).m10955e(this.f19806j);
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: c */
    public void mo10921c() {
        if (this.f19832c) {
            return;
        }
        this.f19832c = true;
        synchronized (AbstractC3709o.f19855b) {
            int i11 = this.f19833d;
            if (i11 >= 0) {
                AbstractC3709o.m10980u(i11);
                this.f19833d = -1;
            }
        }
        mo10923l();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: g */
    public boolean mo10930g() {
        return false;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: h */
    public int mo10931h() {
        return this.f19803g;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: i */
    public Function1 mo10932i() {
        return this.f19802f;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: k */
    public void mo10922k() {
        this.f19808l++;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x007a A[LOOP:0: B:15:0x002b->B:32:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0083 A[EDGE_INSN: B:40:0x0083->B:35:0x0083 BREAK  A[LOOP:0: B:15:0x002b->B:32:0x007a], SYNTHETIC] */
    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: l */
    public void mo10923l() {
        int i11 = this.f19808l;
        if (i11 <= 0) {
            C9629d.m18756N("no pending nested snapshots");
            throw null;
        }
        int i12 = i11 - 1;
        this.f19808l = i12;
        if (i12 != 0 || this.f19809m) {
            return;
        }
        C12958y c12958yMo10937w = mo10937w();
        if (c12958yMo10937w != null) {
            if (this.f19809m) {
                C9629d.m18757O("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            mo10927A(null);
            int iMo10943d = mo10943d();
            Object[] objArr = c12958yMo10937w.f47928b;
            long[] jArr = c12958yMo10937w.f47927a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j11 = jArr[i13];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i13 != length) {
                            break;
                            break;
                        }
                        i13++;
                    } else {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        for (int i15 = 0; i15 < i14; i15++) {
                            if ((255 & j11) < 128) {
                                for (AbstractC3692b0 abstractC3692b0Mo10984e = ((InterfaceC3720z) objArr[(i13 << 3) + i15]).mo10984e(); abstractC3692b0Mo10984e != null; abstractC3692b0Mo10984e = abstractC3692b0Mo10984e.f19797b) {
                                    int i16 = abstractC3692b0Mo10984e.f19796a;
                                    if (i16 == iMo10943d || AbstractC7332o.m15710A(this.f19806j, Integer.valueOf(i16))) {
                                        abstractC3692b0Mo10984e.f19796a = 0;
                                    }
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i14 != 8) {
                            break;
                        } else if (i13 != length) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
        }
        m10949a();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: m */
    public void mo10924m() {
        if (this.f19809m || this.f19832c) {
            return;
        }
        m10936u();
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: n */
    public void mo10933n(InterfaceC3720z interfaceC3720z) {
        C12958y c12958yMo10937w = mo10937w();
        if (c12958yMo10937w == null) {
            int i11 = AbstractC12936e0.f47852a;
            c12958yMo10937w = new C12958y();
            mo10927A(c12958yMo10937w);
        }
        c12958yMo10937w.m22495a(interfaceC3720z);
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: o */
    public final void mo10934o() {
        int length = this.f19807k.length;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC3709o.m10980u(this.f19807k[i11]);
        }
        int i12 = this.f19833d;
        if (i12 >= 0) {
            AbstractC3709o.m10980u(i12);
            this.f19833d = -1;
        }
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: s */
    public void mo10935s(int i11) {
        this.f19803g = i11;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: t */
    public AbstractC3702h mo10925t(Function1 function1) {
        C3699f c3699f;
        if (this.f19832c) {
            C9629d.m18756N("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f19809m && this.f19833d < 0) {
            C9629d.m18757O("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iMo10943d = mo10943d();
        m10940z(mo10943d());
        Object obj = AbstractC3709o.f19855b;
        synchronized (obj) {
            int i11 = AbstractC3709o.f19857d;
            AbstractC3709o.f19857d = i11 + 1;
            AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(i11);
            c3699f = new C3699f(i11, AbstractC3709o.m10964e(mo10944e(), iMo10943d + 1, i11), AbstractC3709o.m10971l(function1, mo10929f(), true), this);
        }
        if (this.f19809m || this.f19832c) {
            return c3699f;
        }
        int iMo10943d2 = mo10943d();
        synchronized (obj) {
            int i12 = AbstractC3709o.f19857d;
            AbstractC3709o.f19857d = i12 + 1;
            mo10945q(i12);
            AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(mo10943d());
        }
        mo10946r(AbstractC3709o.m10964e(mo10944e(), iMo10943d2 + 1, mo10943d()));
        return c3699f;
    }

    /* JADX INFO: renamed from: u */
    public final void m10936u() {
        m10940z(mo10943d());
        if (this.f19809m || this.f19832c) {
            return;
        }
        int iMo10943d = mo10943d();
        synchronized (AbstractC3709o.f19855b) {
            int i11 = AbstractC3709o.f19857d;
            AbstractC3709o.f19857d = i11 + 1;
            mo10945q(i11);
            AbstractC3709o.f19856c = AbstractC3709o.f19856c.m10959k(mo10943d());
        }
        mo10946r(AbstractC3709o.m10964e(mo10944e(), iMo10943d + 1, mo10943d()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015e A[EDGE_INSN: B:101:0x015e->B:77:0x015e BREAK  A[LOOP:4: B:66:0x012f->B:76:0x015b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011c A[Catch: all -> 0x0112, LOOP:2: B:48:0x00ea->B:60:0x011c, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x015b A[Catch: all -> 0x0112, LOOP:4: B:66:0x012f->B:76:0x015b, LOOP_END, TryCatch #0 {all -> 0x0112, blocks: (B:43:0x00ce, B:45:0x00de, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0106, B:57:0x0114, B:63:0x0125, B:66:0x012f, B:68:0x0139, B:70:0x0143, B:72:0x0149, B:73:0x0153, B:76:0x015b, B:77:0x015e, B:79:0x0162, B:81:0x0169, B:82:0x0175, B:60:0x011c), top: B:90:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0123 A[EDGE_INSN: B:96:0x0123->B:62:0x0123 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX INFO: renamed from: v */
    public AbstractC3715u mo10926v() {
        HashMap mapM10962c;
        C12958y c12958y;
        ?? r5;
        long j11;
        long j12;
        C12958y c12958yMo10937w = mo10937w();
        if (c12958yMo10937w != null) {
            AtomicReference atomicReference = AbstractC3709o.f19862i;
            mapM10962c = AbstractC3709o.m10962c((C3695d) atomicReference.get(), this, AbstractC3709o.f19856c.m10956f(((C3693c) atomicReference.get()).f19831b));
        } else {
            mapM10962c = null;
        }
        C7339v c7339v = C7339v.f30921a;
        synchronized (AbstractC3709o.f19855b) {
            try {
                AbstractC3709o.m10963d(this);
                if (c12958yMo10937w == null || c12958yMo10937w.f47930d == 0) {
                    mo10928b();
                    C3693c c3693c = (C3693c) AbstractC3709o.f19862i.get();
                    AbstractC3709o.m10981v(c3693c, C3708n.f19852d);
                    c12958y = c3693c.f19804h;
                    if (c12958y == null || !c12958y.m22502h()) {
                        c12958y = null;
                        r5 = c7339v;
                    } else {
                        r5 = AbstractC3709o.f19860g;
                    }
                } else {
                    C3693c c3693c2 = (C3693c) AbstractC3709o.f19862i.get();
                    AbstractC3715u abstractC3715uM10939y = m10939y(AbstractC3709o.f19857d, mapM10962c, AbstractC3709o.f19856c.m10956f(c3693c2.f19831b));
                    if (!abstractC3715uM10939y.equals(C3704j.f19834b)) {
                        return abstractC3715uM10939y;
                    }
                    mo10928b();
                    AbstractC3709o.m10981v(c3693c2, C3708n.f19852d);
                    c12958y = c3693c2.f19804h;
                    mo10927A(null);
                    c3693c2.f19804h = null;
                    r5 = AbstractC3709o.f19860g;
                }
                this.f19809m = true;
                if (c12958y != null) {
                    C10631f c10631f = new C10631f(c12958y);
                    if (!c12958y.m22501g()) {
                        int size = r5.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            ((Function2) r5.get(i11)).invoke(c10631f, this);
                        }
                    }
                }
                if (c12958yMo10937w != null && c12958yMo10937w.m22502h()) {
                    C10631f c10631f2 = new C10631f(c12958yMo10937w);
                    int size2 = r5.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        ((Function2) r5.get(i12)).invoke(c10631f2, this);
                    }
                }
                synchronized (AbstractC3709o.f19855b) {
                    try {
                        mo10934o();
                        AbstractC3709o.m10966g();
                        if (c12958y != null) {
                            Object[] objArr = c12958y.f47928b;
                            long[] jArr = c12958y.f47927a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i13 = 0;
                                j11 = 128;
                                while (true) {
                                    long j13 = jArr[i13];
                                    j12 = 255;
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i13 != length) {
                                            break;
                                            break;
                                        }
                                        i13++;
                                    } else {
                                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                                        for (int i15 = 0; i15 < i14; i15++) {
                                            if ((j13 & 255) < 128) {
                                                AbstractC3709o.m10976q((InterfaceC3720z) objArr[(i13 << 3) + i15]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i14 != 8) {
                                            break;
                                        }
                                        if (i13 != length) {
                                            break;
                                        }
                                        i13++;
                                    }
                                }
                            } else {
                                j11 = 128;
                                j12 = 255;
                            }
                        } else {
                            j11 = 128;
                            j12 = 255;
                        }
                        if (c12958yMo10937w != null) {
                            Object[] objArr2 = c12958yMo10937w.f47928b;
                            long[] jArr2 = c12958yMo10937w.f47927a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    long j14 = jArr2[i16];
                                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i16 != length2) {
                                            break;
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                        for (int i18 = 0; i18 < i17; i18++) {
                                            if ((j14 & j12) < j11) {
                                                AbstractC3709o.m10976q((InterfaceC3720z) objArr2[(i16 << 3) + i18]);
                                            }
                                            j14 >>= 8;
                                        }
                                        if (i17 != 8) {
                                            break;
                                        }
                                        if (i16 != length2) {
                                            break;
                                        }
                                        i16++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.f19805i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i19 = 0; i19 < size3; i19++) {
                                AbstractC3709o.m10976q((InterfaceC3720z) arrayList.get(i19));
                            }
                        }
                        this.f19805i = null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return C3704j.f19834b;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public C12958y mo10937w() {
        return this.f19804h;
    }

    @Override // p080d1.AbstractC3702h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Function1 mo10929f() {
        return this.f19801e;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x0152  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0182 A[LOOP:3: B:74:0x0180->B:75:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0193  */
    /* JADX WARN: Code duplicated, block: B:83:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final AbstractC3715u m10939y(int i11, HashMap map, C3707m c3707m) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListM15744f0;
        ArrayList arrayList3;
        int size;
        int i12;
        ArrayList arrayList4;
        int size2;
        int i13;
        InterfaceC3720z interfaceC3720z;
        AbstractC3692b0 abstractC3692b0;
        C3707m c3707m2;
        Object[] objArr;
        long[] jArr;
        C3707m c3707m3;
        Object[] objArr2;
        long[] jArr2;
        int i14;
        int i15;
        AbstractC3692b0 abstractC3692b0M10978s;
        AbstractC3692b0 abstractC3692b0Mo11005f;
        C3707m c3707mM10958j = mo10944e().m10959k(mo10943d()).m10958j(this.f19806j);
        C12958y c12958yMo10937w = mo10937w();
        AbstractC6405j.m14275c(c12958yMo10937w);
        Object[] objArr3 = c12958yMo10937w.f47928b;
        long[] jArr3 = c12958yMo10937w.f47927a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i16 = 0;
            arrayList3 = null;
            arrayListM15744f0 = null;
            while (true) {
                long j11 = jArr3[i16];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8;
                    int i18 = 8 - ((~(i16 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j11 & 255) < 128) {
                            InterfaceC3720z interfaceC3720z2 = (InterfaceC3720z) objArr3[(i16 << 3) + i19];
                            i15 = i17;
                            AbstractC3692b0 abstractC3692b0Mo10984e = interfaceC3720z2.mo10984e();
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i14 = i19;
                            AbstractC3692b0 abstractC3692b0M10978s2 = AbstractC3709o.m10978s(abstractC3692b0Mo10984e, i11, c3707m);
                            if (abstractC3692b0M10978s2 == null || (abstractC3692b0M10978s = AbstractC3709o.m10978s(abstractC3692b0Mo10984e, mo10943d(), c3707mM10958j)) == null) {
                                c3707m3 = c3707mM10958j;
                            } else {
                                c3707m3 = c3707mM10958j;
                                if (abstractC3692b0M10978s.f19796a != 1 && !abstractC3692b0M10978s2.equals(abstractC3692b0M10978s)) {
                                    AbstractC3692b0 abstractC3692b0M10978s3 = AbstractC3709o.m10978s(abstractC3692b0Mo10984e, mo10943d(), mo10944e());
                                    if (abstractC3692b0M10978s3 == null) {
                                        AbstractC3709o.m10977r();
                                        throw null;
                                    }
                                    if (map == null || (abstractC3692b0Mo11005f = (AbstractC3692b0) map.get(abstractC3692b0M10978s2)) == null) {
                                        abstractC3692b0Mo11005f = interfaceC3720z2.mo11005f(abstractC3692b0M10978s, abstractC3692b0M10978s2, abstractC3692b0M10978s3);
                                    }
                                    if (abstractC3692b0Mo11005f == null) {
                                        return new C3703i();
                                    }
                                    if (!abstractC3692b0Mo11005f.equals(abstractC3692b0M10978s3)) {
                                        if (abstractC3692b0Mo11005f.equals(abstractC3692b0M10978s2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new Pair(interfaceC3720z2, abstractC3692b0M10978s2.mo10919b()));
                                            if (arrayListM15744f0 == null) {
                                                arrayListM15744f0 = new ArrayList();
                                            }
                                            arrayListM15744f0.add(interfaceC3720z2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!abstractC3692b0Mo11005f.equals(abstractC3692b0M10978s) ? new Pair(interfaceC3720z2, abstractC3692b0Mo11005f) : new Pair(interfaceC3720z2, abstractC3692b0M10978s.mo10919b()));
                                        }
                                    }
                                }
                            }
                        } else {
                            c3707m3 = c3707mM10958j;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i14 = i19;
                            i15 = i17;
                        }
                        j11 >>= i15;
                        i19 = i14 + 1;
                        i17 = i15;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        c3707mM10958j = c3707m3;
                    }
                    c3707m2 = c3707mM10958j;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i18 != i17) {
                        break;
                    }
                } else {
                    c3707m2 = c3707mM10958j;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i16 != length) {
                    i16++;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    c3707mM10958j = c3707m2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListM15744f0;
                }
            }
            if (arrayList3 != null) {
                m10936u();
                size2 = arrayList3.size();
                for (i13 = 0; i13 < size2; i13++) {
                    Pair pair = (Pair) arrayList3.get(i13);
                    interfaceC3720z = (InterfaceC3720z) pair.f28131a;
                    abstractC3692b0 = (AbstractC3692b0) pair.f28132b;
                    abstractC3692b0.f19796a = mo10943d();
                    synchronized (AbstractC3709o.f19855b) {
                        abstractC3692b0.f19797b = interfaceC3720z.mo10984e();
                        interfaceC3720z.mo10985h(abstractC3692b0);
                    }
                }
            }
            if (arrayListM15744f0 != null) {
                size = arrayListM15744f0.size();
                for (i12 = 0; i12 < size; i12++) {
                    c12958yMo10937w.m22504j((InterfaceC3720z) arrayListM15744f0.get(i12));
                }
                arrayList4 = this.f19805i;
                if (arrayList4 != null) {
                    arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList4, arrayListM15744f0);
                }
                this.f19805i = arrayListM15744f0;
            }
            return C3704j.f19834b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayList3 = arrayList2;
        arrayListM15744f0 = arrayList;
        if (arrayList3 != null) {
            m10936u();
            size2 = arrayList3.size();
            while (i13 < size2) {
                Pair pair2 = (Pair) arrayList3.get(i13);
                interfaceC3720z = (InterfaceC3720z) pair2.f28131a;
                abstractC3692b0 = (AbstractC3692b0) pair2.f28132b;
                abstractC3692b0.f19796a = mo10943d();
                synchronized (AbstractC3709o.f19855b) {
                    abstractC3692b0.f19797b = interfaceC3720z.mo10984e();
                    interfaceC3720z.mo10985h(abstractC3692b0);
                }
            }
        }
        if (arrayListM15744f0 != null) {
            size = arrayListM15744f0.size();
            while (i12 < size) {
                c12958yMo10937w.m22504j((InterfaceC3720z) arrayListM15744f0.get(i12));
            }
            arrayList4 = this.f19805i;
            if (arrayList4 != null) {
                arrayListM15744f0 = AbstractC7332o.m15744f0(arrayList4, arrayListM15744f0);
            }
            this.f19805i = arrayListM15744f0;
        }
        return C3704j.f19834b;
    }

    /* JADX INFO: renamed from: z */
    public final void m10940z(int i11) {
        synchronized (AbstractC3709o.f19855b) {
            this.f19806j = this.f19806j.m10959k(i11);
        }
    }
}
