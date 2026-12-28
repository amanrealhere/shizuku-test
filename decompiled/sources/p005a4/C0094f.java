package p005a4;

import android.util.Base64;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: a4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0094f {

    /* JADX INFO: renamed from: a */
    public final String f246a;

    /* JADX INFO: renamed from: b */
    public final String f247b;

    /* JADX INFO: renamed from: c */
    public final String f248c;

    /* JADX INFO: renamed from: d */
    public final List f249d;

    /* JADX INFO: renamed from: e */
    public final String f250e;

    /* JADX INFO: renamed from: f */
    public final String f251f;

    /* JADX INFO: renamed from: g */
    public final String f252g;

    public C0094f(String str, String str2, String str3, List list, String str4, String str5) {
        str.getClass();
        this.f246a = str;
        str2.getClass();
        this.f247b = str2;
        this.f248c = str3;
        list.getClass();
        this.f249d = list;
        this.f250e = str4;
        this.f251f = str5;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("-");
        sb2.append(str2);
        sb2.append("-");
        sb2.append(str3);
        this.f252g = AbstractC0073a.m168t(sb2, "-", str4, "-", str5);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f246a + ", mProviderPackage: " + this.f247b + ", mQuery: " + this.f248c + ", mSystemFont: " + this.f250e + ", mVariationSettings: " + this.f251f + ", mCertificates:");
        int i11 = 0;
        while (true) {
            List list = this.f249d;
            if (i11 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List list2 = (List) list.get(i11);
            for (int i12 = 0; i12 < list2.size(); i12++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString((byte[]) list2.get(i12), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i11++;
        }
    }
}
