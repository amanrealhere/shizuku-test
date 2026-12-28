package np;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: np.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C7631x {

    /* JADX INFO: renamed from: a */
    public List f32005a;

    /* JADX INFO: renamed from: b */
    public List f32006b;

    /* JADX INFO: renamed from: c */
    public String f32007c;

    /* JADX INFO: renamed from: d */
    public List f32008d;

    /* JADX INFO: renamed from: e */
    public String f32009e;

    /* JADX INFO: renamed from: f */
    public List f32010f;

    /* JADX INFO: renamed from: g */
    public byte[] f32011g;

    /* JADX INFO: renamed from: h */
    public byte[] f32012h;

    /* JADX INFO: renamed from: i */
    public byte[] f32013i;

    /* JADX INFO: renamed from: j */
    public byte[] f32014j;

    /* JADX INFO: renamed from: k */
    public String f32015k;

    /* JADX INFO: renamed from: l */
    public String f32016l;

    /* JADX INFO: renamed from: m */
    public String f32017m;

    /* JADX INFO: renamed from: n */
    public String f32018n;

    /* JADX INFO: renamed from: o */
    public byte[] f32019o;

    /* JADX INFO: renamed from: p */
    public byte[] f32020p;

    /* JADX INFO: renamed from: q */
    public byte[] f32021q;

    /* JADX INFO: renamed from: r */
    public byte[] f32022r;

    public C7631x() {
        C7339v c7339v = C7339v.f30921a;
        this.f32005a = c7339v;
        this.f32006b = c7339v;
        this.f32007c = null;
        this.f32008d = c7339v;
        this.f32009e = null;
        this.f32010f = c7339v;
        this.f32011g = new byte[0];
        this.f32012h = new byte[0];
        this.f32013i = new byte[0];
        this.f32014j = new byte[0];
        this.f32015k = "";
        this.f32016l = "";
        this.f32017m = "";
        this.f32018n = "";
        this.f32019o = new byte[0];
        this.f32020p = new byte[0];
        this.f32021q = new byte[0];
        this.f32022r = new byte[0];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7631x.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.sec.spac.core.data.repository.PolicyServiceRepositoryImpl.ConfigData");
        C7631x c7631x = (C7631x) obj;
        return AbstractC6405j.m14274b(this.f32005a, c7631x.f32005a) && AbstractC6405j.m14274b(this.f32006b, c7631x.f32006b) && AbstractC6405j.m14274b(this.f32007c, c7631x.f32007c) && AbstractC6405j.m14274b(this.f32008d, c7631x.f32008d) && AbstractC6405j.m14274b(this.f32009e, c7631x.f32009e) && AbstractC6405j.m14274b(this.f32010f, c7631x.f32010f) && Arrays.equals(this.f32011g, c7631x.f32011g) && Arrays.equals(this.f32012h, c7631x.f32012h) && Arrays.equals(this.f32013i, c7631x.f32013i) && Arrays.equals(this.f32014j, c7631x.f32014j) && AbstractC6405j.m14274b(this.f32015k, c7631x.f32015k) && AbstractC6405j.m14274b(this.f32016l, c7631x.f32016l) && AbstractC6405j.m14274b(this.f32017m, c7631x.f32017m) && AbstractC6405j.m14274b(this.f32018n, c7631x.f32018n) && Arrays.equals(this.f32019o, c7631x.f32019o) && Arrays.equals(this.f32020p, c7631x.f32020p) && Arrays.equals(this.f32021q, c7631x.f32021q) && Arrays.equals(this.f32022r, c7631x.f32022r);
    }

    public final int hashCode() {
        int iM17541b = AbstractC8471a.m17541b(this.f32005a.hashCode() * 31, 31, this.f32006b);
        String str = this.f32007c;
        int iM17541b2 = AbstractC8471a.m17541b((iM17541b + (str != null ? str.hashCode() : 0)) * 31, 31, this.f32008d);
        String str2 = this.f32009e;
        return Arrays.hashCode(this.f32022r) + AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC6317a.m14159c(AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC0073a.m152d(AbstractC8471a.m17541b((iM17541b2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f32010f), 31, this.f32011g), 31, this.f32012h), 31, this.f32013i), 31, this.f32014j), 31, this.f32015k), 31, this.f32016l), 31, this.f32017m), 31, this.f32018n), 31, this.f32019o), 31, this.f32020p), 31, this.f32021q);
    }

    public final String toString() {
        List list = this.f32005a;
        List list2 = this.f32006b;
        String str = this.f32007c;
        List list3 = this.f32008d;
        String str2 = this.f32009e;
        List list4 = this.f32010f;
        String string = Arrays.toString(this.f32011g);
        String string2 = Arrays.toString(this.f32012h);
        String string3 = Arrays.toString(this.f32013i);
        String string4 = Arrays.toString(this.f32014j);
        String str3 = this.f32015k;
        String str4 = this.f32016l;
        String str5 = this.f32017m;
        String str6 = this.f32018n;
        String string5 = Arrays.toString(this.f32019o);
        String string6 = Arrays.toString(this.f32020p);
        String string7 = Arrays.toString(this.f32021q);
        String string8 = Arrays.toString(this.f32022r);
        StringBuilder sb2 = new StringBuilder("ConfigData(idsEndpoints=");
        sb2.append(list);
        sb2.append(", tgsEndpoints=");
        sb2.append(list2);
        sb2.append(", tgsOhttpEndpoint=");
        sb2.append(str);
        sb2.append(", gatewayEndpoints=");
        sb2.append(list3);
        sb2.append(", gatewayOhttpEndpoint=");
        sb2.append(str2);
        sb2.append(", fdsEndpoints=");
        sb2.append(list4);
        sb2.append(", idsPublicKey=");
        AbstractC0073a.m146B(sb2, string, ", tgsPublicKey=", string2, ", fdsPublicKey=");
        AbstractC0073a.m146B(sb2, string3, ", ohttpGatewayPublicKey=", string4, ", idsAlgorithm=");
        AbstractC0073a.m146B(sb2, str3, ", tgsAlgorithm=", str4, ", fdsAlgorithm=");
        AbstractC0073a.m146B(sb2, str5, ", ohttpGatewayPublicKeyAlgorithm=", str6, ", idsTokenKeyId=");
        AbstractC0073a.m146B(sb2, string5, ", tgsTokenKeyId=", string6, ", fdsTokenKeyId=");
        return AbstractC0073a.m168t(sb2, string7, ", ohttpGatewayTokenKeyId=", string8, ")");
    }
}
