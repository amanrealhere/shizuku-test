package m30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: m30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7147b extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f30427c;

    public C7147b(C7146a c7146a, byte[] bArr) {
        super((Object) c7146a, true);
        if (bArr.length != c7146a.f30426e) {
            throw new IllegalArgumentException("'sk' has invalid length");
        }
        this.f30427c = AbstractC1064d.m2647h(bArr);
    }
}
