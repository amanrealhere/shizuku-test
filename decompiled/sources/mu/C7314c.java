package mu;

import java.util.ListIterator;
import java.util.NoSuchElementException;
import p083d4.C3905q0;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: mu.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7314c extends C3905q0 implements ListIterator {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC7318e f30900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7314c(AbstractC7318e abstractC7318e, int i11) {
        super(6, abstractC7318e);
        this.f30900d = abstractC7318e;
        int iMo13558e = abstractC7318e.mo13558e();
        if (i11 < 0 || i11 > iMo13558e) {
            throw new IndexOutOfBoundsException(AbstractC6317a.m14163g(i11, iMo13558e, "index: ", ", size: "));
        }
        this.f20480b = i11;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20480b > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20480b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f20480b - 1;
        this.f20480b = i11;
        return this.f30900d.get(i11);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20480b - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
