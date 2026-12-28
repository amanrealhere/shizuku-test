package ee;

import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ee.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4236e {

    /* JADX INFO: renamed from: a */
    public String f21411a;

    /* JADX INFO: renamed from: b */
    public String f21412b;

    /* JADX INFO: renamed from: c */
    public String f21413c;

    /* JADX INFO: renamed from: d */
    public String f21414d;

    /* JADX INFO: renamed from: e */
    public String f21415e;

    /* JADX INFO: renamed from: f */
    public String f21416f;

    /* JADX INFO: renamed from: g */
    public String f21417g;

    /* JADX INFO: renamed from: h */
    public String f21418h;

    public final String toString() {
        String str = this.f21411a;
        String str2 = this.f21412b;
        String str3 = this.f21413c;
        String str4 = this.f21414d;
        String str5 = this.f21415e;
        String str6 = this.f21416f;
        String str7 = this.f21417g;
        String str8 = this.f21418h;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("AddressStruct{type='", str, "', postOfficeBox='", str2, "', extended='");
        AbstractC0073a.m146B(sbM17555p, str3, "', street='", str4, "', locality='");
        AbstractC0073a.m146B(sbM17555p, str5, "', region='", str6, "', postalCode='");
        return AbstractC0073a.m168t(sbM17555p, str7, "', country='", str8, "'}");
    }
}
