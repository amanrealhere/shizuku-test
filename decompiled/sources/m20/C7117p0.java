package m20;

import c50.AbstractC1559c;
import j20.AbstractC5996a0;
import j20.AbstractC5999c;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6011n;
import j20.C6014q;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import k20.C6313a;
import p545x9.AbstractC11889t7;

/* JADX INFO: renamed from: m20.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7117p0 extends AbstractC5999c {

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30351k = {new C7115o0(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: j */
    public final C6011n f30352j;

    public C7117p0() {
        super(239, 158, 0, 0);
        this.f30352j = new C6011n(this, null, null, 12);
        this.f26891b = new C7115o0(BigInteger.valueOf(0L));
        this.f26892c = new C7115o0(BigInteger.valueOf(1L));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("2000000000000000000000000000005A79FEC67CB6E91F1C1DA800E478A5"));
        this.f26894e = BigInteger.valueOf(4L);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7117p0();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        long[] jArr = new long[i11 * 8];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11889t7.m21268f(i12, ((C7115o0) abstractC6013p.f26912b).f30348f, jArr);
            AbstractC11889t7.m21268f(i12 + 4, ((C7115o0) abstractC6013p.f26913c).f30348f, jArr);
            i12 += 8;
        }
        return new C6313a(this, i11, jArr, 25);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: c */
    public final AbstractC5996a0 mo13757c() {
        return new C6014q(2);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 12);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 12);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7115o0(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 239;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30352j;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 6;
    }

    @Override // j20.AbstractC5999c
    /* JADX INFO: renamed from: u */
    public final boolean mo13751u() {
        return true;
    }
}
