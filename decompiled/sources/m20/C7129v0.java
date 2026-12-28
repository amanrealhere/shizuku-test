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
import p545x9.AbstractC11925w7;

/* JADX INFO: renamed from: m20.v0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7129v0 extends AbstractC5999c {

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30376k = {new C7125t0(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: j */
    public final C6011n f30377j;

    public C7129v0() {
        super(409, 87, 0, 0);
        this.f30377j = new C6011n(this, null, null, 16);
        this.f26891b = new C7125t0(BigInteger.valueOf(1L));
        this.f26892c = new C7125t0(new BigInteger(1, AbstractC1559c.m3438c("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.f26894e = BigInteger.valueOf(2L);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7129v0();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        long[] jArr = new long[i11 * 14];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11925w7.m21312a(i12, ((C7125t0) abstractC6013p.f26912b).f30368f, jArr);
            AbstractC11925w7.m21312a(i12 + 7, ((C7125t0) abstractC6013p.f26913c).f30368f, jArr);
            i12 += 14;
        }
        return new C6313a(this, i11, jArr, 29);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 16);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 16);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7125t0(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 409;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30377j;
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
