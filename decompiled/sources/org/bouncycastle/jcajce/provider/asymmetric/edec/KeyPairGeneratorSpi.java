package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b10.C0979b;
import c10.AbstractC1333b;
import c20.C1493e;
import d20.AbstractC3825e;
import h00.AbstractC5254o;
import h00.C5248l;
import h00.C5250m;
import h00.InterfaceC5228b;
import h20.C5285b;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.KeyPair;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.ECGenParameterSpec;
import o10.InterfaceC7769a;
import q00.C8481k;
import q00.C8489s;

/* JADX INFO: loaded from: classes2.dex */
public class KeyPairGeneratorSpi extends java.security.KeyPairGeneratorSpi {

    /* JADX INFO: renamed from: a */
    public final int f33101a;

    /* JADX INFO: renamed from: b */
    public int f33102b;

    /* JADX INFO: renamed from: c */
    public SecureRandom f33103c;

    /* JADX INFO: renamed from: d */
    public InterfaceC5228b f33104d;

    public static final class Ed25519 extends KeyPairGeneratorSpi {
        public Ed25519() {
            super(1);
        }
    }

    public static final class Ed448 extends KeyPairGeneratorSpi {
        public Ed448() {
            super(2);
        }
    }

    public static final class EdDSA extends KeyPairGeneratorSpi {
        public EdDSA() {
            super(-1);
        }
    }

    public static final class X25519 extends KeyPairGeneratorSpi {
        public X25519() {
            super(3);
        }
    }

    public static final class X448 extends KeyPairGeneratorSpi {
        public X448() {
            super(4);
        }
    }

    public static final class XDH extends KeyPairGeneratorSpi {
        public XDH() {
            super(-2);
        }
    }

