package l00;

import b50.InterfaceC1065e;
import h00.EnumC5244j;
import h00.InterfaceC5247k0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l00.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6483e0 extends C6500n implements InterfaceC5247k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6483e0(int i11) {
        super(i11, EnumC5244j.ANY);
        m14413q(i11);
    }

    /* JADX INFO: renamed from: q */
    public static void m14413q(int i11) {
        if (i11 != 224 && i11 != 256 && i11 != 384 && i11 != 512) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "'bitLength' ", " not supported for SHA-3"));
        }
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA3-" + this.f28476f;
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14449l(2, 2);
        return super.mo11225c(i11, bArr);
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6483e0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14450m((C6483e0) interfaceC1065e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6483e0(int i11, EnumC5244j enumC5244j) {
        super(i11, enumC5244j);
        m14413q(i11);
    }
}
