package p538x0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: x0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C11588g extends AbstractC11582a {

    /* JADX INFO: renamed from: c */
    public final C11586e f44836c;

    /* JADX INFO: renamed from: d */
    public int f44837d;

    /* JADX INFO: renamed from: e */
    public C11590i f44838e;

    /* JADX INFO: renamed from: f */
    public int f44839f;

    public C11588g(C11586e c11586e, int i11) {
        super(i11, c11586e.f44826H);
        this.f44836c = c11586e;
        this.f44837d = c11586e.m20887k();
        this.f44839f = -1;
        m20899b();
    }

    /* JADX INFO: renamed from: a */
    public final void m20898a() {
        if (this.f44837d != this.f44836c.m20887k()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p538x0.AbstractC11582a, java.util.ListIterator
    public final void add(Object obj) {
        m20898a();
        int i11 = this.f44818a;
        C11586e c11586e = this.f44836c;
        c11586e.add(i11, obj);
        this.f44818a++;
        this.f44819b = c11586e.mo15650e();
        this.f44837d = c11586e.m20887k();
        this.f44839f = -1;
        m20899b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: b */
    public final void m20899b() {
        C11586e c11586e = this.f44836c;
        Object[] objArr = c11586e.f44832f;
        if (objArr == null) {
            this.f44838e = null;
            return;
        }
        int i11 = (c11586e.f44826H - 1) & (-32);
        int i12 = this.f44818a;
        if (i12 > i11) {
            i12 = i11;
        }
        int i13 = (c11586e.f44830d / 5) + 1;
        C11590i c11590i = this.f44838e;
        if (c11590i == null) {
            this.f44838e = new C11590i(objArr, i12, i11, i13);
            return;
        }
        c11590i.f44818a = i12;
        c11590i.f44819b = i11;
        c11590i.f44842c = i13;
        if (c11590i.f44843d.length < i13) {
            c11590i.f44843d = new Object[i13];
        }
        c11590i.f44843d[0] = objArr;
        ?? r1 = i12 == i11 ? 1 : 0;
        c11590i.f44844e = r1;
        c11590i.m20901b(i12 - r1, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m20898a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f44818a;
        this.f44839f = i11;
        C11590i c11590i = this.f44838e;
        C11586e c11586e = this.f44836c;
        if (c11590i == null) {
            Object[] objArr = c11586e.f44833s;
            this.f44818a = i11 + 1;
            return objArr[i11];
        }
        if (c11590i.hasNext()) {
            this.f44818a++;
            return c11590i.next();
        }
        Object[] objArr2 = c11586e.f44833s;
        int i12 = this.f44818a;
        this.f44818a = i12 + 1;
        return objArr2[i12 - c11590i.f44819b];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m20898a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i11 = this.f44818a;
        this.f44839f = i11 - 1;
        C11590i c11590i = this.f44838e;
        C11586e c11586e = this.f44836c;
        if (c11590i == null) {
            Object[] objArr = c11586e.f44833s;
            int i12 = i11 - 1;
            this.f44818a = i12;
            return objArr[i12];
        }
        int i13 = c11590i.f44819b;
        if (i11 <= i13) {
            this.f44818a = i11 - 1;
            return c11590i.previous();
        }
        Object[] objArr2 = c11586e.f44833s;
        int i14 = i11 - 1;
        this.f44818a = i14;
        return objArr2[i14 - i13];
    }

    @Override // p538x0.AbstractC11582a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m20898a();
        int i11 = this.f44839f;
        if (i11 == -1) {
            throw new IllegalStateException();
        }
        C11586e c11586e = this.f44836c;
        c11586e.mo15651f(i11);
        int i12 = this.f44839f;
        if (i12 < this.f44818a) {
            this.f44818a = i12;
        }
        this.f44819b = c11586e.mo15650e();
        this.f44837d = c11586e.m20887k();
        this.f44839f = -1;
        m20899b();
    }

    @Override // p538x0.AbstractC11582a, java.util.ListIterator
    public final void set(Object obj) {
        m20898a();
        int i11 = this.f44839f;
        if (i11 == -1) {
            throw new IllegalStateException();
        }
        C11586e c11586e = this.f44836c;
        c11586e.set(i11, obj);
        this.f44837d = c11586e.m20887k();
        m20899b();
    }
}
