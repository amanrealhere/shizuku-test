package p522w9;

import com.sec.spac.core.domain.model.Attestation;
import com.sec.spac.core.domain.model.AttestationBundle;
import com.sec.spac.core.domain.model.AttestationEvidence;
import com.sec.spac.core.domain.model.AttestationPublicKey;
import com.sec.spac.core.domain.model.Nonce;
import com.sec.spac.core.domain.model.TransparencyProof;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p098dp.C4008b;
import p098dp.C4009c;
import p578y9.AbstractC12345cd;
import p616zn.EnumC13154i;
import p616zn.EnumC13159n;
import p616zn.EnumC13162q;

/* JADX INFO: renamed from: w9.ac */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10962ac {
    /* JADX INFO: renamed from: a */
    public static ArrayList m20327a(List list) {
        byte[] value;
        int i11;
        byte[] bArr;
        byte[] keyBytes;
        char c11;
        List list2;
        List usage;
        EnumC13159n format;
        String strName;
        byte[] keyId;
        byte[] tdxQuote;
        Nonce nonce;
        EnumC13162q teePlatform;
        String strName2;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Attestation attestation = (Attestation) it.next();
            AttestationBundle bundle = attestation.getBundle();
            TransparencyProof transparencyProof = bundle.getTransparencyProof();
            String strM21879b = AbstractC12345cd.m21879b(attestation.getNodeId());
            String strM21879b2 = AbstractC12345cd.m21879b(attestation.getKeyId());
            String model = attestation.getModel();
            C3520y1 createdAt = bundle.getReportData().getCreatedAt();
            long jM10764w = createdAt != null ? createdAt.m10764w() : 0L;
            C3520y1 expiredAt = bundle.getReportData().getExpiredAt();
            long jM10764w2 = expiredAt != null ? expiredAt.m10764w() : 0L;
            AttestationEvidence attestationEvidence = bundle.getAttestationEvidence();
            String str = (attestationEvidence == null || (teePlatform = attestationEvidence.getTeePlatform()) == null || (strName2 = teePlatform.name()) == null) ? "" : strName2;
            AttestationEvidence attestationEvidence2 = bundle.getAttestationEvidence();
            if (attestationEvidence2 == null || (nonce = attestationEvidence2.getNonce()) == null || (value = nonce.getValue()) == null) {
                value = new byte[0];
            }
            String strEncodeToString = Base64.getEncoder().encodeToString(value);
            AbstractC6405j.m14277e(strEncodeToString, "encodeToString(...)");
            AttestationEvidence attestationEvidence3 = bundle.getAttestationEvidence();
            String strEncodeToString2 = Base64.getEncoder().encodeToString((attestationEvidence3 == null || (tdxQuote = attestationEvidence3.getTdxQuote()) == null) ? new byte[0] : tdxQuote);
            AbstractC6405j.m14277e(strEncodeToString2, "encodeToString(...)");
            AttestationPublicKey encapsulationKey = bundle.getReportData().getEncapsulationKey();
            if (encapsulationKey == null || (keyId = encapsulationKey.getKeyId()) == null) {
                i11 = 0;
                bArr = new byte[0];
            } else {
                bArr = keyId;
                i11 = 0;
            }
            String strM21879b3 = AbstractC12345cd.m21879b(bArr);
            AttestationPublicKey encapsulationKey2 = bundle.getReportData().getEncapsulationKey();
            if (encapsulationKey2 == null || (keyBytes = encapsulationKey2.getKeyBytes()) == null) {
                keyBytes = new byte[i11];
            }
            String strEncodeToString3 = Base64.getEncoder().encodeToString(keyBytes);
            AbstractC6405j.m14277e(strEncodeToString3, "encodeToString(...)");
            AttestationPublicKey encapsulationKey3 = bundle.getReportData().getEncapsulationKey();
            String str2 = (encapsulationKey3 == null || (format = encapsulationKey3.getFormat()) == null || (strName = format.name()) == null) ? "" : strName;
            AttestationPublicKey encapsulationKey4 = bundle.getReportData().getEncapsulationKey();
            C7339v c7339v = C7339v.f30921a;
            if (encapsulationKey4 == null || (usage = encapsulationKey4.getUsage()) == null) {
                c11 = '\n';
                list2 = c7339v;
            } else {
                c11 = '\n';
                ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(usage, 10));
                Iterator it2 = usage.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((EnumC13154i) it2.next()).name());
                }
                list2 = arrayList2;
            }
            arrayList.add(new C4008b(strM21879b, strM21879b2, model, jM10764w, jM10764w2, str, strEncodeToString, strEncodeToString2, strM21879b3, strEncodeToString3, str2, list2, transparencyProof != null ? new C4009c(transparencyProof.getArtifactHash(), transparencyProof.getLogIndex(), transparencyProof.getTreeKeyId(), transparencyProof.getInclusionProof().getRootHash(), transparencyProof.getInclusionProof().getTreeSize(), transparencyProof.getInclusionProof().getHashes(), transparencyProof.getInclusionProof().getCheckpoint(), transparencyProof.getCanonicalizedLogPayload(), transparencyProof.getCanonicalizedBody()) : new C4009c("", 0L, "", "", 0L, c7339v, "", "", "")));
        }
        return arrayList;
    }
}
