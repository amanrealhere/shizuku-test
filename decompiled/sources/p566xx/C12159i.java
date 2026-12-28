package p566xx;

import bv.InterfaceC1205a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xx.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C12159i implements Iterator, InterfaceC1205a {

    /* JADX INFO: renamed from: a */
    public final CharSequence f46111a;

    /* JADX INFO: renamed from: b */
    public int f46112b;

    /* JADX INFO: renamed from: c */
    public int f46113c;

    /* JADX INFO: renamed from: d */
    public int f46114d;

    /* JADX INFO: renamed from: e */
    public int f46115e;

    public C12159i(CharSequence string) {
        AbstractC6405j.m14278f(string, "string");
        this.f46111a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11;
        int i12;
        int i13 = this.f46112b;
        if (i13 != 0) {
            return i13 == 1;
        }
        if (this.f46115e < 0) {
            this.f46112b = 2;
            return false;
        }
        CharSequence charSequence = this.f46111a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i14 = this.f46113c; i14 < length2; i14++) {
            char cCharAt = charSequence.charAt(i14);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i11 = (cCharAt == '\r' && (i12 = i14 + 1) < charSequence.length() && charSequence.charAt(i12) == '\n') ? 2 : 1;
                length = i14;
                this.f46112b = 1;
                this.f46115e = i11;
                this.f46114d = length;
                return true;
            }
        }
        i11 = -1;
        this.f46112b = 1;
        this.f46115e = i11;
        this.f46114d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f46112b = 0;
        int i11 = this.f46114d;
        int i12 = this.f46113c;
        this.f46113c = this.f46115e + i11;
        return this.f46111a.subSequence(i12, i11).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
