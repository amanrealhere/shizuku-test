package l00;

import b50.InterfaceC1065e;
import bd.C1106b;
import h00.EnumC5244j;
import h00.InterfaceC5242i;
import h00.InterfaceC5247k0;
import h00.InterfaceC5257p0;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l00.h0 */
/* JADX INFO: loaded from: classes2.dex */
public class C6489h0 extends C6500n implements InterfaceC5257p0, InterfaceC5247k0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6489h0(int i11) {
        super(i11, EnumC5244j.ANY);
        m14425q(i11);
    }

    /* JADX INFO: renamed from: q */
    public static void m14425q(int i11) {
        if (i11 != 128 && i11 != 256) {
            throw new IllegalArgumentException(AbstractC8471a.m17546g(i11, "'bitStrength' ", " not supported for SHAKE"));
        }
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public String mo11224b() {
        return "SHAKE" + this.f28476f;
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        return mo12729h(i11, this.f28476f / 4, bArr);
    }

    public InterfaceC1065e copy() {
        return new C6489h0(this);
    }

    /* JADX INFO: renamed from: f */
    public void mo2666f(InterfaceC1065e interfaceC1065e) {
        m14450m((C6489h0) interfaceC1065e);
    }

    @Override // h00.InterfaceC5257p0
    /* JADX INFO: renamed from: h */
    public final int mo12729h(int i11, int i12, byte[] bArr) {
        int iMo14405r = mo14405r(i11, i12, bArr);
        reset();
        return iMo14405r;
    }

    @Override // l00.C6500n, h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28476f / 4;
    }

    @Override // l00.C6500n
    /* JADX INFO: renamed from: n */
    public final InterfaceC5242i mo14426n() {
        return new C1106b(mo11224b(), 1);
    }

    /* JADX INFO: renamed from: r */
    public int mo14405r(int i11, int i12, byte[] bArr) {
        if (!this.f28477s) {
            m14449l(15, 4);
        }
        m14452p(((long) i12) * 8, i11, bArr);
        return i12;
    }
}
