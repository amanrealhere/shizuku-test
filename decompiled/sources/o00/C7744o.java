package o00;

import b50.AbstractC1062b;
import c10.AbstractC1343e0;
import c10.C1347f1;
import c10.C1349g0;
import c10.C1352h0;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5258q;
import h00.InterfaceC5226a;
import h00.InterfaceC5238g;
import java.math.BigInteger;
import java.security.SecureRandom;
import p522w9.AbstractC11246pc;

/* JADX INFO: renamed from: o00.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C7744o implements InterfaceC5226a {

    /* JADX INFO: renamed from: e */
    public static final BigInteger f32408e = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: f */
    public static final BigInteger f32409f = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: s */
    public static final BigInteger f32410s = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: a */
    public AbstractC1343e0 f32411a;

    /* JADX INFO: renamed from: b */
    public SecureRandom f32412b;

    /* JADX INFO: renamed from: c */
    public boolean f32413c;

    /* JADX INFO: renamed from: d */
    public int f32414d;

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: a */
    public final void mo3107a(boolean z9, InterfaceC5238g interfaceC5238g) {
        SecureRandom secureRandomM12722b;
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            this.f32411a = (AbstractC1343e0) c1347f1.f5522b;
            secureRandomM12722b = c1347f1.f5521a;
        } else {
            this.f32411a = (AbstractC1343e0) interfaceC5238g;
            secureRandomM12722b = AbstractC5254o.m12722b();
        }
        this.f32412b = secureRandomM12722b;
        this.f32413c = z9;
        this.f32414d = this.f32411a.f5514b.f5519b.bitLength();
        if (z9) {
            if (!(this.f32411a instanceof C1352h0)) {
                throw new IllegalArgumentException("ElGamalPublicKeyParameters are required for encryption.");
            }
        } else if (!(this.f32411a instanceof C1349g0)) {
            throw new IllegalArgumentException("ElGamalPrivateKeyParameters are required for decryption.");
        }
        AbstractC11246pc.m20525b(this.f32411a.f5514b.f5519b);
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: d */
    public final int mo3110d() {
        boolean z9 = this.f32413c;
        int i11 = this.f32414d;
        return z9 ? (i11 - 1) / 8 : ((i11 + 7) / 8) * 2;
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: e */
    public final byte[] mo3111e(int i11, int i12, byte[] bArr) {
        if (this.f32411a == null) {
            throw new IllegalStateException("ElGamal engine not initialised");
        }
        int iMo3110d = this.f32413c ? (this.f32414d + 6) / 8 : mo3110d();
        AbstractC1343e0 abstractC1343e0 = this.f32411a;
        BigInteger bigInteger = abstractC1343e0.f5514b.f5519b;
        if (abstractC1343e0 instanceof C1349g0) {
            if (i12 != iMo3110d) {
                throw new C5258q("input is the wrong size for ElGamal cipher.");
            }
            int i13 = i12 / 2;
            BigInteger bigIntegerM2608f = AbstractC1062b.m2608f(i11, i13, bArr);
            BigInteger bigIntegerM2608f2 = AbstractC1062b.m2608f(i11 + i13, i13, bArr);
            BigInteger bigInteger2 = f32409f;
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            if (bigIntegerM2608f.compareTo(bigInteger2) <= 0 || bigIntegerM2608f.compareTo(bigIntegerSubtract) >= 0 || bigIntegerM2608f2.compareTo(bigInteger2) <= 0 || bigIntegerM2608f2.compareTo(bigIntegerSubtract) >= 0) {
                throw new IllegalArgumentException("ElGamal ciphertext element is weak");
            }
            byte[] byteArray = bigIntegerM2608f.modPow(bigIntegerSubtract.subtract(((C1349g0) this.f32411a).f5524c), bigInteger).multiply(bigIntegerM2608f2).mod(bigInteger).toByteArray();
            if (byteArray[0] != 0 || byteArray.length == 1) {
                return byteArray;
            }
            int length = byteArray.length - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(byteArray, 1, bArr2, 0, length);
            return bArr2;
        }
        if (i12 > iMo3110d) {
            throw new C5258q("input too large for ElGamal cipher.");
        }
        BigInteger bigIntegerM2608f3 = AbstractC1062b.m2608f(i11, i12, bArr);
        if (bigIntegerM2608f3.compareTo(bigInteger) >= 0) {
            throw new C5258q("input too large for ElGamal cipher.");
        }
        C1352h0 c1352h0 = (C1352h0) this.f32411a;
        while (true) {
            BigInteger bigIntegerM2606d = AbstractC1062b.m2606d(bigInteger.bitLength(), this.f32412b);
            if (!bigIntegerM2606d.equals(f32408e) && bigIntegerM2606d.compareTo(bigInteger.subtract(f32410s)) <= 0) {
                BigInteger bigIntegerModPow = this.f32411a.f5514b.f5518a.modPow(bigIntegerM2606d, bigInteger);
                BigInteger bigIntegerMod = c1352h0.f5528c.modPow(bigIntegerM2606d, bigInteger).multiply(bigIntegerM2608f3).mod(bigInteger);
                int i14 = (this.f32414d + 7) / 8;
                byte[] bArr3 = new byte[i14 * 2];
                AbstractC1062b.m2604b(0, i14, bigIntegerModPow, bArr3);
                AbstractC1062b.m2604b(i14, i14, bigIntegerMod, bArr3);
                return bArr3;
            }
        }
    }

    @Override // h00.InterfaceC5226a
    /* JADX INFO: renamed from: f */
    public final int mo3112f() {
        boolean z9 = this.f32413c;
        int i11 = this.f32414d;
        return z9 ? ((i11 + 7) / 8) * 2 : (i11 - 1) / 8;
    }
}
