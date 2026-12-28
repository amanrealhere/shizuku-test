package p522w9;

import java.util.AbstractMap;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p578y9.AbstractC12576pb;
import p578y9.C12456j;

/* JADX INFO: renamed from: w9.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11326u implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f44183a = 0;

    /* JADX INFO: renamed from: b */
    public int f44184b;

    /* JADX INFO: renamed from: c */
    public int f44185c;

    /* JADX INFO: renamed from: d */
    public int f44186d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractMap f44187e;

    public AbstractC11326u(C11380x c11380x) {
        this.f44187e = c11380x;
        this.f44184b = c11380x.f44260e;
        this.f44185c = c11380x.isEmpty() ? -1 : 0;
        this.f44186d = -1;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo20543a(int i11);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f44183a) {
            case 0:
                return this.f44185c >= 0;
            default:
                return this.f44185c >= 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f44183a) {
            case 0:
                C11380x c11380x = (C11380x) this.f44187e;
                if (c11380x.f44260e != this.f44184b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i11 = this.f44185c;
                this.f44186d = i11;
                Object objMo20543a = mo20543a(i11);
                int i12 = this.f44185c + 1;
                if (i12 >= c11380x.f44261f) {
                    i12 = -1;
                }
                this.f44185c = i12;
                return objMo20543a;
            default:
                C12456j c12456j = (C12456j) this.f44187e;
                if (c12456j.f46755e != this.f44184b) {
                    throw new ConcurrentModificationException();
                }
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i13 = this.f44185c;
                this.f44186d = i13;
                Object objMo20543a2 = mo20543a(i13);
                int i14 = this.f44185c + 1;
                if (i14 >= c12456j.f46756f) {
                    i14 = -1;
                }
                this.f44185c = i14;
                return objMo20543a2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f44183a) {
            case 0:
                C11380x c11380x = (C11380x) this.f44187e;
                if (c11380x.f44260e != this.f44184b) {
                    throw new ConcurrentModificationException();
                }
                AbstractC12576pb.m22091c("no calls to next() since the last call to remove()", this.f44186d >= 0);
                this.f44184b += 32;
                c11380x.remove(c11380x.m20641b()[this.f44186d]);
                this.f44185c--;
                this.f44186d = -1;
                return;
            default:
                C12456j c12456j = (C12456j) this.f44187e;
                int i11 = c12456j.f46755e;
                int i12 = this.f44184b;
                if (i11 != i12) {
                    throw new ConcurrentModificationException();
                }
                int i13 = this.f44186d;
                if (!(i13 >= 0)) {
                    throw new IllegalStateException("no calls to next() since the last call to remove()");
                }
                this.f44184b = i12 + 32;
                c12456j.remove(c12456j.m21969b()[i13]);
                this.f44185c--;
                this.f44186d = -1;
                return;
        }
    }

    public AbstractC11326u(C12456j c12456j) {
        this.f44187e = c12456j;
        this.f44184b = c12456j.f46755e;
        this.f44185c = c12456j.isEmpty() ? -1 : 0;
        this.f44186d = -1;
    }
}
