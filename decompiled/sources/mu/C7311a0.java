package mu;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import p534wx.C11554b;
import p534wx.C11568p;

/* JADX INFO: renamed from: mu.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7311a0 implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30895a;

    /* JADX INFO: renamed from: b */
    public final Iterator f30896b;

    /* JADX INFO: renamed from: c */
    public int f30897c;

    public C7311a0(Iterator iterator) {
        this.f30895a = 0;
        AbstractC6405j.m14278f(iterator, "iterator");
        this.f30896b = iterator;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.f30895a) {
            case 0:
                return this.f30896b.hasNext();
            case 1:
                break;
            default:
                return this.f30897c > 0 && this.f30896b.hasNext();
        }
        while (true) {
            int i11 = this.f30897c;
            it = this.f30896b;
            if (i11 > 0 && it.hasNext()) {
                it.next();
                this.f30897c--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.f30895a) {
            case 0:
                int i11 = this.f30897c;
                this.f30897c = i11 + 1;
                if (i11 >= 0) {
                    return new C7343z(i11, this.f30896b.next());
                }
                AbstractC7333p.m15785o();
                throw null;
            case 1:
                break;
            default:
                int i12 = this.f30897c;
                if (i12 == 0) {
                    throw new NoSuchElementException();
                }
                this.f30897c = i12 - 1;
                return this.f30896b.next();
        }
        while (true) {
            int i13 = this.f30897c;
            it = this.f30896b;
            if (i13 > 0 && it.hasNext()) {
                it.next();
                this.f30897c--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f30895a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C7311a0(C11568p c11568p) {
        this.f30895a = 2;
        this.f30897c = 2;
        this.f30896b = c11568p.f44685a.iterator();
    }

    public C7311a0(C11554b c11554b) {
        this.f30895a = 1;
        this.f30896b = c11554b.f44656a.iterator();
        this.f30897c = c11554b.f44657b;
    }
}
