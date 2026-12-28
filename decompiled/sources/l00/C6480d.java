package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6480d extends C6489h0 {

    /* JADX INFO: renamed from: Q */
    public static final byte[] f28354Q = new byte[100];

    /* JADX INFO: renamed from: M */
    public byte[] f28355M;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6480d(int i11, byte[] bArr, byte[] bArr2) {
        EnumC5244j enumC5244j = EnumC5244j.ANY;
        C6489h0.m14425q(i11);
        super(i11, enumC5244j);
        if ((bArr == null || bArr.length == 0) && (bArr2 == null || bArr2.length == 0)) {
            this.f28355M = null;
        } else {
            this.f28355M = AbstractC1064d.m2653n(AbstractC6503o0.m14461b(this.f28474d / 8), (bArr == null || bArr.length == 0) ? AbstractC6503o0.m14461b(0L) : AbstractC1064d.m2652m(AbstractC6503o0.m14461b(((long) bArr.length) * 8), bArr), (bArr2 == null || bArr2.length == 0) ? AbstractC6503o0.m14461b(0L) : AbstractC1064d.m2652m(AbstractC6503o0.m14461b(((long) bArr2.length) * 8), bArr2));
            m14406s();
        }
    }

    @Override // l00.C6489h0, l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "CSHAKE" + this.f28476f;
    }

    @Override // l00.C6489h0, b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6480d(this);
    }

    @Override // l00.C6489h0, b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6480d c6480d = (C6480d) interfaceC1065e;
        m14450m(c6480d);
        this.f28355M = AbstractC1064d.m2647h(c6480d.f28355M);
    }

    @Override // l00.C6489h0
    /* JADX INFO: renamed from: r */
    public final int mo14405r(int i11, int i12, byte[] bArr) {
        if (this.f28355M == null) {
            super.mo14405r(i11, i12, bArr);
            return i12;
        }
        if (!this.f28477s) {
            m14449l(0, 2);
        }
        m14452p(((long) i12) * 8, i11, bArr);
        return i12;
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        if (this.f28355M != null) {
            m14406s();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m14406s() {
        int i11 = this.f28474d / 8;
        byte[] bArr = this.f28355M;
        m14448k(0, bArr.length, bArr);
        int length = this.f28355M.length % i11;
        if (length == 0) {
            return;
        }
        int i12 = i11 - length;
        while (true) {
            byte[] bArr2 = f28354Q;
            if (i12 <= 100) {
                m14448k(0, i12, bArr2);
                return;
            } else {
                m14448k(0, 100, bArr2);
                i12 -= 100;
            }
        }
    }

    public C6480d(C6480d c6480d) {
        super(c6480d);
        this.f28355M = AbstractC1064d.m2647h(c6480d.f28355M);
    }
}
