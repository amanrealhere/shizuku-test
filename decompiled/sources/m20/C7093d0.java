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
import p545x9.AbstractC11865r7;

/* JADX INFO: renamed from: m20.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7093d0 extends AbstractC5999c {

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30300k = {new C7089b0(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: j */
    public final C6011n f30301j;

    public C7093d0() {
        super(131, 2, 3, 8);
        this.f30301j = new C6011n(this, null, null, 4);
        this.f26891b = new C7089b0(new BigInteger(1, AbstractC1559c.m3438c("03E5A88919D7CAFCBF415F07C2176573B2")));
        this.f26892c = new C7089b0(new BigInteger(1, AbstractC1559c.m3438c("04B8266A46C55657AC734CE38F018F2192")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("0400000000000000016954A233049BA98F"));
        this.f26894e = BigInteger.valueOf(2L);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7093d0();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        long[] jArr = new long[i11 * 6];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11865r7.m21196f(i12, ((C7089b0) abstractC6013p.f26912b).f30292f, jArr);
            AbstractC11865r7.m21196f(i12 + 3, ((C7089b0) abstractC6013p.f26913c).f30292f, jArr);
            i12 += 6;
        }
        return new C6313a(this, i11, jArr, 17);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 4);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 4);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7089b0(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 131;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30301j;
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
