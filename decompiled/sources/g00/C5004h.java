package g00;

import j20.AbstractC5996a0;
import j20.AbstractC6005h;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.C8737a1;
import p410qz.C8756h;
import p410qz.C8778o0;
import p410qz.C8783q;
import p410qz.C8805x0;

/* JADX INFO: renamed from: g00.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5004h extends AbstractC8774n implements InterfaceC5009m {

    /* JADX INFO: renamed from: a */
    public AbstractC6005h f23586a;

    /* JADX INFO: renamed from: b */
    public byte[] f23587b;

    /* JADX INFO: renamed from: c */
    public C8783q f23588c;

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:17:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        byte[] bArr;
        int iMo13735j;
        byte[] byteArray;
        byte[] bArr2;
        C8805x0 c8805x0;
        byte[] bArr3;
        byte[] bArr4;
        int iMo13735j2;
        byte[] byteArray2;
        byte[] bArr5;
        AbstractC6005h abstractC6005h = this.f23586a;
        C8756h c8756h = new C8756h(3);
        if (!this.f23588c.m18033x(InterfaceC5009m.f23643x)) {
            if (this.f23588c.m18033x(InterfaceC5009m.f23644y)) {
                AbstractC5996a0 abstractC5996a0 = abstractC6005h.f26891b;
                int iMo13735j3 = abstractC5996a0.mo13735j();
                byte[] byteArray3 = abstractC5996a0.mo13729L().toByteArray();
                if (iMo13735j3 < byteArray3.length) {
                    bArr = new byte[iMo13735j3];
                    System.arraycopy(byteArray3, byteArray3.length - iMo13735j3, bArr, 0, iMo13735j3);
                } else {
                    if (iMo13735j3 > byteArray3.length) {
                        bArr = new byte[iMo13735j3];
                        System.arraycopy(byteArray3, 0, bArr, iMo13735j3 - byteArray3.length, byteArray3.length);
                    }
                    c8756h.m17969a(new C8805x0(byteArray3));
                    AbstractC5996a0 abstractC5996a1 = abstractC6005h.f26892c;
                    iMo13735j = abstractC5996a1.mo13735j();
                    byteArray = abstractC5996a1.mo13729L().toByteArray();
                    if (iMo13735j < byteArray.length) {
                        bArr2 = new byte[iMo13735j];
                        System.arraycopy(byteArray, byteArray.length - iMo13735j, bArr2, 0, iMo13735j);
                    } else {
                        if (iMo13735j > byteArray.length) {
                            bArr2 = new byte[iMo13735j];
                            System.arraycopy(byteArray, 0, bArr2, iMo13735j - byteArray.length, byteArray.length);
                        }
                        c8805x0 = new C8805x0(byteArray);
                    }
                    byteArray = bArr2;
                    c8805x0 = new C8805x0(byteArray);
                }
                byteArray3 = bArr;
                c8756h.m17969a(new C8805x0(byteArray3));
                AbstractC5996a0 abstractC5996a2 = abstractC6005h.f26892c;
                iMo13735j = abstractC5996a2.mo13735j();
                byteArray = abstractC5996a2.mo13729L().toByteArray();
                if (iMo13735j < byteArray.length) {
                    bArr2 = new byte[iMo13735j];
                    System.arraycopy(byteArray, byteArray.length - iMo13735j, bArr2, 0, iMo13735j);
                } else {
                    if (iMo13735j > byteArray.length) {
                        bArr2 = new byte[iMo13735j];
                        System.arraycopy(byteArray, 0, bArr2, iMo13735j - byteArray.length, byteArray.length);
                    }
                    c8805x0 = new C8805x0(byteArray);
                }
                byteArray = bArr2;
                c8805x0 = new C8805x0(byteArray);
            }
            bArr3 = this.f23587b;
            if (bArr3 != null) {
                c8756h.m17969a(new C8778o0(bArr3, 0));
            }
            C8737a1 c8737a1 = new C8737a1(c8756h);
            c8737a1.f36616c = -1;
            return c8737a1;
        }
        AbstractC5996a0 abstractC5996a3 = abstractC6005h.f26891b;
        int iMo13735j4 = abstractC5996a3.mo13735j();
        byte[] byteArray4 = abstractC5996a3.mo13729L().toByteArray();
        if (iMo13735j4 < byteArray4.length) {
            bArr4 = new byte[iMo13735j4];
            System.arraycopy(byteArray4, byteArray4.length - iMo13735j4, bArr4, 0, iMo13735j4);
        } else {
            if (iMo13735j4 > byteArray4.length) {
                bArr4 = new byte[iMo13735j4];
                System.arraycopy(byteArray4, 0, bArr4, iMo13735j4 - byteArray4.length, byteArray4.length);
            }
            c8756h.m17969a(new C8805x0(byteArray4));
            AbstractC5996a0 abstractC5996a4 = abstractC6005h.f26892c;
            iMo13735j2 = abstractC5996a4.mo13735j();
            byteArray2 = abstractC5996a4.mo13729L().toByteArray();
            if (iMo13735j2 < byteArray2.length) {
                bArr5 = new byte[iMo13735j2];
                System.arraycopy(byteArray2, byteArray2.length - iMo13735j2, bArr5, 0, iMo13735j2);
            } else {
                if (iMo13735j2 > byteArray2.length) {
                    bArr5 = new byte[iMo13735j2];
                    System.arraycopy(byteArray2, 0, bArr5, iMo13735j2 - byteArray2.length, byteArray2.length);
                }
                c8805x0 = new C8805x0(byteArray2);
            }
            byteArray2 = bArr5;
            c8805x0 = new C8805x0(byteArray2);
        }
        byteArray4 = bArr4;
        c8756h.m17969a(new C8805x0(byteArray4));
        AbstractC5996a0 abstractC5996a5 = abstractC6005h.f26892c;
        iMo13735j2 = abstractC5996a5.mo13735j();
        byteArray2 = abstractC5996a5.mo13729L().toByteArray();
        if (iMo13735j2 < byteArray2.length) {
            bArr5 = new byte[iMo13735j2];
            System.arraycopy(byteArray2, byteArray2.length - iMo13735j2, bArr5, 0, iMo13735j2);
        } else {
            if (iMo13735j2 > byteArray2.length) {
                bArr5 = new byte[iMo13735j2];
                System.arraycopy(byteArray2, 0, bArr5, iMo13735j2 - byteArray2.length, byteArray2.length);
            }
            c8805x0 = new C8805x0(byteArray2);
        }
        byteArray2 = bArr5;
        c8805x0 = new C8805x0(byteArray2);
        c8756h.m17969a(c8805x0);
        bArr3 = this.f23587b;
        if (bArr3 != null) {
            c8756h.m17969a(new C8778o0(bArr3, 0));
        }
        C8737a1 c8737a2 = new C8737a1(c8756h);
        c8737a2.f36616c = -1;
        return c8737a2;
    }
}
