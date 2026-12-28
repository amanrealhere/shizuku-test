package r30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: r30.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C8837c extends AbstractC8835a {

    /* JADX INFO: renamed from: c */
    public final byte[] f36845c;

    public C8837c(String str, byte[] bArr) {
        super(false, str);
        if (bArr.length != 1056) {
            throw new IllegalArgumentException("'keyData' has invalid length");
        }
        this.f36845c = AbstractC1064d.m2647h(bArr);
    }
}
