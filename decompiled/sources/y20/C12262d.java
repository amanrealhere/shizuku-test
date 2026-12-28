package y20;

import a30.AbstractC0084a;
import b50.AbstractC1064d;

/* JADX INFO: renamed from: y20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12262d extends AbstractC0084a {

    /* JADX INFO: renamed from: c */
    public final byte[] f46483c;

    public C12262d(C12260b c12260b, byte[] bArr) {
        super((Object) c12260b, false);
        if (bArr.length != ((1 << c12260b.f46478b) * 14) / 8) {
            throw new IllegalArgumentException("'H' has invalid length");
        }
        this.f46483c = AbstractC1064d.m2647h(bArr);
    }
}
