package org.bouncycastle.jcajce.provider.keystore.util;

import b50.AbstractC1068h;
import d20.InterfaceC3822b;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.Enumeration;
import org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi;

/* JADX INFO: loaded from: classes2.dex */
public class AdaptingKeyStoreSpi extends KeyStoreSpi {

    /* JADX INFO: renamed from: a */
    public final JKSKeyStoreSpi f33533a;

    /* JADX INFO: renamed from: b */
    public final KeyStoreSpi f33534b;

    /* JADX INFO: renamed from: c */
    public KeyStoreSpi f33535c;

    public AdaptingKeyStoreSpi(InterfaceC3822b interfaceC3822b, KeyStoreSpi keyStoreSpi) {
        this.f33533a = new JKSKeyStoreSpi(interfaceC3822b);
        this.f33534b = keyStoreSpi;
        this.f33535c = keyStoreSpi;
    }

    @Override // java.security.KeyStoreSpi
    public final Enumeration engineAliases() {
        return this.f33535c.engineAliases();
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineContainsAlias(String str) {
        return this.f33535c.engineContainsAlias(str);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineDeleteEntry(String str) throws KeyStoreException {
        this.f33535c.engineDeleteEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate engineGetCertificate(String str) {
        return this.f33535c.engineGetCertificate(str);
    }

    @Override // java.security.KeyStoreSpi
    public final String engineGetCertificateAlias(Certificate certificate) {
        return this.f33535c.engineGetCertificateAlias(certificate);
    }

    @Override // java.security.KeyStoreSpi
    public final Certificate[] engineGetCertificateChain(String str) {
        return this.f33535c.engineGetCertificateChain(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Date engineGetCreationDate(String str) {
        return this.f33535c.engineGetCreationDate(str);
    }

    @Override // java.security.KeyStoreSpi
    public final Key engineGetKey(String str, char[] cArr) {
        return this.f33535c.engineGetKey(str, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsCertificateEntry(String str) {
        return this.f33535c.engineIsCertificateEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineIsKeyEntry(String str) {
        return this.f33535c.engineIsKeyEntry(str);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        KeyStoreSpi keyStoreSpi = this.f33534b;
        if (inputStream == null) {
            this.f33535c = keyStoreSpi;
            keyStoreSpi.engineLoad(null, cArr);
            return;
        }
        if (AbstractC1068h.m2669c("keystore.type.compat") || !(keyStoreSpi instanceof PKCS12KeyStoreSpi)) {
            if (!inputStream.markSupported()) {
                inputStream = new BufferedInputStream(inputStream);
            }
            inputStream.mark(8);
            JKSKeyStoreSpi jKSKeyStoreSpi = this.f33533a;
            if (jKSKeyStoreSpi.engineProbe(inputStream)) {
                this.f33535c = jKSKeyStoreSpi;
            } else {
                this.f33535c = keyStoreSpi;
            }
            inputStream.reset();
        } else {
            this.f33535c = keyStoreSpi;
        }
        this.f33535c.engineLoad(inputStream, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final boolean engineProbe(InputStream inputStream) {
        KeyStoreSpi keyStoreSpi = this.f33535c;
        if (keyStoreSpi instanceof PKCS12KeyStoreSpi) {
            ((PKCS12KeyStoreSpi) keyStoreSpi).getClass();
        }
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        this.f33535c.engineSetCertificateEntry(str, certificate);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        this.f33535c.engineSetKeyEntry(str, key, cArr, certificateArr);
    }

    @Override // java.security.KeyStoreSpi
    public final int engineSize() {
        return this.f33535c.engineSize();
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.f33535c.engineStore(outputStream, cArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.f33535c.engineLoad(loadStoreParameter);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        this.f33535c.engineSetKeyEntry(str, bArr, certificateArr);
    }

    @Override // java.security.KeyStoreSpi
    public final void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        this.f33535c.engineStore(loadStoreParameter);
    }
}
