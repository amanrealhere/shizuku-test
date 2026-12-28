package p578y9;

import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.AttestationBundle;
import com.sec.spac.core.domain.model.AttestationEvidence;
import com.sec.spac.core.domain.model.TpmEvidence;
import com.sec.spac.core.domain.model.TransparencyProof;
import g10.C5031p;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p099dq.AbstractC4012c;
import p306m8.C7238b;
import p376pp.C8245d;
import p376pp.C8251j;
import p461tq.EnumC9856q;
import p483up.AbstractC10392c;
import p484uq.C10399e;
import p506vp.AbstractC10771b;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: y9.d1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12351d1 {
    /* JADX INFO: renamed from: a */
    public static boolean m21882a(AttestationBundle attestationBundle) {
        byte[] tdxQuote;
        C7238b c7238bM21952a;
        String canonicalizedLogPayload;
        try {
            AttestationEvidence attestationEvidence = attestationBundle.getAttestationEvidence();
            if (attestationEvidence != null && (tdxQuote = attestationEvidence.getTdxQuote()) != null) {
                C5031p c5031pM19635c = AbstractC10392c.m19635c(tdxQuote);
                if (!AbstractC12369e1.m21896a(c5031pM19635c, attestationBundle.getReportDataProtoBytes(), attestationEvidence.getNonce(), attestationEvidence.getTpm())) {
                    AbstractC4012c.m11454f("AttestationBundleVerifier", "report-data binding failed", null);
                    return false;
                }
                TpmEvidence tpm = attestationEvidence.getTpm();
                if (tpm != null) {
                    c7238bM21952a = AbstractC12441i1.m21952a(tpm, attestationEvidence.getNonce(), attestationBundle.getReportDataProtoBytes());
                    if (c7238bM21952a == null) {
                        AbstractC4012c.m11454f("AttestationBundleVerifier", "tpm-quote verification failed", null);
                        return false;
                    }
                } else {
                    c7238bM21952a = null;
                }
                TransparencyProof transparencyProof = attestationBundle.getTransparencyProof();
                if (transparencyProof == null || (canonicalizedLogPayload = transparencyProof.getCanonicalizedLogPayload()) == null) {
                    canonicalizedLogPayload = "";
                }
                if (AbstractC10771b.m20107a(c5031pM19635c, canonicalizedLogPayload, (tpm == null || c7238bM21952a == null || canonicalizedLogPayload.length() <= 0) ? C7339v.f30921a : AbstractC12423h1.m21940a(c7238bM21952a, tpm.getPcrs()))) {
                    return m21883b(attestationBundle);
                }
                AbstractC4012c.m11454f("AttestationBundleVerifier", "measurement verification failed", null);
                return false;
            }
            AbstractC4012c.m11454f("AttestationBundleVerifier", "attested bundle has no TDX quote", null);
            return false;
        } catch (Exception e2) {
            AbstractC2834b.m8480A("attested verification failed: ", e2.getMessage(), "AttestationBundleVerifier", null);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21883b(AttestationBundle attestationBundle) {
        byte[] bArrM21980a;
        TransparencyProof transparencyProof = attestationBundle.getTransparencyProof();
        if (transparencyProof == null) {
            return true;
        }
        String canonicalizedLogPayload = transparencyProof.getCanonicalizedLogPayload();
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        if (AbstractC12165o.m21648C(canonicalizedLogPayload)) {
            bArrM21980a = null;
        } else {
            String strM21982c = AbstractC12458j1.m21982c(canonicalizedLogPayload);
            if (strM21982c == null) {
                throw new C8251j(null, "canonicalized_log_payload missing artifactManifest");
            }
            bArrM21980a = AbstractC12458j1.m21980a(strM21982c);
        }
        if (bArrM21980a == null) {
            AbstractC4012c.m11454f("AttestationBundleVerifier", "transparency proof is missing artifact manifest", null);
            return false;
        }
        EnumC9856q source = EnumC9856q.f40415a;
        AbstractC6405j.m14278f(source, "source");
        try {
            if (C10399e.m19640d(bArrM21980a, transparencyProof)) {
                AbstractC4012c.m11453e("InclusionVerifier", "Artifact measurement verified.");
                return AbstractC12494l1.m22007b(transparencyProof, source);
            }
            AbstractC4012c.m11454f("InclusionVerifier", "Artifact measurement verification failed.", null);
            return false;
        } catch (C8245d e2) {
            if (e2.f34775a == 880100) {
                AbstractC2834b.m8480A("Artifact measurement verification failed: ", e2.getMessage(), "InclusionVerifier", null);
                return false;
            }
            AbstractC4012c.m11452d("InclusionVerifier", "Unexpected error during artifact measurement verification: " + e2.getMessage(), e2);
            throw e2;
        }
    }
}
