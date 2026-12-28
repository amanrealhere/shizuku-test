package com.google.protobuf;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import p511vw.AbstractC10817d;
import p511vw.C10846w;
import p511vw.C10849z;

/* JADX INFO: renamed from: com.google.protobuf.w7 */
/* JADX INFO: loaded from: classes.dex */
public final class C2025w7 implements Iterator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8193a;

    /* JADX INFO: renamed from: b */
    public final Object f8194b;

    /* JADX INFO: renamed from: c */
    public Object f8195c;

    public C2025w7(C1761a8 c1761a8, Iterator it) {
        this.f8193a = 0;
        this.f8194b = c1761a8;
        this.f8195c = it;
    }

    /* JADX INFO: renamed from: a */
    public C1897m m4722a() {
        C1897m c1897m;
        ArrayDeque arrayDeque = (ArrayDeque) this.f8194b;
        C1897m c1897m2 = (C1897m) this.f8195c;
        if (c1897m2 == null) {
            throw new NoSuchElementException();
        }
        while (arrayDeque != null && !arrayDeque.isEmpty()) {
            ByteString byteString = ((C1799d9) arrayDeque.pop()).f7523f;
            while (byteString instanceof C1799d9) {
                C1799d9 c1799d9 = (C1799d9) byteString;
                arrayDeque.push(c1799d9);
                byteString = c1799d9.f7522e;
            }
            c1897m = (C1897m) byteString;
            if (c1897m.size() != 0) {
                this.f8195c = c1897m;
                return c1897m2;
            }
        }
        c1897m = null;
        this.f8195c = c1897m;
        return c1897m2;
    }

    /* JADX INFO: renamed from: b */
    public C10846w m4723b() {
        C10846w c10846w;
        Stack stack = (Stack) this.f8194b;
        C10846w c10846w2 = (C10846w) this.f8195c;
        if (c10846w2 == null) {
            throw new NoSuchElementException();
        }
        while (!stack.isEmpty()) {
            AbstractC10817d abstractC10817d = ((C10849z) stack.pop()).f43176d;
            while (abstractC10817d instanceof C10849z) {
                C10849z c10849z = (C10849z) abstractC10817d;
                stack.push(c10849z);
                abstractC10817d = c10849z.f43175c;
            }
            C10846w c10846w3 = (C10846w) abstractC10817d;
            if (c10846w3.f43171b.length != 0) {
                c10846w = c10846w3;
                this.f8195c = c10846w;
                return c10846w2;
            }
        }
        c10846w = null;
        this.f8195c = c10846w;
        return c10846w2;
    }

    public boolean equals(Object obj) {
        switch (this.f8193a) {
            case 0:
                return ((Iterator) this.f8195c).equals(obj);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8193a) {
            case 0:
                return ((Iterator) this.f8195c).hasNext();
            case 1:
                return ((C1897m) this.f8195c) != null;
            default:
                return ((C10846w) this.f8195c) != null;
        }
    }

    public int hashCode() {
        switch (this.f8193a) {
            case 0:
                return ((Iterator) this.f8195c).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f8193a) {
            case 0:
                return ((Iterator) this.f8195c).next();
            case 1:
                return m4722a();
            default:
                return m4723b();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8193a) {
            case 0:
                ((C1761a8) this.f8194b).m3921b();
                ((Iterator) this.f8195c).remove();
                return;
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String toString() {
        switch (this.f8193a) {
            case 0:
                return ((Iterator) this.f8195c).toString();
            default:
                return super.toString();
        }
    }

    public C2025w7(ByteString byteString) {
        this.f8193a = 1;
        if (byteString instanceof C1799d9) {
            C1799d9 c1799d9 = (C1799d9) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(c1799d9.f7520H);
            this.f8194b = arrayDeque;
            arrayDeque.push(c1799d9);
            ByteString byteString2 = c1799d9.f7522e;
            while (byteString2 instanceof C1799d9) {
                C1799d9 c1799d10 = (C1799d9) byteString2;
                ((ArrayDeque) this.f8194b).push(c1799d10);
                byteString2 = c1799d10.f7522e;
            }
            this.f8195c = (C1897m) byteString2;
            return;
        }
        this.f8194b = null;
        this.f8195c = (C1897m) byteString;
    }

    public C2025w7(AbstractC10817d abstractC10817d) {
        this.f8193a = 2;
        this.f8194b = new Stack();
        while (abstractC10817d instanceof C10849z) {
            C10849z c10849z = (C10849z) abstractC10817d;
            ((Stack) this.f8194b).push(c10849z);
            abstractC10817d = c10849z.f43175c;
        }
        this.f8195c = (C10846w) abstractC10817d;
    }
}
