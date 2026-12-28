package p538x0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: x0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C11587f extends AbstractC11582a {

    /* JADX INFO: renamed from: c */
    public final Object[] f44834c;

    /* JADX INFO: renamed from: d */
    public final C11590i f44835d;

    public C11587f(int i11, int i12, int i13, Object[] objArr, Object[] objArr2) {
        super(i11, i12);
        this.f44834c = objArr2;
        int i14 = (i12 - 1) & (-32);
        this.f44835d = new C11590i(objArr, i11 > i14 ? i14 : i11, i14, i13);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C11590i c11590i = this.f44835d;
        if (c11590i.hasNext()) {
            this.f44818a++;
            return c11590i.next();
        }
        int i11 = this.f44818a;
        this.f44818a = i11 + 1;
        return this.f44834c[i11 - c11590i.f44819b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f44818a;
        C11590i c11590i = this.f44835d;
        int i12 = c11590i.f44819b;
        if (i11 <= i12) {
            this.f44818a = i11 - 1;
            return c11590i.previous();
        }
        int i13 = i11 - 1;
        this.f44818a = i13;
        return this.f44834c[i13 - i12];
    }
}
