package l00;

import b50.InterfaceC1065e;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6490i extends AbstractC6486g {

    /* JADX INFO: renamed from: Z */
    public static final byte[] f28423Z = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    public C6490i() {
        super(f28423Z, EnumC5244j.ANY);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "GOST3411-2012-512";
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6490i(this);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return 64;
    }

    public C6490i(C6490i c6490i) {
        super(f28423Z, c6490i.f28405M);
        mo2666f(c6490i);
    }
}
