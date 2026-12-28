package d20;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;

/* JADX INFO: renamed from: d20.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3822b {
    /* JADX INFO: renamed from: A */
    KeyFactory mo11170A(String str);

    /* JADX INFO: renamed from: a */
    Signature mo11171a(String str);

    /* JADX INFO: renamed from: d */
    MessageDigest mo11172d(String str);

    /* JADX INFO: renamed from: k */
    Cipher mo11173k(String str);

    /* JADX INFO: renamed from: q */
    Mac mo11174q(String str);

    /* JADX INFO: renamed from: s */
    SecureRandom mo11175s();

    /* JADX INFO: renamed from: v */
    CertificateFactory mo11176v(String str);

    /* JADX INFO: renamed from: x */
    AlgorithmParameters mo11177x(String str);

    /* JADX INFO: renamed from: y */
    SecretKeyFactory mo11178y(String str);
}
