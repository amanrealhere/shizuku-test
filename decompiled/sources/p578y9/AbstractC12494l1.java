package p578y9;

import androidx.room.C0637e1;
import c50.AbstractC1559c;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.security.keystore.AttestationUtils;
import com.sec.spac.core.domain.model.TransparencyProof;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.DsseKey;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorConfig;
import com.sec.spac.core.infra.transparency.inclusion.model.RekorKey;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7325h0;
import mu.AbstractC7333p;
import mu.C7339v;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p077ct.C3550k;
import p099dq.AbstractC4012c;
import p252jy.C6237f;
import p252jy.ExecutorC6236e;
import p257k3.AbstractC6317a;
import p305m7.C7224m;
import p376pp.C8245d;
import p376pp.C8250i;
import p461tq.AbstractC9875z0;
import p461tq.C9839h0;
import p461tq.C9843j0;
import p461tq.C9847l0;
import p461tq.C9850n;
import p461tq.C9852o;
import p461tq.C9854p;
import p461tq.EnumC9856q;
import p484uq.C10395a;
import p484uq.C10396b;
import p484uq.C10399e;
import p566xx.AbstractC12151a;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p610zc.C13109m;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.l1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12494l1 {
    /* JADX INFO: renamed from: a */
    public static C10395a m22006a(String canonicalizedBody) {
        AbstractC6405j.m14278f(canonicalizedBody, "canonicalizedBody");
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(canonicalizedBody);
            AbstractC6405j.m14275c(bArrDecode);
            canonicalizedBody = new String(bArrDecode, AbstractC12151a.f46090a);
        } catch (Exception unused) {
        }
        try {
            return m22008c(canonicalizedBody);
        } catch (C8245d e2) {
            throw e2;
        } catch (Exception e11) {
            AbstractC4012c.m11454f("InclusionVerifier", "Malformed canonicalized body structure: " + e11.getMessage(), null);
            throw new C8245d("Failed to read canonicalized body structure", 880100, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:187:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:194:0x03da  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x0423 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:212:0x0424  */
    /* JADX WARN: Code duplicated, block: B:214:0x042a  */
    /* JADX WARN: Code duplicated, block: B:271:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x01ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v26, types: [mu.v] */
    /* JADX WARN: Type inference failed for: r2v27, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Throwable, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v7, types: [kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: b */
    public static boolean m22007b(TransparencyProof transparencyProof, EnumC9856q enumC9856q) throws Throwable {
        boolean zBooleanValue;
        boolean zM19638b;
        boolean z9;
        int i11;
        boolean z11;
        String message;
        String str;
        boolean z12;
        String checkpoint;
        C9847l0 c9847l0;
        boolean z13;
        ?? r11;
        boolean z14;
        C9854p c9854pM22028a;
        ?? arrayList;
        Pair pair;
        JsonElement jsonElementM22587A;
        JsonElement jsonElementM22587A2;
        String strMo3828t;
        C10399e c10399e = C10399e.f41633a;
        Continuation continuation = null;
        try {
            C6237f c6237f = AbstractC0899k0.f3948a;
            int i12 = 2;
            zBooleanValue = ((Boolean) AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C3550k(i12, continuation, i12))).booleanValue();
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Failed to read consistency enforcement state; failing closed: ", e2.getMessage(), "InclusionVerifier", null);
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            AbstractC4012c.m11452d("InclusionVerifier", "Transparency verification denied: consistency failure exceeded grace period (ERR_TLOG_CONSISTENCY_ENFORCEMENT=880117)", null);
            return false;
        }
        try {
            zM19638b = C10399e.m19638b(transparencyProof);
        } catch (C8245d e11) {
            if (e11.f34775a != 880101) {
                AbstractC4012c.m11452d("InclusionVerifier", "Unexpected error during payload expiry verification: " + e11.getMessage(), e11);
                throw e11;
            }
            AbstractC2834b.m8480A("Transparency log payload has expired: ", e11.getMessage(), "InclusionVerifier", null);
            zM19638b = false;
        }
        if (!zM19638b) {
            AbstractC4012c.m11454f("InclusionVerifier", "Transparency log payload has expired.", null);
            return false;
        }
        AbstractC4012c.m11453e("InclusionVerifier", "Transparency log payload expiry verified.");
        RekorConfig rekorConfig = AbstractC12548o1.f46868a;
        if (rekorConfig == null) {
            throw new C8250i("Rekor config not loaded — run TUF update or restore persisted transparency configuration", 0);
        }
        Iterator it = rekorConfig.getKeys().iterator();
        while (true) {
            if (!it.hasNext()) {
                z9 = false;
                break;
            }
            RekorKey rekorKey = (RekorKey) it.next();
            if (C10399e.m19639c(rekorKey.getValidFrom())) {
                try {
                    if (C10399e.m19645i(rekorKey.getRekorVk(), transparencyProof.getTreeKeyId())) {
                        z9 = true;
                        break;
                    }
                } catch (C8245d e12) {
                    if (e12.f34775a != 880102) {
                        throw e12;
                    }
                }
            }
        }
        if (!z9) {
            AbstractC4012c.m11454f("InclusionVerifier", "Rekor public key identity verification failed.", null);
            return false;
        }
        AbstractC4012c.m11453e("InclusionVerifier", "Rekor public key identity verified.");
        try {
            DsseConfig dsseConfig = AbstractC12476k1.f46784a;
            if (dsseConfig == null) {
                try {
                    throw new C8250i("Dsse config not loaded — run TUF update or restore persisted transparency configuration", 0);
                } catch (C8250i e13) {
                    e = e13;
                    AbstractC2834b.m8480A("DSSE config not loaded: ", e.getMessage(), "InclusionVerifier", 0);
                    return false;
                }
            }
            try {
                C10395a c10395aM22006a = m22006a(transparencyProof.getCanonicalizedBody());
                try {
                    C10399e.m19643g(transparencyProof.getCanonicalizedLogPayload(), c10395aM22006a.f41624a);
                    List<C13113q> list = c10395aM22006a.f41625b;
                    ArrayList arrayList2 = new ArrayList();
                    for (C13113q c13113q : list) {
                        try {
                            JsonElement jsonElementM22587A3 = c13113q.m22587A("verifier");
                            if (jsonElementM22587A3 == null || (jsonElementM22587A = jsonElementM22587A3.m3825q().m22587A("publicKey")) == null || (jsonElementM22587A2 = jsonElementM22587A.m3825q().m22587A("rawBytes")) == null || (strMo3828t = jsonElementM22587A2.mo3828t()) == null) {
                                pair = null;
                            } else {
                                if (AbstractC12165o.m21648C(strMo3828t)) {
                                    strMo3828t = null;
                                }
                                if (strMo3828t != null) {
                                    pair = new Pair(c13113q, Base64.getDecoder().decode(strMo3828t));
                                } else {
                                    pair = null;
                                }
                            }
                        } catch (Exception unused) {
                        }
                        if (pair != null) {
                            arrayList2.add(pair);
                        }
                    }
                    Iterator it2 = dsseConfig.getKeys().iterator();
                    boolean z15 = false;
                    boolean z16 = false;
                    while (true) {
                        int i13 = 10;
                        if (!it2.hasNext()) {
                            i11 = 10;
                            z11 = true;
                            break;
                        }
                        DsseKey dsseKey = (DsseKey) it2.next();
                        String trustedDssePublicKey = dsseKey.getPublicKey();
                        AbstractC6405j.m14278f(trustedDssePublicKey, "trustedDssePublicKey");
                        try {
                            byte[] bArrDecode = Base64.getDecoder().decode(trustedDssePublicKey);
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : arrayList2) {
                                if (Arrays.equals((byte[]) ((Pair) obj).f28132b, bArrDecode)) {
                                    arrayList3.add(obj);
                                }
                            }
                            arrayList = new ArrayList(AbstractC7333p.m15774d(arrayList3, 10));
                            int size = arrayList3.size();
                            int i14 = 0;
                            while (i14 < size) {
                                Object obj2 = arrayList3.get(i14);
                                i14++;
                                arrayList.add((C13113q) ((Pair) obj2).f28131a);
                            }
                        } catch (IllegalArgumentException unused2) {
                            AbstractC4012c.m11454f("InclusionVerifier", "Trusted DSSE key is not valid Base64; skipping it.", null);
                            arrayList = C7339v.f30921a;
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = arrayList.iterator();
                            boolean z17 = z15;
                            while (true) {
                                if (!it3.hasNext()) {
                                    i11 = i13;
                                    z11 = true;
                                    break;
                                }
                                try {
                                    C10396b c10396bM19636a = c10395aM22006a.m19636a((C13113q) it3.next());
                                    try {
                                        String publicKey = dsseKey.getPublicKey();
                                        int i15 = i13;
                                        try {
                                            String algorithm = dsseKey.getAlgorithm();
                                            try {
                                                Instant validFrom = dsseKey.getValidFrom();
                                                try {
                                                    String str2 = c10396bM19636a.f41629c;
                                                    try {
                                                        String canonicalizedLogPayload = transparencyProof.getCanonicalizedLogPayload();
                                                        String str3 = c10396bM19636a.f41630d;
                                                        if (AbstractC12165o.m21648C(str3)) {
                                                            str3 = "application/vnd.in-toto+json";
                                                        }
                                                        i11 = i15;
                                                        z11 = true;
                                                        try {
                                                            c10399e.m19646a(publicKey, algorithm, validFrom, str2, canonicalizedLogPayload, str3);
                                                            AbstractC4012c.m11453e("InclusionVerifier", "Transparency log payload verified with matched key.");
                                                            z16 = true;
                                                            break;
                                                        } catch (C8245d e14) {
                                                            e = e14;
                                                            if (e.f34775a == 880104) {
                                                                throw e;
                                                            }
                                                            AbstractC2834b.m8480A("DSSE signature verification failed for a matched key: ", e.getMessage(), "InclusionVerifier", null);
                                                            i13 = i11;
                                                        }
                                                    } catch (C8245d e15) {
                                                        e = e15;
                                                        i11 = i15;
                                                        if (e.f34775a == 880104) {
                                                            throw e;
                                                        }
                                                        AbstractC2834b.m8480A("DSSE signature verification failed for a matched key: ", e.getMessage(), "InclusionVerifier", null);
                                                        i13 = i11;
                                                    }
                                                } catch (C8245d e16) {
                                                    e = e16;
                                                    i11 = i15;
                                                }
                                            } catch (C8245d e17) {
                                                e = e17;
                                                i11 = i15;
                                            }
                                        } catch (C8245d e18) {
                                            e = e18;
                                            i11 = i15;
                                        }
                                    } catch (C8245d e19) {
                                        e = e19;
                                        i11 = i13;
                                    }
                                } catch (Exception e21) {
                                    AbstractC2834b.m8480A("Malformed DSSE signature object in canonicalized body: ", e21.getMessage(), "InclusionVerifier", null);
                                    z17 = true;
                                }
                            }
                            z15 = z17;
                            if (z16) {
                                break;
                            }
                        } else {
                            AbstractC4012c.m11453e("InclusionVerifier", "Trusted key did not match any signature in the payload.");
                        }
                    }
                    if (!z16) {
                        AbstractC4012c.m11454f("InclusionVerifier", z15 ? "No trusted key produced a valid signature; the body also contains malformed DSSE signature objects." : "Failed to verify transparency log with any trusted DSSE key.", null);
                        return false;
                    }
                    try {
                        String checkpoint2 = transparencyProof.getInclusionProof().getCheckpoint();
                        String str4 = AbstractC9875z0.m19091j(checkpoint2).f40393a;
                        List keys = rekorConfig.getKeys();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : keys) {
                            RekorKey rekorKey2 = (RekorKey) obj3;
                            if (AbstractC6405j.m14274b(rekorKey2.getOrigin(), str4) && C10399e.m19639c(rekorKey2.getValidFrom())) {
                                arrayList4.add(obj3);
                            }
                        }
                        if (arrayList4.isEmpty()) {
                            AbstractC4012c.m11454f("MerkleVerifier", "No trusted Rekor key matches checkpoint origin: " + str4, null);
                        } else {
                            ArrayList arrayList5 = new ArrayList();
                            int size2 = arrayList4.size();
                            int i16 = 0;
                            while (i16 < size2) {
                                int i17 = i16 + 1;
                                RekorKey rekorKey3 = (RekorKey) arrayList4.get(i16);
                                try {
                                    c9854pM22028a = AbstractC12512m1.m22028a(rekorKey3.getOrigin(), rekorKey3);
                                } catch (Exception e22) {
                                    AbstractC4012c.m11454f("MerkleVerifier", "Skipping malformed Rekor key for origin " + rekorKey3.getOrigin() + ": " + e22.getMessage(), null);
                                    c9854pM22028a = null;
                                }
                                if (c9854pM22028a != null) {
                                    arrayList5.add(c9854pM22028a);
                                }
                                i16 = i17;
                            }
                            if (arrayList5.isEmpty()) {
                                AbstractC4012c.m11454f("MerkleVerifier", "No valid trusted Rekor keys for origin: " + str4, null);
                            } else {
                                C9850n c9850nM19092k = AbstractC9875z0.m19092k(checkpoint2, new C9852o(14, arrayList5), AbstractC7325h0.m15659g(str4));
                                Base64.Decoder decoder = Base64.getDecoder();
                                String canonicalizedBody = transparencyProof.getCanonicalizedBody();
                                if (AbstractC12172v.m21694o(AbstractC12165o.m21669X(canonicalizedBody).toString(), "{", false)) {
                                    Base64.Encoder encoder = Base64.getEncoder();
                                    byte[] bytes = canonicalizedBody.getBytes(AbstractC12151a.f46090a);
                                    AbstractC6405j.m14277e(bytes, "getBytes(...)");
                                    canonicalizedBody = encoder.encodeToString(bytes);
                                    AbstractC6405j.m14277e(canonicalizedBody, "encodeToString(...)");
                                }
                                byte[] bArrDecode2 = decoder.decode(canonicalizedBody);
                                AbstractC6405j.m14275c(bArrDecode2);
                                MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
                                messageDigest.update((byte) 0);
                                messageDigest.update(bArrDecode2);
                                byte[] bArrDigest = messageDigest.digest();
                                AbstractC6405j.m14277e(bArrDigest, "digest(...)");
                                List hashes = transparencyProof.getInclusionProof().getHashes();
                                ArrayList arrayList6 = new ArrayList(AbstractC7333p.m15774d(hashes, i11));
                                Iterator it4 = hashes.iterator();
                                while (it4.hasNext()) {
                                    arrayList6.add(AbstractC1559c.m3436a((String) it4.next()));
                                }
                                byte[] bArrM22088a = AbstractC12566p1.m22088a(transparencyProof.getLogIndex(), c9850nM19092k.f40394b, bArrDigest, arrayList6);
                                if (bArrM22088a != null) {
                                    if (MessageDigest.isEqual(bArrM22088a, c9850nM19092k.f40395c)) {
                                        z12 = z11;
                                    } else {
                                        AbstractC4012c.m11454f("MerkleVerifier", "Inclusion proof root mismatch against signed checkpoint", null);
                                    }
                                    if (!z12) {
                                        AbstractC4012c.m11454f("InclusionVerifier", "Transparency log inclusion proof verification failed.", null);
                                        return false;
                                    }
                                    AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof verified.");
                                    checkpoint = transparencyProof.getInclusionProof().getCheckpoint();
                                    c9847l0 = AbstractC12584q1.f46888a;
                                    if (c9847l0 != null) {
                                        z13 = z11;
                                    } else {
                                        z13 = false;
                                    }
                                    if (!z13) {
                                        if (c9847l0 != null) {
                                            throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
                                        }
                                        try {
                                            C6237f c6237f2 = AbstractC0899k0.f3948a;
                                            r11 = 0;
                                            try {
                                                AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C7224m(c9847l0, checkpoint, enumC9856q, r11, 9));
                                                AbstractC4012c.m11453e("InclusionVerifier", "Inclusion checkpoint bound to trusted chain.");
                                                z14 = z11;
                                            } catch (Exception e23) {
                                                e = e23;
                                                AbstractC2834b.m8480A("Inclusion checkpoint binding failed: ", e.getMessage(), "InclusionVerifier", r11);
                                                try {
                                                    AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C0637e1(c9847l0, r11, 8));
                                                } catch (Exception e24) {
                                                    AbstractC2834b.m8480A("Failed to record consistency failure: ", e24.getMessage(), "InclusionVerifier", r11);
                                                }
                                                z14 = false;
                                            }
                                        } catch (Exception e25) {
                                            e = e25;
                                            r11 = 0;
                                        }
                                        if (!z14) {
                                            return false;
                                        }
                                        AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof and binding verified.");
                                        return z11;
                                    }
                                    AbstractC4012c.m11454f("InclusionVerifier", "Binding failed: tiled log client not initialized", null);
                                    z14 = false;
                                    if (!z14) {
                                        return false;
                                    }
                                    AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof and binding verified.");
                                    return z11;
                                }
                                AbstractC4012c.m11454f("MerkleVerifier", "Inclusion proof shape inconsistent with leafIndex/treeSize", null);
                            }
                        }
                    } catch (IllegalArgumentException e26) {
                        message = e26.getMessage();
                        str = "Malformed inclusion proof input: ";
                        AbstractC2834b.m8480A(str, message, "MerkleVerifier", null);
                    } catch (C9839h0 e27) {
                        message = e27.getMessage();
                        str = "Malformed checkpoint note: ";
                        AbstractC2834b.m8480A(str, message, "MerkleVerifier", null);
                    } catch (C9843j0 e28) {
                        message = e28.getMessage();
                        str = "Checkpoint signature verification failed: ";
                        AbstractC2834b.m8480A(str, message, "MerkleVerifier", null);
                    }
                    z12 = false;
                    if (!z12) {
                        AbstractC4012c.m11454f("InclusionVerifier", "Transparency log inclusion proof verification failed.", null);
                        return false;
                    }
                    AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof verified.");
                    checkpoint = transparencyProof.getInclusionProof().getCheckpoint();
                    c9847l0 = AbstractC12584q1.f46888a;
                    if (c9847l0 != null) {
                        z13 = z11;
                    } else {
                        z13 = false;
                    }
                    if (!z13) {
                        if (c9847l0 != null) {
                            throw new IllegalStateException("TiledLogClient not initialized — load transparency config from TUF first");
                        }
                        C6237f c6237f3 = AbstractC0899k0.f3948a;
                        r11 = 0;
                        AbstractC0878d0.m2349G(ExecutorC6236e.f27668c, new C7224m(c9847l0, checkpoint, enumC9856q, r11, 9));
                        AbstractC4012c.m11453e("InclusionVerifier", "Inclusion checkpoint bound to trusted chain.");
                        z14 = z11;
                        if (!z14) {
                            return false;
                        }
                        AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof and binding verified.");
                        return z11;
                    }
                    AbstractC4012c.m11454f("InclusionVerifier", "Binding failed: tiled log client not initialized", null);
                    z14 = false;
                    if (!z14) {
                        return false;
                    }
                    AbstractC4012c.m11453e("InclusionVerifier", "Transparency log inclusion proof and binding verified.");
                    return z11;
                } catch (C8245d e29) {
                    if (e29.f34775a != 880100) {
                        throw e29;
                    }
                    AbstractC2834b.m8480A("Log payload hash verification failed: ", e29.getMessage(), "InclusionVerifier", null);
                    return false;
                }
            } catch (C8245d e31) {
                if (e31.f34775a == 880100) {
                    AbstractC2834b.m8480A("Failed to extract structural details: ", e31.getMessage(), "InclusionVerifier", null);
                    return false;
                }
                AbstractC4012c.m11452d("InclusionVerifier", "Unexpected error extracting structural details: " + e31.getMessage(), e31);
                throw e31;
            }
        } catch (C8250i e32) {
            e = e32;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10395a m22008c(String str) {
        JsonElement jsonElementM22587A;
        String strMo3828t;
        List listM15779i;
        String strMo3828t2;
        JsonElement jsonElementM22587A2;
        try {
            JsonElement jsonElementM22587A3 = AbstractC12634sf.m22163c(str).m3825q().m22587A("spec");
            C13113q c13113qM3825q = jsonElementM22587A3 != null ? jsonElementM22587A3.m3825q() : null;
            if (c13113qM3825q == null || (jsonElementM22587A = c13113qM3825q.m22587A("dsseV002")) == null) {
                throw new C8245d("Missing spec.dsseV002 in canonicalized body", 880100, 0);
            }
            C13113q c13113qM3825q2 = jsonElementM22587A.m3825q();
            JsonElement jsonElementM22587A4 = c13113qM3825q2.m22587A("payloadHash");
            JsonElement jsonElementM22587A5 = jsonElementM22587A4 != null ? jsonElementM22587A4.m3825q().m22587A("digest") : null;
            if (jsonElementM22587A5 != null && (strMo3828t = jsonElementM22587A5.mo3828t()) != null) {
                if (AbstractC12165o.m21648C(strMo3828t)) {
                    strMo3828t = null;
                }
                if (strMo3828t != null) {
                    JsonElement jsonElementM22587A6 = c13113qM3825q2.m22587A("signatures");
                    if (jsonElementM22587A6 == null) {
                        jsonElementM22587A6 = c13113qM3825q2.m22587A("signature");
                    }
                    if (jsonElementM22587A6 != null && (jsonElementM22587A6 instanceof C13113q)) {
                        listM15779i = AbstractC7333p.m15779i(jsonElementM22587A6.m3825q());
                    } else if (jsonElementM22587A6 == null || !(jsonElementM22587A6 instanceof C13109m)) {
                        listM15779i = C7339v.f30921a;
                    } else {
                        AbstractC4012c.m11453e("InclusionVerifier", "signature array size: " + jsonElementM22587A6.m3824m().f48316a.size());
                        C13109m c13109mM3824m = jsonElementM22587A6.m3824m();
                        ArrayList arrayList = new ArrayList();
                        for (JsonElement jsonElement : c13109mM3824m.f48316a) {
                            jsonElement.getClass();
                            if (!(jsonElement instanceof C13113q)) {
                                jsonElement = null;
                            }
                            C13113q c13113qM3825q3 = jsonElement != null ? jsonElement.m3825q() : null;
                            if (c13113qM3825q3 != null) {
                                arrayList.add(c13113qM3825q3);
                            }
                        }
                        listM15779i = arrayList;
                    }
                    if (listM15779i.isEmpty()) {
                        throw new C8245d("Missing spec.dsseV002.signature(s) in canonicalized body", 880100, 0);
                    }
                    JsonElement jsonElementM22587A7 = c13113qM3825q2.m22587A("envelope");
                    C13113q c13113qM3825q4 = jsonElementM22587A7 != null ? jsonElementM22587A7.m3825q() : null;
                    if (c13113qM3825q4 == null || (jsonElementM22587A2 = c13113qM3825q4.m22587A("payloadType")) == null || (strMo3828t2 = jsonElementM22587A2.mo3828t()) == null) {
                        JsonElement jsonElementM22587A8 = c13113qM3825q2.m22587A("payloadType");
                        String strMo3828t3 = jsonElementM22587A8 != null ? jsonElementM22587A8.mo3828t() : null;
                        strMo3828t2 = strMo3828t3 == null ? "" : strMo3828t3;
                    }
                    return new C10395a(strMo3828t, listM15779i, strMo3828t2);
                }
            }
            throw new C8245d("Missing spec.dsseV002.payloadHash.digest in canonicalized body", 880100, 0);
        } catch (Exception unused) {
            throw new C8245d("Failed to parse canonicalized body as JSON", 880100, 0);
        }
    }
}
