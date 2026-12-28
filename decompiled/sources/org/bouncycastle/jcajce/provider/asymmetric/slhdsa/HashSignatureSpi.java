package org.bouncycastle.jcajce.provider.asymmetric.slhdsa;

import c10.C1386s1;
import c10.C1389t1;
import g10.C5022g;
import h00.InterfaceC5238g;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature;

/* JADX INFO: loaded from: classes2.dex */
public class HashSignatureSpi extends BaseDeterministicOrRandomSignature {

    /* JADX INFO: renamed from: g */
    public final C5022g f33285g;

    public static class Direct extends HashSignatureSpi {
        public Direct() {
            super(new C5022g());
        }
    }

    public HashSignatureSpi(C5022g c5022g) {
        this.f33285g = c5022g;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: b */
    public final void mo16711b(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f33285g.mo1363a(z9, interfaceC5238g);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: c */
    public final void mo16712c(PrivateKey privateKey, SecureRandom secureRandom) throws InvalidKeyException {
        ((java.security.SignatureSpi) this).appRandom = secureRandom;
        if (!(privateKey instanceof BCSLHDSAPrivateKey)) {
            throw new InvalidKeyException("unknown private key passed to SLH-DSA");
        }
        this.f33309e = ((BCSLHDSAPrivateKey) privateKey).f33282a;
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: d */
    public final void mo16713d(byte b9) {
        this.f33285g.mo1366d(b9);
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: e */
    public final void mo16714e(int i11, int i12, byte[] bArr) {
        this.f33285g.mo1367e(i11, i12, bArr);
    }

    @Override // java.security.SignatureSpi
    public final byte[] engineSign() throws SignatureException {
        if (!(this.f33309e instanceof C1386s1)) {
            throw new SignatureException("engine initialized for verification");
        }
        try {
            try {
                byte[] bArrMo1373k = this.f33285g.mo1373k();
                this.f33310f = true;
                return bArrMo1373k;
            } catch (Exception e2) {
                throw new SignatureException(e2.toString());
            }
        } catch (Throwable th2) {
            this.f33310f = true;
            throw th2;
        }
    }

    @Override // java.security.SignatureSpi
    public final boolean engineVerify(byte[] bArr) throws SignatureException {
        if (!(this.f33309e instanceof C1389t1)) {
            throw new SignatureException("engine initialized for signing");
        }
        try {
            return this.f33285g.mo1371i(bArr);
        } finally {
            this.f33310f = true;
        }
    }

    @Override // org.bouncycastle.jcajce.provider.asymmetric.util.BaseDeterministicOrRandomSignature
    /* JADX INFO: renamed from: f */
    public final void mo16715f(PublicKey publicKey) throws InvalidKeyException {
        if (!(publicKey instanceof BCSLHDSAPublicKey)) {
            throw new InvalidKeyException("unknown public key passed to SLH-DSA");
        }
        this.f33309e = ((BCSLHDSAPublicKey) publicKey).f33284a;
    }
}
