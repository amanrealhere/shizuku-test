package p578y9;

import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.Policy;
import com.sec.spac.core.domain.model.RevocationItem;
import java.math.BigDecimal;
import p004a3.AbstractC0073a;
import p099dq.AbstractC4012c;
import p376pp.C8245d;
import p566xx.AbstractC12151a;
import p610zc.C13109m;
import p610zc.C13113q;
import p610zc.C13115s;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: y9.n1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12530n1 {
    /* JADX INFO: renamed from: a */
    public static Long m22050a(C13113q c13113q, String str, String str2) {
        JsonElement jsonElementM22587A = c13113q.m22587A(str);
        if (jsonElementM22587A == null && (jsonElementM22587A = c13113q.m22587A(str2)) == null) {
            return null;
        }
        if (!(jsonElementM22587A instanceof C13115s)) {
            AbstractC4012c.m11452d("PolicyValueComparator", AbstractC2834b.m8494k("Field ", str, "/", str2, " in manifest is not a primitive"), null);
            throw new C8245d(AbstractC2834b.m8494k("Field ", str, "/", str2, " in manifest is not a primitive"), 880106, 0);
        }
        if (jsonElementM22587A.m3826r().f48319a instanceof Boolean) {
            AbstractC4012c.m11452d("PolicyValueComparator", AbstractC0073a.m162n("Boolean value rejected for ", str, "/", str2), null);
            throw new C8245d(AbstractC0073a.m162n("Boolean value rejected for ", str, "/", str2), 880106, 0);
        }
        try {
            BigDecimal bigDecimalMo3819f = jsonElementM22587A.mo3819f();
            if (bigDecimalMo3819f.scale() > 0 && bigDecimalMo3819f.stripTrailingZeros().scale() > 0) {
                AbstractC4012c.m11452d("PolicyValueComparator", "Fractional value rejected for " + str + "/" + str2 + ": " + bigDecimalMo3819f, null);
                throw new C8245d("Fractional value rejected for " + str + "/" + str2, 880106, 0);
            }
            if (bigDecimalMo3819f.compareTo(BigDecimal.valueOf(Long.MAX_VALUE)) <= 0 && bigDecimalMo3819f.compareTo(BigDecimal.valueOf(Long.MIN_VALUE)) >= 0) {
                return Long.valueOf(bigDecimalMo3819f.longValue());
            }
            AbstractC4012c.m11452d("PolicyValueComparator", "Int64 overflow rejected for " + str + "/" + str2 + ": " + bigDecimalMo3819f, null);
            throw new C8245d("Int64 overflow rejected for " + str + "/" + str2, 880106, 0);
        } catch (C8245d e2) {
            throw e2;
        } catch (Exception e11) {
            String message = e11.getMessage();
            StringBuilder sbM17555p = AbstractC8471a.m17555p("Invalid integer value for ", str, "/", str2, ": ");
            sbM17555p.append(message);
            AbstractC4012c.m11452d("PolicyValueComparator", sbM17555p.toString(), null);
            throw new C8245d(AbstractC0073a.m162n("Invalid integer value for ", str, "/", str2), 880106, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C13109m m22051b(C13113q c13113q) {
        JsonElement jsonElementM22587A = c13113q.m22587A("revocationList");
        if (jsonElementM22587A != null || (jsonElementM22587A = c13113q.m22587A("revocation_list")) != null) {
            if (jsonElementM22587A instanceof C13109m) {
                return jsonElementM22587A.m3824m();
            }
            if (jsonElementM22587A instanceof C13113q) {
                C13113q c13113qM3825q = jsonElementM22587A.m3825q();
                JsonElement jsonElementM22587A2 = c13113qM3825q.m22587A("items");
                if (jsonElementM22587A2 != null) {
                    if (!(jsonElementM22587A2 instanceof C13109m)) {
                        jsonElementM22587A2 = null;
                    }
                    if (jsonElementM22587A2 != null) {
                        return jsonElementM22587A2.m3824m();
                    }
                }
                JsonElement jsonElementM22587A3 = c13113qM3825q.m22587A("revocationItemList");
                if (jsonElementM22587A3 != null) {
                    if (!(jsonElementM22587A3 instanceof C13109m)) {
                        jsonElementM22587A3 = null;
                    }
                    if (jsonElementM22587A3 != null) {
                        return jsonElementM22587A3.m3824m();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C13113q m22052c(String str, String str2) {
        byte[] bArrM21981b = AbstractC12458j1.m21981b(str);
        if (bArrM21981b == null) {
            throw new C8245d("Failed to extract artifact manifest from canonicalizedLogPayload for ".concat(str2), 880106, 0);
        }
        try {
            return AbstractC12634sf.m22163c(new String(bArrM21981b, AbstractC12151a.f46090a)).m3825q();
        } catch (Exception e2) {
            AbstractC4012c.m11452d("PolicyValueComparator", AbstractC0073a.m162n("Artifact manifest for ", str2, " is not a JSON object: ", e2.getMessage()), e2);
            throw new C8245d(AbstractC2834b.m8493j("Artifact manifest for ", str2, " is not a JSON object"), 880106, 0);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m22053d(Policy policy, C13113q c13113q, String str, String str2) {
        JsonElement jsonElementM22587A = c13113q.m22587A(str);
        if (jsonElementM22587A == null) {
            jsonElementM22587A = c13113q.m22587A(str2);
        }
        if (jsonElementM22587A == null || !(jsonElementM22587A instanceof C13113q)) {
            AbstractC4012c.m11452d("PolicyValueComparator", AbstractC0073a.m162n("Missing or malformed policy field: ", str, "/", str2), null);
            return false;
        }
        C13113q c13113qM3825q = jsonElementM22587A.m3825q();
        String strM22056g = m22056g(c13113qM3825q, "tokenValidationPolicyId", "token_validation_policy_id");
        if (strM22056g != null && policy.getTokenValidationPolicyId().length() > 0 && !strM22056g.equals(policy.getTokenValidationPolicyId())) {
            String tokenValidationPolicyId = policy.getTokenValidationPolicyId();
            StringBuilder sbM17555p = AbstractC8471a.m17555p("tokenValidationPolicyId mismatch for ", str, ": manifest=", strM22056g, ", response=");
            sbM17555p.append(tokenValidationPolicyId);
            AbstractC4012c.m11452d("PolicyValueComparator", sbM17555p.toString(), null);
            return false;
        }
        Long lM22050a = m22050a(c13113qM3825q, "validitySeconds", "validity_seconds");
        if (lM22050a == null) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Missing validitySeconds for " + str + " in manifest", null);
            return false;
        }
        if (lM22050a.longValue() != policy.getValiditySeconds()) {
            AbstractC4012c.m11452d("PolicyValueComparator", "validitySeconds mismatch for " + str + ": manifest=" + lM22050a + ", response=" + policy.getValiditySeconds(), null);
            return false;
        }
        Long lM22050a2 = m22050a(c13113qM3825q, "windowSizeSeconds", "window_size_seconds");
        if (lM22050a2 == null) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Missing windowSizeSeconds for " + str + " in manifest", null);
            return false;
        }
        if (lM22050a2.longValue() == policy.getWindowSizeSeconds()) {
            return m22055f(c13113qM3825q, str, "renewalWindowStartBeforeExpirySeconds", "renewal_window_start_before_expiry_seconds", policy.getRenewalWindowStartBeforeExpirySeconds()) && m22055f(c13113qM3825q, str, "renewalWindowEndBeforeExpirySeconds", "renewal_window_end_before_expiry_seconds", policy.getRenewalWindowEndBeforeExpirySeconds());
        }
        AbstractC4012c.m11452d("PolicyValueComparator", "windowSizeSeconds mismatch for " + str + ": manifest=" + lM22050a2 + ", response=" + policy.getWindowSizeSeconds(), null);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m22054e(RevocationItem revocationItem, JsonElement jsonElement, int i11) {
        if (!(jsonElement instanceof C13113q)) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Revocation item[" + i11 + "] in manifest is not a JSON object", null);
            return false;
        }
        C13113q c13113qM3825q = jsonElement.m3825q();
        String strM22056g = m22056g(c13113qM3825q, "artifactType", "artifact_type");
        if (strM22056g == null) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Revocation item[" + i11 + "] missing artifactType in manifest", null);
            return false;
        }
        if (!strM22056g.equals(revocationItem.getArtifactType())) {
            String artifactType = revocationItem.getArtifactType();
            StringBuilder sbM8499p = AbstractC2834b.m8499p("Revocation item[", i11, "] type mismatch: manifest=", strM22056g, ", response=");
            sbM8499p.append(artifactType);
            AbstractC4012c.m11452d("PolicyValueComparator", sbM8499p.toString(), null);
            return false;
        }
        String strM22056g2 = m22056g(c13113qM3825q, "artifactHash", "artifact_hash");
        if (strM22056g2 == null) {
            AbstractC4012c.m11452d("PolicyValueComparator", "Revocation item[" + i11 + "] missing artifactHash in manifest", null);
            return false;
        }
        if (strM22056g2.equals(revocationItem.getArtifactHash())) {
            return true;
        }
        AbstractC4012c.m11452d("PolicyValueComparator", "Revocation item[" + i11 + "] hash mismatch", null);
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m22055f(C13113q c13113q, String str, String str2, String str3, long j11) {
        Long lM22050a = m22050a(c13113q, str2, str3);
        if (lM22050a == null) {
            if (j11 == 0) {
                return true;
            }
            AbstractC4012c.m11452d("PolicyValueComparator", str2 + " absent from manifest for " + str + " but response carries " + j11, null);
            return false;
        }
        if (lM22050a.longValue() == j11) {
            return true;
        }
        AbstractC4012c.m11452d("PolicyValueComparator", str2 + " mismatch for " + str + ": manifest=" + lM22050a + ", response=" + j11, null);
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static String m22056g(C13113q c13113q, String str, String str2) {
        JsonElement jsonElementM22587A = c13113q.m22587A(str);
        if (jsonElementM22587A == null && (jsonElementM22587A = c13113q.m22587A(str2)) == null) {
            return null;
        }
        if ((jsonElementM22587A instanceof C13115s) && (jsonElementM22587A.m3826r().f48319a instanceof String)) {
            return jsonElementM22587A.mo3828t();
        }
        AbstractC4012c.m11452d("PolicyValueComparator", AbstractC2834b.m8494k("Field ", str, "/", str2, " in manifest is not a string"), null);
        throw new C8245d(AbstractC2834b.m8494k("Field ", str, "/", str2, " in manifest is not a string"), 880106, 0);
    }
}
