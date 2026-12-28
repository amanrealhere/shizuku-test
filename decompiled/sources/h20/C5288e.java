package h20;

import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6003f;
import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: renamed from: h20.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5288e implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: a */
    public final AbstractC6005h f24521a;

    /* JADX INFO: renamed from: b */
    public final byte[] f24522b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6013p f24523c;

    /* JADX INFO: renamed from: d */
    public final BigInteger f24524d;

    /* JADX INFO: renamed from: e */
    public final BigInteger f24525e;

    public C5288e(C6003f c6003f, AbstractC6013p abstractC6013p, BigInteger bigInteger) {
        this.f24521a = c6003f;
        this.f24523c = abstractC6013p.m13816p();
        this.f24524d = bigInteger;
        this.f24525e = BigInteger.valueOf(1L);
        this.f24522b = null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5288e)) {
            return false;
        }
        C5288e c5288e = (C5288e) obj;
        return this.f24521a.m13766i(c5288e.f24521a) && this.f24523c.m13807d(c5288e.f24523c);
    }

    public final int hashCode() {
        return this.f24523c.hashCode() ^ this.f24521a.hashCode();
    }

    public C5288e(AbstractC6005h abstractC6005h, AbstractC6013p abstractC6013p, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f24521a = abstractC6005h;
        this.f24523c = abstractC6013p.m13816p();
        this.f24524d = bigInteger;
        this.f24525e = bigInteger2;
        this.f24522b = bArr;
    }
}
