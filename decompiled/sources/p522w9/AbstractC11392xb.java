package p522w9;

import ao.C0698d0;
import ao.C0712r;
import com.google.gson.JsonElement;
import com.sec.spac.core.domain.model.InclusionProofData;
import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.Policy;
import com.sec.spac.core.domain.model.PolicyServiceTypes;
import com.sec.spac.core.domain.model.RevocationItem;
import com.sec.spac.core.domain.model.RevocationList;
import com.sec.spac.core.domain.model.ServiceConfiguration;
import com.sec.spac.core.domain.model.TransparencyProof;
import com.sec.spac.core.domain.model.ValidationPolicies;
import com.sec.spac.shaded.google.protobuf.InterfaceC3483o0;
import io.C5692e;
import io.C5694g;
import io.C5710i;
import io.C5712k;
import io.C5822o;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p099dq.AbstractC4012c;
import p127eq.AbstractC4289a;
import p376pp.C8243b;
import p376pp.C8245d;
import p461tq.EnumC9856q;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12494l1;
import p578y9.AbstractC12530n1;
import p610zc.C13109m;
import p610zc.C13113q;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.xb */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11392xb {
    /* JADX INFO: renamed from: a */
    public static Policies m20654a(C5692e c5692e) {
        ValidationPolicies validationPoliciesM20656c = m20656c(c5692e);
        C5710i c5710iM13209u = c5692e.m13209u();
        AbstractC6405j.m14277e(c5710iM13209u, "getRevocationList(...)");
        RevocationList revocationList = new RevocationList(m20657d(c5710iM13209u));
        C5712k c5712kM13210v = c5692e.m13210v();
        AbstractC6405j.m14277e(c5712kM13210v, "getServiceEndpoint(...)");
        ArrayList arrayList = new ArrayList();
        InterfaceC3483o0 interfaceC3483o0M13260v = c5712kM13210v.m13260v();
        AbstractC6405j.m14277e(interfaceC3483o0M13260v, "getIdentityServiceEndpointList(...)");
        List listM20658e = m20658e(interfaceC3483o0M13260v);
        C7339v c7339v = C7339v.f30921a;
        if (listM20658e != null) {
            ServiceConfiguration serviceConfiguration = new ServiceConfiguration(PolicyServiceTypes.IDENTITY_SERVICE, (String) AbstractC7332o.m15720H(listM20658e), c7339v, c7339v, "", null, listM20658e);
            c7339v = c7339v;
            arrayList.add(serviceConfiguration);
        }
        InterfaceC3483o0 interfaceC3483o0M13262x = c5712kM13210v.m13262x();
        AbstractC6405j.m14277e(interfaceC3483o0M13262x, "getTokenServiceEndpointList(...)");
        List listM20658e2 = m20658e(interfaceC3483o0M13262x);
        if (listM20658e2 != null) {
            arrayList.add(new ServiceConfiguration(PolicyServiceTypes.TOKEN_SERVICE, (String) AbstractC7332o.m15720H(listM20658e2), c7339v, c7339v, "", null, listM20658e2));
        }
        InterfaceC3483o0 interfaceC3483o0M13258s = c5712kM13210v.m13258s();
        AbstractC6405j.m14277e(interfaceC3483o0M13258s, "getComputeClusterEndpointList(...)");
        List listM20658e3 = m20658e(interfaceC3483o0M13258s);
        if (listM20658e3 != null) {
            arrayList.add(new ServiceConfiguration(PolicyServiceTypes.ARCANE_GATEWAY_SERVICE, (String) AbstractC7332o.m15720H(listM20658e3), c7339v, c7339v, "", null, listM20658e3));
        }
        InterfaceC3483o0 interfaceC3483o0M13259u = c5712kM13210v.m13259u();
        AbstractC6405j.m14277e(interfaceC3483o0M13259u, "getFraudDetectorEndpointList(...)");
        List listM20658e4 = m20658e(interfaceC3483o0M13259u);
        if (listM20658e4 != null) {
            arrayList.add(new ServiceConfiguration(PolicyServiceTypes.FRAUD_DETECTOR, (String) AbstractC7332o.m15720H(listM20658e4), c7339v, c7339v, "", null, listM20658e4));
        }
        InterfaceC3483o0<String> interfaceC3483o0M13263y = c5692e.m13210v().m13263y();
        AbstractC6405j.m14277e(interfaceC3483o0M13263y, "getTufEndpointList(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M13263y, 10));
        for (String str : interfaceC3483o0M13263y) {
            AbstractC6405j.m14275c(str);
            arrayList2.add(AbstractC12165o.m21669X(str).toString());
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList2.get(i12);
            i12++;
            if (((String) obj).length() > 0) {
                arrayList3.add(obj);
            }
        }
        InterfaceC3483o0<String> interfaceC3483o0M13261w = c5692e.m13210v().m13261w();
        AbstractC6405j.m14277e(interfaceC3483o0M13261w, "getTlogEndpointList(...)");
        ArrayList arrayList4 = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M13261w, 10));
        for (String str2 : interfaceC3483o0M13261w) {
            AbstractC6405j.m14275c(str2);
            arrayList4.add(AbstractC12165o.m21669X(str2).toString());
        }
        ArrayList arrayList5 = new ArrayList();
        int size2 = arrayList4.size();
        while (i11 < size2) {
            Object obj2 = arrayList4.get(i11);
            i11++;
            if (((String) obj2).length() > 0) {
                arrayList5.add(obj2);
            }
        }
        return new Policies(arrayList, validationPoliciesM20656c, revocationList, arrayList3, arrayList5, c5692e.m13212x() ? Long.valueOf(c5692e.m13208t().m10741t()) : null);
    }

    /* JADX INFO: renamed from: b */
    public static TransparencyProof m20655b(C0698d0 c0698d0) {
        C0712r c0712rM2168w = c0698d0.m2168w();
        String strM2165s = c0698d0.m2165s();
        AbstractC6405j.m14277e(strM2165s, "getArtifactHash(...)");
        long jM2169x = c0698d0.m2169x();
        String strM2170y = c0698d0.m2170y();
        AbstractC6405j.m14277e(strM2170y, "getTreeKeyId(...)");
        String strM2191v = c0712rM2168w.m2191v();
        AbstractC6405j.m14277e(strM2191v, "getRootHash(...)");
        long jM2192w = c0712rM2168w.m2192w();
        InterfaceC3483o0 interfaceC3483o0M2190u = c0712rM2168w.m2190u();
        AbstractC6405j.m14277e(interfaceC3483o0M2190u, "getHashesList(...)");
        String strM2189s = c0712rM2168w.m2189s();
        AbstractC6405j.m14277e(strM2189s, "getCheckpoint(...)");
        InclusionProofData inclusionProofData = new InclusionProofData(strM2191v, jM2192w, interfaceC3483o0M2190u, strM2189s);
        String strM2167u = c0698d0.m2167u();
        AbstractC6405j.m14277e(strM2167u, "getCanonicalizedLogPayload(...)");
        String strM2166t = c0698d0.m2166t();
        AbstractC6405j.m14277e(strM2166t, "getCanonicalizedBody(...)");
        return new TransparencyProof(strM2165s, jM2169x, strM2170y, inclusionProofData, strM2167u, strM2166t);
    }

    /* JADX INFO: renamed from: c */
    public static ValidationPolicies m20656c(C5692e c5692e) {
        C5822o c5822oM13383u = c5692e.m13211w().m13383u();
        AbstractC6405j.m14277e(c5822oM13383u, "getLttValidationPolicy(...)");
        Policy policyM20341a = AbstractC10981bc.m20341a(c5822oM13383u);
        C5822o c5822oM13384v = c5692e.m13211w().m13384v();
        AbstractC6405j.m14277e(c5822oM13384v, "getOttValidationPolicy(...)");
        Policy policyM20341a2 = AbstractC10981bc.m20341a(c5822oM13384v);
        C5822o c5822oM13382t = c5692e.m13211w().m13382t();
        AbstractC6405j.m14277e(c5822oM13382t, "getFptValidationPolicy(...)");
        return new ValidationPolicies(policyM20341a, policyM20341a2, AbstractC10981bc.m20341a(c5822oM13382t));
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m20657d(C5710i c5710i) {
        InterfaceC3483o0<C5694g> interfaceC3483o0M13254t = c5710i.m13254t();
        AbstractC6405j.m14277e(interfaceC3483o0M13254t, "getRevocationItemList(...)");
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(interfaceC3483o0M13254t, 10));
        for (C5694g c5694g : interfaceC3483o0M13254t) {
            String strName = c5694g.m13215t().name();
            String strM13214s = c5694g.m13214s();
            AbstractC6405j.m14277e(strM13214s, "getArtifactHash(...)");
            arrayList.add(new RevocationItem(strName, strM13214s));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static List m20658e(InterfaceC3483o0 interfaceC3483o0) {
        List listM11759a = AbstractC4289a.m11759a("policy-supplied service", interfaceC3483o0);
        if (((ArrayList) listM11759a).isEmpty()) {
            return null;
        }
        return listM11759a;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m20659f(TransparencyProof transparencyProof, String str, EnumC9856q source) throws Throwable {
        AbstractC6405j.m14278f(source, "source");
        boolean zM22007b = AbstractC12494l1.m22007b(transparencyProof, source);
        if (zM22007b) {
            AbstractC4012c.m11453e("PolicyMapper", str.concat(" inclusion proof verified successfully"));
            return zM22007b;
        }
        AbstractC4012c.m11452d("PolicyMapper", str.concat(" inclusion proof verification failed"), null);
        return zM22007b;
    }

    /* JADX INFO: renamed from: g */
    public static void m20660g(C5692e response) {
        AbstractC6405j.m14278f(response, "response");
        ValidationPolicies validationPoliciesM20656c = m20656c(response);
        C5710i c5710iM13209u = response.m13209u();
        AbstractC6405j.m14277e(c5710iM13209u, "getRevocationList(...)");
        ArrayList arrayListM20657d = m20657d(c5710iM13209u);
        AbstractC4012c.m11453e("PolicyMapper", "=== Policy verification started ===");
        C0698d0 c0698d0M13385w = response.m13211w().m13385w();
        AbstractC6405j.m14277e(c0698d0M13385w, "getTransparencyProof(...)");
        TransparencyProof transparencyProofM20655b = m20655b(c0698d0M13385w);
        String canonicalizedLogPayload = transparencyProofM20655b.getCanonicalizedLogPayload();
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        C13113q c13113qM22052c = AbstractC12530n1.m22052c(canonicalizedLogPayload, "token lifetime policy");
        try {
            boolean z9 = AbstractC12530n1.m22053d(validationPoliciesM20656c.getLttValidationPolicy(), c13113qM22052c, "lttValidationPolicy", "ltt_validation_policy") && AbstractC12530n1.m22053d(validationPoliciesM20656c.getOttValidationPolicy(), c13113qM22052c, "ottValidationPolicy", "ott_validation_policy") && AbstractC12530n1.m22053d(validationPoliciesM20656c.getFptValidationPolicy(), c13113qM22052c, "fptValidationPolicy", "fpt_validation_policy");
            if (z9) {
                AbstractC4012c.m11453e("PolicyValueComparator", "Token lifetime policy validation successful");
            }
            if (!z9) {
                throw new C8243b("Token lifetime policy values do not match the transparency log payload", 880105, 4);
            }
            if (!m20659f(transparencyProofM20655b, "Policy", EnumC9856q.f40416b)) {
                throw new C8243b("Policy inclusion proof verification failed", 0, 6);
            }
            AbstractC4012c.m11453e("PolicyMapper", "=== Policy verification completed ===");
            if (!response.m13213y() || !response.m13209u().m13256v()) {
                if (!arrayListM20657d.isEmpty()) {
                    throw new C8243b(AbstractC8471a.m17546g(arrayListM20657d.size(), "Revocation list has ", " items but no transparency proof"), 0, 6);
                }
                AbstractC4012c.m11454f("PolicyMapper", "No revocation list transparency proof in response; nothing to verify", null);
                return;
            }
            AbstractC4012c.m11453e("PolicyMapper", "=== Revocation list verification started ===");
            C0698d0 c0698d0M13255u = response.m13209u().m13255u();
            AbstractC6405j.m14277e(c0698d0M13255u, "getTransparencyProof(...)");
            TransparencyProof transparencyProofM20655b2 = m20655b(c0698d0M13255u);
            String canonicalizedLogPayload2 = transparencyProofM20655b2.getCanonicalizedLogPayload();
            AbstractC6405j.m14278f(canonicalizedLogPayload2, "canonicalizedLogPayload");
            try {
                C13109m c13109mM22051b = AbstractC12530n1.m22051b(AbstractC12530n1.m22052c(canonicalizedLogPayload2, "revocation list"));
                if (c13109mM22051b == null) {
                    throw new C8245d("Missing or malformed revocationList in artifact manifest. An explicit empty revocationList array is required when a revocation proof is supplied.", 880106, 0);
                }
                ArrayList arrayList = c13109mM22051b.f48316a;
                if (arrayList.size() == arrayListM20657d.size()) {
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        RevocationItem revocationItem = (RevocationItem) arrayListM20657d.get(i11);
                        JsonElement jsonElementM22585w = c13109mM22051b.m22585w(i11);
                        AbstractC6405j.m14277e(jsonElementM22585w, "get(...)");
                        if (AbstractC12530n1.m22054e(revocationItem, jsonElementM22585w, i11)) {
                        }
                    }
                    AbstractC4012c.m11453e("PolicyValueComparator", "Revocation list validation successful (" + arrayListM20657d.size() + " items)");
                    if (!m20659f(transparencyProofM20655b2, "Revocation list", EnumC9856q.f40417c)) {
                        throw new C8243b("Revocation list inclusion proof verification failed", 0, 6);
                    }
                    AbstractC4012c.m11453e("PolicyMapper", "=== Revocation list verification completed ===");
                    return;
                }
                AbstractC4012c.m11452d("PolicyValueComparator", "Revocation list item count mismatch: manifest=" + arrayList.size() + ", response=" + arrayListM20657d.size(), null);
                throw new C8243b("Revocation list values do not match the transparency log payload", 880105, 4);
            } catch (C8245d e2) {
                throw e2;
            } catch (Exception e11) {
                AbstractC4012c.m11452d("PolicyValueComparator", "Failed to validate revocation list: " + e11.getMessage(), e11);
                throw new C8245d("Failed to validate revocation list", 880106, 0);
            }
        } catch (C8245d e12) {
            throw e12;
        } catch (Exception e13) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Failed to validate token lifetime policy: " + e13.getMessage(), e13);
            throw new C8245d("Failed to validate token lifetime policy", 880106, 0);
        }
    }
}
