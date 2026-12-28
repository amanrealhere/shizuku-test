package ee;

import p004a3.AbstractC0073a;
import p081d2.AbstractC3726b;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: ee.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4245l extends AbstractC3726b {

    /* JADX INFO: renamed from: d */
    public String f21445d;

    /* JADX INFO: renamed from: e */
    public String f21446e;

    /* JADX INFO: renamed from: f */
    public EnumC4244k f21447f;

    @Override // p081d2.AbstractC3726b
    public final String toString() {
        String str = this.f21445d;
        String str2 = this.f21446e;
        EnumC4244k enumC4244k = this.f21447f;
        String str3 = (String) this.f19914b;
        String str4 = (String) this.f19915c;
        StringBuilder sbM17555p = AbstractC8471a.m17555p("EventStruct{date='", str, "', title='", str2, "', type=");
        sbM17555p.append(enumC4244k);
        sbM17555p.append(", solarType='");
        sbM17555p.append(str3);
        sbM17555p.append("', solarDate='");
        return AbstractC0073a.m167s(sbM17555p, str4, "'}");
    }
}
