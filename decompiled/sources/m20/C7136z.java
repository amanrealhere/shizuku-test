package m20;

import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC5999c;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6011n;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import k20.C6313a;
import p545x9.AbstractC11841p7;

/* JADX INFO: renamed from: m20.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C7136z extends AbstractC5999c {

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30391k = {new C7134y(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: j */
    public final C6011n f30392j;

    public C7136z() {
        super(113, 9, 0, 0);
        this.f30392j = new C6011n(this, null, null, 1);
        this.f26891b = new C7134y(new BigInteger(1, AbstractC1559c.m3438c("003088250CA6E7C7FE649CE85820F7")));
        this.f26892c = new C7134y(new BigInteger(1, AbstractC1559c.m3438c("00E8BEE4D3E2260744188BE0E9C723")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("0100000000000000D9CCEC8A39E56F"));
        this.f26894e = BigInteger.valueOf(2L);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7136z();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        long[] jArr = new long[i11 * 4];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11841p7.m21154c(i12, ((C7134y) abstractC6013p.f26912b).f30388f, jArr);
            AbstractC11841p7.m21154c(i12 + 2, ((C7134y) abstractC6013p.f26913c).f30388f, jArr);
            i12 += 4;
        }
        return new C6313a(this, i11, jArr, 14);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 1);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 1);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7134y(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 113;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30392j;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 6;
    }

    @Override // j20.AbstractC5999c
    /* JADX INFO: renamed from: u */
    public final boolean mo13751u() {
        return false;
    }
}
