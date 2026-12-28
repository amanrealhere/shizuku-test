package c20;

import b50.AbstractC1064d;
import java.security.spec.KeySpec;

/* JADX INFO: renamed from: c20.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C1504p implements KeySpec {

    /* JADX INFO: renamed from: a */
    public final byte[] f6045a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6046b;

    /* JADX INFO: renamed from: c */
    public final C1503o f6047c;

    /* JADX INFO: renamed from: d */
    public final boolean f6048d;

    public C1504p(C1503o c1503o, byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("incorrect length for seed");
        }
        this.f6048d = true;
        this.f6047c = c1503o;
        this.f6045a = AbstractC1064d.m2647h(bArr);
        this.f6046b = null;
    }

    public C1504p(C1503o c1503o, byte[] bArr, byte[] bArr2) {
        this.f6048d = false;
        this.f6047c = c1503o;
        this.f6045a = AbstractC1064d.m2647h(bArr);
        this.f6046b = AbstractC1064d.m2647h(bArr2);
    }
}
