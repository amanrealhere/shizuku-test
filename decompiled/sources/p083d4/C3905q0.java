package p083d4;

import android.view.View;
import android.view.ViewGroup;
import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6868q;
import lu.C6870s;
import lu.C6872u;
import lu.C6875x;
import mu.AbstractC7318e;
import p434ry.C9347x;

/* JADX INFO: renamed from: d4.q0 */
/* JADX INFO: loaded from: classes.dex */
public class C3905q0 implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20479a;

    /* JADX INFO: renamed from: b */
    public int f20480b;

    /* JADX INFO: renamed from: c */
    public final Object f20481c;

    public /* synthetic */ C3905q0(int i11, Object obj) {
        this.f20479a = i11;
        this.f20481c = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f20479a) {
            case 0:
                return this.f20480b < ((ViewGroup) this.f20481c).getChildCount();
            case 1:
                return this.f20480b < ((Object[]) this.f20481c).length;
            case 2:
                return this.f20480b < ((byte[]) this.f20481c).length;
            case 3:
                return this.f20480b < ((int[]) this.f20481c).length;
            case 4:
                return this.f20480b < ((long[]) this.f20481c).length;
            case 5:
                return this.f20480b < ((short[]) this.f20481c).length;
            case 6:
                return this.f20480b < ((AbstractC7318e) this.f20481c).mo13558e();
            default:
                return this.f20480b > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f20479a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f20481c;
                int i11 = this.f20480b;
                this.f20480b = i11 + 1;
                View childAt = viewGroup.getChildAt(i11);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 1:
                try {
                    Object[] objArr = (Object[]) this.f20481c;
                    int i12 = this.f20480b;
                    this.f20480b = i12 + 1;
                    return objArr[i12];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f20480b--;
                    throw new NoSuchElementException(e2.getMessage());
                }
            case 2:
                int i13 = this.f20480b;
                byte[] bArr = (byte[]) this.f20481c;
                if (i13 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f20480b));
                }
                this.f20480b = i13 + 1;
                return new C6868q(bArr[i13]);
            case 3:
                int i14 = this.f20480b;
                int[] iArr = (int[]) this.f20481c;
                if (i14 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f20480b));
                }
                this.f20480b = i14 + 1;
                return new C6870s(iArr[i14]);
            case 4:
                int i15 = this.f20480b;
                long[] jArr = (long[]) this.f20481c;
                if (i15 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f20480b));
                }
                this.f20480b = i15 + 1;
                return new C6872u(jArr[i15]);
            case 5:
                int i16 = this.f20480b;
                short[] sArr = (short[]) this.f20481c;
                if (i16 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f20480b));
                }
                this.f20480b = i16 + 1;
                return new C6875x(sArr[i16]);
            case 6:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC7318e abstractC7318e = (AbstractC7318e) this.f20481c;
                int i17 = this.f20480b;
                this.f20480b = i17 + 1;
                return abstractC7318e.get(i17);
            default:
                C9347x c9347x = (C9347x) this.f20481c;
                int i18 = c9347x.f38251c;
                int i19 = this.f20480b;
                this.f20480b = i19 - 1;
                return c9347x.f38253e[i18 - i19];
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f20479a) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) this.f20481c;
                int i11 = this.f20480b - 1;
                this.f20480b = i11;
                viewGroup.removeViewAt(i11);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C3905q0(Object[] array) {
        this.f20479a = 1;
        AbstractC6405j.m14278f(array, "array");
        this.f20481c = array;
    }

    public C3905q0(C9347x c9347x) {
        this.f20479a = 7;
        this.f20481c = c9347x;
        this.f20480b = c9347x.f38251c;
    }
}
