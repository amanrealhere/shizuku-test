package p578y9;

import com.sec.spac.core.domain.model.Policies;
import com.sec.spac.core.domain.model.PolicyServiceTypes;
import com.sec.spac.core.domain.model.ServiceConfiguration;
import com.sec.spac.core.domain.model.tuf.TufArtifactFile;
import com.sec.spac.core.domain.model.tuf.TufMetadataBundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p376pp.C8250i;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: y9.va */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12683va {
    /* JADX INFO: renamed from: a */
    public static Policies m22198a(Policies policies, TufMetadataBundle tufMetadataBundle) throws C8250i {
        Object next;
        AbstractC6405j.m14278f(policies, "policies");
        List targetFiles = tufMetadataBundle.getTargetFiles();
        AbstractC6405j.m14278f(targetFiles, "targetFiles");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Object obj : targetFiles) {
            TufArtifactFile tufArtifactFile = (TufArtifactFile) obj;
            if (AbstractC12165o.m21672s(tufArtifactFile.getPath(), "public_key", true) && AbstractC12172v.m21686g(tufArtifactFile.getPath(), ".json", true)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            String str = PolicyServiceTypes.TOKEN_SERVICE;
            if (i11 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i11);
            i11++;
            TufArtifactFile tufArtifactFile2 = (TufArtifactFile) obj2;
            String lowerCase = tufArtifactFile2.getPath().toLowerCase(Locale.ROOT);
            AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
            if (AbstractC12165o.m21672s(lowerCase, "public_key_ltt", false)) {
                str = PolicyServiceTypes.IDENTITY_SERVICE;
            } else if (!AbstractC12165o.m21672s(lowerCase, "public_key_ott", false)) {
                str = AbstractC12165o.m21672s(lowerCase, "public_key_fpt", false) ? PolicyServiceTypes.FRAUD_DETECTOR : AbstractC12165o.m21672s(lowerCase, "public_key_ohttp", false) ? PolicyServiceTypes.ARCANE_GATEWAY_SERVICE : null;
            }
            if (str != null) {
                List listM22210b = AbstractC12701wa.m22210b(tufArtifactFile2.m10331c());
                if (!listM22210b.isEmpty()) {
                    Object arrayList2 = linkedHashMap.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(str, arrayList2);
                    }
                    ((List) arrayList2).addAll(listM22210b);
                }
            }
        }
        List targetFiles2 = tufMetadataBundle.getTargetFiles();
        AbstractC6405j.m14278f(targetFiles2, "targetFiles");
        Iterator it = targetFiles2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC12165o.m21672s(((TufArtifactFile) next).getPath(), "public_key_ohttp", true));
        TufArtifactFile tufArtifactFile3 = (TufArtifactFile) next;
        List listM22210b2 = tufArtifactFile3 != null ? AbstractC12701wa.m22210b(tufArtifactFile3.m10331c()) : null;
        C7339v c7339v = C7339v.f30921a;
        if (listM22210b2 == null) {
            listM22210b2 = c7339v;
        }
        List<ServiceConfiguration> configurations = policies.getConfigurations();
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(configurations, 10));
        for (ServiceConfiguration serviceConfiguration : configurations) {
            List publicKeys = (List) linkedHashMap.get(serviceConfiguration.getServiceType());
            if (publicKeys == null) {
                publicKeys = c7339v;
            }
            List oHttpGatewayPublicKeys = AbstractC6405j.m14274b(serviceConfiguration.getServiceType(), PolicyServiceTypes.TOKEN_SERVICE) ? listM22210b2 : c7339v;
            if (publicKeys.isEmpty()) {
                publicKeys = serviceConfiguration.getPublicKeys();
            }
            if (oHttpGatewayPublicKeys.isEmpty()) {
                oHttpGatewayPublicKeys = serviceConfiguration.getOHttpGatewayPublicKeys();
            }
            arrayList3.add(ServiceConfiguration.m10290a(serviceConfiguration, publicKeys, oHttpGatewayPublicKeys, null, 115));
        }
        return Policies.m10239a(policies, arrayList3);
    }
}
