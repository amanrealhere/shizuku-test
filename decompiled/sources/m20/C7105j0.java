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
import p545x9.AbstractC11889t7;

/* JADX INFO: renamed from: m20.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7105j0 extends AbstractC5999c {

    /* JADX INFO: renamed from: k */
    public static final AbstractC5996a0[] f30325k = {new C7103i0(InterfaceC5995a.f26860y0)};

    /* JADX INFO: renamed from: j */
    public final C6011n f30326j;

    public C7105j0() {
        super(193, 15, 0, 0);
        this.f30326j = new C6011n(this, null, null, 8);
        this.f26891b = new C7103i0(new BigInteger(1, AbstractC1559c.m3438c("0017858FEB7A98975169E171F77B4087DE098AC8A911DF7B01")));
        this.f26892c = new C7103i0(new BigInteger(1, AbstractC1559c.m3438c("00FDFB49BFE6C3A89FACADAA7A1E5BBC7CC1C2E5D831478814")));
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("01000000000000000000000000C7F34A778F443ACC920EBA49"));
        this.f26894e = BigInteger.valueOf(2L);
        this.f26895f = 6;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C7105j0();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        long[] jArr = new long[i11 * 8];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11889t7.m21268f(i12, ((C7103i0) abstractC6013p.f26912b).f30322f, jArr);
            AbstractC11889t7.m21268f(i12 + 4, ((C7103i0) abstractC6013p.f26913c).f30322f, jArr);
            i12 += 8;
        }
        return new C6313a(this, i11, jArr, 21);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, 8);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6011n(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 8);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C7103i0(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return 193;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f30326j;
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
