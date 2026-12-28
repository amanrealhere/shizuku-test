package com.sec.spac.shaded.google.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.q1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3492q1 implements Iterator {

    /* JADX INFO: renamed from: a */
    public int f19265a = -1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3496r1 f19266b;

    public C3492q1(C3496r1 c3496r1) {
        this.f19266b = c3496r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i11 = C3496r1.f19268f;
        C3496r1 c3496r1 = this.f19266b;
        c3496r1.m10729d();
        return this.f19265a + 1 < c3496r1.f19270b;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i11 = C3496r1.f19268f;
        C3496r1 c3496r1 = this.f19266b;
        c3496r1.m10729d();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = c3496r1.f19269a;
        int i12 = this.f19265a + 1;
        this.f19265a = i12;
        if (objArr[i12] == null) {
            return null;
        }
        throw new ClassCastException();
    }
}
