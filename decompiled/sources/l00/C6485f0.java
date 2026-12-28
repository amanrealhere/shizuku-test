package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6485f0 extends AbstractC6502o {
    public C6485f0() {
        this(EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA-512";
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
        AbstractC1064d.m2629Q(this.f28486X, i11 + 48, bArr);
        AbstractC1064d.m2629Q(this.f28487Y, i11 + 56, bArr);
        reset();
        return 64;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6485f0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14457m((C6485f0) interfaceC1065e);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 64;
    }

    @Override // l00.AbstractC6502o, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28494f = 7640891576956012808L;
        this.f28495s = -4942790177534073029L;
        this.f28481H = 4354685564936845355L;
        this.f28482L = -6534734903238641935L;
        this.f28483M = 5840696475078001361L;
        this.f28484Q = -7276294671716946913L;
        this.f28486X = 2270897969802886507L;
        this.f28487Y = 6620516959819538809L;
    }

    public C6485f0(EnumC5244j enumC5244j) {
        super(enumC5244j);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        reset();
    }

    public C6485f0(C6485f0 c6485f0) {
        super(c6485f0);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
