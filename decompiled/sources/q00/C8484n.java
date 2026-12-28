package q00;

import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;
import h00.InterfaceC5263v;
import j10.AbstractC5985a;
import l00.C6507r;

/* JADX INFO: renamed from: q00.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C8484n extends AbstractC5233d0 {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f35981d = 0;

    /* JADX INFO: renamed from: e */
    public final Object f35982e;

    public C8484n() {
        int i11 = AbstractC5985a.f26833a;
        this.f35982e = new C6507r();
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: d */
    public final C1388t0 mo12687d(int i11) {
        switch (this.f35981d) {
            case 0:
                break;
        }
        return mo12688e(i11);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [h00.v, java.lang.Object] */
    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: e */
    public final C1388t0 mo12688e(int i11) {
        switch (this.f35981d) {
            case 0:
                int i12 = i11 / 8;
                return new C1388t0(0, i12, m17601x(i12));
            default:
                int i13 = i11 / 8;
                if (i13 <= this.f35982e.mo11228i()) {
                    return new C1388t0(0, i13, m17600w());
                }
                throw new IllegalArgumentException(AbstractC8471a.m17546g(i13, "Can't generate a derived key ", " bytes long."));
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [h00.v, java.lang.Object] */
    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: f */
    public final C1344e1 mo12689f(int i11, int i12) {
        switch (this.f35981d) {
            case 0:
                int i13 = i11 / 8;
                int i14 = i12 / 8;
                byte[] bArrM17601x = m17601x(i13 + i14);
                return new C1344e1(new C1388t0(0, i13, bArrM17601x), bArrM17601x, i13, i14);
            default:
                int i15 = i11 / 8;
                int i16 = i12 / 8;
                int i17 = i15 + i16;
                if (i17 > this.f35982e.mo11228i()) {
                    throw new IllegalArgumentException(AbstractC8471a.m17546g(i17, "Can't generate a derived key ", " bytes long."));
                }
                byte[] bArrM17600w = m17600w();
                return new C1344e1(new C1388t0(0, i15, bArrM17600w), bArrM17600w, i15, i16);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [h00.v, java.lang.Object] */
    /* JADX INFO: renamed from: w */
    public byte[] m17600w() {
        ?? r1 = this.f35982e;
        int iMo11228i = r1.mo11228i();
        byte[] bArr = new byte[iMo11228i];
        byte[] bArr2 = (byte[]) this.f24413b;
        r1.mo11227e(0, bArr2.length, bArr2);
        byte[] bArr3 = (byte[]) this.f24414c;
        r1.mo11227e(0, bArr3.length, bArr3);
        r1.mo11225c(0, bArr);
        for (int i11 = 1; i11 < this.f24412a; i11++) {
            r1.mo11227e(0, iMo11228i, bArr);
            r1.mo11225c(0, bArr);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public byte[] m17601x(int i11) {
        C6507r c6507r = (C6507r) this.f35982e;
        c6507r.getClass();
        byte[] bArr = new byte[16];
        byte[] bArr2 = new byte[i11];
        int i12 = 0;
        while (true) {
            byte[] bArr3 = (byte[]) this.f24413b;
            c6507r.mo11227e(0, bArr3.length, bArr3);
            byte[] bArr4 = (byte[]) this.f24414c;
            c6507r.mo11227e(0, bArr4.length, bArr4);
            c6507r.mo11225c(0, bArr);
            int i13 = i11 > 16 ? 16 : i11;
            System.arraycopy(bArr, 0, bArr2, i12, i13);
            i12 += i13;
            i11 -= i13;
            if (i11 == 0) {
                return bArr2;
            }
            c6507r.reset();
            c6507r.mo11227e(0, 16, bArr);
        }
    }

    public C8484n(InterfaceC5263v interfaceC5263v) {
        this.f35982e = interfaceC5263v;
    }
}
