package p490ux;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import p024b1.C0974d;
import p083d4.C3905q0;
import p570y0.AbstractC12199l;
import p570y0.C12192e;
import p570y0.C12201n;

/* JADX INFO: renamed from: ux.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10483f implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41935a = 1;

    /* JADX INFO: renamed from: b */
    public final Object f41936b;

    public C10483f(Object[] array) {
        AbstractC6405j.m14278f(array, "array");
        this.f41936b = AbstractC6405j.m14280h(array);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f41935a) {
            case 0:
                return ((C3905q0) this.f41936b).hasNext();
            default:
                return ((C12192e) this.f41936b).f46167c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f41935a) {
            case 0:
                return ((C3905q0) this.f41936b).next();
            default:
                return (Map.Entry) ((C12192e) this.f41936b).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f41935a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                ((C12192e) this.f41936b).remove();
                return;
        }
    }

    public C10483f(C0974d c0974d) {
        AbstractC12199l[] abstractC12199lArr = new AbstractC12199l[8];
        for (int i11 = 0; i11 < 8; i11++) {
            abstractC12199lArr[i11] = new C12201n(this);
        }
        this.f41936b = new C12192e(c0974d, abstractC12199lArr);
    }
}
