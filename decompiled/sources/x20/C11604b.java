package x20;

import b50.AbstractC1064d;
import c10.AbstractC1333b;

/* JADX INFO: renamed from: x20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C11604b extends AbstractC1333b {

    /* JADX INFO: renamed from: b */
    public final C11603a f44951b;

    /* JADX INFO: renamed from: c */
    public final byte[] f44952c;

    public C11604b(C11603a c11603a, byte[] bArr) {
        super(true);
        if (bArr.length == c11603a.f44950c) {
            this.f44951b = c11603a;
            this.f44952c = AbstractC1064d.m2647h(bArr);
        } else {
            throw new IllegalArgumentException("private key length must be " + c11603a.f44950c + ", got " + bArr.length);
        }
    }
}
