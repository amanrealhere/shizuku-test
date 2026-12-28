package org.bouncycastle.jcajce.provider.asymmetric.p352dh;

import b50.AbstractC1062b;
import c10.C1357j;
import c10.C1363l;
import c20.C1492d;
import h00.InterfaceC5261t;
import h00.InterfaceC5263v;
import i00.C5591f;
import j00.C5976b;
import j10.AbstractC5985a;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l00.C6477b0;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import l00.C6515z;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p306m8.C7238b;
import p403qr.C8626f1;
import p457t9.C9781v;

/* JADX INFO: loaded from: classes2.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: n */
    public static final BigInteger f32901n = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: o */
    public static final BigInteger f32902o = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: h */
    public final C9781v f32903h;

    /* JADX INFO: renamed from: i */
    public final C5591f f32904i;

    /* JADX INFO: renamed from: j */
    public BigInteger f32905j;

    /* JADX INFO: renamed from: k */
    public BigInteger f32906k;

    /* JADX INFO: renamed from: l */
    public BigInteger f32907l;

    /* JADX INFO: renamed from: m */
    public byte[] f32908m;

    public static class DHUwithSHA1CKDF extends KeyAgreementSpi {
        public DHUwithSHA1CKDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA1CKDF", c9781v, new C8626f1(new C6515z()));
        }
    }

    public static class DHUwithSHA1KDF extends KeyAgreementSpi {
        public DHUwithSHA1KDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA1KDF", c9781v, new C7238b(new C6515z()));
        }
    }

    public static class DHUwithSHA224CKDF extends KeyAgreementSpi {
        public DHUwithSHA224CKDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA224CKDF", c9781v, new C8626f1(new C6477b0()));
        }
    }

    public static class DHUwithSHA224KDF extends KeyAgreementSpi {
        public DHUwithSHA224KDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA224KDF", c9781v, new C7238b(new C6477b0()));
        }
    }

    public static class DHUwithSHA256CKDF extends KeyAgreementSpi {
        public DHUwithSHA256CKDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA256CKDF", c9781v, new C8626f1(new C6479c0()));
        }
    }

    public static class DHUwithSHA256KDF extends KeyAgreementSpi {
        public DHUwithSHA256KDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA256KDF", c9781v, new C7238b(new C6479c0()));
        }
    }

    public static class DHUwithSHA384CKDF extends KeyAgreementSpi {
        public DHUwithSHA384CKDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA384CKDF", c9781v, new C8626f1((InterfaceC5263v) new C6481d0()));
        }
    }

    public static class DHUwithSHA384KDF extends KeyAgreementSpi {
        public DHUwithSHA384KDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA384KDF", c9781v, new C7238b(new C6481d0()));
        }
    }

    public static class DHUwithSHA512CKDF extends KeyAgreementSpi {
        public DHUwithSHA512CKDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA512CKDF", c9781v, new C8626f1((InterfaceC5263v) new C6485f0()));
        }
    }

    public static class DHUwithSHA512KDF extends KeyAgreementSpi {
        public DHUwithSHA512KDF() {
            C9781v c9781v = new C9781v();
            int i11 = AbstractC5985a.f26833a;
            super("DHUwithSHA512KDF", c9781v, new C7238b(new C6485f0()));
        }
    }

    public static class DHwithRFC2631KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithRFC2631KDF() {
            super("DHwithRFC2631KDF", new C5976b(new C6515z()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA1CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA1CKDF() {
            super("DHwithSHA1CKDF", new C8626f1(new C6515z()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA1KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA1KDF() {
            super("DHwithSHA1CKDF", new C7238b(new C6515z()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA224CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA224CKDF() {
            super("DHwithSHA224CKDF", new C8626f1(new C6477b0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA224KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA224KDF() {
            super("DHwithSHA224CKDF", new C7238b(new C6477b0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA256CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA256CKDF() {
            super("DHwithSHA256CKDF", new C8626f1(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA256KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA256KDF() {
            super("DHwithSHA256CKDF", new C7238b(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA384CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA384CKDF() {
            super("DHwithSHA384CKDF", new C8626f1((InterfaceC5263v) new C6481d0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA384KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA384KDF() {
            super("DHwithSHA384KDF", new C7238b(new C6481d0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA512CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA512CKDF() {
            super("DHwithSHA512CKDF", new C8626f1((InterfaceC5263v) new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class DHwithSHA512KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DHwithSHA512KDF() {
            super("DHwithSHA512KDF", new C7238b(new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class MQVwithSHA1CKDF extends KeyAgreementSpi {
        public MQVwithSHA1CKDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA1CKDF", c5591f, new C8626f1(new C6515z()));
        }
    }

    public static class MQVwithSHA1KDF extends KeyAgreementSpi {
        public MQVwithSHA1KDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA1KDF", c5591f, new C7238b(new C6515z()));
        }
    }

    public static class MQVwithSHA224CKDF extends KeyAgreementSpi {
        public MQVwithSHA224CKDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA224CKDF", c5591f, new C8626f1(new C6477b0()));
        }
    }

    public static class MQVwithSHA224KDF extends KeyAgreementSpi {
        public MQVwithSHA224KDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA224KDF", c5591f, new C7238b(new C6477b0()));
        }
    }

    public static class MQVwithSHA256CKDF extends KeyAgreementSpi {
        public MQVwithSHA256CKDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA256CKDF", c5591f, new C8626f1(new C6479c0()));
        }
    }

    public static class MQVwithSHA256KDF extends KeyAgreementSpi {
        public MQVwithSHA256KDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA256KDF", c5591f, new C7238b(new C6479c0()));
        }
    }

    public static class MQVwithSHA384CKDF extends KeyAgreementSpi {
        public MQVwithSHA384CKDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA384CKDF", c5591f, new C8626f1((InterfaceC5263v) new C6481d0()));
        }
    }

    public static class MQVwithSHA384KDF extends KeyAgreementSpi {
        public MQVwithSHA384KDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA384KDF", c5591f, new C7238b(new C6481d0()));
        }
    }

    public static class MQVwithSHA512CKDF extends KeyAgreementSpi {
        public MQVwithSHA512CKDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA512CKDF", c5591f, new C8626f1((InterfaceC5263v) new C6485f0()));
        }
    }

    public static class MQVwithSHA512KDF extends KeyAgreementSpi {
        public MQVwithSHA512KDF() {
            C5591f c5591f = new C5591f();
            int i11 = AbstractC5985a.f26833a;
            super("MQVwithSHA512KDF", c5591f, new C7238b(new C6485f0()));
        }
    }

    public KeyAgreementSpi() {
        this("Diffie-Hellman", null);
    }

    /* JADX INFO: renamed from: e */
    public static void m16659e(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof DHPublicKey)) {
            throw new InvalidKeyException("public key not a DHPublicKey");
        }
        if (publicKey instanceof BCDHPublicKey) {
            return;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) publicKey;
        DHParameterSpec params = dHPublicKey.getParams();
        if (params instanceof C1492d) {
            new C1363l(dHPublicKey.getY(), ((C1492d) params).m3339a());
            return;
        }
        new C1363l(dHPublicKey.getY(), new C1357j(params.getL(), params.getP(), params.getG()));
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: a */
    public final byte[] mo16660a() {
        return this.f32908m;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: b */
    public final void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (!(key instanceof DHPrivateKey)) {
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey for initialisation");
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
        if (algorithmParameterSpec == null) {
            this.f32906k = dHPrivateKey.getParams().getP();
            this.f32907l = dHPrivateKey.getParams().getG();
        } else {
            if (!(algorithmParameterSpec instanceof DHParameterSpec)) {
                throw new InvalidAlgorithmParameterException("DHKeyAgreement only accepts DHParameterSpec");
            }
            DHParameterSpec dHParameterSpec = (DHParameterSpec) algorithmParameterSpec;
            this.f32906k = dHParameterSpec.getP();
            this.f32907l = dHParameterSpec.getG();
            this.f33301c = null;
        }
        BigInteger x2 = dHPrivateKey.getX();
        this.f32905j = x2;
        this.f32908m = m16662d(x2);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m16662d(BigInteger bigInteger) {
        return AbstractC1062b.m2605c((this.f32906k.bitLength() + 7) / 8, bigInteger);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final Key engineDoPhase(Key key, boolean z9) throws InvalidKeyException {
        if (this.f32905j == null) {
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        }
        if (!(key instanceof DHPublicKey)) {
            throw new InvalidKeyException("DHKeyAgreement doPhase requires DHPublicKey");
        }
        DHPublicKey dHPublicKey = (DHPublicKey) key;
        if (!dHPublicKey.getParams().getG().equals(this.f32907l) || !dHPublicKey.getParams().getP().equals(this.f32906k)) {
            throw new InvalidKeyException("DHPublicKey not for this KeyAgreement!");
        }
        BigInteger y6 = dHPublicKey.getY();
        if (y6 != null && y6.compareTo(f32902o) >= 0) {
            BigInteger bigInteger = this.f32906k;
            BigInteger bigInteger2 = f32901n;
            if (y6.compareTo(bigInteger.subtract(bigInteger2)) < 0) {
                if (this.f32903h != null) {
                    if (!z9) {
                        throw new IllegalStateException("unified Diffie-Hellman can use only two key pairs");
                    }
                    m16659e((PublicKey) key);
                    throw null;
                }
                if (this.f32904i != null) {
                    if (!z9) {
                        throw new IllegalStateException("MQV Diffie-Hellman can use only two key pairs");
                    }
                    m16659e((PublicKey) key);
                    throw null;
                }
                BigInteger bigIntegerModPow = y6.modPow(this.f32905j, this.f32906k);
                if (bigIntegerModPow.compareTo(bigInteger2) == 0) {
                    throw new InvalidKeyException("Shared key can't be 1");
                }
                this.f32908m = m16662d(bigIntegerModPow);
                if (z9) {
                    return null;
                }
                DHParameterSpec params = dHPublicKey.getParams();
                BCDHPublicKey bCDHPublicKey = new BCDHPublicKey();
                bCDHPublicKey.f32888a = bigIntegerModPow;
                bCDHPublicKey.f32890c = params;
                bCDHPublicKey.f32889b = params instanceof C1492d ? new C1363l(bigIntegerModPow, ((C1492d) params).m3339a()) : new C1363l(bigIntegerModPow, new C1357j(0, params.getP(), params.getG()));
                return bCDHPublicKey;
            }
        }
        throw new InvalidKeyException("Invalid DH PublicKey");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public final int engineGenerateSecret(byte[] bArr, int i11) {
        if (this.f32905j != null) {
            return super.engineGenerateSecret(bArr, i11);
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public final void engineInit(Key key, SecureRandom secureRandom) throws InvalidKeyException {
        if (!(key instanceof DHPrivateKey)) {
            throw new InvalidKeyException("DHKeyAgreement requires DHPrivateKey");
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) key;
        this.f32906k = dHPrivateKey.getParams().getP();
        this.f32907l = dHPrivateKey.getParams().getG();
        BigInteger x2 = dHPrivateKey.getX();
        this.f32905j = x2;
        this.f32908m = m16662d(x2);
    }

    public KeyAgreementSpi(String str, InterfaceC5261t interfaceC5261t) {
        super(str, interfaceC5261t);
        this.f32903h = null;
        this.f32904i = null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public final SecretKey engineGenerateSecret(String str) {
        if (this.f32905j == null) {
            throw new IllegalStateException("Diffie-Hellman not initialised.");
        }
        if (!str.equals("TlsPremasterSecret")) {
            return super.engineGenerateSecret(str);
        }
        byte[] bArr = this.f32908m;
        if (bArr[0] == 0) {
            int i11 = 0;
            while (i11 < bArr.length && bArr[i11] == 0) {
                i11++;
            }
            int length = bArr.length - i11;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i11, bArr2, 0, length);
            bArr = bArr2;
        }
        return new SecretKeySpec(bArr, str);
    }

    public KeyAgreementSpi(String str, C5591f c5591f, InterfaceC5261t interfaceC5261t) {
        super(str, interfaceC5261t);
        this.f32903h = null;
        this.f32904i = c5591f;
    }

    public KeyAgreementSpi(String str, C9781v c9781v, InterfaceC5261t interfaceC5261t) {
        super(str, interfaceC5261t);
        this.f32903h = c9781v;
        this.f32904i = null;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi, javax.crypto.KeyAgreementSpi
    public final byte[] engineGenerateSecret() {
        if (this.f32905j != null) {
            return super.engineGenerateSecret();
        }
        throw new IllegalStateException("Diffie-Hellman not initialised.");
    }
}
