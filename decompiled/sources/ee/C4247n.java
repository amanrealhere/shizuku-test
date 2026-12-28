package ee;

import com.arcsoft.libarccommon.utils.ArcCommonLog;

/* JADX INFO: renamed from: ee.n */
/* JADX INFO: loaded from: classes.dex */
public final class C4247n extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final double f21462b;

    /* JADX INFO: renamed from: c */
    public final double f21463c;

    /* JADX INFO: renamed from: d */
    public final double f21464d;

    /* JADX INFO: renamed from: e */
    public final String f21465e;

    public C4247n(double d11, double d12, double d13, String str) {
        super(EnumC4252s.GEO);
        this.f21462b = d11;
        this.f21463c = d12;
        this.f21464d = d13;
        this.f21465e = str;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append(this.f21462b);
        sb2.append(ArcCommonLog.TAG_COMMA);
        sb2.append(this.f21463c);
        double d11 = this.f21464d;
        if (d11 > 0.0d) {
            sb2.append(ArcCommonLog.TAG_COMMA);
            sb2.append(d11);
            sb2.append('m');
        }
        String str = this.f21465e;
        if (str != null) {
            sb2.append(" (");
            sb2.append(str);
            sb2.append(')');
        }
        return sb2.toString();
    }
}
