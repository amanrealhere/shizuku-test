package p483up;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import g10.C5031p;
import h20.C5286c;
import h20.C5290g;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6413r;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p099dq.AbstractC4012c;
import p376pp.C8251j;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8768l;
import p474u9.AbstractC10162j7;
import p558xp.AbstractC12060b;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12387f1;
import p578y9.AbstractC12417gd;
import p578y9.AbstractC12524md;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: up.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10392c {

    /* JADX INFO: renamed from: a */
    public static final C5286c f41618a = AbstractC10162j7.m19414a("secp256r1");

    /* JADX INFO: renamed from: a */
    public static boolean m19633a(PublicKey publicKey, byte[] bArr, byte[] bArr2) {
        try {
            byte[] bArrM19634b = m19634b(bArr2);
            Signature signature = Signature.getInstance("NONEwithECDSA", AbstractC12060b.f45906a);
            signature.initVerify(publicKey);
            signature.update(bArr);
            return signature.verify(bArrM19634b);
        } catch (Exception e2) {
            AbstractC2834b.m8480A("ECDSA verify error: ", e2.getMessage(), "TdxQuoteVerifier", null);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m19634b(byte[] bArr) {
        int length = bArr.length / 2;
        BigInteger bigInteger = new BigInteger(1, AbstractC7329l.m15697n(0, length, bArr));
        BigInteger bigInteger2 = new BigInteger(1, AbstractC7329l.m15697n(length, bArr.length, bArr));
        C8756h c8756h = new C8756h();
        c8756h.m17969a(new C8768l(bigInteger));
        c8756h.m17969a(new C8768l(bigInteger2));
        C8737a1 c8737a1 = new C8737a1(c8756h);
        c8737a1.f36616c = -1;
        byte[] encoded = c8737a1.getEncoded();
        AbstractC6405j.m14277e(encoded, "getEncoded(...)");
        return encoded;
    }

    /* JADX INFO: renamed from: c */
    public static C5031p m19635c(byte[] bArr) throws InvalidKeySpecException, C8251j, IOException, CertificateException {
        Object obj;
        if (bArr.length < 632) {
            throw new C8251j(null, AbstractC8471a.m17545f(bArr.length, "TDX quote too short: "));
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        int i11 = byteBufferOrder.getShort(0) & 65535;
        int i12 = 65535 & byteBufferOrder.getShort(2);
        long j11 = ((long) byteBufferOrder.getInt(4)) & SeslTokenColorPrimitives.basic_token_gray_white;
        if (j11 != 129) {
            AbstractC12524md.m22040a(16);
            String string = Long.toString(j11, 16);
            AbstractC6405j.m14277e(string, "toString(...)");
            throw new C8251j(null, "quote tee type 0x" + string + ", want 0x81");
        }
        if (i11 != 4) {
            throw new C8251j(null, AbstractC8471a.m17545f(i11, "unsupported quote version "));
        }
        if (i12 != 2) {
            throw new C8251j(null, AbstractC8471a.m17546g(i12, "unsupported attestation key type ", ", want 2 (ECDSA-P256)"));
        }
        byte[] bArrM15697n = AbstractC7329l.m15697n(0, 632, bArr);
        byte[] bArrM15697n2 = AbstractC7329l.m15697n(48, 632, bArr);
        C6413r c6413r = new C6413r();
        c6413r.f28153a = 632;
        byteBufferOrder.getInt(632);
        c6413r.f28153a += 4;
        byte[] bArrM21908b = AbstractC12387f1.m21908b(c6413r, bArr, 64);
        byte[] bArrM21908b2 = AbstractC12387f1.m21908b(c6413r, bArr, 64);
        int iM21907a = AbstractC12387f1.m21907a(byteBufferOrder, c6413r);
        if (iM21907a != 6) {
            throw new C8251j(null, AbstractC8471a.m17546g(iM21907a, "unexpected QE cert data type ", ", want 6"));
        }
        byteBufferOrder.getInt(c6413r.f28153a);
        c6413r.f28153a += 4;
        byte[] bArrM21908b3 = AbstractC12387f1.m21908b(c6413r, bArr, 384);
        byte[] bArrM21908b4 = AbstractC12387f1.m21908b(c6413r, bArr, 64);
        byte[] bArrM21908b5 = AbstractC12387f1.m21908b(c6413r, bArr, AbstractC12387f1.m21907a(byteBufferOrder, c6413r));
        int iM21907a2 = AbstractC12387f1.m21907a(byteBufferOrder, c6413r);
        if (iM21907a2 != 5) {
            throw new C8251j(null, AbstractC8471a.m17546g(iM21907a2, "unexpected PCK cert data type ", ", want 5"));
        }
        int i13 = byteBufferOrder.getInt(c6413r.f28153a);
        c6413r.f28153a += 4;
        byte[] bArrM21908b6 = AbstractC12387f1.m21908b(c6413r, bArr, i13);
        Charset charset = AbstractC12151a.f46090a;
        String str = new String(bArrM21908b6, charset);
        C5031p c5031p = new C5031p(i11, bArrM15697n, bArrM15697n2, bArrM21908b, bArrM21908b2, bArrM21908b3, bArrM21908b4, bArrM21908b5, str);
        byte[] bArrDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArrM15697n);
        AbstractC6405j.m14277e(bArrDigest, "digest(...)");
        if (bArrM21908b2.length != 64) {
            throw new IllegalArgumentException("attestation key must be 64 raw bytes");
        }
        BigInteger bigInteger = new BigInteger(1, AbstractC7329l.m15697n(0, 32, bArrM21908b2));
        BigInteger bigInteger2 = new BigInteger(1, AbstractC7329l.m15697n(32, 64, bArrM21908b2));
        C5286c c5286c = f41618a;
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC", AbstractC12060b.f45906a).generatePublic(new C5290g(c5286c.f24521a.mo13747d(bigInteger, bigInteger2), c5286c));
        AbstractC6405j.m14277e(publicKeyGeneratePublic, "generatePublic(...)");
        if (!m19633a(publicKeyGeneratePublic, bArrDigest, bArrM21908b)) {
            throw new C8251j(null, "TDX quote signature verification failed");
        }
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        byte[] bytes = str.getBytes(charset);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try {
            Collection<? extends Certificate> collectionGenerateCertificates = certificateFactory.generateCertificates(byteArrayInputStream);
            AbstractC6405j.m14277e(collectionGenerateCertificates, "generateCertificates(...)");
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(collectionGenerateCertificates, 10));
            for (Certificate certificate : collectionGenerateCertificates) {
                AbstractC6405j.m14276d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            byteArrayInputStream.close();
            if (arrayList.isEmpty()) {
                throw new C8251j(null, "empty PCK cert chain");
            }
            int iM15647a = AbstractC7315c0.m15647a(AbstractC7333p.m15774d(arrayList, 10));
            if (iM15647a < 16) {
                iM15647a = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM15647a);
            int size = arrayList.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj2 = arrayList.get(i14);
                i14++;
                linkedHashMap.put(((X509Certificate) obj2).getSubjectX500Principal(), obj2);
            }
            int size2 = arrayList.size();
            int i15 = 0;
            loop2: while (true) {
                if (i15 >= size2) {
                    obj = null;
                    break;
                }
                obj = arrayList.get(i15);
                i15++;
                X509Certificate x509Certificate = (X509Certificate) obj;
                if (arrayList.isEmpty()) {
                    break;
                }
                int size3 = arrayList.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size3) {
                        break loop2;
                    }
                    Object obj3 = arrayList.get(i16);
                    i16++;
                    X509Certificate x509Certificate2 = (X509Certificate) obj3;
                    if (AbstractC6405j.m14274b(x509Certificate2, x509Certificate) || !AbstractC6405j.m14274b(x509Certificate2.getIssuerX500Principal(), x509Certificate.getSubjectX500Principal())) {
                    }
                }
            }
            X509Certificate x509Certificate3 = (X509Certificate) obj;
            if (x509Certificate3 == null) {
                throw new C8251j(null, "cannot locate PCK leaf certificate");
            }
            if (AbstractC6405j.m14274b(x509Certificate3.getIssuerX500Principal(), x509Certificate3.getSubjectX500Principal())) {
                throw new C8251j(null, "PCK chain has no non-self-signed leaf certificate");
            }
            try {
                x509Certificate3.checkValidity();
                HashSet hashSet = new HashSet();
                X509Certificate x509Certificate4 = x509Certificate3;
                while (!AbstractC6405j.m14274b(x509Certificate4.getIssuerX500Principal(), x509Certificate4.getSubjectX500Principal())) {
                    if (!hashSet.add(x509Certificate4)) {
                        throw new C8251j(null, "PCK chain contains a cycle");
                    }
                    X509Certificate x509Certificate5 = (X509Certificate) linkedHashMap.get(x509Certificate4.getIssuerX500Principal());
                    if (x509Certificate5 == null) {
                        throw new C8251j(null, AbstractC2834b.m8492i("missing issuer for ", x509Certificate4.getSubjectX500Principal().getName()));
                    }
                    try {
                        x509Certificate5.checkValidity();
                        try {
                            x509Certificate4.verify(x509Certificate5.getPublicKey());
                            x509Certificate4 = x509Certificate5;
                        } catch (Exception e2) {
                            throw new C8251j(e2, AbstractC2834b.m8492i("PCK chain signature invalid at ", x509Certificate4.getSubjectX500Principal().getName()));
                        }
                    } catch (Exception e11) {
                        throw new C8251j(e11, AbstractC2834b.m8492i("PCK chain cert out of validity window: ", x509Certificate5.getSubjectX500Principal().getName()));
                    }
                }
                X509Certificate x509Certificate6 = (X509Certificate) AbstractC10391b.f41617a.getValue();
                if (!Arrays.equals(x509Certificate4.getEncoded(), x509Certificate6.getEncoded())) {
                    throw new C8251j(null, "PCK chain root does not match pinned Intel SGX Root CA");
                }
                try {
                    x509Certificate4.verify(x509Certificate6.getPublicKey());
                    byte[] bArrDigest2 = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(bArrM21908b3);
                    AbstractC6405j.m14277e(bArrDigest2, "digest(...)");
                    byte[] bArr2 = (byte[]) c5031p.f23748d;
                    PublicKey publicKey = x509Certificate3.getPublicKey();
                    AbstractC6405j.m14277e(publicKey, "getPublicKey(...)");
                    if (!m19633a(publicKey, bArrDigest2, bArr2)) {
                        throw new C8251j(null, "QE report signature verification failed");
                    }
                    byte[] bArrM15697n3 = AbstractC7329l.m15697n(320, 384, bArrM21908b3);
                    byte[] bArrDigest3 = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(AbstractC7329l.m15673G((byte[]) c5031p.f23747c, (byte[]) c5031p.f23749e));
                    AbstractC6405j.m14277e(bArrDigest3, "digest(...)");
                    if (!Arrays.equals(AbstractC7329l.m15697n(0, 32, bArrM15697n3), bArrDigest3)) {
                        throw new C8251j(null, "QE report data does not bind the attestation key");
                    }
                    AbstractC4012c.m11453e("TdxQuoteVerifier", "TDX quote structurally verified (v" + c5031p.f23746b + ")");
                    return c5031p;
                } catch (Exception e12) {
                    throw new C8251j("pinned Intel root self-signature invalid", e12);
                }
            } catch (Exception e13) {
                throw new C8251j(e13, AbstractC2834b.m8492i("PCK chain cert out of validity window: ", x509Certificate3.getSubjectX500Principal().getName()));
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AbstractC12417gd.m21935a(byteArrayInputStream, th2);
                throw th3;
            }
        }
    }
}
