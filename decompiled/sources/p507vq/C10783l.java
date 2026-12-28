package p507vq;

import c10.C1331a0;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.tuf.TufFileMeta;
import com.sec.spac.core.domain.model.tuf.TufKey;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import com.sec.spac.core.domain.model.tuf.TufRoleDelegation;
import com.sec.spac.core.domain.model.tuf.TufSignedMetadata;
import g10.C5019d;
import h00.AbstractC5254o;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p099dq.AbstractC4012c;
import p257k3.AbstractC6317a;
import p376pp.C8250i;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11345v0;
import p558xp.AbstractC12060b;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p566xx.C12163m;
import p578y9.AbstractC12524md;
import p578y9.AbstractC12611ra;
import p578y9.AbstractC12634sf;
import p578y9.AbstractC12647ta;
import p578y9.AbstractC12665ua;
import p610zc.C13109m;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vq.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10783l {

    /* JADX INFO: renamed from: a */
    public static final C12163m f43036a = new C12163m("^[0-9a-fA-F]+$");

    /* JADX INFO: renamed from: a */
    public static PublicKey m20117a(String str, String str2) throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str2).generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(AbstractC10177l0.m19443i("\\s", "compile(...)", AbstractC12172v.m21691l(AbstractC12172v.m21691l(str, "-----BEGIN PUBLIC KEY-----", "", false), "-----END PUBLIC KEY-----", "", false), "", "replaceAll(...)"))));
        AbstractC6405j.m14277e(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }

    /* JADX INFO: renamed from: b */
    public static void m20118b(TufMetadataBundle tufMetadataBundle, TufSignedMetadata trustedRoot, Function1 function1) {
        AbstractC6405j.m14278f(trustedRoot, "trustedRoot");
        TufSignedMetadata root = tufMetadataBundle.getRoot();
        if (root.getVersion() < trustedRoot.getVersion()) {
            throw new C8250i(AbstractC6317a.m14163g(root.getVersion(), trustedRoot.getVersion(), "Persisted root rollback rejected: local ", " < trusted "), 0);
        }
        if (root.getVersion() == trustedRoot.getVersion()) {
            m20128l(root, trustedRoot);
        } else {
            m20121e(trustedRoot, trustedRoot, root, function1);
        }
        TufSignedMetadata timestamp = tufMetadataBundle.getTimestamp();
        Map keys = root.getKeys();
        TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("timestamp");
        if (tufRoleDelegation == null) {
            throw new C8250i("Root missing timestamp role delegation", 0);
        }
        m20122f(timestamp, keys, tufRoleDelegation);
        Pair pairM22178b = AbstractC12665ua.m22178b(tufMetadataBundle.getTimestamp());
        if (pairM22178b == null) {
            throw new C8250i("Persisted timestamp missing snapshot metadata reference", 0);
        }
        m20120d(tufMetadataBundle.getSnapshot(), root, (TufFileMeta) pairM22178b.f28132b);
        TufSignedMetadata snapshot = tufMetadataBundle.getSnapshot();
        AbstractC6405j.m14278f(snapshot, "snapshot");
        Pair pairM22179c = AbstractC12665ua.m22179c(snapshot.getMeta(), TufMetadataRole.TARGETS);
        if (pairM22179c == null) {
            throw new C8250i("Persisted snapshot missing targets metadata reference", 0);
        }
        m20126j(tufMetadataBundle.getTargets(), root, (TufFileMeta) pairM22179c.f28132b);
    }

    /* JADX INFO: renamed from: c */
    public static void m20119c(TufSignedMetadata metadata, TufSignedMetadata trustedRoot) throws C8250i {
        String strSubstring;
        String strSubstring2;
        AbstractC6405j.m14278f(metadata, "metadata");
        AbstractC6405j.m14278f(trustedRoot, "trustedRoot");
        String specVersion = trustedRoot.getSpecVersion();
        if (specVersion == null) {
            return;
        }
        String specVersion2 = metadata.getSpecVersion();
        if (specVersion2 == null) {
            throw new C8250i(AbstractC2834b.m8492i("Missing spec_version in ", metadata.getFileName()), 0);
        }
        int iM21679z = AbstractC12165o.m21679z(specVersion, '.', 0, 6);
        if (iM21679z < 0) {
            strSubstring = specVersion;
        } else {
            strSubstring = specVersion.substring(0, iM21679z);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
        }
        int iM21679z2 = AbstractC12165o.m21679z(specVersion2, '.', 0, 6);
        if (iM21679z2 < 0) {
            strSubstring2 = specVersion2;
        } else {
            strSubstring2 = specVersion2.substring(0, iM21679z2);
            AbstractC6405j.m14277e(strSubstring2, "substring(...)");
        }
        if (!strSubstring2.equals(strSubstring)) {
            throw new C8250i(AbstractC6317a.m14170n(AbstractC8471a.m17555p("Incompatible spec_version in ", metadata.getFileName(), ": expected major version ", strSubstring, " (from "), specVersion, "), got ", specVersion2), 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m20120d(TufSignedMetadata metadata, TufSignedMetadata root, TufFileMeta expectedFromTimestamp) throws C8250i {
        AbstractC6405j.m14278f(metadata, "metadata");
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(expectedFromTimestamp, "expectedFromTimestamp");
        AbstractC12647ta.m22165a(metadata.getRawBytes(), expectedFromTimestamp);
        Map keys = root.getKeys();
        TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("snapshot");
        if (tufRoleDelegation == null) {
            throw new C8250i("Root missing snapshot role delegation", 0);
        }
        m20122f(metadata, keys, tufRoleDelegation);
    }

    /* JADX INFO: renamed from: e */
    public static void m20121e(TufSignedMetadata trustedRoot, TufSignedMetadata previousRoot, TufSignedMetadata latestRoot, Function1 function1) throws C8250i {
        int version;
        int version2;
        TufSignedMetadata tufSignedMetadata;
        AbstractC6405j.m14278f(trustedRoot, "trustedRoot");
        AbstractC6405j.m14278f(previousRoot, "previousRoot");
        AbstractC6405j.m14278f(latestRoot, "latestRoot");
        if (latestRoot.getVersion() < previousRoot.getVersion()) {
            throw new C8250i(AbstractC6317a.m14163g(latestRoot.getVersion(), previousRoot.getVersion(), "Root rollback rejected: version ", " < local "), 0);
        }
        if (latestRoot.getVersion() == previousRoot.getVersion() || (version = previousRoot.getVersion() + 1) > (version2 = latestRoot.getVersion())) {
            return;
        }
        while (true) {
            if (version == latestRoot.getVersion()) {
                tufSignedMetadata = latestRoot;
            } else {
                tufSignedMetadata = (TufSignedMetadata) function1.invoke(Integer.valueOf(version));
                if (tufSignedMetadata == null) {
                    throw new C8250i(AbstractC8471a.m17546g(version, "Missing root history ", ".root.json"), 0);
                }
            }
            if (tufSignedMetadata.getVersion() != version) {
                throw new IllegalArgumentException(AbstractC6317a.m14163g(version, tufSignedMetadata.getVersion(), "Root version mismatch: expected ", ", got ").toString());
            }
            if (version == trustedRoot.getVersion()) {
                m20128l(tufSignedMetadata, trustedRoot);
            } else {
                Map keys = previousRoot.getKeys();
                TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) previousRoot.getRoleDelegations().get("root");
                if (tufRoleDelegation == null) {
                    throw new C8250i("Previous root missing root role delegation", 0);
                }
                m20122f(tufSignedMetadata, keys, tufRoleDelegation);
            }
            Map keys2 = tufSignedMetadata.getKeys();
            TufRoleDelegation tufRoleDelegation2 = (TufRoleDelegation) tufSignedMetadata.getRoleDelegations().get("root");
            if (tufRoleDelegation2 == null) {
                throw new C8250i("Root metadata missing root role delegation", 0);
            }
            m20122f(tufSignedMetadata, keys2, tufRoleDelegation2);
            m20119c(tufSignedMetadata, trustedRoot);
            if (version == version2) {
                return;
            }
            version++;
            previousRoot = tufSignedMetadata;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m20122f(TufSignedMetadata tufSignedMetadata, Map map, TufRoleDelegation tufRoleDelegation) throws C8250i {
        int i11;
        TufKey tufKey;
        boolean zM20124h;
        byte[] bArrDecode;
        JsonElement jsonElementM22587A = AbstractC12634sf.m22163c(tufSignedMetadata.getRawJson()).m3825q().m22587A("signed");
        if (jsonElementM22587A == null) {
            throw new C8250i("Missing signed section", 0);
        }
        byte[] bytes = AbstractC12611ra.m22137b(jsonElementM22587A).getBytes(AbstractC12151a.f46090a);
        AbstractC6405j.m14277e(bytes, "getBytes(...)");
        C13109m c13109mM22588B = AbstractC12634sf.m22163c(tufSignedMetadata.getRawJson()).m3825q().m22588B("signatures");
        if (c13109mM22588B == null) {
            throw new C8250i("Missing signatures section", 0);
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(c13109mM22588B, 10));
        Iterator it = c13109mM22588B.f48316a.iterator();
        while (it.hasNext()) {
            C13113q c13113qM3825q = ((JsonElement) it.next()).m3825q();
            String strMo3828t = c13113qM3825q.m22587A("keyid").mo3828t();
            String strMo3828t2 = c13113qM3825q.m22587A("sig").mo3828t();
            AbstractC6405j.m14277e(strMo3828t2, "getAsString(...)");
            String string = AbstractC12165o.m21669X(strMo3828t2).toString();
            if (!f43036a.m21642d(string)) {
                bArrDecode = Base64.getDecoder().decode(string);
                AbstractC6405j.m14277e(bArrDecode, "decode(...)");
            } else {
                if (string.length() % 2 != 0) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(string.length(), "Invalid hex signature length: ").toString());
                }
                bArrDecode = m20129m(string);
            }
            arrayList.add(new Pair(strMo3828t, bArrDecode));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add((String) ((Pair) obj).f28131a)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            i11 = 0;
        } else {
            int size = arrayList2.size();
            int i12 = 0;
            i11 = 0;
            while (i12 < size) {
                int i13 = i12 + 1;
                Pair pair = (Pair) arrayList2.get(i12);
                String str = (String) pair.f28131a;
                byte[] bArr = (byte[]) pair.f28132b;
                if (tufRoleDelegation.getKeyIds().contains(str) && (tufKey = (TufKey) map.get(str)) != null) {
                    try {
                        String lowerCase = tufKey.getKeyType().toLowerCase(Locale.ROOT);
                        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
                        int iHashCode = lowerCase.hashCode();
                        if (iHashCode != -1940686149) {
                            if (iHashCode != 113216) {
                                if (iHashCode == 96324692 && lowerCase.equals("ecdsa")) {
                                    zM20124h = m20123g(tufKey, bytes, bArr);
                                } else {
                                    AbstractC4012c.m11454f("TufSignatureVerifier", "Unsupported key type: " + tufKey.getKeyType(), null);
                                    zM20124h = false;
                                }
                            } else if (lowerCase.equals("rsa")) {
                                zM20124h = m20127k(tufKey, bytes, bArr);
                            } else {
                                AbstractC4012c.m11454f("TufSignatureVerifier", "Unsupported key type: " + tufKey.getKeyType(), null);
                                zM20124h = false;
                            }
                        } else if (lowerCase.equals("ed25519")) {
                            zM20124h = m20124h(tufKey.getPublicKey(), bytes, bArr);
                        } else {
                            AbstractC4012c.m11454f("TufSignatureVerifier", "Unsupported key type: " + tufKey.getKeyType(), null);
                            zM20124h = false;
                        }
                    } catch (Exception e2) {
                        AbstractC4012c.m11454f("TufSignatureVerifier", AbstractC0073a.m162n("Signature verification failed for key ", tufKey.getKeyId(), ": ", e2.getMessage()), null);
                    }
                } else {
                    zM20124h = false;
                }
                if (zM20124h && (i11 = i11 + 1) < 0) {
                    AbstractC7333p.m15784n();
                    throw null;
                }
                i12 = i13;
            }
        }
        if (i11 >= tufRoleDelegation.getThreshold()) {
            return;
        }
        TufMetadataRole role = tufSignedMetadata.getRole();
        String fileName = tufSignedMetadata.getFileName();
        int threshold = tufRoleDelegation.getThreshold();
        StringBuilder sb2 = new StringBuilder("Insufficient valid signatures for ");
        sb2.append(role);
        sb2.append(" (");
        sb2.append(fileName);
        sb2.append("): verified ");
        throw new C8250i(AbstractC0073a.m156h(i11, threshold, ", required ", sb2), 0);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m20123g(TufKey tufKey, byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        String str;
        PublicKey publicKeyM20117a = m20117a(tufKey.getPublicKey(), "EC");
        String lowerCase = tufKey.getScheme().toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == 1437975149) {
            if (lowerCase.equals("ecdsa-sha2-nistp256")) {
                str = "SHA256withECDSA";
                Signature signature = Signature.getInstance(str);
                signature.initVerify(publicKeyM20117a);
                signature.update(bArr);
                return signature.verify(bArr2);
            }
            AbstractC2834b.m8480A("Unsupported ECDSA scheme: ", tufKey.getScheme(), "TufSignatureVerifier", null);
            return false;
        }
        if (iHashCode == 1437976201) {
            if (lowerCase.equals("ecdsa-sha2-nistp384")) {
                str = "SHA384withECDSA";
                Signature signature2 = Signature.getInstance(str);
                signature2.initVerify(publicKeyM20117a);
                signature2.update(bArr);
                return signature2.verify(bArr2);
            }
            AbstractC2834b.m8480A("Unsupported ECDSA scheme: ", tufKey.getScheme(), "TufSignatureVerifier", null);
            return false;
        }
        if (iHashCode == 1437977934 && lowerCase.equals("ecdsa-sha2-nistp521")) {
            str = "SHA512withECDSA";
            Signature signature3 = Signature.getInstance(str);
            signature3.initVerify(publicKeyM20117a);
            signature3.update(bArr);
            return signature3.verify(bArr2);
        }
        AbstractC2834b.m8480A("Unsupported ECDSA scheme: ", tufKey.getScheme(), "TufSignatureVerifier", null);
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m20124h(String str, byte[] bArr, byte[] bArr2) throws IOException {
        C1331a0 c1331a0 = new C1331a0(m20129m(str), 0);
        C5019d c5019d = new C5019d((byte) 0, 0);
        AbstractC11345v0.m20593b("Ed25519", c1331a0, false);
        AbstractC5254o.m12721a();
        c5019d.reset();
        c5019d.write(bArr, 0, bArr.length);
        return c5019d.m12446l(c1331a0, bArr2);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m20125i(PublicKey publicKey, byte[] bArr, byte[] bArr2, String str, int i11) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        Signature signature = Signature.getInstance(str.equals("SHA-384") ? "SHA384withRSA/PSS" : "SHA256withRSA/PSS", AbstractC12060b.f45906a);
        signature.setParameter(new PSSParameterSpec(str, "MGF1", new MGF1ParameterSpec(str.equals("SHA-384") ? "SHA-384" : AttestationUtils.PUBKEY_DIGEST_ALGORITHM), i11, 1));
        signature.initVerify(publicKey);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    /* JADX INFO: renamed from: j */
    public static void m20126j(TufSignedMetadata metadata, TufSignedMetadata root, TufFileMeta expectedFromSnapshot) throws C8250i {
        AbstractC6405j.m14278f(metadata, "metadata");
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(expectedFromSnapshot, "expectedFromSnapshot");
        AbstractC12647ta.m22165a(metadata.getRawBytes(), expectedFromSnapshot);
        Map keys = root.getKeys();
        TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) root.getRoleDelegations().get("targets");
        if (tufRoleDelegation == null) {
            throw new C8250i("Root missing targets role delegation", 0);
        }
        m20122f(metadata, keys, tufRoleDelegation);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m20127k(TufKey tufKey, byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        PublicKey publicKeyM20117a = m20117a(tufKey.getPublicKey(), "RSA");
        String lowerCase = tufKey.getScheme().toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("rsassa-pss-sha256")) {
            return m20125i(publicKeyM20117a, bArr, bArr2, AttestationUtils.PUBKEY_DIGEST_ALGORITHM, 32);
        }
        if (lowerCase.equals("rsassa-pss-sha384")) {
            return m20125i(publicKeyM20117a, bArr, bArr2, "SHA-384", 48);
        }
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(publicKeyM20117a);
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    /* JADX INFO: renamed from: l */
    public static void m20128l(TufSignedMetadata tufSignedMetadata, TufSignedMetadata trustedRoot) throws C8250i {
        AbstractC6405j.m14278f(trustedRoot, "trustedRoot");
        Map keys = trustedRoot.getKeys();
        TufRoleDelegation tufRoleDelegation = (TufRoleDelegation) trustedRoot.getRoleDelegations().get("root");
        if (tufRoleDelegation == null) {
            throw new C8250i("Trusted root missing root role delegation", 0);
        }
        m20122f(tufSignedMetadata, keys, tufRoleDelegation);
    }

    /* JADX INFO: renamed from: m */
    public static byte[] m20129m(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            String strSubstring = str.substring(i12, i12 + 2);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
            AbstractC12524md.m22040a(16);
            bArr[i11] = (byte) Integer.parseInt(strSubstring, 16);
        }
        return bArr;
    }
}
