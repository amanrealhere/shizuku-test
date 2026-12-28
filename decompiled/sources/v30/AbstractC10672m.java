package v30;

import b50.AbstractC1064d;

/* JADX INFO: renamed from: v30.m */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10672m {

    /* JADX INFO: renamed from: a */
    public final int f42603a;

    /* JADX INFO: renamed from: b */
    public long f42604b;

    /* JADX INFO: renamed from: c */
    public int f42605c;

    /* JADX INFO: renamed from: d */
    public int f42606d;

    public AbstractC10672m(int i11) {
        this.f42605c = 0;
        this.f42604b = 0L;
        this.f42606d = 0;
        this.f42603a = i11;
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo20014a() {
        byte[] bArr = new byte[32];
        AbstractC1064d.m2615C(this.f42603a, 0, bArr);
        AbstractC1064d.m2629Q(this.f42604b, 4, bArr);
        AbstractC1064d.m2615C(this.f42605c, 12, bArr);
        AbstractC1064d.m2615C(this.f42606d, 28, bArr);
        return bArr;
    }

    public AbstractC10672m(AbstractC10672m abstractC10672m) {
        this.f42603a = abstractC10672m.f42605c;
        this.f42604b = abstractC10672m.f42604b;
        this.f42605c = abstractC10672m.f42603a;
        this.f42606d = abstractC10672m.f42606d;
    }
}
