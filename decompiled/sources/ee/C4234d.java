package ee;

/* JADX INFO: renamed from: ee.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4234d extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String[] f21384b;

    /* JADX INFO: renamed from: c */
    public final C4250q[] f21385c;

    /* JADX INFO: renamed from: d */
    public final String[] f21386d;

    /* JADX INFO: renamed from: e */
    public final String[] f21387e;

    /* JADX INFO: renamed from: f */
    public final String f21388f;

    /* JADX INFO: renamed from: g */
    public final String[] f21389g;

    /* JADX INFO: renamed from: h */
    public final String[] f21390h;

    /* JADX INFO: renamed from: i */
    public final String[] f21391i;

    /* JADX INFO: renamed from: j */
    public final String[] f21392j;

    /* JADX INFO: renamed from: k */
    public final String f21393k;

    /* JADX INFO: renamed from: l */
    public final String f21394l;

    /* JADX INFO: renamed from: m */
    public final String[] f21395m;

    /* JADX INFO: renamed from: n */
    public final String[] f21396n;

    /* JADX INFO: renamed from: o */
    public final String f21397o;

    /* JADX INFO: renamed from: p */
    public final String f21398p;

    /* JADX INFO: renamed from: q */
    public final C4238f f21399q;

    /* JADX INFO: renamed from: r */
    public final String f21400r;

    /* JADX INFO: renamed from: s */
    public final String[] f21401s;

    /* JADX INFO: renamed from: t */
    public final String[] f21402t;

    /* JADX INFO: renamed from: u */
    public final C4236e[] f21403u;

    /* JADX INFO: renamed from: v */
    public final C4245l[] f21404v;

    public C4234d(String[] strArr, C4250q[] c4250qArr, String[] strArr2, String[] strArr3, String str, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7, String str2, String str3, String[] strArr8, String[] strArr9, String str4, String str5, C4238f c4238f, String str6, String[] strArr10, String[] strArr11, C4236e[] c4236eArr, C4245l[] c4245lArr) {
        super(EnumC4252s.ADDRESSBOOK);
        if (strArr4 != null && strArr5 != null && strArr4.length != strArr5.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr6 != null && strArr7 != null && strArr6.length != strArr7.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr8 != null && strArr9 != null && strArr8.length != strArr9.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.f21384b = strArr;
        this.f21385c = c4250qArr;
        this.f21386d = strArr2;
        this.f21387e = strArr3;
        this.f21388f = str;
        this.f21389g = strArr4;
        this.f21390h = strArr5;
        this.f21391i = strArr6;
        this.f21392j = strArr7;
        this.f21393k = str2;
        this.f21394l = str3;
        this.f21395m = strArr8;
        this.f21396n = strArr9;
        this.f21397o = str4;
        this.f21398p = str5;
        this.f21399q = c4238f;
        this.f21400r = str6;
        this.f21401s = strArr10;
        this.f21402t = strArr11;
        this.f21403u = c4236eArr;
        this.f21404v = c4245lArr;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC4251r.m11727c(sb2, this.f21384b);
        AbstractC4251r.m11727c(sb2, this.f21387e);
        AbstractC4251r.m11726b(sb2, this.f21388f);
        AbstractC4251r.m11726b(sb2, this.f21400r);
        AbstractC4251r.m11726b(sb2, this.f21397o);
        AbstractC4251r.m11727c(sb2, this.f21395m);
        AbstractC4251r.m11727c(sb2, this.f21389g);
        AbstractC4251r.m11727c(sb2, this.f21391i);
        AbstractC4251r.m11726b(sb2, this.f21393k);
        AbstractC4251r.m11727c(sb2, this.f21401s);
        AbstractC4251r.m11726b(sb2, this.f21398p);
        AbstractC4251r.m11727c(sb2, this.f21402t);
        AbstractC4251r.m11726b(sb2, this.f21394l);
        return sb2.toString();
    }
}
