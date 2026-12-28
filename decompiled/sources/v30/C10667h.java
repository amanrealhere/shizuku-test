package v30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: v30.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C10667h extends AbstractC10672m {

    /* JADX INFO: renamed from: e */
    public final int f42590e;

    /* JADX INFO: renamed from: f */
    public final int f42591f;

    public C10667h(C10666g c10666g) {
        super(c10666g);
        this.f42590e = c10666g.f42588e;
        this.f42591f = c10666g.f42589f;
    }

    @Override // v30.AbstractC10672m
    /* JADX INFO: renamed from: a */
    public final byte[] mo20014a() {
        byte[] bArrMo20014a = super.mo20014a();
        AbstractC1064d.m2615C(0, 16, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42590e, 20, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42591f, 24, bArrMo20014a);
        return bArrMo20014a;
    }
}
