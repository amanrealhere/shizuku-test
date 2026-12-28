package p099dq;

import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.scloud.lib.platform.api.ScpmApiContract;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import com.sec.spac.core.domain.model.ProactiveRenewalPolicy;
import java.util.List;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p004a3.C0079g;
import p566xx.C12163m;
import p566xx.EnumC12164n;

/* JADX INFO: renamed from: dq.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4011b {

    /* JADX INFO: renamed from: a */
    public static final List f20786a;

    /* JADX INFO: renamed from: b */
    public static final C12163m f20787b;

    /* JADX INFO: renamed from: c */
    public static final C12163m f20788c;

    /* JADX INFO: renamed from: d */
    public static final C12163m f20789d;

    /* JADX INFO: renamed from: e */
    public static final C12163m f20790e;

    /* JADX INFO: renamed from: f */
    public static final C12163m f20791f;

    /* JADX INFO: renamed from: g */
    public static final C12163m f20792g;

    /* JADX INFO: renamed from: h */
    public static final C12163m f20793h;

    /* JADX INFO: renamed from: i */
    public static final C12163m f20794i;

    static {
        List listM15754p0 = AbstractC7332o.m15754p0(AbstractC7333p.m15780j("accessToken", "access_token", "saAccessToken", "sa_access_token", "jwt", "jwtToken", "jwt_token", "idToken", "id_token", "refreshToken", "refresh_token", ScpmApiContract.Key.TOKEN, ProactiveRenewalPolicy.TOKEN_LTT, ProactiveRenewalPolicy.TOKEN_OTT, ProactiveRenewalPolicy.TOKEN_FPT, "tgt", "fpt_hex", "ottSalt", "ott_salt", "salt", "nonce", "authenticator", "privateKey", "private_key", "intermediatePrivateKeyBase64", "rootCertificateBase64", "intermediateCertificateBase64", "certificate", "cert", "heldData", "attester_held_data", "JWT Held Data", "Serialized Report Data", "serializedReportData", "reportData", "keyBytes", "key_bytes", "keyValue", "key_value", "publicKey", "public_key", "evidence", "artifactManifest", "artifact_manifest"), new C0079g(6));
        f20786a = listM15754p0;
        String strM15727O = AbstractC7332o.m15727O(listM15754p0, "|", null, null, new C3341b0(25), 30);
        f20787b = new C12163m("-----BEGIN [A-Z0-9 ]*(?:PRIVATE KEY|CERTIFICATE)-----[\\s\\S]*?-----END [A-Z0-9 ]*(?:PRIVATE KEY|CERTIFICATE)-----");
        f20788c = new C12163m("\\beyJ[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\.[A-Za-z0-9_-]{8,}\\b");
        EnumC12164n enumC12164n = EnumC12164n.IGNORE_CASE;
        f20789d = new C12163m("\\b(Authorization\\s*[:=]\\s*)([A-Za-z]+\\s+)?([^\\s,;|]+)", enumC12164n);
        f20790e = new C12163m("\\b(Bearer)\\s+([A-Za-z0-9._~+/=-]{8,})", enumC12164n);
        f20791f = new C12163m(AbstractC2834b.m8493j("(\"(?:", strM15727O, ")\"\\s*:\\s*\")((?:[^\"\\\\]|\\\\.)*)(\")"), enumC12164n);
        f20792g = new C12163m(AbstractC2834b.m8493j("(\"(?:", strM15727O, ")\"\\s*:\\s*)(?!\\[REDACTED])([^\",}\\]\\s][^,}\\]\\s]*)"), enumC12164n);
        f20793h = new C12163m(AbstractC2834b.m8493j("\\b(", strM15727O, ")\\b(\\s*[:=]\\s*)(?!\\[REDACTED])([^\\s,;|)\\]}]+)"), enumC12164n);
        f20794i = new C12163m("(?<![A-Za-z0-9+/_-])(?:[A-Za-z0-9+/]{96,}={0,2}|[A-Za-z0-9_-]{96,})(?![A-Za-z0-9+/_-])");
    }
}
