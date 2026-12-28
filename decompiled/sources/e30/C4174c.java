package e30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: e30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4174c extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f21270c;

    public C4174c(C4172a c4172a, byte[] bArr) {
        super((Object) c4172a, false);
        if (bArr.length != c4172a.f21268c) {
            throw new IllegalArgumentException("'p' has invalid length");
        }
        this.f21270c = AbstractC1064d.m2647h(bArr);
    }
}
