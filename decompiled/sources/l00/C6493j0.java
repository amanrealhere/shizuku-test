package l00;

import b50.InterfaceC1065e;
import g10.C5031p;
import h00.AbstractC5254o;
import h00.EnumC5244j;
import h00.InterfaceC5264w;

/* JADX INFO: renamed from: l00.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6493j0 implements InterfaceC5264w, InterfaceC1065e {

    /* JADX INFO: renamed from: a */
    public final EnumC5244j f28433a;

    /* JADX INFO: renamed from: b */
    public final C6495k0 f28434b;

    public C6493j0(int i11, int i12) {
        EnumC5244j enumC5244j = EnumC5244j.ANY;
        C6495k0 c6495k0 = new C6495k0(i11, i12);
        this.f28434b = c6495k0;
        this.f28433a = enumC5244j;
        c6495k0.m14434c(null);
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        StringBuilder sb2 = new StringBuilder("Skein-");
        C6495k0 c6495k0 = this.f28434b;
        sb2.append(c6495k0.f28441a.f32353a * 8);
        sb2.append("-");
        sb2.append(c6495k0.f28442b * 8);
        return sb2.toString();
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        return this.f28434b.m14433b(i11, bArr);
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6493j0(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: d */
    public final void mo11226d(byte b9) {
        C6495k0 c6495k0 = this.f28434b;
        byte[] bArr = c6495k0.f28440L;
        bArr[0] = b9;
        C5031p c5031p = c6495k0.f28439H;
        if (c5031p == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
        c5031p.m12494O(bArr, 0, 1, c6495k0.f28443c);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: e */
    public final void mo11227e(int i11, int i12, byte[] bArr) {
        C6495k0 c6495k0 = this.f28434b;
        C5031p c5031p = c6495k0.f28439H;
        if (c5031p == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
        c5031p.m12494O(bArr, i11, i12, c6495k0.f28443c);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        this.f28434b.mo2666f(((C6493j0) interfaceC1065e).f28434b);
    }

    @Override // h00.InterfaceC5264w
    /* JADX INFO: renamed from: g */
    public final int mo12732g() {
        return this.f28434b.f28441a.f32353a;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28434b.f28442b;
    }

    @Override // h00.InterfaceC5263v
    public final void reset() {
        C6495k0 c6495k0 = this.f28434b;
        long[] jArr = c6495k0.f28444d;
        long[] jArr2 = c6495k0.f28443c;
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        c6495k0.m14436h(48);
    }

    public C6493j0(C6493j0 c6493j0) {
        this.f28434b = new C6495k0(c6493j0.f28434b);
        this.f28433a = c6493j0.f28433a;
        int i11 = c6493j0.f28434b.f28442b;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
    }
}
