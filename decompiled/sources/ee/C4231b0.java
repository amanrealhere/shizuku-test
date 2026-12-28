package ee;

import q00.AbstractC8471a;

/* JADX INFO: renamed from: ee.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4231b0 extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f21374b;

    /* JADX INFO: renamed from: c */
    public final String f21375c;

    /* JADX INFO: renamed from: d */
    public final String f21376d;

    /* JADX INFO: renamed from: e */
    public final String f21377e;

    /* JADX INFO: renamed from: f */
    public final int f21378f;

    /* JADX INFO: renamed from: g */
    public final char f21379g;

    /* JADX INFO: renamed from: h */
    public final String f21380h;

    public C4231b0(String str, String str2, String str3, String str4, int i11, char c11, String str5) {
        super(EnumC4252s.VIN);
        this.f21374b = str;
        this.f21375c = str2;
        this.f21376d = str3;
        this.f21377e = str4;
        this.f21378f = i11;
        this.f21379g = c11;
        this.f21380h = str5;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(50);
        sb2.append(this.f21374b);
        sb2.append(' ');
        sb2.append(this.f21375c);
        sb2.append(' ');
        sb2.append(this.f21376d);
        sb2.append('\n');
        String str = this.f21377e;
        if (str != null) {
            sb2.append(str);
            sb2.append(' ');
        }
        sb2.append(this.f21378f);
        sb2.append(' ');
        sb2.append(this.f21379g);
        sb2.append(' ');
        return AbstractC8471a.m17550k(sb2, this.f21380h, '\n');
    }
}
