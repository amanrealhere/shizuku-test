package q00;

import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;

/* JADX INFO: renamed from: q00.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C8485o extends AbstractC5233d0 {

    /* JADX INFO: renamed from: d */
    public final Object f35983d;

    /* JADX INFO: renamed from: e */
    public final int f35984e;

    /* JADX INFO: renamed from: f */
    public final int f35985f;

    public C8485o(InterfaceC5263v interfaceC5263v) {
        this.f35983d = interfaceC5263v;
        this.f35984e = interfaceC5263v.mo11228i();
        this.f35985f = ((InterfaceC5264w) interfaceC5263v).mo12732g();
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: d */
    public final C1388t0 mo12687d(int i11) {
        int i12 = i11 / 8;
        return new C1388t0(0, i12, m17602w(3, i12));
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: e */
    public final C1388t0 mo12688e(int i11) {
        int i12 = i11 / 8;
        return new C1388t0(0, i12, m17602w(1, i12));
    }

    @Override // h00.AbstractC5233d0
    /* JADX INFO: renamed from: f */
    public final C1344e1 mo12689f(int i11, int i12) {
        int i13 = i11 / 8;
        int i14 = i12 / 8;
        byte[] bArrM17602w = m17602w(1, i13);
        return new C1344e1(new C1388t0(0, i13, bArrM17602w), m17602w(2, i14), 0, i14);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [h00.v, java.lang.Object] */
    /* JADX INFO: renamed from: w */
    public final byte[] m17602w(int i11, int i12) {
        byte[] bArr;
        byte[] bArr2;
        int i13;
        C8485o c8485o = this;
        int i14 = c8485o.f35985f;
        byte[] bArr3 = new byte[i14];
        byte[] bArr4 = new byte[i12];
        int i15 = 0;
        for (int i16 = 0; i16 != i14; i16++) {
            bArr3[i16] = (byte) i11;
        }
        byte[] bArr5 = (byte[]) c8485o.f24414c;
        int i17 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int length = (((bArr5.length + i14) - 1) / i14) * i14;
            bArr = new byte[length];
            for (int i18 = 0; i18 != length; i18++) {
                byte[] bArr6 = (byte[]) c8485o.f24414c;
                bArr[i18] = bArr6[i18 % bArr6.length];
            }
        }
        byte[] bArr7 = (byte[]) c8485o.f24413b;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int length2 = (((bArr7.length + i14) - 1) / i14) * i14;
            bArr2 = new byte[length2];
            for (int i19 = 0; i19 != length2; i19++) {
                byte[] bArr8 = (byte[]) c8485o.f24413b;
                bArr2[i19] = bArr8[i19 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        byte[] bArr10 = new byte[i14];
        int i21 = c8485o.f35984e;
        int i22 = ((i12 + i21) - 1) / i21;
        byte[] bArr11 = new byte[i21];
        int i23 = 1;
        while (i23 <= i22) {
            ?? r14 = c8485o.f35983d;
            r14.mo11227e(i15, i14, bArr3);
            r14.mo11227e(i15, length3, bArr9);
            r14.mo11225c(i15, bArr11);
            int i24 = i17;
            for (int i25 = i24; i25 < c8485o.f24412a; i25++) {
                r14.mo11227e(i15, i21, bArr11);
                r14.mo11225c(i15, bArr11);
            }
            for (int i26 = i15; i26 != i14; i26++) {
                bArr10[i26] = bArr11[i26 % i21];
            }
            for (int i27 = i15; i27 != length3 / i14; i27++) {
                int i28 = i27 * i14;
                int i29 = (i28 + i14) - 1;
                int i31 = (bArr10[i14 - 1] & 255) + (bArr9[i29] & 255) + 1;
                bArr9[i29] = (byte) i31;
                int i32 = i31 >>> 8;
                for (int i33 = i14 - 2; i33 >= 0; i33--) {
                    int i34 = i28 + i33;
                    int i35 = (bArr10[i33] & 255) + (bArr9[i34] & 255) + i32;
                    bArr9[i34] = (byte) i35;
                    i32 = i35 >>> 8;
                }
            }
            if (i23 == i22) {
                int i36 = (i23 - 1) * i21;
                i13 = 0;
                System.arraycopy(bArr11, 0, bArr4, i36, i12 - i36);
            } else {
                i13 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i23 - 1) * i21, i21);
            }
            i23++;
            c8485o = this;
            i15 = i13;
            i17 = i24;
        }
        return bArr4;
    }
}
