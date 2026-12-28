package org.bouncycastle.jcajce.provider.asymmetric.mlkem;

import b50.AbstractC1064d;
import c10.C1332a1;
import c10.C1338c1;
import c20.C1498j;
import c20.C1499k;
import c20.C1506r;
import h00.AbstractC5254o;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.DestroyFailedException;
import org.bouncycastle.jcajce.provider.asymmetric.util.KdfUtil;
import t00.C9699a;
import w00.C10894a;
import y10.C12243p;

/* JADX INFO: loaded from: classes2.dex */
public class MLKEMKeyGeneratorSpi extends KeyGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final C1332a1 f33204a;

    /* JADX INFO: renamed from: b */
    public C1499k f33205b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f33206c;

    /* JADX INFO: renamed from: d */
    public C1498j f33207d;

    public static class MLKEM1024 extends MLKEMKeyGeneratorSpi {
        public MLKEM1024() {
            super(C1332a1.f5471e);
        }
    }

    public static class MLKEM512 extends MLKEMKeyGeneratorSpi {
        public MLKEM512() {
            super(C1332a1.f5469c);
        }
    }

    public static class MLKEM768 extends MLKEMKeyGeneratorSpi {
        public MLKEM768() {
            super(C1332a1.f5470d);
        }
    }

    public MLKEMKeyGeneratorSpi() {
        this(null);
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final SecretKey engineGenerateKey() {
        C1499k c1499k = this.f33205b;
        if (c1499k == null) {
            C9699a c9699a = new C9699a(((BCMLKEMPrivateKey) this.f33207d.f6027e).f33190a);
            byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33207d.f6028f);
            byte[] bArrM16756b = KdfUtil.m16756b(this.f33207d, c9699a.m18990z0(bArrM2647h));
            try {
                return new C12243p(new SecretKeySpec(bArrM16756b, (String) this.f33207d.f6032b), bArrM2647h);
            } finally {
                Arrays.fill(bArrM16756b, (byte) 0);
            }
        }
        BCMLKEMPublicKey bCMLKEMPublicKey = (BCMLKEMPublicKey) c1499k.f6030e;
        SecureRandom secureRandomM12722b = this.f33206c;
        if (secureRandomM12722b == null) {
            secureRandomM12722b = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        C1338c1 c1338c1 = bCMLKEMPublicKey.f33194a;
        byte[] bArr = new byte[32];
        secureRandomM12722b.nextBytes(bArr);
        C10894a c10894aM20284c = C10894a.m20284c((C1332a1) c1338c1.f220b);
        c10894aM20284c.getClass();
        byte[] encoded = c1338c1.getEncoded();
        byte[] bArr2 = new byte[64];
        byte[] bArr3 = new byte[64];
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        C10894a.m20286e(encoded, 0, encoded.length, bArr2, 32);
        C10894a.m20285d(bArr2, bArr3);
        byte[] bArrM18152b = c10894aM20284c.f43432a.m18152b(0, encoded, bArr2, bArr3);
        byte[] bArr4 = new byte[32];
        System.arraycopy(bArr3, 0, bArr4, 0, 32);
        byte[][] bArr5 = {bArr4, bArrM18152b};
        byte[] bArr6 = bArr5[0];
        byte[] bArr7 = bArr5[1];
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArr6);
        if (atomicBoolean.get()) {
            throw new IllegalStateException("data has been destroyed");
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(KdfUtil.m16756b(this.f33205b, bArrM2647h2), (String) this.f33205b.f6032b);
            byte[] bArrM2647h3 = AbstractC1064d.m2647h(bArr7);
            if (atomicBoolean.get()) {
                throw new IllegalStateException("data has been destroyed");
            }
            C12243p c12243p = new C12243p(secretKeySpec, bArrM2647h3);
            try {
                if (!atomicBoolean.getAndSet(true)) {
                    AbstractC1064d.m2646g(bArr6);
                    AbstractC1064d.m2646g(bArr7);
                }
            } catch (DestroyFailedException unused) {
            }
            return c12243p;
        } catch (Throwable th2) {
            try {
                if (!atomicBoolean.getAndSet(true)) {
                    AbstractC1064d.m2646g(bArr6);
                    AbstractC1064d.m2646g(bArr7);
                }
            } catch (DestroyFailedException unused2) {
            }
            throw th2;
        }
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(int i11, SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    public MLKEMKeyGeneratorSpi(C1332a1 c1332a1) {
        this.f33204a = c1332a1;
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(SecureRandom secureRandom) {
        throw new UnsupportedOperationException("Operation not supported");
    }

    @Override // javax.crypto.KeyGeneratorSpi
    public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        this.f33206c = secureRandom;
        boolean z9 = algorithmParameterSpec instanceof C1499k;
        C1332a1 c1332a1 = this.f33204a;
        if (z9) {
            this.f33205b = (C1499k) algorithmParameterSpec;
            this.f33207d = null;
            if (c1332a1 != null) {
                String str = C1506r.m3348a(c1332a1.f5472a).f6055a;
                if (!str.equals(this.f33205b.f6030e.getAlgorithm())) {
                    throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str));
                }
                return;
            }
            return;
        }
        if (!(algorithmParameterSpec instanceof C1498j)) {
            throw new InvalidAlgorithmParameterException("unknown spec");
        }
        this.f33205b = null;
        this.f33207d = (C1498j) algorithmParameterSpec;
        if (c1332a1 != null) {
            String str2 = C1506r.m3348a(c1332a1.f5472a).f6055a;
            if (!str2.equals(this.f33207d.f6027e.getAlgorithm())) {
                throw new InvalidAlgorithmParameterException("key generator locked to ".concat(str2));
            }
        }
    }
}
