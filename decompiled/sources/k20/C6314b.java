package k20;

import b50.AbstractC1064d;
import c50.AbstractC1559c;
import com.google.protobuf.EnumC1814f0;
import j20.AbstractC5996a0;
import j20.AbstractC6001d;
import j20.AbstractC6005h;
import j20.AbstractC6013p;
import j20.C6012o;
import j20.InterfaceC5995a;
import java.math.BigInteger;
import java.security.SecureRandom;
import p545x9.AbstractC11889t7;
import p545x9.AbstractC11949y7;

/* JADX INFO: renamed from: k20.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6314b extends AbstractC6001d {

    /* JADX INFO: renamed from: j */
    public static final BigInteger f27925j = C6316d.f27933s;

    /* JADX INFO: renamed from: k */
    public static final BigInteger f27926k;

    /* JADX INFO: renamed from: l */
    public static final BigInteger f27927l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC5996a0[] f27928m;

    /* JADX INFO: renamed from: i */
    public final C6012o f27929i;

    static {
        BigInteger bigInteger = new BigInteger(1, AbstractC1559c.m3438c("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144"));
        f27926k = bigInteger;
        f27927l = new BigInteger(1, AbstractC1559c.m3438c("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864"));
        f27928m = new AbstractC5996a0[]{new C6316d(InterfaceC5995a.f26860y0), new C6316d(bigInteger)};
    }

    public C6314b() {
        super(f27925j);
        AbstractC5996a0 abstractC5996a0 = null;
        this.f27929i = new C6012o(this, abstractC5996a0, abstractC5996a0, 1);
        this.f26891b = new C6316d(f27926k);
        this.f26892c = new C6316d(f27927l);
        this.f26893d = new BigInteger(1, AbstractC1559c.m3438c("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.f26894e = BigInteger.valueOf(8L);
        this.f26895f = 4;
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: a */
    public final AbstractC6005h mo13755a() {
        return new C6314b();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: b */
    public final AbstractC5996a0 mo13756b(AbstractC6013p[] abstractC6013pArr, int i11) {
        int[] iArr = new int[i11 * 16];
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            AbstractC6013p abstractC6013p = abstractC6013pArr[i13];
            AbstractC11889t7.m21267e(i12, ((C6316d) abstractC6013p.f26912b).f27934f, iArr);
            AbstractC11889t7.m21267e(i12 + 8, ((C6316d) abstractC6013p.f26913c).f27934f, iArr);
            i12 += 16;
        }
        return new C6313a(this, i11, iArr, 0);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: e */
    public final AbstractC6013p mo13758e(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, 1);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: f */
    public final AbstractC6013p mo13759f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0[] abstractC5996a0Arr) {
        return new C6012o(this, abstractC5996a0, abstractC5996a1, abstractC5996a0Arr, 1);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: j */
    public final AbstractC5996a0 mo13760j(BigInteger bigInteger) {
        return new C6316d(bigInteger);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: l */
    public final int mo13761l() {
        return f27925j.bitLength();
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: m */
    public final AbstractC6013p mo13762m() {
        return this.f27929i;
    }

    @Override // j20.AbstractC6001d, j20.AbstractC6005h
    /* JADX INFO: renamed from: r */
    public final AbstractC5996a0 mo13750r(SecureRandom secureRandom) {
        int[] iArr = new int[8];
        do {
            byte[] bArr = new byte[32];
            do {
                secureRandom.nextBytes(bArr);
                AbstractC1064d.m2623K(bArr, 0, iArr, 0, 8);
                iArr[7] = iArr[7] & EnumC1814f0.EDITION_MAX_VALUE;
            } while (AbstractC11949y7.m21357v(8, iArr, AbstractC6315c.f27930a) == 0);
        } while (AbstractC11949y7.m21346k(8, iArr) != 0);
        return new C6316d(iArr);
    }

    @Override // j20.AbstractC6005h
    /* JADX INFO: renamed from: s */
    public final boolean mo13763s(int i11) {
        return i11 == 4;
    }

    @Override // j20.AbstractC6001d
    /* JADX INFO: renamed from: u */
    public final BigInteger mo13753u() {
        return f27925j;
    }
}
