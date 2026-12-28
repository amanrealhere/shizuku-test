package p558xp;

import b50.AbstractC1062b;
import c10.C1362k1;
import c10.C1368m1;
import c10.C1371n1;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.security.keystore.AttestationUtils;
import g10.C5026k;
import h00.AbstractC5254o;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6479c0;
import mu.AbstractC7329l;
import o00.C7756u;
import o00.C7760y;
import o00.C7761z;
import p376pp.C8243b;
import p376pp.C8245d;
import p545x9.AbstractC11829o7;
import p545x9.AbstractC11949y7;
import p578y9.AbstractC12309ad;
import q00.C8487q;

/* JADX INFO: renamed from: xp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12059a {

    /* JADX INFO: renamed from: a */
    public final C1368m1 f45903a;

    /* JADX INFO: renamed from: b */
    public final C7760y f45904b;

    /* JADX INFO: renamed from: c */
    public final C1362k1 f45905c;

    public C12059a(RSAPublicKey rSAPublicKey) {
        C1368m1 c1368m1 = new C1368m1(false, rSAPublicKey.getModulus(), rSAPublicKey.getPublicExponent(), false);
        this.f45903a = c1368m1;
        C7760y c7760y = new C7760y();
        c7760y.f32503c = new C7756u(4, false);
        this.f45904b = c7760y;
        C8487q c8487q = new C8487q();
        c8487q.f35989a = c1368m1;
        c8487q.f35990b = AbstractC5254o.m12722b();
        C1368m1 c1368m2 = c8487q.f35989a;
        if (c1368m2 instanceof C1371n1) {
            throw new IllegalArgumentException("generator requires RSA public key");
        }
        if (c1368m2 == null) {
            throw new IllegalStateException("generator not initialised");
        }
        BigInteger bigInteger = c1368m2.f5571b;
        int iBitLength = bigInteger.bitLength() - 1;
        while (true) {
            BigInteger bigIntegerM2606d = AbstractC1062b.m2606d(iBitLength, c8487q.f35990b);
            if (bigIntegerM2606d.compareTo(C8487q.f35988c) >= 0) {
                if (!bigInteger.testBit(0)) {
                    throw new IllegalArgumentException("'M' must be odd");
                }
                if (bigInteger.signum() != 1) {
                    throw new ArithmeticException("BigInteger: modulus not positive");
                }
                BigInteger bigIntegerMod = (bigIntegerM2606d.signum() < 0 || bigIntegerM2606d.bitLength() > bigInteger.bitLength()) ? bigIntegerM2606d.mod(bigInteger) : bigIntegerM2606d;
                int iBitLength2 = bigInteger.bitLength();
                int[] iArrM21347l = AbstractC11949y7.m21347l(iBitLength2, bigInteger);
                int[] iArrM21347l2 = AbstractC11949y7.m21347l(iBitLength2, bigIntegerMod);
                int length = iArrM21347l.length;
                int iNumberOfLeadingZeros = (length * 32) - Integer.numberOfLeadingZeros(iArrM21347l[length - 1]);
                int i11 = (iNumberOfLeadingZeros + 29) / 30;
                int[] iArr = new int[4];
                int[] iArr2 = new int[i11];
                int[] iArr3 = new int[i11];
                int[] iArr4 = new int[i11];
                AbstractC11829o7.m21137f(iNumberOfLeadingZeros, iArrM21347l2, iArr3);
                AbstractC11829o7.m21137f(iNumberOfLeadingZeros, iArrM21347l, iArr4);
                System.arraycopy(iArr4, 0, iArr2, 0, i11);
                int i12 = (int) (((((long) iNumberOfLeadingZeros) * 150964) + 99243) >>> 16);
                int iM21140i = 0;
                for (int i13 = 0; i13 < i12; i13 += 30) {
                    iM21140i = AbstractC11829o7.m21140i(iM21140i, iArr2[0], iArr3[0], iArr);
                    AbstractC11829o7.m21147p(i11, iArr2, iArr3, iArr);
                }
                AbstractC11829o7.m21134c(i11, iArr2[i11 - 1] >> 31, iArr2);
                if ((AbstractC11829o7.m21138g(i11, 1, iArr2) & AbstractC11829o7.m21138g(i11, 0, iArr3)) != 0) {
                    C1368m1 c1368m3 = this.f45903a;
                    C1362k1 c1362k1 = new C1362k1();
                    if (c1368m3 instanceof C1371n1) {
                        throw new IllegalArgumentException("RSA parameters should be for a public key");
                    }
                    c1362k1.f5559a = c1368m3;
                    c1362k1.f5560b = bigIntegerM2606d;
                    this.f45905c = c1362k1;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m21480a(byte[] bArr, byte[] bArr2) {
        C7761z c7761z = new C7761z();
        C6479c0 c6479c0 = new C6479c0();
        C5026k c5026k = new C5026k(c7761z, c6479c0, c6479c0, 0, (byte) -68);
        c5026k.mo1363a(false, this.f45903a);
        c5026k.mo1367e(0, bArr2.length, bArr2);
        return c5026k.mo1371i(bArr);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m21481b(byte[] bArr) {
        C1368m1 c1368m1 = this.f45903a;
        if (c1368m1 == null) {
            throw new C8243b("publicKeyParams is null", 800008, (Exception) null, 4);
        }
        BigInteger bigInteger = c1368m1.f5571b;
        byte[] bArr2 = new byte[0];
        new SecureRandom().nextBytes(bArr2);
        int iBitLength = bigInteger.bitLength() - 1;
        if (bArr.length > 2305843009213693951L) {
            throw new C8245d("Message too long", 800005, 0);
        }
        byte[] bArrM21841b = AbstractC12309ad.m21841b(bArr);
        int length = bArrM21841b.length;
        int iCeil = (int) Math.ceil(((double) iBitLength) / 8.0d);
        if (iCeil < length + 2) {
            throw new C8245d("Encoding error", 800005, 0);
        }
        int i11 = length + 8;
        byte[] bArr3 = new byte[i11];
        Arrays.fill(bArr3, 0, 8, (byte) 0);
        System.arraycopy(bArrM21841b, 0, bArr3, 8, length);
        System.arraycopy(bArr2, 0, bArr3, i11, 0);
        byte[] bArrM21841b2 = AbstractC12309ad.m21841b(bArr3);
        int i12 = iCeil - length;
        int i13 = i12 - 2;
        byte[] bArr4 = new byte[i13];
        Arrays.fill(bArr4, (byte) 0);
        byte[] bArr5 = new byte[i12 - 1];
        System.arraycopy(bArr4, 0, bArr5, 0, i13);
        bArr5[i13] = 1;
        System.arraycopy(bArr2, 0, bArr5, i12 - 1, 0);
        int i14 = (iCeil - length) - 1;
        int digestLength = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).getDigestLength();
        if (i14 > ((long) digestLength) * 4294967296L) {
            throw new C8243b("Mask too long", 800005, (Exception) null, 4);
        }
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        byte[] bArrM15673G = new byte[0];
        int iCeil2 = (int) Math.ceil(((double) i14) / ((double) digestLength));
        for (int i15 = 0; i15 < iCeil2; i15++) {
            AbstractC6405j.m14275c(bigIntegerAdd);
            bArrM15673G = AbstractC7329l.m15673G(bArrM15673G, AbstractC12309ad.m21841b(AbstractC7329l.m15673G(bArrM21841b2, AbstractC12309ad.m21840a(4, bigIntegerAdd))));
            bigIntegerAdd = bigIntegerAdd.add(BigInteger.ONE);
            AbstractC6405j.m14277e(bigIntegerAdd, "add(...)");
        }
        byte[] bArr6 = new byte[i14];
        System.arraycopy(bArrM15673G, 0, bArr6, 0, i14);
        byte[] bArr7 = new byte[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            bArr7[i16] = (byte) (bArr5[i16] ^ bArr6[i16]);
        }
        bArr7[0] = (byte) (((byte) ((ScoverState.TYPE_NFC_SMART_COVER >> ((iCeil * 8) - iBitLength)) & ScoverState.TYPE_NFC_SMART_COVER)) & bArr7[0]);
        byte[] bArr8 = new byte[iCeil];
        System.arraycopy(bArr7, 0, bArr8, 0, i14);
        System.arraycopy(bArrM21841b2, 0, bArr8, i14, length);
        bArr8[iCeil - 1] = -68;
        C7760y c7760y = this.f45904b;
        if (c7760y == null) {
            throw new C8243b("blindingEngine is null", 800008, (Exception) null, 4);
        }
        c7760y.mo12725a(true, this.f45905c);
        return c7760y.mo3111e(0, iCeil, bArr8);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m21482c(byte[] bArr) {
        C1362k1 c1362k1 = this.f45905c;
        if (c1362k1 == null) {
            throw new C8243b("No blinding operation has been performed yet", 800008, (Exception) null, 4);
        }
        C7760y c7760y = this.f45904b;
        if (c7760y == null) {
            throw new C8243b("blindingEngine is null", 800008, (Exception) null, 4);
        }
        c7760y.mo12725a(false, c1362k1);
        byte[] bArrMo3111e = c7760y.mo3111e(0, bArr.length, bArr);
        if (bArrMo3111e.length >= 256) {
            return bArrMo3111e;
        }
        byte[] bArr2 = new byte[256];
        System.arraycopy(bArrMo3111e, 0, bArr2, 256 - bArrMo3111e.length, bArrMo3111e.length);
        return bArr2;
    }
}
