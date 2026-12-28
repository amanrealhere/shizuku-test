package m30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: m30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7148c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f30428c;

    public C7148c(C7146a c7146a, byte[] bArr) {
        super((Object) c7146a, false);
        if (bArr.length != c7146a.f30425d) {
            throw new IllegalArgumentException("'pk' has invalid length");
        }
        this.f30428c = AbstractC1064d.m2647h(bArr);
    }
}
