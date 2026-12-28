package com.google.protobuf;

import ac.AbstractC0239y;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.protobuf.k */
/* JADX INFO: loaded from: classes.dex */
public final class C1873k extends AbstractC0239y {

    /* JADX INFO: renamed from: b */
    public int f7685b;

    /* JADX INFO: renamed from: c */
    public final int f7686c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ByteString f7687d;

    public C1873k(ByteString byteString) {
        super(1);
        this.f7687d = byteString;
        this.f7685b = 0;
        this.f7686c = byteString.size();
    }

    @Override // ac.AbstractC0239y
    /* JADX INFO: renamed from: a */
    public final byte mo558a() {
        int i11 = this.f7685b;
        if (i11 >= this.f7686c) {
            throw new NoSuchElementException();
        }
        this.f7685b = i11 + 1;
        return this.f7687d.mo3843s(i11);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7685b < this.f7686c;
    }
}
