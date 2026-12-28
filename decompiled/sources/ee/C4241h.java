package ee;

/* JADX INFO: renamed from: ee.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4241h extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String[] f21438b;

    /* JADX INFO: renamed from: c */
    public final String[] f21439c;

    /* JADX INFO: renamed from: d */
    public final String[] f21440d;

    /* JADX INFO: renamed from: e */
    public final String f21441e;

    /* JADX INFO: renamed from: f */
    public final String f21442f;

    public C4241h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(EnumC4252s.EMAIL_ADDRESS);
        this.f21438b = strArr;
        this.f21439c = strArr2;
        this.f21440d = strArr3;
        this.f21441e = str;
        this.f21442f = str2;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(30);
        AbstractC4251r.m11727c(sb2, this.f21438b);
        AbstractC4251r.m11727c(sb2, this.f21439c);
        AbstractC4251r.m11727c(sb2, this.f21440d);
        AbstractC4251r.m11726b(sb2, this.f21441e);
        AbstractC4251r.m11726b(sb2, this.f21442f);
        return sb2.toString();
    }
}
