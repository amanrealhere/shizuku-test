package o00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1347f1;
import com.samsung.android.sdk.cover.ScoverState;
import h00.AbstractC5254o;
import h00.C5265x;
import h00.InterfaceC5238g;
import h00.InterfaceC5255o0;
import java.security.SecureRandom;
import l00.C6515z;
import y00.C12204c;

/* JADX INFO: renamed from: o00.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C7757v implements InterfaceC5255o0 {

    /* JADX INFO: renamed from: L */
    public static final byte[] f32480L = {74, -35, -94, 44, 121, -24, 33, 5};

    /* JADX INFO: renamed from: H */
    public byte[] f32481H;

    /* JADX INFO: renamed from: a */
    public C12204c f32482a;

    /* JADX INFO: renamed from: b */
    public InterfaceC5238g f32483b;

    /* JADX INFO: renamed from: c */
    public C1344e1 f32484c;

    /* JADX INFO: renamed from: d */
    public byte[] f32485d;

    /* JADX INFO: renamed from: e */
    public boolean f32486e;

    /* JADX INFO: renamed from: f */
    public SecureRandom f32487f;

    /* JADX INFO: renamed from: s */
    public C6515z f32488s;

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: a */
    public final void mo12725a(boolean z9, InterfaceC5238g interfaceC5238g) {
        this.f32486e = z9;
        this.f32482a = new C12204c(new C7756u(0, false));
        if (interfaceC5238g instanceof C1347f1) {
            C1347f1 c1347f1 = (C1347f1) interfaceC5238g;
            this.f32487f = c1347f1.f5521a;
            interfaceC5238g = c1347f1.f5522b;
        } else {
            this.f32487f = AbstractC5254o.m12722b();
        }
        if (!(interfaceC5238g instanceof C1344e1)) {
            this.f32483b = interfaceC5238g;
            if (this.f32486e) {
                byte[] bArr = new byte[8];
                this.f32485d = bArr;
                this.f32487f.nextBytes(bArr);
                this.f32484c = new C1344e1(this.f32483b, this.f32485d);
                return;
            }
            return;
        }
        C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
        this.f32484c = c1344e1;
        byte[] bArr2 = c1344e1.f5515a;
        this.f32485d = bArr2;
        this.f32483b = c1344e1.f5516b;
        if (!this.f32486e) {
            throw new IllegalArgumentException("You should not supply an IV for unwrapping");
        }
        if (bArr2 == null || bArr2.length != 8) {
            throw new IllegalArgumentException("IV is not 8 octets");
        }
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: b */
    public final String mo12726b() {
        return "RC2";
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: c */
    public final byte[] mo12727c(int i11, byte[] bArr) {
        if (!this.f32486e) {
            throw new IllegalStateException("Not initialized for wrapping");
        }
        int i12 = i11 + 1;
        int i13 = i12 % 8;
        int i14 = i13 != 0 ? (8 - i13) + i12 : i12;
        byte[] bArr2 = new byte[i14];
        bArr2[0] = (byte) i11;
        System.arraycopy(bArr, 0, bArr2, 1, i11);
        int i15 = (i14 - i11) - 1;
        byte[] bArr3 = new byte[i15];
        if (i15 > 0) {
            this.f32487f.nextBytes(bArr3);
            System.arraycopy(bArr3, 0, bArr2, i12, i15);
        }
        byte[] bArr4 = new byte[8];
        C6515z c6515z = this.f32488s;
        c6515z.mo11227e(0, i14, bArr2);
        byte[] bArr5 = this.f32481H;
        c6515z.mo11225c(0, bArr5);
        System.arraycopy(bArr5, 0, bArr4, 0, 8);
        int i16 = i14 + 8;
        byte[] bArr6 = new byte[i16];
        System.arraycopy(bArr2, 0, bArr6, 0, i14);
        System.arraycopy(bArr4, 0, bArr6, i14, 8);
        byte[] bArr7 = new byte[i16];
        System.arraycopy(bArr6, 0, bArr7, 0, i16);
        int iMo11673p = i16 / this.f32482a.f46191e.mo11673p();
        if (i16 % this.f32482a.f46191e.mo11673p() != 0) {
            throw new IllegalStateException("Not multiple of block length");
        }
        this.f32482a.mo11668a(true, this.f32484c);
        for (int i17 = 0; i17 < iMo11673p; i17++) {
            int iMo11673p2 = this.f32482a.f46191e.mo11673p() * i17;
            this.f32482a.mo11674q(bArr7, bArr7, iMo11673p2, iMo11673p2);
        }
        byte[] bArr8 = this.f32485d;
        int length = bArr8.length + i16;
        byte[] bArr9 = new byte[length];
        System.arraycopy(bArr8, 0, bArr9, 0, bArr8.length);
        System.arraycopy(bArr7, 0, bArr9, this.f32485d.length, i16);
        byte[] bArr10 = new byte[length];
        int i18 = 0;
        while (i18 < length) {
            int i19 = i18 + 1;
            bArr10[i18] = bArr9[length - i19];
            i18 = i19;
        }
        this.f32482a.mo11668a(true, new C1344e1(this.f32483b, f32480L, 0, 8));
        for (int i21 = 0; i21 < iMo11673p + 1; i21++) {
            int iMo11673p3 = this.f32482a.f46191e.mo11673p() * i21;
            this.f32482a.mo11674q(bArr10, bArr10, iMo11673p3, iMo11673p3);
        }
        return bArr10;
    }

    @Override // h00.InterfaceC5255o0
    /* JADX INFO: renamed from: g */
    public final byte[] mo12728g(int i11, int i12, byte[] bArr) throws C5265x {
        if (this.f32486e) {
            throw new IllegalStateException("Not set for unwrapping");
        }
        if (bArr == null) {
            throw new C5265x("Null pointer as ciphertext");
        }
        if (i12 % this.f32482a.f46191e.mo11673p() != 0) {
            throw new C5265x("Ciphertext not multiple of " + this.f32482a.f46191e.mo11673p());
        }
        this.f32482a.mo11668a(false, new C1344e1(this.f32483b, f32480L, 0, 8));
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i11, bArr2, 0, i12);
        for (int i13 = 0; i13 < i12 / this.f32482a.f46191e.mo11673p(); i13++) {
            int iMo11673p = this.f32482a.f46191e.mo11673p() * i13;
            this.f32482a.mo11674q(bArr2, bArr2, iMo11673p, iMo11673p);
        }
        byte[] bArr3 = new byte[i12];
        int i14 = 0;
        while (i14 < i12) {
            int i15 = i14 + 1;
            bArr3[i14] = bArr2[i12 - i15];
            i14 = i15;
        }
        byte[] bArr4 = new byte[8];
        this.f32485d = bArr4;
        int i16 = i12 - 8;
        byte[] bArr5 = new byte[i16];
        System.arraycopy(bArr3, 0, bArr4, 0, 8);
        System.arraycopy(bArr3, 8, bArr5, 0, i16);
        C1344e1 c1344e1 = new C1344e1(this.f32483b, this.f32485d);
        this.f32484c = c1344e1;
        this.f32482a.mo11668a(false, c1344e1);
        byte[] bArr6 = new byte[i16];
        System.arraycopy(bArr5, 0, bArr6, 0, i16);
        for (int i17 = 0; i17 < i16 / this.f32482a.f46191e.mo11673p(); i17++) {
            int iMo11673p2 = this.f32482a.f46191e.mo11673p() * i17;
            this.f32482a.mo11674q(bArr6, bArr6, iMo11673p2, iMo11673p2);
        }
        int i18 = i12 - 16;
        byte[] bArr7 = new byte[i18];
        byte[] bArr8 = new byte[8];
        System.arraycopy(bArr6, 0, bArr7, 0, i18);
        System.arraycopy(bArr6, i18, bArr8, 0, 8);
        byte[] bArr9 = new byte[8];
        C6515z c6515z = this.f32488s;
        c6515z.mo11227e(0, i18, bArr7);
        byte[] bArr10 = this.f32481H;
        c6515z.mo11225c(0, bArr10);
        System.arraycopy(bArr10, 0, bArr9, 0, 8);
        if (!AbstractC1064d.m2657r(bArr9, bArr8)) {
            throw new C5265x("Checksum inside ciphertext is corrupted");
        }
        int i19 = bArr7[0];
        if (i18 - ((i19 & ScoverState.TYPE_NFC_SMART_COVER) + 1) <= 7) {
            byte[] bArr11 = new byte[i19];
            System.arraycopy(bArr7, 1, bArr11, 0, i19);
            return bArr11;
        }
        throw new C5265x("too many pad bytes (" + (i18 - ((bArr7[0] & ScoverState.TYPE_NFC_SMART_COVER) + 1)) + ")");
    }
}
