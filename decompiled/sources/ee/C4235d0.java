package ee;

/* JADX INFO: renamed from: ee.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4235d0 extends C4237e0 {

    /* JADX INFO: renamed from: h */
    public final String f21405h;

    /* JADX INFO: renamed from: i */
    public final String f21406i;

    /* JADX INFO: renamed from: j */
    public final String f21407j;

    /* JADX INFO: renamed from: k */
    public final String f21408k;

    /* JADX INFO: renamed from: l */
    public final String f21409l;

    /* JADX INFO: renamed from: m */
    public final String f21410m;

    public C4235d0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        super(null, null, null, false, str7, EnumC4239f0.DPP);
        this.f21405h = str;
        this.f21406i = str2;
        this.f21407j = str3;
        this.f21408k = str4;
        this.f21409l = str5;
        this.f21410m = str6;
    }

    @Override // ee.C4237e0, ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(80);
        AbstractC4251r.m11726b(sb2, this.f21405h);
        AbstractC4251r.m11726b(sb2, this.f21406i);
        AbstractC4251r.m11726b(sb2, this.f21407j);
        AbstractC4251r.m11726b(sb2, this.f21408k);
        AbstractC4251r.m11726b(sb2, this.f21409l);
        AbstractC4251r.m11726b(sb2, this.f21410m);
        return sb2.toString();
    }
}
