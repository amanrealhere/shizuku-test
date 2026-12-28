package ee;

/* JADX INFO: renamed from: ee.v */
/* JADX INFO: loaded from: classes.dex */
public final class C4255v extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String[] f21486b;

    /* JADX INFO: renamed from: c */
    public final String[] f21487c;

    /* JADX INFO: renamed from: d */
    public final String f21488d;

    /* JADX INFO: renamed from: e */
    public final String f21489e;

    public C4255v(String str, String str2) {
        super(EnumC4252s.SMS);
        this.f21486b = new String[]{str};
        this.f21487c = new String[]{null};
        this.f21488d = null;
        this.f21489e = str2;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(100);
        AbstractC4251r.m11727c(sb2, this.f21486b);
        AbstractC4251r.m11726b(sb2, this.f21488d);
        AbstractC4251r.m11726b(sb2, this.f21489e);
        return sb2.toString();
    }

    public C4255v(String[] strArr, String[] strArr2, String str, String str2) {
        super(EnumC4252s.SMS);
        this.f21486b = strArr;
        this.f21487c = strArr2;
        this.f21488d = str;
        this.f21489e = str2;
    }
}
