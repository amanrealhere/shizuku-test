package p578y9;

import com.google.gson.JsonElement;
import java.util.Base64;
import kotlin.jvm.internal.AbstractC6405j;
import p099dq.AbstractC4012c;
import p257k3.AbstractC6317a;
import p566xx.AbstractC12165o;
import p610zc.C13113q;

/* JADX INFO: renamed from: y9.j1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12458j1 {
    /* JADX INFO: renamed from: a */
    public static byte[] m21980a(String str) {
        try {
            return Base64.getDecoder().decode(str);
        } catch (IllegalArgumentException unused) {
            return Base64.getUrlDecoder().decode(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21981b(String canonicalizedLogPayload) {
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        String strM21982c = m21982c(canonicalizedLogPayload);
        if (strM21982c == null) {
            return null;
        }
        try {
            return m21980a(strM21982c);
        } catch (IllegalArgumentException e2) {
            AbstractC4012c.m11452d("ArtifactManifestExtractor", "artifactManifest is not valid Base64: " + e2.getMessage(), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m21982c(String canonicalizedLogPayload) {
        String strMo3828t;
        AbstractC6405j.m14278f(canonicalizedLogPayload, "canonicalizedLogPayload");
        if (AbstractC12165o.m21648C(canonicalizedLogPayload)) {
            AbstractC4012c.m11454f("ArtifactManifestExtractor", "canonicalizedLogPayload is empty", null);
            return null;
        }
        try {
            C13113q c13113qM3825q = AbstractC12634sf.m22163c(canonicalizedLogPayload).m3825q();
            JsonElement jsonElementM22587A = c13113qM3825q.m22587A("artifactManifest");
            if (jsonElementM22587A == null) {
                jsonElementM22587A = c13113qM3825q.m22587A("artifact_manifest");
            }
            if (jsonElementM22587A != null && (strMo3828t = jsonElementM22587A.mo3828t()) != null) {
                return strMo3828t;
            }
            AbstractC4012c.m11454f("ArtifactManifestExtractor", "canonicalizedLogPayload missing artifactManifest/artifact_manifest", null);
            return null;
        } catch (Exception e2) {
            AbstractC6317a.m14176t("Failed to read artifactManifest: ", e2.getMessage(), "ArtifactManifestExtractor", e2);
            return null;
        }
    }
}
