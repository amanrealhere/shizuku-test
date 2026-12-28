package ws;

import com.samsung.android.ocr.MOCRLang;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import mu.AbstractC7333p;
import p595ys.EnumC12877b;
import p595ys.EnumC12885j;
import p620zs.AbstractC13182c;
import p620zs.C13180a;

/* JADX INFO: renamed from: ws.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC11463a {

    /* JADX INFO: renamed from: a */
    public static final ArrayList f44395a;

    static {
        EnumC11489n enumC11489n = EnumC11489n.RSA;
        EnumC12877b enumC12877b = EnumC12877b.SHA256;
        EnumC12885j enumC12885j = EnumC12885j.RSA;
        C11467c c11467c = new C11467c((short) 156, "TLS_RSA_WITH_AES_128_GCM_SHA256", "AES128-GCM-SHA256", enumC11489n, 128, enumC12877b, enumC12885j);
        EnumC11489n enumC11489n2 = EnumC11489n.ECDHE;
        EnumC12877b enumC12877b2 = EnumC12877b.SHA384;
        EnumC12885j enumC12885j2 = EnumC12885j.ECDSA;
        C11467c c11467c2 = new C11467c((short) -16340, "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "ECDHE-ECDSA-AES256-GCM-SHA384", enumC11489n2, 256, enumC12877b2, enumC12885j2);
        int i11 = 128;
        C11467c c11467c3 = new C11467c((short) -16341, "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "ECDHE-ECDSA-AES128-GCM-SHA256", enumC11489n2, i11, enumC12877b, enumC12885j2);
        C11467c c11467c4 = new C11467c((short) -16336, "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "ECDHE-RSA-AES256-GCM-SHA384", enumC11489n2, 256, enumC12877b2, enumC12885j);
        C11467c c11467c5 = new C11467c((short) -16337, "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "ECDHE-RSA-AES128-GCM-SHA256", enumC11489n2, i11, enumC12877b, enumC12885j);
        EnumC11469d enumC11469d = EnumC11469d.CBC;
        List listM15780j = AbstractC7333p.m15780j(c11467c2, c11467c4, c11467c3, c11467c5, c11467c, new C11467c((short) 53, "TLS_RSA_WITH_AES_256_CBC_SHA", "AES-256-CBC-SHA", enumC11489n, "AES/CBC/NoPadding", 256, 16, 48, 20, "HmacSHA1", MOCRLang.GURMUKHI, enumC12877b, enumC12885j, enumC11469d), new C11467c((short) 47, "TLS_RSA_WITH_AES_128_CBC_SHA", "AES-128-CBC-SHA", enumC11489n, "AES/CBC/NoPadding", 128, 16, 48, 20, "HmacSHA1", MOCRLang.GURMUKHI, enumC12877b, enumC12885j, enumC11469d));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM15780j) {
            C11467c c11467c6 = (C11467c) obj;
            AbstractC6405j.m14278f(c11467c6, "<this>");
            int i12 = c11467c6.f44411f;
            C6866o c6866o = AbstractC13182c.f48423a;
            String str = ((C13180a) c6866o.getValue()).f48420a;
            int iHashCode = str.hashCode();
            if (iHashCode != 46676283) {
                if (iHashCode != 46677244) {
                    if (iHashCode != 46678205 || !str.equals("1.8.0") || ((C13180a) c6866o.getValue()).f48421b >= 161 || i12 <= 128) {
                        arrayList.add(obj);
                    }
                } else if (!str.equals("1.7.0") || ((C13180a) c6866o.getValue()).f48421b >= 171 || i12 <= 128) {
                    arrayList.add(obj);
                }
            } else if (!str.equals("1.6.0") || ((C13180a) c6866o.getValue()).f48421b >= 181 || i12 <= 128) {
                arrayList.add(obj);
            }
        }
        f44395a = arrayList;
    }
}
