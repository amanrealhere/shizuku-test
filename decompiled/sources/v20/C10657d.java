package v20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: v20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C10657d extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f42559c;

    public C10657d(C10655b c10655b, byte[] bArr) {
        super((Object) c10655b, false);
        if (bArr.length != c10655b.f42557c.m19993a()) {
            throw new IllegalArgumentException("'publicKey' has invalid length");
        }
        this.f42559c = AbstractC1064d.m2647h(bArr);
    }
}
