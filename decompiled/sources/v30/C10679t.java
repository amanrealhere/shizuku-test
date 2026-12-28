package v30;

import b50.AbstractC1064d;
import c10.C1388t0;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import h00.InterfaceC5227a0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.io.Serializable;
import q00.AbstractC8471a;
import y00.C12204c;

/* JADX INFO: renamed from: v30.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C10679t implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: H */
    public final Object f42644H;

    /* JADX INFO: renamed from: L */
    public Serializable f42645L;

    /* JADX INFO: renamed from: a */
    public byte[] f42646a;

    /* JADX INFO: renamed from: b */
    public byte[] f42647b;

    /* JADX INFO: renamed from: c */
    public byte[] f42648c;

    /* JADX INFO: renamed from: d */
    public byte[] f42649d;

    /* JADX INFO: renamed from: e */
    public int f42650e;

    /* JADX INFO: renamed from: f */
    public int f42651f;

    /* JADX INFO: renamed from: s */
    public byte[] f42652s;

    public C10679t(InterfaceC5232d interfaceC5232d) {
        int iMo11673p = interfaceC5232d.mo11673p() * 8;
        if (iMo11673p % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        if (iMo11673p > interfaceC5232d.mo11673p() * 8) {
            throw new IllegalArgumentException("MAC size must be less or equal to " + (interfaceC5232d.mo11673p() * 8));
        }
        this.f42644H = new C12204c(interfaceC5232d);
        this.f42651f = iMo11673p / 8;
        int iMo11673p2 = interfaceC5232d.mo11673p() * 8;
        int i11 = 135;
        switch (iMo11673p2) {
            case 64:
            case 320:
                i11 = 27;
                break;
            case 128:
            case 192:
                break;
            case MOCRLang.GURMUKHI /* 160 */:
                i11 = 45;
                break;
            case 224:
                i11 = 777;
                break;
            case 256:
                i11 = 1061;
                break;
            case 384:
                i11 = 4109;
                break;
            case 448:
                i11 = 2129;
                break;
            case 512:
                i11 = 293;
                break;
            case 768:
                i11 = 655377;
                break;
            case SpenSettingSelectionInfo.FIND_TYPE_FORMULA /* 1024 */:
                i11 = 524355;
                break;
            case SpenSettingSelectionInfo.FIND_TYPE_TABLE /* 2048 */:
                i11 = 548865;
                break;
            default:
                throw new IllegalArgumentException(AbstractC8471a.m17545f(iMo11673p2, "Unknown block size for CMAC: "));
        }
        this.f42646a = AbstractC1064d.m2617E(i11);
        this.f42648c = new byte[interfaceC5232d.mo11673p()];
        this.f42649d = new byte[interfaceC5232d.mo11673p()];
        this.f42647b = new byte[interfaceC5232d.mo11673p()];
        this.f42650e = 0;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [byte[], java.io.Serializable] */
    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        C12204c c12204c = (C12204c) this.f42644H;
        if (interfaceC5238g != null && !(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("CMac mode only permits key to be set.");
        }
        c12204c.mo11668a(true, interfaceC5238g);
        byte[] bArr = this.f42647b;
        byte[] bArr2 = new byte[bArr.length];
        c12204c.mo11674q(bArr, bArr2, 0, 0);
        byte[] bArrM20018f = m20018f(bArr2);
        this.f42652s = bArrM20018f;
        this.f42645L = m20018f(bArrM20018f);
        reset();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return ((C12204c) this.f42644H).mo11669b();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        byte[] bArr2;
        int i12 = this.f42651f;
        byte[] bArr3 = this.f42648c;
        byte[] bArr4 = this.f42649d;
        C12204c c12204c = (C12204c) this.f42644H;
        int iMo11673p = c12204c.f46191e.mo11673p();
        int i13 = this.f42650e;
        if (i13 == iMo11673p) {
            bArr2 = this.f42652s;
        } else {
            int length = bArr4.length;
            bArr4[i13] = -128;
            while (true) {
                i13++;
                if (i13 >= bArr4.length) {
                    break;
                }
                bArr4[i13] = 0;
            }
            bArr2 = (byte[]) this.f42645L;
        }
        for (int i14 = 0; i14 < bArr3.length; i14++) {
            bArr4[i14] = (byte) (bArr4[i14] ^ bArr2[i14]);
        }
        c12204c.mo11674q(bArr4, bArr3, 0, 0);
        System.arraycopy(bArr3, 0, bArr, 0, i12);
        reset();
        return i12;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        int i11 = this.f42650e;
        byte[] bArr = this.f42649d;
        if (i11 == bArr.length) {
            ((C12204c) this.f42644H).mo11674q(bArr, this.f42648c, 0, 0);
            this.f42650e = 0;
        }
        int i12 = this.f42650e;
        this.f42650e = i12 + 1;
        bArr[i12] = b9;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = this.f42648c;
        byte[] bArr3 = this.f42649d;
        C12204c c12204c = (C12204c) this.f42644H;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo11673p = c12204c.f46191e.mo11673p();
        int i13 = this.f42650e;
        int i14 = iMo11673p - i13;
        if (i12 > i14) {
            System.arraycopy(bArr, i11, bArr3, i13, i14);
            c12204c.mo11674q(bArr3, bArr2, 0, 0);
            this.f42650e = 0;
            i12 -= i14;
            i11 += i14;
            while (i12 > iMo11673p) {
                c12204c.mo11674q(bArr, bArr2, i11, 0);
                i12 -= iMo11673p;
                i11 += iMo11673p;
            }
        }
        System.arraycopy(bArr, i11, bArr3, this.f42650e, i12);
        this.f42650e += i12;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m20018f(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        int length = bArr.length;
        int i11 = 0;
        while (true) {
            length--;
            if (length < 0) {
                int i12 = (-i11) & ScoverState.TYPE_NFC_SMART_COVER;
                int length2 = bArr.length - 3;
                byte b9 = bArr2[length2];
                byte[] bArr3 = this.f42646a;
                bArr2[length2] = (byte) (b9 ^ (bArr3[1] & i12));
                int length3 = bArr.length - 2;
                bArr2[length3] = (byte) ((bArr3[2] & i12) ^ bArr2[length3]);
                int length4 = bArr.length - 1;
                bArr2[length4] = (byte) ((bArr3[3] & i12) ^ bArr2[length4]);
                return bArr2;
            }
            int i13 = bArr[length] & 255;
            bArr2[length] = (byte) (i11 | (i13 << 1));
            i11 = (i13 >>> 7) & 1;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return this.f42651f;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f42649d;
            if (i11 >= bArr.length) {
                this.f42650e = 0;
                ((C12204c) this.f42644H).reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    public C10679t(C10678s c10678s) {
        this.f42650e = 0;
        this.f42651f = -1;
        this.f42646a = null;
        this.f42647b = null;
        this.f42648c = null;
        this.f42649d = null;
        this.f42645L = null;
        this.f42652s = null;
        this.f42644H = c10678s;
    }
}
