package org.bouncycastle.jcajce.provider.asymmetric.edec;

import b50.AbstractC1068h;
import c10.AbstractC1333b;
import c10.C1395v1;
import c10.C1401x1;
import h00.InterfaceC5243i0;
import h00.InterfaceC5261t;
import h00.InterfaceC5263v;
import i00.C5592g;
import j10.AbstractC5985a;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.AlgorithmParameterSpec;
import l00.C6479c0;
import l00.C6481d0;
import l00.C6485f0;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi;
import p306m8.C7238b;
import p403qr.C8626f1;
import p474u9.AbstractC10177l0;
import q00.C8483m;

/* JADX INFO: loaded from: classes2.dex */
public class KeyAgreementSpi extends BaseAgreementSpi {

    /* JADX INFO: renamed from: h */
    public InterfaceC5243i0 f33093h;

    /* JADX INFO: renamed from: i */
    public byte[] f33094i;

    public static final class X25519 extends KeyAgreementSpi {
        public X25519() {
            super("X25519");
        }
    }

    public static class X25519UwithSHA256CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519UwithSHA256CKDF() {
            super("X25519UwithSHA256CKDF", new C8626f1(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class X25519UwithSHA256KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519UwithSHA256KDF() {
            super("X25519UwithSHA256KDF", new C7238b(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X25519withSHA256CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519withSHA256CKDF() {
            super("X25519withSHA256CKDF", new C8626f1(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X25519withSHA256HKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519withSHA256HKDF() {
            super("X25519withSHA256HKDF", new C8483m(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X25519withSHA256KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519withSHA256KDF() {
            super("X25519withSHA256KDF", new C7238b(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class X25519withSHA384CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519withSHA384CKDF() {
            super("X25519withSHA384CKDF", new C8626f1((InterfaceC5263v) new C6481d0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class X25519withSHA512CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X25519withSHA512CKDF() {
            super("X25519withSHA512CKDF", new C8626f1((InterfaceC5263v) new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X448 extends KeyAgreementSpi {
        public X448() {
            super("X448");
        }
    }

    public static class X448UwithSHA512CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448UwithSHA512CKDF() {
            super("X448UwithSHA512CKDF", new C8626f1((InterfaceC5263v) new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class X448UwithSHA512KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448UwithSHA512KDF() {
            super("X448UwithSHA512KDF", new C7238b(new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X448withSHA256CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448withSHA256CKDF() {
            super("X448withSHA256CKDF", new C8626f1(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static class X448withSHA384CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448withSHA384CKDF() {
            super("X448withSHA384CKDF", new C8626f1((InterfaceC5263v) new C6481d0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X448withSHA512CKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448withSHA512CKDF() {
            super("X448withSHA512CKDF", new C8626f1((InterfaceC5263v) new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X448withSHA512HKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448withSHA512HKDF() {
            super("X448withSHA512HKDF", new C8483m(new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class X448withSHA512KDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public X448withSHA512KDF() {
            super("X448withSHA512KDF", new C7238b(new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class XDH extends KeyAgreementSpi {
        public XDH() {
            super("XDH");
        }
    }

    public static final class XDHwithSHA256HKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XDHwithSHA256HKDF() {
            super("XDH", new C8483m(new C6479c0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class XDHwithSHA384HKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XDHwithSHA384HKDF() {
            super("XDH", new C8483m(new C6481d0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public static final class XDHwithSHA512HKDF extends KeyAgreementSpi {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XDHwithSHA512HKDF() {
            super("XDH", new C8483m(new C6485f0()));
            int i11 = AbstractC5985a.f26833a;
        }
    }

    public KeyAgreementSpi(String str) {
        super(AbstractC1068h.m2669c("org.bouncycastle.emulate.oracle") ? "XDH" : str, null);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: a */
    public final byte[] mo16660a() {
        return this.f33094i;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseAgreementSpi
    /* JADX INFO: renamed from: b */
    public final void mo16661b(Key key, AlgorithmParameterSpec algorithmParameterSpec) throws InvalidKeyException, InvalidAlgorithmParameterException {
        String str;
        if (!(key instanceof PrivateKey)) {
            throw new InvalidKeyException("private XDH key required");
        }
        AbstractC1333b abstractC1333bM16698a = EdECUtil.m16698a((PrivateKey) key);
        if (abstractC1333bM16698a instanceof C1395v1) {
            str = "X25519";
        } else {
            if (!(abstractC1333bM16698a instanceof C1401x1)) {
                throw new InvalidKeyException("unsupported private key type");
            }
            str = "X448";
        }
        this.f33093h = m16700d(str);
        this.f33301c = null;
        if (algorithmParameterSpec != null) {
            this.f33093h.mo12714a(abstractC1333bM16698a);
            throw new InvalidAlgorithmParameterException("unknown ParameterSpec");
        }
        this.f33093h.mo12714a(abstractC1333bM16698a);
        if (this.f33300b == null || this.f33301c != null) {
            return;
        }
        this.f33301c = new byte[0];
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC5243i0 m16700d(String str) throws InvalidKeyException {
        String str2 = this.f33299a;
        if (!str2.equals("XDH") && !str2.startsWith(str)) {
            throw new InvalidKeyException("inappropriate key for ".concat(str2));
        }
        if (str2.indexOf(85) > 0) {
            return str.startsWith("X448") ? new C5592g(new C5592g(1)) : new C5592g(new C5592g(0));
        }
        return str.startsWith("X448") ? new C5592g(1) : new C5592g(0);
    }

    @Override // javax.crypto.KeyAgreementSpi
    public final Key engineDoPhase(Key key, boolean z9) throws InvalidKeyException {
        if (!(key instanceof PublicKey)) {
            throw new InvalidKeyException("public XDH key required");
        }
        InterfaceC5243i0 interfaceC5243i0 = this.f33093h;
        String str = this.f33299a;
        if (interfaceC5243i0 == null) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " not initialised."));
        }
        if (!z9) {
            throw new IllegalStateException(AbstractC10177l0.m19441g(str, " can only be between two parties."));
        }
        AbstractC1333b abstractC1333bM16699b = EdECUtil.m16699b((PublicKey) key);
        byte[] bArr = new byte[this.f33093h.mo12716c()];
        this.f33094i = bArr;
        this.f33093h.mo12715b(abstractC1333bM16699b, bArr, 0);
        return null;
    }

    public KeyAgreementSpi(String str, InterfaceC5261t interfaceC5261t) {
        super(AbstractC1068h.m2669c("org.bouncycastle.emulate.oracle") ? "XDH" : str, interfaceC5261t);
    }
}
