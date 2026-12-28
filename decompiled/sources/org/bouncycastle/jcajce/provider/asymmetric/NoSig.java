package org.bouncycastle.jcajce.provider.asymmetric;

import f00.InterfaceC4496o0;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureSpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
public class NoSig {

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        /* JADX INFO: renamed from: a */
        public final void mo16628a(ConfigurableProvider configurableProvider) {
            AbstractC6317a.m14179w(AbstractC6317a.m14173q(new StringBuilder("Signature."), InterfaceC4496o0.f22091t, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.NoSig$SigSpi", "Signature."), InterfaceC4496o0.f22092u, configurableProvider, "org.bouncycastle.jcajce.provider.asymmetric.NoSig$SigSpi");
        }
    }

    public static class SigSpi extends SignatureSpi {
        @Override // java.security.SignatureSpi
        public final Object engineGetParameter(String str) {
            return null;
        }

        @Override // java.security.SignatureSpi
        public final void engineInitSign(PrivateKey privateKey) throws InvalidKeyException {
            throw new InvalidKeyException("attempt to pass private key to NoSig");
        }

        @Override // java.security.SignatureSpi
        public final void engineInitVerify(PublicKey publicKey) throws InvalidKeyException {
            throw new InvalidKeyException("attempt to pass public key to NoSig");
        }

        @Override // java.security.SignatureSpi
        public final void engineSetParameter(String str, Object obj) {
        }

        @Override // java.security.SignatureSpi
        public final byte[] engineSign() {
            return new byte[0];
        }

        @Override // java.security.SignatureSpi
        public final void engineUpdate(byte b9) {
        }

        @Override // java.security.SignatureSpi
        public final boolean engineVerify(byte[] bArr) {
            return false;
        }

        @Override // java.security.SignatureSpi
        public final void engineUpdate(byte[] bArr, int i11, int i12) {
        }
    }
}
