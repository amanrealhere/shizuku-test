package p538x0;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: x0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C11584c extends AbstractC11582a {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f44820c = 0;

    /* JADX INFO: renamed from: d */
    public final Object f44821d;

    public C11584c(int i11, int i12, Object[] objArr) {
        super(i11, i12);
        this.f44821d = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f44820c) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f44821d;
                int i11 = this.f44818a;
                this.f44818a = i11 + 1;
                return objArr[i11];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f44818a++;
                return this.f44821d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f44820c) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                Object[] objArr = (Object[]) this.f44821d;
                int i11 = this.f44818a - 1;
                this.f44818a = i11;
                return objArr[i11];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f44818a--;
                return this.f44821d;
        }
    }

    public C11584c(int i11, Object obj) {
        super(i11, 1);
        this.f44821d = obj;
    }
}
