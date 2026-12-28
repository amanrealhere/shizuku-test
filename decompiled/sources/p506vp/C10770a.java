package p506vp;

import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: vp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C10770a {

    /* JADX INFO: renamed from: a */
    public final String f42951a;

    /* JADX INFO: renamed from: b */
    public final String f42952b;

    /* JADX INFO: renamed from: c */
    public final String f42953c;

    /* JADX INFO: renamed from: d */
    public final String f42954d;

    /* JADX INFO: renamed from: e */
    public final String f42955e;

    /* JADX INFO: renamed from: f */
    public final String f42956f;

    /* JADX INFO: renamed from: g */
    public final Integer f42957g;

    /* JADX INFO: renamed from: h */
    public final String f42958h;

    /* JADX INFO: renamed from: i */
    public final String f42959i;

    public C10770a(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String algorithm, String digestHex) {
        AbstractC6405j.m14278f(algorithm, "algorithm");
        AbstractC6405j.m14278f(digestHex, "digestHex");
        this.f42951a = str;
        this.f42952b = str2;
        this.f42953c = str3;
        this.f42954d = str4;
        this.f42955e = str5;
        this.f42956f = str6;
        this.f42957g = num;
        this.f42958h = algorithm;
        this.f42959i = digestHex;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10770a)) {
            return false;
        }
        C10770a c10770a = (C10770a) obj;
        return AbstractC6405j.m14274b(this.f42951a, c10770a.f42951a) && AbstractC6405j.m14274b(this.f42952b, c10770a.f42952b) && AbstractC6405j.m14274b(this.f42953c, c10770a.f42953c) && AbstractC6405j.m14274b(this.f42954d, c10770a.f42954d) && AbstractC6405j.m14274b(this.f42955e, c10770a.f42955e) && AbstractC6405j.m14274b(this.f42956f, c10770a.f42956f) && AbstractC6405j.m14274b(this.f42957g, c10770a.f42957g) && AbstractC6405j.m14274b(this.f42958h, c10770a.f42958h) && AbstractC6405j.m14274b(this.f42959i, c10770a.f42959i);
    }

    public final int hashCode() {
        int iM14159c = AbstractC6317a.m14159c(this.f42951a.hashCode() * 31, 31, this.f42952b);
        String str = this.f42953c;
        int iHashCode = (iM14159c + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f42954d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f42955e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f42956f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.f42957g;
        return this.f42959i.hashCode() + AbstractC6317a.m14159c((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31, 31, this.f42958h);
    }

    public final String toString() {
        StringBuilder sbM17555p = AbstractC8471a.m17555p("MeasurementArtifact(type=", this.f42951a, ", name=", this.f42952b, ", sourceKind=");
        AbstractC0073a.m146B(sbM17555p, this.f42953c, ", field=", this.f42954d, ", register=");
        AbstractC0073a.m146B(sbM17555p, this.f42955e, ", sourceBank=", this.f42956f, ", sourceIndex=");
        sbM17555p.append(this.f42957g);
        sbM17555p.append(", algorithm=");
        sbM17555p.append(this.f42958h);
        sbM17555p.append(", digestHex=");
        return AbstractC0073a.m167s(sbM17555p, this.f42959i, ")");
    }
}
