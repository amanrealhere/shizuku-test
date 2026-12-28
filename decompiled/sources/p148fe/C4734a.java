package p148fe;

import ee.AbstractC4251r;
import ee.EnumC4252s;

/* JADX INFO: renamed from: fe.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4734a extends AbstractC4251r {

    /* JADX INFO: renamed from: b */
    public final String f23078b;

    /* JADX INFO: renamed from: c */
    public final EnumC4736c f23079c;

    public C4734a(String str, EnumC4736c enumC4736c) {
        super(EnumC4252s.IOT);
        this.f23078b = str;
        this.f23079c = enumC4736c;
    }

    @Override // ee.AbstractC4251r
    /* JADX INFO: renamed from: a */
    public final String mo11723a() {
        StringBuilder sb2 = new StringBuilder(150);
        AbstractC4251r.m11726b(sb2, this.f23078b);
        return sb2.toString();
    }
}
