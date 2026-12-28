package jp;

import com.sec.spac.core.domain.model.Attestation;
import com.sec.spac.core.domain.model.AttestationBundle;
import com.sec.spac.core.domain.model.AttestationEvidence;
import com.sec.spac.core.domain.model.AttestationPublicKey;
import com.sec.spac.core.domain.model.InclusionProofData;
import com.sec.spac.core.domain.model.Nonce;
import com.sec.spac.core.domain.model.ReportData;
import com.sec.spac.core.domain.model.TpmEvidence;
import com.sec.spac.core.domain.model.TransparencyProof;
import com.sec.spac.shaded.google.protobuf.C3520y1;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import java.util.Base64;
import kotlin.jvm.internal.AbstractC6405j;
import p176go.C5146b;
import p566xx.AbstractC12151a;
import p610zc.C13107k;
import p616zn.C13147b;
import p616zn.C13149d;
import p616zn.C13161p;
import p616zn.C13168w;
import p616zn.EnumC13150e;
import p616zn.EnumC13159n;
import p616zn.EnumC13162q;

/* JADX INFO: renamed from: jp.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6180a {

    /* JADX INFO: renamed from: a */
    public static final C13107k f27497a = new C13107k();

    /* JADX INFO: renamed from: a */
    public static Attestation m13984a(C5146b c5146b, String service) {
        AbstractC6405j.m14278f(service, "service");
        AttestationBundle attestationBundleM13985b = m13985b(c5146b.m12609s().m10584v());
        byte[] bArrM10584v = c5146b.m12611v().m10584v();
        byte[] bArrM10584v2 = c5146b.m12610u().m10584v();
        C3520y1 expiredAt = attestationBundleM13985b.getReportData().getExpiredAt();
        return new Attestation(bArrM10584v, service, attestationBundleM13985b, bArrM10584v2, expiredAt != null ? expiredAt.m10764w() : 0L, false);
    }

    /* JADX INFO: renamed from: b */
    public static AttestationBundle m13985b(byte[] bArr) {
        AttestationEvidence attestationEvidence;
        AttestationPublicKey attestationPublicKey;
        TransparencyProof transparencyProof;
        String str;
        Nonce nonce;
        C13147b c13147bM22607y = C13147b.m22607y(bArr);
        if (c13147bM22607y.m22612w()) {
            C13149d c13149dM22608s = c13147bM22607y.m22608s();
            EnumC13162q enumC13162qM22617v = c13149dM22608s.m22617v();
            AbstractC6405j.m14277e(enumC13162qM22617v, "getTeePlatform(...)");
            if (c13149dM22608s.m22619x()) {
                nonce = new Nonce(c13149dM22608s.m22615t().m22630v().m10584v(), c13149dM22608s.m22615t().m22628t().m10584v(), c13149dM22608s.m22615t().m22631w() ? c13149dM22608s.m22615t().m22629u().m10584v() : null);
            } else {
                nonce = null;
            }
            attestationEvidence = new AttestationEvidence(enumC13162qM22617v, nonce, c13149dM22608s.m22620y() ? c13149dM22608s.m22616u().m22647t().m10584v() : null, c13149dM22608s.m22621z() ? new TpmEvidence(c13149dM22608s.m22618w().m22654y().m10584v(), c13149dM22608s.m22618w().m22655z().m10584v(), c13149dM22608s.m22618w().m22653x().m10584v(), c13149dM22608s.m22618w().m22649s().m10584v(), c13149dM22608s.m22618w().m22650t().m10584v(), c13149dM22608s.m22618w().m22651u().m10584v(), c13149dM22608s.m22618w().m22652w().m10584v()) : null);
        } else {
            attestationEvidence = null;
        }
        C13161p c13161pM22610u = c13147bM22607y.m22610u();
        C3520y1 c3520y1M22639s = c13161pM22610u.m22644y() ? c13161pM22610u.m22639s() : null;
        C3520y1 c3520y1M22641v = c13161pM22610u.m22638A() ? c13161pM22610u.m22641v() : null;
        if (c13161pM22610u.m22645z()) {
            byte[] bArrM10584v = c13161pM22610u.m22640u().m22635v().m10584v();
            byte[] bArrM10584v2 = c13161pM22610u.m22640u().m22634u().m10584v();
            EnumC13159n enumC13159nM22633t = c13161pM22610u.m22640u().m22633t();
            AbstractC6405j.m14277e(enumC13159nM22633t, "getFormat(...)");
            attestationPublicKey = new AttestationPublicKey(bArrM10584v, bArrM10584v2, enumC13159nM22633t, c13161pM22610u.m22640u().m22636w());
        } else {
            attestationPublicKey = null;
        }
        String strM22642w = c13161pM22610u.m22642w();
        AbstractC6405j.m14277e(strM22642w, "getModelName(...)");
        String strM22643x = c13161pM22610u.m22643x();
        AbstractC6405j.m14277e(strM22643x, "getModelVersion(...)");
        ReportData reportData = new ReportData(c3520y1M22639s, c3520y1M22641v, attestationPublicKey, strM22642w, strM22643x);
        if (c13147bM22607y.m22613x()) {
            C13168w c13168wM22611v = c13147bM22607y.m22611v();
            String strM22657s = c13168wM22611v.m22657s();
            AbstractC6405j.m14277e(strM22657s, "getArtifactHash(...)");
            long jM22661x = c13168wM22611v.m22661x();
            String strM22662y = c13168wM22611v.m22662y();
            AbstractC6405j.m14277e(strM22662y, "getTreeKeyId(...)");
            String strM22625v = c13168wM22611v.m22660w().m22625v();
            AbstractC6405j.m14277e(strM22625v, "getRootHash(...)");
            long jM22626w = c13168wM22611v.m22660w().m22626w();
            InterfaceC3483o0 interfaceC3483o0M22624u = c13168wM22611v.m22660w().m22624u();
            AbstractC6405j.m14277e(interfaceC3483o0M22624u, "getHashesList(...)");
            String strM22623s = c13168wM22611v.m22660w().m22623s();
            AbstractC6405j.m14277e(strM22623s, "getCheckpoint(...)");
            InclusionProofData inclusionProofData = new InclusionProofData(strM22625v, jM22626w, interfaceC3483o0M22624u, strM22623s);
            String strM22659u = c13168wM22611v.m22659u();
            AbstractC6405j.m14277e(strM22659u, "getCanonicalizedLogPayload(...)");
            String str2 = "";
            if (strM22659u.length() > 0) {
                byte[] bArrDecode = Base64.getDecoder().decode(c13168wM22611v.m22659u());
                AbstractC6405j.m14277e(bArrDecode, "decode(...)");
                str = new String(bArrDecode, AbstractC12151a.f46090a);
            } else {
                str = "";
            }
            String strM22658t = c13168wM22611v.m22658t();
            AbstractC6405j.m14277e(strM22658t, "getCanonicalizedBody(...)");
            if (strM22658t.length() > 0) {
                byte[] bArrDecode2 = Base64.getDecoder().decode(c13168wM22611v.m22658t());
                AbstractC6405j.m14277e(bArrDecode2, "decode(...)");
                str2 = new String(bArrDecode2, AbstractC12151a.f46090a);
            }
            transparencyProof = new TransparencyProof(strM22657s, jM22661x, strM22662y, inclusionProofData, str, str2);
        } else {
            transparencyProof = null;
        }
        EnumC13150e enumC13150eM22609t = c13147bM22607y.m22609t();
        AbstractC6405j.m14277e(enumC13150eM22609t, "getMode(...)");
        return new AttestationBundle(enumC13150eM22609t, reportData, attestationEvidence, transparencyProof, c13147bM22607y.m22610u().m10433c());
    }
}
