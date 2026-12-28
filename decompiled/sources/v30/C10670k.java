package v30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: v30.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10670k extends AbstractC10672m {

    /* JADX INFO: renamed from: e */
    public final int f42598e;

    /* JADX INFO: renamed from: f */
    public final int f42599f;

    /* JADX INFO: renamed from: g */
    public final int f42600g;

    public C10670k(C10668i c10668i) {
        super(c10668i);
        this.f42598e = c10668i.f42592e;
        this.f42599f = c10668i.f42593f;
        this.f42600g = c10668i.f42594g;
    }

    @Override // v30.AbstractC10672m
    /* JADX INFO: renamed from: a */
    public final byte[] mo20014a() {
        byte[] bArrMo20014a = super.mo20014a();
        AbstractC1064d.m2615C(this.f42598e, 16, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42599f, 20, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42600g, 24, bArrMo20014a);
        return bArrMo20014a;
    }
}
