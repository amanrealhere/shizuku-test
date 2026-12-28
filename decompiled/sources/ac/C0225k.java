package ac;

import androidx.datastore.preferences.protobuf.C0356f;
import com.sec.spac.shaded.google.protobuf.AbstractC3450g;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p475ub.C10339a0;
import p511vw.C10846w;

/* JADX INFO: renamed from: ac.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0225k implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f684a;

    /* JADX INFO: renamed from: b */
    public int f685b;

    /* JADX INFO: renamed from: c */
    public int f686c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f687d;

    public C0225k(AbstractC3450g abstractC3450g) {
        this.f684a = 2;
        this.f687d = abstractC3450g;
        this.f685b = 0;
        this.f686c = abstractC3450g.size();
    }

    /* JADX INFO: renamed from: a */
    public byte m554a() {
        try {
            byte[] bArr = ((C10846w) this.f687d).f43171b;
            int i11 = this.f685b;
            this.f685b = i11 + 1;
            return bArr[i11];
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f684a) {
            case 0:
                return this.f685b < this.f686c && ((Iterator) this.f687d).hasNext();
            case 1:
                return this.f685b < this.f686c;
            case 2:
                return this.f685b < this.f686c;
            case 3:
                return this.f686c < this.f685b;
            default:
                return this.f685b < this.f686c;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f684a) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f685b++;
                return ((Iterator) this.f687d).next();
            case 1:
                int i11 = this.f685b;
                if (i11 >= this.f686c) {
                    throw new NoSuchElementException();
                }
                this.f685b = i11 + 1;
                return Byte.valueOf(((C0356f) this.f687d).mo917l(i11));
            case 2:
                int i12 = this.f685b;
                if (i12 >= this.f686c) {
                    throw new NoSuchElementException();
                }
                this.f685b = i12 + 1;
                return Byte.valueOf(((AbstractC3450g) this.f687d).mo10526q(i12));
            case 3:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj = ((C10339a0) this.f687d).f41478a;
                int i13 = this.f686c;
                this.f686c = i13 + 1;
                return Array.get(obj, i13);
            default:
                return Byte.valueOf(m554a());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f684a) {
            case 0:
                ((Iterator) this.f687d).remove();
                return;
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0225k(C0356f c0356f) {
        this.f684a = 1;
        this.f687d = c0356f;
        this.f685b = 0;
        this.f686c = c0356f.size();
    }

    public C0225k(C10846w c10846w) {
        this.f684a = 4;
        this.f687d = c10846w;
        this.f685b = 0;
        this.f686c = c10846w.f43171b.length;
    }

    public C0225k(C10339a0 c10339a0) {
        this.f684a = 3;
        this.f687d = c10339a0;
        this.f685b = Array.getLength(c10339a0.f41478a);
        this.f686c = 0;
    }

    public C0225k(int i11, Iterator it) {
        this.f684a = 0;
        this.f686c = i11;
        this.f687d = it;
    }
}
