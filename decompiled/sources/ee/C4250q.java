package ee;

import p004a3.AbstractC0073a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ee.q */
/* JADX INFO: loaded from: classes.dex */
public final class C4250q {

    /* JADX INFO: renamed from: a */
    public String f21469a;

    /* JADX INFO: renamed from: b */
    public String f21470b;

    /* JADX INFO: renamed from: c */
    public String f21471c;

    /* JADX INFO: renamed from: d */
    public String f21472d;

    /* JADX INFO: renamed from: e */
    public String f21473e;

    /* JADX INFO: renamed from: f */
    public String f21474f;

    /* JADX INFO: renamed from: g */
    public String f21475g;

    /* JADX INFO: renamed from: h */
    public String f21476h;

    public final String toString() {
        String str = this.f21469a;
        String str2 = this.f21470b;
        String str3 = this.f21471c;
        String str4 = this.f21472d;
        String str5 = this.f21473e;
        String str6 = this.f21474f;
        String str7 = this.f21475g;
        String str8 = this.f21476h;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("NameStruct{familyName='", str, "', givenName='", str2, "', additionalName='");
        AbstractC0073a.m146B(sbM17555p, str3, "', honorificPrefix='", str4, "', honorificSuffix='");
        AbstractC0073a.m146B(sbM17555p, str5, "', phoneticFamilyName='", str6, "', phoneticGivenName='");
        return AbstractC0073a.m168t(sbM17555p, str7, "', phoneticAdditionalName='", str8, "'}");
    }
}
