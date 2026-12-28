package p200hv;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: hv.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5473b implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final int f25216a;

    /* JADX INFO: renamed from: b */
    public final int f25217b;

    /* JADX INFO: renamed from: c */
    public boolean f25218c;

    /* JADX INFO: renamed from: d */
    public int f25219d;

    public C5473b(char c11, char c12, int i11) {
        this.f25216a = i11;
        this.f25217b = c12;
        boolean z9 = false;
        if (i11 <= 0 ? AbstractC6405j.m14279g(c11, c12) >= 0 : AbstractC6405j.m14279g(c11, c12) <= 0) {
            z9 = true;
        }
        this.f25218c = z9;
        this.f25219d = z9 ? c11 : c12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25218c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = this.f25219d;
        if (i11 != this.f25217b) {
            this.f25219d = this.f25216a + i11;
        } else {
            if (!this.f25218c) {
                throw new NoSuchElementException();
            }
            this.f25218c = false;
        }
        return Character.valueOf((char) i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
