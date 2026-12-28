package com.google.protobuf;

import ac.AbstractC0239y;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.c9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1787c9 extends AbstractC0239y {

    /* JADX INFO: renamed from: b */
    public final C2025w7 f7480b;

    /* JADX INFO: renamed from: c */
    public AbstractC0239y f7481c;

    public C1787c9(C1799d9 c1799d9) {
        super(1);
        this.f7480b = new C2025w7(c1799d9);
        this.f7481c = m3972b();
    }

    @Override // ac.AbstractC0239y
    /* JADX INFO: renamed from: a */
    public final byte mo558a() {
        AbstractC0239y abstractC0239y = this.f7481c;
        if (abstractC0239y == null) {
            throw new NoSuchElementException();
        }
        byte bMo558a = abstractC0239y.mo558a();
        if (!this.f7481c.hasNext()) {
            this.f7481c = m3972b();
        }
        return bMo558a;
    }

    /* JADX INFO: renamed from: b */
    public final C1873k m3972b() {
        C2025w7 c2025w7 = this.f7480b;
        if (c2025w7.hasNext()) {
            return new C1873k(c2025w7.m4722a());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7481c != null;
    }
}
