package v30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: v30.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C10669j extends AbstractC10672m {

    /* JADX INFO: renamed from: e */
    public final int f42595e;

    /* JADX INFO: renamed from: f */
    public final int f42596f;

    /* JADX INFO: renamed from: g */
    public final int f42597g;

    public C10669j(C10668i c10668i) {
        super(c10668i);
        this.f42595e = c10668i.f42592e;
        this.f42596f = c10668i.f42593f;
        this.f42597g = c10668i.f42594g;
    }

    @Override // v30.AbstractC10672m
    /* JADX INFO: renamed from: a */
    public final byte[] mo20014a() {
        byte[] bArrMo20014a = super.mo20014a();
        AbstractC1064d.m2615C(this.f42595e, 16, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42596f, 20, bArrMo20014a);
        AbstractC1064d.m2615C(this.f42597g, 24, bArrMo20014a);
        return bArrMo20014a;
    }
}
