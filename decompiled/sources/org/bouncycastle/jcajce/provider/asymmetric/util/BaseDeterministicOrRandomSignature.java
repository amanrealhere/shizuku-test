package org.bouncycastle.jcajce.provider.asymmetric.util;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import c10.C1341d1;
import c10.C1347f1;
import c20.C1491c;
import d20.C3821a;
import d20.C3824d;
import h00.InterfaceC5238g;
import java.security.AccessController;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseDeterministicOrRandomSignature extends SignatureSpi {

    /* JADX INFO: renamed from: c */
    public AlgorithmParameters f33307c;

    /* JADX INFO: renamed from: d */
    public C1491c f33308d;

    /* JADX INFO: renamed from: e */
    public AbstractC1333b f33309e;

    /* JADX INFO: renamed from: a */
    public final C3821a f33305a = new C3821a();

    /* JADX INFO: renamed from: f */
    public boolean f33310f = true;

    /* JADX INFO: renamed from: b */
    public final C1491c f33306b = C1491c.f6003b;

    /* JADX INFO: renamed from: a */
    public final void m16728a() {
        boolean z9;
        InterfaceC5238g interfaceC5238g;
        AbstractC1333b abstractC1333b = this.f33309e;
        if (abstractC1333b.f5474a) {
            SecureRandom secureRandom = ((SignatureSpi) this).appRandom;
            InterfaceC5238g c1347f1 = abstractC1333b;
            if (secureRandom != null) {
                c1347f1 = new C1347f1(abstractC1333b, secureRandom);
            }
            C1491c c1491c = this.f33308d;
            InterfaceC5238g c1341d1 = c1347f1;
            if (c1491c != null) {
                c1341d1 = new C1341d1(c1347f1, AbstractC1064d.m2647h(c1491c.f6004a));
            }
            z9 = true;
            interfaceC5238g = c1341d1;
        } else {
            C1491c c1491c2 = this.f33308d;
            InterfaceC5238g c1341d2 = abstractC1333b;
            if (c1491c2 != null) {
                c1341d2 = new C1341d1(abstractC1333b, AbstractC1064d.m2647h(c1491c2.f6004a));
            }
            z9 = false;
            interfaceC5238g = c1341d2;
        }
        mo16711b(z9, interfaceC5238g);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo16711b(boolean z9, InterfaceC5238g interfaceC5238g);

    /* JADX INFO: renamed from: c */
    public abstract void mo16712c(PrivateKey privateKey, SecureRandom secureRandom);

    /* JADX INFO: renamed from: d */
    public abstract void mo16713d(byte b9);

    /* JADX INFO: renamed from: e */
    public abstract void mo16714e(int i11, int i12, byte[] bArr);

    @Override // java.security.SignatureSpi
    public final Object engineGetParameter(String str) {
        throw new UnsupportedOperationException("GetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final AlgorithmParameters engineGetParameters() {
        C1491c c1491c;
        if (this.f33307c == null && (c1491c = this.f33308d) != null && c1491c != C1491c.f6003b) {
            try {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("CONTEXT", (Provider) this.f33305a.f21320b);
                this.f33307c = algorithmParameters;
                algorithmParameters.init(this.f33308d);
            } catch (Exception e2) {
                throw AbstractC1064d.m2614B(e2, e2.toString());
            }
        }
        return this.f33307c;
    }

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey) {
        mo16712c(privateKey, null);
        this.f33308d = C1491c.f6003b;
        this.f33310f = true;
        m16728a();
    }

    @Override // java.security.SignatureSpi
    public final void engineInitVerify(PublicKey publicKey) {
        mo16715f(publicKey);
        this.f33308d = C1491c.f6003b;
        this.f33310f = true;
        m16728a();
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(String str, Object obj) {
        throw new UnsupportedOperationException("SetParameter unsupported");
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte b9) {
        this.f33310f = false;
        mo16713d(b9);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo16715f(PublicKey publicKey);

    @Override // java.security.SignatureSpi
    public final void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) {
        mo16712c(privateKey, secureRandom);
        this.f33308d = C1491c.f6003b;
        this.f33310f = true;
        m16728a();
    }

    @Override // java.security.SignatureSpi
    public final void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidAlgorithmParameterException {
        if (algorithmParameterSpec == null && (algorithmParameterSpec = this.f33306b) == null) {
            return;
        }
        if (!this.f33310f) {
            throw new ProviderException("cannot call setParameter in the middle of update");
        }
        if (algorithmParameterSpec instanceof C1491c) {
            this.f33308d = (C1491c) algorithmParameterSpec;
            m16728a();
            return;
        }
        byte[] bArr = (byte[]) AccessController.doPrivileged(new C3824d(1, algorithmParameterSpec));
        if (bArr == null) {
            throw new InvalidAlgorithmParameterException("unknown AlgorithmParameterSpec in signature");
        }
        this.f33308d = new C1491c(bArr);
        m16728a();
    }

    @Override // java.security.SignatureSpi
    public final void engineUpdate(byte[] bArr, int i11, int i12) {
        this.f33310f = false;
        mo16714e(i11, i12, bArr);
    }
}
