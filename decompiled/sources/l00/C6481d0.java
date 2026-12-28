package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.d0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6481d0 extends AbstractC6502o {
    public C6481d0() {
        this(EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA-384";
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14458n();
        AbstractC1064d.m2629Q(this.f28494f, i11, bArr);
        AbstractC1064d.m2629Q(this.f28495s, i11 + 8, bArr);
        AbstractC1064d.m2629Q(this.f28481H, i11 + 16, bArr);
        AbstractC1064d.m2629Q(this.f28482L, i11 + 24, bArr);
        AbstractC1064d.m2629Q(this.f28483M, i11 + 32, bArr);
        AbstractC1064d.m2629Q(this.f28484Q, i11 + 40, bArr);
        reset();
        return 48;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6481d0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14457m((C6481d0) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 48;
    }

    @Override // l00.AbstractC6502o, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28494f = -3766243637369397544L;
        this.f28495s = 7105036623409894663L;
        this.f28481H = -7973340178411365097L;
        this.f28482L = 1526699215303891257L;
        this.f28483M = 7436329637833083697L;
        this.f28484Q = -8163818279084223215L;
        this.f28486X = -2662702644619276377L;
        this.f28487Y = 5167115440072839076L;
    }

    public C6481d0(EnumC5244j enumC5244j) {
        super(enumC5244j);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6481d0(C6481d0 c6481d0) {
        super(c6481d0);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
