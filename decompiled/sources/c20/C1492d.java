package c20;

import c10.C1357j;
import c10.C1366m;
import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;

/* JADX INFO: renamed from: c20.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1492d extends DHParameterSpec {

    /* JADX INFO: renamed from: a */
    public final BigInteger f6005a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f6006b;

    /* JADX INFO: renamed from: c */
    public final int f6007c;

    /* JADX INFO: renamed from: d */
    public final C1366m f6008d;

    public C1492d(int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        super(bigInteger, bigInteger3, i12);
        this.f6005a = bigInteger2;
        this.f6006b = bigInteger4;
        this.f6007c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final C1357j m3339a() {
        return new C1357j(getP(), getG(), this.f6005a, this.f6007c, getL(), this.f6006b, this.f6008d);
    }

    public C1492d(C1357j c1357j) {
        this(c1357j.f5538e, c1357j.f5539f, c1357j.f5535b, c1357j.f5536c, c1357j.f5534a, c1357j.f5537d);
        this.f6008d = c1357j.f5540s;
    }
}
