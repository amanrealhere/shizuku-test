package q00;

import b50.AbstractC1064d;
import c10.C1379q0;
import c10.C1388t0;
import com.samsung.android.sdk.cover.ScoverState;
import h00.C5258q;
import h00.InterfaceC5261t;
import h00.InterfaceC5262u;
import h00.InterfaceC5263v;
import h00.InterfaceC5264w;
import x00.C11592b;

/* JADX INFO: renamed from: q00.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C8483m implements InterfaceC5261t {

    /* JADX INFO: renamed from: a */
    public final C11592b f35976a;

    /* JADX INFO: renamed from: b */
    public final int f35977b;

    /* JADX INFO: renamed from: c */
    public byte[] f35978c;

    /* JADX INFO: renamed from: d */
    public byte[] f35979d;

    /* JADX INFO: renamed from: e */
    public int f35980e;

    public C8483m(InterfaceC5263v interfaceC5263v) {
        this.f35976a = new C11592b((InterfaceC5264w) interfaceC5263v);
        this.f35977b = interfaceC5263v.mo11228i();
    }

    /* JADX INFO: renamed from: a */
    public final void m17598a() {
        int i11 = this.f35980e;
        int i12 = this.f35977b;
        int i13 = (i11 / i12) + 1;
        if (i13 >= 256) {
            throw new C5258q("HKDF cannot generate more than 255 blocks of HashLen size");
        }
        C11592b c11592b = this.f35976a;
        if (i11 != 0) {
            c11592b.mo311e(0, i12, this.f35979d);
        }
        byte[] bArr = this.f35978c;
        c11592b.mo311e(0, bArr.length, bArr);
        c11592b.mo310d((byte) i13);
        c11592b.mo309c(0, this.f35979d);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m17599b(byte[] bArr, byte[] bArr2) {
        int i11 = this.f35977b;
        C11592b c11592b = this.f35976a;
        if (bArr == null) {
            c11592b.mo307a(new C1388t0(0, i11, new byte[i11]));
        } else {
            c11592b.mo307a(new C1388t0(0, bArr.length, bArr));
        }
        c11592b.mo311e(0, bArr2.length, bArr2);
        byte[] bArr3 = new byte[i11];
        c11592b.mo309c(0, bArr3);
        return bArr3;
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: f */
    public final void mo535f(InterfaceC5262u interfaceC5262u) {
        C1388t0 c1388t0;
        if (!(interfaceC5262u instanceof C1379q0)) {
            throw new IllegalArgumentException("HKDF parameters required for HKDFBytesGenerator");
        }
        C1379q0 c1379q0 = (C1379q0) interfaceC5262u;
        byte[] bArr = c1379q0.f5600a;
        boolean z9 = c1379q0.f5601b;
        C11592b c11592b = this.f35976a;
        if (z9) {
            c1388t0 = new C1388t0(AbstractC1064d.m2647h(bArr));
        } else {
            byte[] bArrM17599b = m17599b(AbstractC1064d.m2647h(c1379q0.f5602c), AbstractC1064d.m2647h(bArr));
            c1388t0 = new C1388t0(0, bArrM17599b.length, bArrM17599b);
        }
        c11592b.mo307a(c1388t0);
        this.f35978c = AbstractC1064d.m2647h(c1379q0.f5603d);
        this.f35980e = 0;
        this.f35979d = new byte[this.f35977b];
    }

    @Override // h00.InterfaceC5261t
    /* JADX INFO: renamed from: h */
    public final int mo537h(int i11, byte[] bArr) {
        int i12 = this.f35980e;
        int i13 = i12 + i11;
        int i14 = this.f35977b;
        if (i13 > i14 * ScoverState.TYPE_NFC_SMART_COVER) {
            throw new C5258q("HKDF may only be used for 255 * HashLen bytes of output");
        }
        if (i12 % i14 == 0) {
            m17598a();
        }
        int i15 = this.f35980e % i14;
        int iMin = Math.min(i14 - i15, i11);
        System.arraycopy(this.f35979d, i15, bArr, 0, iMin);
        this.f35980e += iMin;
        int i16 = i11 - iMin;
        while (i16 > 0) {
            m17598a();
            int iMin2 = Math.min(i14, i16);
            System.arraycopy(this.f35979d, 0, bArr, iMin, iMin2);
            this.f35980e += iMin2;
            i16 -= iMin2;
            iMin += iMin2;
        }
        return i11;
    }
}
