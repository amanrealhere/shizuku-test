package l00;

import b50.InterfaceC1065e;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C6488h extends AbstractC6486g {

    /* JADX INFO: renamed from: Z */
    public static final byte[] f28422Z = {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};

    public C6488h() {
        super(f28422Z, EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "GOST3411-2012-256";
    }

    @Override // l00.AbstractC6486g, h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        byte[] bArr2 = new byte[64];
        super.mo11225c(0, bArr2);
        System.arraycopy(bArr2, 32, bArr, i11, 32);
        return 32;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6488h(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 32;
    }

    public C6488h(C6488h c6488h) {
        super(f28422Z, c6488h.f28405M);
        mo2666f(c6488h);
    }
}
