package org.bouncycastle.jce.provider;

import d00.C3688d;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import z10.InterfaceC12963b;

/* JADX INFO: loaded from: classes2.dex */
class PrincipalUtils {
    /* JADX INFO: renamed from: a */
    public static C3688d m16969a(Object obj) {
        if (obj instanceof X509Certificate) {
            return m16971c((X509Certificate) obj);
        }
        if (obj == null) {
            throw new IllegalStateException();
        }
        throw new ClassCastException();
    }

    /* JADX INFO: renamed from: b */
    public static C3688d m16970b(X509CRL x509crl) {
        return m16973e(x509crl.getIssuerX500Principal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static C3688d m16971c(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof InterfaceC12963b)) {
            if (x509Certificate != 0) {
                return m16973e(x509Certificate.getIssuerX500Principal());
            }
            throw new IllegalStateException();
        }
        C3688d c3688dMo16785a = ((InterfaceC12963b) x509Certificate).mo16785a();
        if (c3688dMo16785a != null) {
            return c3688dMo16785a;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static C3688d m16972d(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof InterfaceC12963b)) {
            if (x509Certificate != 0) {
                return m16973e(x509Certificate.getSubjectX500Principal());
            }
            throw new IllegalStateException();
        }
        C3688d c3688dMo16786b = ((InterfaceC12963b) x509Certificate).mo16786b();
        if (c3688dMo16786b != null) {
            return c3688dMo16786b;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: e */
    public static C3688d m16973e(X500Principal x500Principal) {
        if (x500Principal == null) {
            throw new IllegalStateException();
        }
        byte[] encoded = x500Principal.getEncoded();
        if (encoded == null) {
            throw new IllegalStateException();
        }
        C3688d c3688dM10913q = C3688d.m10913q(encoded);
        if (c3688dM10913q != null) {
            return c3688dM10913q;
        }
        throw new IllegalStateException();
    }
}
