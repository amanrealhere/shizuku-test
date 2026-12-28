package p578y9;

import java.util.List;
import java.util.ListIterator;
import p522w9.C11195n;

/* JADX INFO: renamed from: y9.d */
/* JADX INFO: loaded from: classes.dex */
public final class C12349d extends C12313b implements ListIterator {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C11195n f46650e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12349d(C11195n c11195n) {
        super(c11195n);
        this.f46650e = c11195n;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        C11195n c11195n = this.f46650e;
        boolean zIsEmpty = c11195n.isEmpty();
        m21844a();
        ((ListIterator) this.f46619b).add(obj);
        if (zIsEmpty) {
            c11195n.m20494e();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        m21844a();
        return ((ListIterator) this.f46619b).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        m21844a();
        return ((ListIterator) this.f46619b).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m21844a();
        return ((ListIterator) this.f46619b).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        m21844a();
        return ((ListIterator) this.f46619b).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        m21844a();
        ((ListIterator) this.f46619b).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12349d(C11195n c11195n, int i11) {
        super(c11195n, ((List) c11195n.f44031c).listIterator(i11));
        this.f46650e = c11195n;
    }
}
