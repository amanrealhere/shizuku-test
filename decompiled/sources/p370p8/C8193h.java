package p370p8;

import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: p8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8193h extends AbstractC8186a {

    /* JADX INFO: renamed from: a */
    public final Integer f34603a;

    /* JADX INFO: renamed from: b */
    public final String f34604b;

    /* JADX INFO: renamed from: c */
    public final String f34605c;

    /* JADX INFO: renamed from: d */
    public final String f34606d;

    /* JADX INFO: renamed from: e */
    public final String f34607e;

    /* JADX INFO: renamed from: f */
    public final String f34608f;

    /* JADX INFO: renamed from: g */
    public final String f34609g;

    /* JADX INFO: renamed from: h */
    public final String f34610h;

    /* JADX INFO: renamed from: i */
    public final String f34611i;

    /* JADX INFO: renamed from: j */
    public final String f34612j;

    /* JADX INFO: renamed from: k */
    public final String f34613k;

    /* JADX INFO: renamed from: l */
    public final String f34614l;

    public C8193h(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f34603a = num;
        this.f34604b = str;
        this.f34605c = str2;
        this.f34606d = str3;
        this.f34607e = str4;
        this.f34608f = str5;
        this.f34609g = str6;
        this.f34610h = str7;
        this.f34611i = str8;
        this.f34612j = str9;
        this.f34613k = str10;
        this.f34614l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8186a) {
            AbstractC8186a abstractC8186a = (AbstractC8186a) obj;
            Integer num = this.f34603a;
            if (num != null ? num.equals(((C8193h) abstractC8186a).f34603a) : ((C8193h) abstractC8186a).f34603a == null) {
                String str = this.f34604b;
                if (str != null ? str.equals(((C8193h) abstractC8186a).f34604b) : ((C8193h) abstractC8186a).f34604b == null) {
                    String str2 = this.f34605c;
                    if (str2 != null ? str2.equals(((C8193h) abstractC8186a).f34605c) : ((C8193h) abstractC8186a).f34605c == null) {
                        String str3 = this.f34606d;
                        if (str3 != null ? str3.equals(((C8193h) abstractC8186a).f34606d) : ((C8193h) abstractC8186a).f34606d == null) {
                            String str4 = this.f34607e;
                            if (str4 != null ? str4.equals(((C8193h) abstractC8186a).f34607e) : ((C8193h) abstractC8186a).f34607e == null) {
                                String str5 = this.f34608f;
                                if (str5 != null ? str5.equals(((C8193h) abstractC8186a).f34608f) : ((C8193h) abstractC8186a).f34608f == null) {
                                    String str6 = this.f34609g;
                                    if (str6 != null ? str6.equals(((C8193h) abstractC8186a).f34609g) : ((C8193h) abstractC8186a).f34609g == null) {
                                        String str7 = this.f34610h;
                                        if (str7 != null ? str7.equals(((C8193h) abstractC8186a).f34610h) : ((C8193h) abstractC8186a).f34610h == null) {
                                            String str8 = this.f34611i;
                                            if (str8 != null ? str8.equals(((C8193h) abstractC8186a).f34611i) : ((C8193h) abstractC8186a).f34611i == null) {
                                                String str9 = this.f34612j;
                                                if (str9 != null ? str9.equals(((C8193h) abstractC8186a).f34612j) : ((C8193h) abstractC8186a).f34612j == null) {
                                                    String str10 = this.f34613k;
                                                    if (str10 != null ? str10.equals(((C8193h) abstractC8186a).f34613k) : ((C8193h) abstractC8186a).f34613k == null) {
                                                        String str11 = this.f34614l;
                                                        if (str11 != null ? str11.equals(((C8193h) abstractC8186a).f34614l) : ((C8193h) abstractC8186a).f34614l == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f34603a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f34604b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f34605c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f34606d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f34607e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f34608f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f34609g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f34610h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f34611i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f34612j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f34613k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f34614l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f34603a);
        sb2.append(", model=");
        sb2.append(this.f34604b);
        sb2.append(", hardware=");
        sb2.append(this.f34605c);
        sb2.append(", device=");
        sb2.append(this.f34606d);
        sb2.append(", product=");
        sb2.append(this.f34607e);
        sb2.append(", osBuild=");
        sb2.append(this.f34608f);
        sb2.append(", manufacturer=");
        sb2.append(this.f34609g);
        sb2.append(", fingerprint=");
        sb2.append(this.f34610h);
        sb2.append(", locale=");
        sb2.append(this.f34611i);
        sb2.append(", country=");
        sb2.append(this.f34612j);
        sb2.append(", mccMnc=");
        sb2.append(this.f34613k);
        sb2.append(", applicationBuild=");
        return AbstractC0073a.m167s(sb2, this.f34614l, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
