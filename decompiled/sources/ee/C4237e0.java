package ee;

/* JADX INFO: renamed from: ee.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C4237e0 extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f21419b;

    /* JADX INFO: renamed from: c */
    public final String f21420c;

    /* JADX INFO: renamed from: d */
    public final String f21421d;

    /* JADX INFO: renamed from: e */
    public final boolean f21422e;

    /* JADX INFO: renamed from: f */
    public final EnumC4239f0 f21423f;

    /* JADX INFO: renamed from: g */
    public final String f21424g;

    public C4237e0(String str, String str2, String str3, boolean z9, String str4, EnumC4239f0 enumC4239f0) {
        super(EnumC4252s.WIFI);
        this.f21419b = str2;
        this.f21420c = str;
        this.f21421d = str3;
        this.f21422e = z9;
        this.f21424g = str4;
        this.f21423f = enumC4239f0;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public String mo11723a() {
        StringBuilder sb2 = new StringBuilder(80);
        AbstractC4251r.m11726b(sb2, this.f21419b);
        AbstractC4251r.m11726b(sb2, this.f21420c);
        AbstractC4251r.m11726b(sb2, this.f21421d);
        AbstractC4251r.m11726b(sb2, Boolean.toString(this.f21422e));
        return sb2.toString();
    }
}
