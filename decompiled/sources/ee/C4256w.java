package ee;

/* JADX INFO: renamed from: ee.w */
/* JADX INFO: loaded from: classes.dex */
public final class C4256w extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f21490b;

    /* JADX INFO: renamed from: c */
    public final String f21491c;

    public C4256w(String str, String str2) {
        super(EnumC4252s.TEL);
        this.f21490b = str;
        this.f21491c = str2;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(20);
        AbstractC4251r.m11726b(sb2, this.f21490b);
        return sb2.toString();
    }
}
