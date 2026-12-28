package o00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import c10.C1350g1;
import c10.C1353h1;
import c10.C1388t0;
import h00.InterfaceC5238g;
import y00.C12213l;

/* JADX INFO: renamed from: o00.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7734j extends C7723d0 {
    @Override // o00.C7723d0, h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        C1388t0 c1388t0;
        byte[] bArr;
        if (interfaceC5238g instanceof C1347f1) {
            interfaceC5238g = ((C1347f1) interfaceC5238g).f5522b;
        }
        C1353h1 c1353h1 = (C1353h1) interfaceC5238g;
        InterfaceC5238g interfaceC5238g2 = c1353h1.f5530b;
        byte[] bArr2 = c1353h1.f5529a;
        if (interfaceC5238g2 instanceof C1350g1) {
            C1350g1 c1350g1 = (C1350g1) interfaceC5238g2;
            c1388t0 = (C1388t0) c1350g1.f5525a;
            bArr = c1350g1.f5526b;
        } else {
            c1388t0 = (C1388t0) interfaceC5238g2;
            bArr = null;
        }
        byte[] bArr3 = c1388t0.f5653a;
        for (int i11 = 0; i11 != 8; i11++) {
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 != 8; i14++) {
                int iM2621I = AbstractC1064d.m2621I(i14 * 4, bArr3);
                if (((1 << i14) & bArr2[i11]) != 0) {
                    i12 += iM2621I;
                } else {
                    i13 += iM2621I;
                }
            }
            byte[] bArr4 = new byte[8];
            AbstractC1064d.m2618F(i12, 0, bArr4);
            AbstractC1064d.m2618F(i13, 4, bArr4);
            C12213l c12213l = new C12213l(new C7746p());
            c12213l.mo11668a(true, new C1344e1(new C1350g1(new C1388t0(bArr3), bArr), bArr4, 0, 8));
            c12213l.mo11674q(bArr3, bArr3, 0, 0);
            c12213l.mo11674q(bArr3, bArr3, 8, 8);
            c12213l.mo11674q(bArr3, bArr3, 16, 16);
            c12213l.mo11674q(bArr3, bArr3, 24, 24);
        }
        C1388t0 c1388t1 = new C1388t0(bArr3);
        if (bArr != null) {
            super.mo11668a(z9, new C1353h1(new C1350g1(c1388t1, bArr), bArr2));
        } else {
            super.mo11668a(z9, new C1353h1(c1388t1, bArr2));
        }
    }
}
