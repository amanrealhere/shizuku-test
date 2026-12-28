package p566xx;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import p200hv.C5479h;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: xx.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C12152b implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public int f46093a = -1;

    /* JADX INFO: renamed from: b */
    public int f46094b;

    /* JADX INFO: renamed from: c */
    public int f46095c;

    /* JADX INFO: renamed from: d */
    public C5479h f46096d;

    /* JADX INFO: renamed from: e */
    public int f46097e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C12153c f46098f;

    public C12152b(C12153c c12153c) {
        this.f46098f = c12153c;
        int iM20596c = AbstractC11346v1.m20596c(0, 0, c12153c.f46099a.length());
        this.f46094b = iM20596c;
        this.f46095c = iM20596c;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX INFO: renamed from: a */
    public final void m21629a() {
        Pair pair;
        int i11 = this.f46095c;
        if (i11 < 0) {
            this.f46093a = 0;
            this.f46096d = null;
            return;
        }
        C12153c c12153c = this.f46098f;
        int i12 = c12153c.f46100b;
        if (i12 > 0) {
            int i13 = this.f46097e + 1;
            this.f46097e = i13;
            if (i13 >= i12) {
                this.f46096d = new C5479h(this.f46094b, AbstractC12165o.m21676w(c12153c.f46099a), 1);
                this.f46095c = -1;
            } else if (i11 > c12153c.f46099a.length() && (pair = (Pair) c12153c.f46101c.invoke(c12153c.f46099a, Integer.valueOf(this.f46095c))) != null) {
                int iIntValue = ((Number) pair.f28131a).intValue();
                int iIntValue2 = ((Number) pair.f28132b).intValue();
                this.f46096d = AbstractC11346v1.m20600g(this.f46094b, iIntValue);
                int i14 = iIntValue + iIntValue2;
                this.f46094b = i14;
                this.f46095c = i14 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f46096d = new C5479h(this.f46094b, AbstractC12165o.m21676w(c12153c.f46099a), 1);
                this.f46095c = -1;
            }
        } else if (i11 > c12153c.f46099a.length()) {
            this.f46096d = new C5479h(this.f46094b, AbstractC12165o.m21676w(c12153c.f46099a), 1);
            this.f46095c = -1;
        } else {
            int iIntValue3 = ((Number) pair.f28131a).intValue();
            int iIntValue4 = ((Number) pair.f28132b).intValue();
            this.f46096d = AbstractC11346v1.m20600g(this.f46094b, iIntValue3);
            int i15 = iIntValue3 + iIntValue4;
            this.f46094b = i15;
            this.f46095c = i15 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f46093a = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f46093a == -1) {
            m21629a();
        }
        return this.f46093a == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f46093a == -1) {
            m21629a();
        }
        if (this.f46093a == 0) {
            throw new NoSuchElementException();
        }
        C5479h c5479h = this.f46096d;
        AbstractC6405j.m14276d(c5479h, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f46096d = null;
        this.f46093a = -1;
        return c5479h;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
