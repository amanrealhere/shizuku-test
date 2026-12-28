package r30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: r30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8836b extends AbstractC8835a {

    /* JADX INFO: renamed from: c */
    public final byte[] f36844c;

    public C8836b(String str, byte[] bArr) {
        super(true, str);
        if (bArr.length != 1088) {
            throw new IllegalArgumentException("'keyData' has invalid length");
        }
        this.f36844c = AbstractC1064d.m2647h(bArr);
    }
}
