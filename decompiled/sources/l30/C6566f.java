package l30;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: l30.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6566f extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f28744c;

    public C6566f(C6564d c6564d, byte[] bArr) {
        super((Object) c6564d, false);
        if (bArr.length != c6564d.f28738a) {
            throw new IllegalArgumentException("'encH' has invalid length");
        }
        this.f28744c = AbstractC1064d.m2647h(bArr);
    }
}
