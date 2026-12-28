package i00;

import c10.AbstractC1333b;
import c10.C1357j;
import c10.C1360k;
import c10.C1363l;
import h00.AbstractC5254o;
import h00.InterfaceC5230c;
import java.math.BigInteger;
import p522w9.AbstractC11246pc;

/* JADX INFO: renamed from: i00.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5586a implements InterfaceC5230c {

    /* JADX INFO: renamed from: c */
    public static final BigInteger f25536c = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: a */
    public C1360k f25537a;

    /* JADX INFO: renamed from: b */
    public C1357j f25538b;

    @Override // h00.InterfaceC5230c
    public final int getFieldSize() {
        return (this.f25537a.f5531b.f5535b.bitLength() + 7) / 8;
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: i */
    public final BigInteger mo313i(AbstractC1333b abstractC1333b) {
        C1363l c1363l = (C1363l) abstractC1333b;
        if (!c1363l.f5531b.equals(this.f25538b)) {
            throw new IllegalArgumentException("Diffie-Hellman public key has wrong parameters.");
        }
        BigInteger bigInteger = this.f25538b.f5535b;
        BigInteger bigInteger2 = c1363l.f5563c;
        if (bigInteger2 != null) {
            BigInteger bigInteger3 = f25536c;
            if (bigInteger2.compareTo(bigInteger3) > 0 && bigInteger2.compareTo(bigInteger.subtract(bigInteger3)) < 0) {
                BigInteger bigIntegerModPow = bigInteger2.modPow(this.f25537a.f5557c, bigInteger);
                if (bigIntegerModPow.equals(bigInteger3)) {
                    throw new IllegalStateException("Shared key can't be 1");
                }
                return bigIntegerModPow;
            }
        }
        throw new IllegalArgumentException("Diffie-Hellman public key is weak");
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: r */
    public final void mo321r(AbstractC1333b abstractC1333b) {
        if (!(abstractC1333b instanceof C1360k)) {
            throw new IllegalArgumentException("DHEngine expects DHPrivateKeyParameters");
        }
        C1360k c1360k = (C1360k) abstractC1333b;
        this.f25537a = c1360k;
        C1357j c1357j = c1360k.f5531b;
        this.f25538b = c1357j;
        AbstractC11246pc.m20525b(c1357j.f5535b);
        AbstractC5254o.m12721a();
    }
}