    public KeyPairGeneratorSpi(int i11) {
        this.f33101a = i11;
        if (((i11 == 1 || i11 == 2) ? -1 : (i11 == 3 || i11 == 4) ? -2 : i11) != i11) {
            this.f33102b = i11;
        }
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final KeyPair generateKeyPair() {
        InterfaceC5228b interfaceC5228b;
        if (this.f33102b == 0) {
            throw new IllegalStateException("generator not correctly initialized");
        }
        if (this.f33104d == null) {
            if (this.f33103c == null) {
                this.f33103c = AbstractC5254o.m12722b();
            }
            int i11 = this.f33102b;
            if (i11 == 1) {
                C8481k c8481k = new C8481k(0);
                SecureRandom secureRandomM12722b = this.f33103c;
                if (secureRandomM12722b == null) {
                    secureRandomM12722b = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal = AbstractC5254o.f24432a;
                }
                c8481k.f35970b = secureRandomM12722b;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                interfaceC5228b = c8481k;
            } else if (i11 == 2) {
                C0979b c0979b = new C0979b();
                SecureRandom secureRandomM12722b2 = this.f33103c;
                if (secureRandomM12722b2 == null) {
                    secureRandomM12722b2 = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal2 = AbstractC5254o.f24432a;
                }
                c0979b.f4113a = secureRandomM12722b2;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                interfaceC5228b = c0979b;
            } else if (i11 == 3) {
                C8489s c8489s = new C8489s();
                SecureRandom secureRandomM12722b3 = this.f33103c;
                if (secureRandomM12722b3 == null) {
                    secureRandomM12722b3 = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal3 = AbstractC5254o.f24432a;
                }
                c8489s.f35993a = secureRandomM12722b3;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                interfaceC5228b = c8489s;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("generator not correctly initialized");
                }
                C8481k c8481k2 = new C8481k(1);
                SecureRandom secureRandomM12722b4 = this.f33103c;
                if (secureRandomM12722b4 == null) {
                    secureRandomM12722b4 = AbstractC5254o.m12722b();
                } else {
                    ThreadLocal threadLocal4 = AbstractC5254o.f24432a;
                }
                c8481k2.f35970b = secureRandomM12722b4;
                ((C5248l) AbstractC5254o.f24436e.get()).getClass();
                interfaceC5228b = c8481k2;
            }
            this.f33104d = interfaceC5228b;
        }
        C5250m c5250mMo2526u = this.f33104d.mo2526u();
        int i12 = this.f33102b;
        if (i12 == 1 || i12 == 2) {
            return new KeyPair(new BCEdDSAPublicKey((AbstractC1333b) c5250mMo2526u.f24428a), new BCEdDSAPrivateKey((AbstractC1333b) c5250mMo2526u.f24429b));
        }
        if (i12 == 3 || i12 == 4) {
            return new KeyPair(new BCXDHPublicKey((AbstractC1333b) c5250mMo2526u.f24428a), new BCXDHPrivateKey((AbstractC1333b) c5250mMo2526u.f24429b));
        }
        throw new IllegalStateException("generator not correctly initialized");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0023 A[PHI: r0
      0x0023: PHI (r0v2 int) = (r0v1 int), (r0v1 int), (r0v5 int), (r0v5 int) binds: [B:23:0x0031, B:24:0x0033, B:11:0x0016, B:12:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(int i11, SecureRandom secureRandom) {
        int i12;
        int i13;
        int i14 = this.f33101a;
        if (i11 == 255 || i11 == 256) {
            i12 = 3;
            if (i14 != -2) {
                i13 = 1;
                if (i14 == -1 || i14 == 1) {
                    i12 = i13;
                } else if (i14 != 3) {
                    throw new InvalidParameterException("key size not configurable");
                }
            }
        } else {
            if (i11 != 448) {
                throw new InvalidParameterException("unknown key size");
            }
            i12 = 4;
            if (i14 != -2) {
                i13 = 2;
                if (i14 == -1 || i14 == 2) {
                    i12 = i13;
                } else if (i14 != 4) {
                    throw new InvalidParameterException("key size not configurable");
                }
            }
        }
        this.f33102b = i12;
        this.f33103c = secureRandom;
        this.f33104d = null;
    }

    @Override // java.security.KeyPairGeneratorSpi
    public final void initialize(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) throws InvalidAlgorithmParameterException {
        String strM11180a;
        int i11;
        int i12;
        if (algorithmParameterSpec instanceof ECGenParameterSpec) {
            strM11180a = ((ECGenParameterSpec) algorithmParameterSpec).getName();
        } else if (algorithmParameterSpec instanceof C5285b) {
            strM11180a = ((C5285b) algorithmParameterSpec).f24518a;
        } else if (algorithmParameterSpec instanceof C1493e) {
            strM11180a = ((C1493e) algorithmParameterSpec).f6009a;
        } else {
            strM11180a = AbstractC3825e.m11180a(algorithmParameterSpec);
        }
        if (strM11180a == null) {
            throw new InvalidAlgorithmParameterException("invalid parameterSpec: " + algorithmParameterSpec);
        }
        if (strM11180a.equalsIgnoreCase("X25519") || strM11180a.equals(InterfaceC7769a.f32524a.m18019E())) {
            i11 = 3;
        } else if (strM11180a.equalsIgnoreCase("Ed25519") || strM11180a.equals(InterfaceC7769a.f32526c.m18019E())) {
            i11 = 1;
        } else if (strM11180a.equalsIgnoreCase("X448") || strM11180a.equals(InterfaceC7769a.f32525b.m18019E())) {
            i11 = 4;
        } else {
            if (!strM11180a.equalsIgnoreCase("Ed448") && !strM11180a.equals(InterfaceC7769a.f32527d.m18019E())) {
                throw new InvalidAlgorithmParameterException("invalid parameterSpec name: ".concat(strM11180a));
            }
            i11 = 2;
        }
        int i13 = this.f33101a;
        if (i13 != i11) {
            if (i11 == 1 || i11 == 2) {
                i12 = -1;
            } else {
                i12 = (i11 == 3 || i11 == 4) ? -2 : i11;
            }
            if (i13 != i12) {
                throw new InvalidAlgorithmParameterException("parameterSpec for wrong curve type");
            }
        }
        this.f33102b = i11;
        this.f33103c = secureRandom;
        this.f33104d = null;
    }
}
