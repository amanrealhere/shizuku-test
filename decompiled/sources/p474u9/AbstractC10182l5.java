package p474u9;

import ao.C0714t;
import ao.C0715u;
import bo.C1145a0;
import bo.C1146b;
import bo.C1147b0;
import bo.C1148c;
import bo.C1149c0;
import bo.C1151d0;
import bo.C1155f0;
import bo.C1157g0;
import bo.C1165k0;
import bo.C1167l0;
import bo.C1169m0;
import bo.C1171n0;
import bo.C1174q;
import bo.C1175r;
import com.sec.spac.core.domain.model.EncryptionHeader;
import com.sec.spac.core.domain.model.Parameter;
import com.sec.spac.core.domain.model.PublicMetadata;
import com.sec.spac.core.domain.model.Workload;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.C3454h;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import p198hp.AbstractC5453a;
import p504vm.C10762a;
import p566xx.AbstractC12165o;
import p578y9.AbstractC12363dd;
import p591yo.C12819c;
import p592yp.C12820a;
import p593yq.C12832l;

/* JADX INFO: renamed from: u9.l5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10182l5 {
    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    /* JADX INFO: renamed from: a */
    public static C1151d0 m19461a(Workload workload, byte[] ott, C10762a c10762a, PublicMetadata publicMetadata, C12819c c12819c, String str) {
        AbstractC6405j.m14278f(ott, "ott");
        C1149c0 c1149c0M2811w = C1151d0.m2811w();
        C1174q c1174qM2852x = C1175r.m2852x();
        String packageName = null;
        if (str == null) {
            str = workload.getType();
        } else {
            if (AbstractC12165o.m21648C(str)) {
                str = null;
            }
            if (str == null) {
                str = workload.getType();
            }
        }
        C1165k0 c1165k0M2841v = C1171n0.m2841v();
        c1165k0M2841v.m10468c();
        C1171n0.m2838s((C1171n0) c1165k0M2841v.f19181b, str);
        c1165k0M2841v.m10468c();
        C1171n0.m2839t((C1171n0) c1165k0M2841v.f19181b, "");
        for (Parameter parameter : workload.getParameters()) {
            C1167l0 c1167l0M2837u = C1169m0.m2837u();
            String key = parameter.getKey();
            c1167l0M2837u.m10468c();
            C1169m0.m2835s((C1169m0) c1167l0M2837u.f19181b, key);
            List value = parameter.getValue();
            c1167l0M2837u.m10468c();
            C1169m0.m2836t((C1169m0) c1167l0M2837u.f19181b, value);
            C1169m0 c1169m0 = (C1169m0) c1167l0M2837u.m10466a();
            c1165k0M2841v.m10468c();
            C1171n0.m2840u((C1171n0) c1165k0M2841v.f19181b, c1169m0);
        }
        C1171n0 c1171n0 = (C1171n0) c1165k0M2841v.m10466a();
        c1174qM2852x.m10468c();
        C1175r.m2847s((C1175r) c1174qM2852x.f19181b, c1171n0);
        String string = UUID.randomUUID().toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        C3454h c3454h = AbstractC3458i.f19210b;
        C3454h c3454h2 = string.isEmpty() ? AbstractC3458i.f19210b : new C3454h(string.getBytes(StandardCharsets.UTF_8));
        AbstractC6405j.m14277e(c3454h2, "copyFromUtf8(...)");
        c1174qM2852x.m10468c();
        C1175r.m2849u((C1175r) c1174qM2852x.f19181b, c3454h2);
        C3454h c3454hM19538a = AbstractC10267t7.m19538a(ott);
        c1174qM2852x.m10468c();
        C1175r.m2851w((C1175r) c1174qM2852x.f19181b, c3454hM19538a);
        C0714t c0714tM2199y = C0715u.m2199y();
        c0714tM2199y.m2195i(publicMetadata.getTokenValidationPolicyId());
        c0714tM2199y.m2194g(publicMetadata.getExpiresAtSeconds());
        c0714tM2199y.m2193f(publicMetadata.getAppId());
        byte[] bArrM10433c = ((C0715u) c0714tM2199y.m10466a()).m10433c();
        C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
        AbstractC6405j.m14277e(c3454hM10582h, "copyFrom(...)");
        c1174qM2852x.m10468c();
        C1175r.m2848t((C1175r) c1174qM2852x.f19181b, c3454hM10582h);
        try {
            C12832l c12832l = C12832l.f47463a;
            packageName = C12832l.m22330z().f45975a.getPackageName();
        } catch (Exception unused) {
        }
        String str2 = packageName != null ? packageName : "";
        String str3 = c12819c.f47406a;
        C1155f0 c1155f0M2827v = C1157g0.m2827v();
        c1155f0M2827v.m10468c();
        C1157g0.m2824s((C1157g0) c1155f0M2827v.f19181b);
        c1155f0M2827v.m10468c();
        C1157g0.m2825t((C1157g0) c1155f0M2827v.f19181b, str2);
        c1155f0M2827v.m10468c();
        C1157g0.m2826u((C1157g0) c1155f0M2827v.f19181b, str3);
        C1157g0 c1157g0 = (C1157g0) c1155f0M2827v.m10466a();
        c1174qM2852x.m10468c();
        C1175r.m2850v((C1175r) c1174qM2852x.f19181b, c1157g0);
        C1175r c1175r = (C1175r) c1174qM2852x.m10466a();
        c1149c0M2811w.m10468c();
        C1151d0.m2810t((C1151d0) c1149c0M2811w.f19181b, c1175r);
        HashMap map = (HashMap) c10762a.f42939s;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            C1145a0 c1145a0M2802u = C1147b0.m2802u();
            C3454h c3454hM19538a2 = AbstractC10267t7.m19538a(((EncryptionHeader) entry.getValue()).getNodeId());
            c1145a0M2802u.m10468c();
            C1147b0.m2800s((C1147b0) c1145a0M2802u.f19181b, c3454hM19538a2);
            C3454h c3454hM19538a3 = AbstractC10267t7.m19538a(((EncryptionHeader) entry.getValue()).getKeyId());
            c1145a0M2802u.m10468c();
            C1147b0.m2801t((C1147b0) c1145a0M2802u.f19181b, c3454hM19538a3);
            arrayList.add((C1147b0) c1145a0M2802u.m10466a());
        }
        c1149c0M2811w.m10468c();
        C1151d0.m2809s((C1151d0) c1149c0M2811w.f19181b, arrayList);
        return (C1151d0) c1149c0M2811w.m10466a();
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m19462b(List rawBytes, C10762a c10762a) throws BadPaddingException, IllegalBlockSizeException {
        AbstractC6405j.m14278f(rawBytes, "rawBytes");
        ArrayList arrayList = new ArrayList();
        int size = rawBytes.size();
        int i11 = 0;
        while (i11 < size) {
            boolean z9 = i11 == rawBytes.size() - 1;
            byte[] data = (byte[]) rawBytes.get(i11);
            AbstractC6405j.m14278f(data, "data");
            C12820a c12820a = (C12820a) c10762a.f42935c;
            c12820a.getClass();
            byte[] bArrDoFinal = AbstractC12363dd.m21887a(1, (byte[]) c12820a.f47409c, c12820a.f47408b, (SecretKeySpec) c12820a.f47410d, z9).doFinal(data);
            if (c12820a.f47408b == 0) {
                byte[] nonce = (byte[]) c12820a.f47409c;
                AbstractC6405j.m14275c(bArrDoFinal);
                AbstractC6405j.m14278f(nonce, "nonce");
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrDoFinal.length + 14);
                byteBufferAllocate.put(AbstractC5453a.f25158a);
                byteBufferAllocate.put(nonce);
                byteBufferAllocate.put(bArrDoFinal);
                bArrDoFinal = byteBufferAllocate.array();
                AbstractC6405j.m14277e(bArrDoFinal, "array(...)");
            }
            c12820a.f47408b++;
            AbstractC6405j.m14275c(bArrDoFinal);
            C1146b c1146bM2806x = C1148c.m2806x();
            C3454h c3454hM19538a = AbstractC10267t7.m19538a(bArrDoFinal);
            c1146bM2806x.m10468c();
            C1148c.m2803s((C1148c) c1146bM2806x.f19181b, c3454hM19538a);
            c1146bM2806x.m10468c();
            C1148c.m2804t((C1148c) c1146bM2806x.f19181b, z9);
            arrayList.add((C1148c) c1146bM2806x.m10466a());
            i11++;
        }
        return arrayList;
    }
}
