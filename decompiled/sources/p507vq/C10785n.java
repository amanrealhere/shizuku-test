package p507vq;

import bd.C1115k;
import bd.C1116l;
import bd.C1117m;
import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import com.sec.spac.core.domain.model.RevocationItem;
import com.sec.spac.core.domain.model.ServiceConfiguration;
import com.sec.spac.core.domain.model.tuf.TufArtifactFile;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import com.sec.spac.core.domain.model.tuf.TufTargetInfo;
import com.sec.spac.core.domain.model.tuf.TufTargetVerificationResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p099dq.AbstractC4012c;
import p257k3.AbstractC6317a;
import p376pp.C8250i;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12634sf;
import p578y9.AbstractC12647ta;
import p610zc.C13109m;
import p610zc.C13113q;
import p610zc.C13115s;

/* JADX INFO: renamed from: vq.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C10785n {
    /* JADX INFO: renamed from: a */
    public static TufTargetVerificationResult m20130a(TufMetadataBundle bundle) {
        String message;
        Object next;
        AbstractC6405j.m14278f(bundle, "bundle");
        try {
            m20132d(bundle);
            for (Map.Entry entry : bundle.getTargets().getTargets().entrySet()) {
                String str = (String) entry.getKey();
                TufTargetInfo tufTargetInfo = (TufTargetInfo) entry.getValue();
                Iterator it = bundle.getTargetFiles().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC6405j.m14274b(((TufArtifactFile) next).getPath(), str));
                TufArtifactFile tufArtifactFile = (TufArtifactFile) next;
                if (tufArtifactFile == null) {
                    throw new C8250i("Missing local target file: " + str, 0);
                }
                AbstractC12647ta.m22166b(tufArtifactFile.getRawContent(), tufTargetInfo);
            }
            m20131c(bundle, bundle.getTargetFiles());
            AbstractC4012c.m11453e("TufTargetHandler", "Verified " + bundle.getTargetFiles().size() + " persisted TUF targets");
            return new TufTargetVerificationResult.Success(bundle);
        } catch (Exception e2) {
            AbstractC6317a.m14177u("Local TUF target verification failed: ", e2.getMessage(), "TufTargetHandler", null);
            if (!(e2 instanceof C8250i)) {
                return new TufTargetVerificationResult.UnknownFailure(e2);
            }
            String message2 = e2.getMessage();
            if (message2 != null && AbstractC12165o.m21672s(message2, "revoked", true)) {
                String message3 = e2.getMessage();
                if (message3 == null) {
                    message3 = "Revoked artifact";
                }
                return new TufTargetVerificationResult.RevokedArtifactFailure(message3);
            }
            String message4 = e2.getMessage();
            if ((message4 != null && AbstractC12165o.m21672s(message4, "hash", true)) || ((message = e2.getMessage()) != null && AbstractC12165o.m21672s(message, "length", true))) {
                String message5 = e2.getMessage();
                if (message5 == null) {
                    message5 = "Hash mismatch";
                }
                return new TufTargetVerificationResult.HashMismatchFailure(message5);
            }
            String message6 = e2.getMessage();
            if (message6 == null || !AbstractC12165o.m21672s(message6, "endpoint", true)) {
                return new TufTargetVerificationResult.UnknownFailure(e2);
            }
            String message7 = e2.getMessage();
            if (message7 == null) {
                message7 = "Endpoint mismatch";
            }
            return new TufTargetVerificationResult.EndpointMismatchFailure(message7);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m20131c(TufMetadataBundle tufMetadataBundle, List list) throws C8250i {
        Object next;
        String strMo3828t;
        String strMo3828t2;
        TufArtifactFile tufArtifactFile;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            tufArtifactFile = (TufArtifactFile) next;
            if (AbstractC12172v.m21687h(tufArtifactFile.getPath(), "endpoint.json", true)) {
                break;
            }
        } while (!AbstractC12172v.m21686g(tufArtifactFile.getPath(), "/endpoint.json", true));
        TufArtifactFile tufArtifactFile2 = (TufArtifactFile) next;
        if (tufArtifactFile2 == null) {
            throw new C8250i("Missing endpoint.json in TUF targets", 0);
        }
        C13113q c13113qM3825q = AbstractC12634sf.m22163c(tufArtifactFile2.m10331c()).m3825q();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C13109m c13109mM22588B = c13113qM3825q.m22588B("endpoints");
        if (c13109mM22588B != null) {
            for (JsonElement jsonElement : c13109mM22588B.f48316a) {
                jsonElement.getClass();
                if (jsonElement instanceof C13115s) {
                    String strMo3828t3 = jsonElement.mo3828t();
                    AbstractC6405j.m14277e(strMo3828t3, "getAsString(...)");
                    linkedHashSet.add(strMo3828t3);
                } else if (jsonElement instanceof C13113q) {
                    JsonElement jsonElementM22587A = jsonElement.m3825q().m22587A("address");
                    if (jsonElementM22587A != null && (strMo3828t2 = jsonElementM22587A.mo3828t()) != null) {
                        linkedHashSet.add(strMo3828t2);
                    }
                    JsonElement jsonElementM22587A2 = jsonElement.m3825q().m22587A("endpointAddress");
                    if (jsonElementM22587A2 != null && (strMo3828t = jsonElementM22587A2.mo3828t()) != null) {
                        linkedHashSet.add(strMo3828t);
                    }
                }
            }
        }
        Iterator it2 = ((C1116l) c13113qM3825q.f48318a.entrySet()).iterator();
        while (((C1115k) it2).hasNext()) {
            C1117m c1117mM2789b = ((C1115k) it2).m2789b();
            String str = (String) c1117mM2789b.getKey();
            JsonElement jsonElement2 = (JsonElement) c1117mM2789b.getValue();
            if (!AbstractC12172v.m21687h(str, "endpoints", true)) {
                jsonElement2.getClass();
                if (jsonElement2 instanceof C13109m) {
                    for (JsonElement jsonElement3 : jsonElement2.m3824m().f48316a) {
                        jsonElement3.getClass();
                        if (jsonElement3 instanceof C13115s) {
                            String strMo3828t4 = jsonElement3.mo3828t();
                            AbstractC6405j.m14277e(strMo3828t4, "getAsString(...)");
                            linkedHashSet.add(strMo3828t4);
                        }
                    }
                }
            }
        }
        List configurations = tufMetadataBundle.getConfiguration().getPolicies().getConfigurations();
        ArrayList arrayList = new ArrayList();
        Iterator it3 = configurations.iterator();
        while (it3.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((ServiceConfiguration) it3.next()).getEndpointAddresses());
        }
        for (String str2 : AbstractC7332o.m15711A0(arrayList)) {
            if (!linkedHashSet.contains(str2)) {
                throw new C8250i(AbstractC2834b.m8492i("Policy server endpoint not found in endpoint.json: ", str2), 0);
            }
        }
        for (String str3 : tufMetadataBundle.getConfiguration().getPolicies().getTlogEndpoints()) {
            if (!linkedHashSet.contains(str3)) {
                throw new C8250i(AbstractC2834b.m8492i("Policy server tlog endpoint not found in endpoint.json: ", str3), 0);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m20132d(TufMetadataBundle tufMetadataBundle) throws C8250i {
        List items = tufMetadataBundle.getConfiguration().getRevocationList().getItems();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(items, 10));
        Iterator it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(((RevocationItem) it.next()).getArtifactHash());
        }
        Set setM15711A0 = AbstractC7332o.m15711A0(arrayList);
        for (Map.Entry entry : tufMetadataBundle.getTargets().getTargets().entrySet()) {
            String str = (String) entry.getKey();
            Iterator it2 = ((TufTargetInfo) entry.getValue()).getHashes().values().iterator();
            while (it2.hasNext()) {
                if (setM15711A0.contains((String) it2.next())) {
                    throw new C8250i(AbstractC2834b.m8492i("Target is revoked: ", str), 0);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b8 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:13:0x004b, B:42:0x0168, B:36:0x0136, B:38:0x013c, B:43:0x0174, B:20:0x007b, B:30:0x00f0, B:32:0x00f4, B:34:0x0101, B:24:0x00b2, B:26:0x00b8, B:35:0x011c, B:23:0x008b), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:13:0x004b, B:42:0x0168, B:36:0x0136, B:38:0x013c, B:43:0x0174, B:20:0x007b, B:30:0x00f0, B:32:0x00f4, B:34:0x0101, B:24:0x00b2, B:26:0x00b8, B:35:0x011c, B:23:0x008b), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0101 A[Catch: Exception -> 0x0050, TryCatch #0 {Exception -> 0x0050, blocks: (B:13:0x004b, B:42:0x0168, B:36:0x0136, B:38:0x013c, B:43:0x0174, B:20:0x007b, B:30:0x00f0, B:32:0x00f4, B:34:0x0101, B:24:0x00b2, B:26:0x00b8, B:35:0x011c, B:23:0x008b), top: B:80:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00e6 -> B:30:0x00f0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0167 -> B:42:0x0168). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: b */
    public final java.lang.Object m20133b(com.sec.spac.core.domain.model.tuf.TufMetadataBundle r18, androidx.lifecycle.C0550m0 r19, np.C7630w0 r20, su.AbstractC9529c r21) {
        /*
            Method dump skipped, instruction units count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p507vq.C10785n.m20133b(com.sec.spac.core.domain.model.tuf.TufMetadataBundle, androidx.lifecycle.m0, np.w0, su.c):java.lang.Object");
    }
}
