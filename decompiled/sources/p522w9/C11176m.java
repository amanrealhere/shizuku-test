package p522w9;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: w9.m */
/* JADX INFO: loaded from: classes.dex */
public final class C11176m extends C11101i implements ListIterator {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11195n f44004e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11176m(C11195n c11195n) {
        super(c11195n);
        this.f44004e = c11195n;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C11195n c11195n = this.f44004e;
        boolean zIsEmpty = c11195n.isEmpty();
        m20406a();
        ((ListIterator) this.f43909b).add(obj);
        if (zIsEmpty) {
            c11195n.m20494e();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        m20406a();
        return ((ListIterator) this.f43909b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        m20406a();
        return ((ListIterator) this.f43909b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m20406a();
        return ((ListIterator) this.f43909b).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        m20406a();
        return ((ListIterator) this.f43909b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m20406a();
        ((ListIterator) this.f43909b).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11176m(C11195n c11195n, int i11) {
        super(c11195n, ((List) c11195n.f44031c).listIterator(i11));
        this.f44004e = c11195n;
    }
}
