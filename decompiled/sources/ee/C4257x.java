package ee;

/* JADX INFO: renamed from: ee.x */
/* JADX INFO: loaded from: classes.dex */
public final class C4257x extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f21492b;

    /* JADX INFO: renamed from: c */
    public final String f21493c;

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    public C4257x(String str, String str2) {
        int i11;
        super(EnumC4252s.URI);
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        if (iIndexOf < 0) {
            strTrim = "http://".concat(strTrim);
        } else {
            int i12 = iIndexOf + 1;
            int iIndexOf2 = strTrim.indexOf(47, i12);
            int length = (iIndexOf2 < 0 ? strTrim.length() : iIndexOf2) - i12;
            AbstractC4254u[] abstractC4254uArr = AbstractC4254u.f21481a;
            if (length > 0 && strTrim.length() >= (i11 = length + i12) && AbstractC4254u.f21482b.matcher(strTrim.subSequence(i12, i11)).matches()) {
                strTrim = "http://".concat(strTrim);
            }
        }
        this.f21492b = strTrim;
        this.f21493c = str2;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(30);
        AbstractC4251r.m11726b(sb2, this.f21493c);
        AbstractC4251r.m11726b(sb2, this.f21492b);
        return sb2.toString();
    }
}
