package o00;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1350g1;
import c10.C1388t0;
import h00.AbstractC5254o;
import h00.C5231c0;
import h00.C5248l;
import h00.C5258q;
import h00.EnumC5244j;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;
import java.util.Hashtable;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: o00.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C7746p implements InterfaceC5232d {

    /* JADX INFO: renamed from: d */
    public static final byte[] f32415d;

    /* JADX INFO: renamed from: e */
    public static final Hashtable f32416e;

    /* JADX INFO: renamed from: b */
    public boolean f32418b;

    /* JADX INFO: renamed from: a */
    public int[] f32417a = null;

    /* JADX INFO: renamed from: c */
    public byte[] f32419c = f32415d;

    static {
        byte[] bArr = {4, 10, 9, 2, 13, 8, 0, 14, 6, 11, 1, 12, 7, 15, 5, 3, 14, 11, 4, 12, 6, 13, 15, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, 14, 15, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, 15, 14, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, 15, 13, 8, 4, 10, 9, 14, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, 15, 14, 13, 11, 4, 1, 3, 15, 5, 9, 0, 10, 14, 7, 6, 8, 2, 12, 1, 15, 13, 0, 5, 7, 10, 4, 9, 2, 3, 14, 6, 11, 8, 12};
        f32415d = bArr;
        Hashtable hashtable = new Hashtable();
        f32416e = hashtable;
        hashtable.put(AbstractC1071k.m2680h("Default"), bArr);
        hashtable.put(AbstractC1071k.m2680h("E-TEST"), new byte[]{4, 2, 15, 5, 9, 1, 0, 8, 14, 3, 11, 12, 13, 7, 10, 6, 12, 9, 15, 14, 8, 1, 3, 10, 2, 7, 4, 13, 6, 0, 11, 5, 13, 8, 14, 12, 7, 3, 9, 10, 1, 5, 2, 4, 6, 15, 0, 11, 14, 9, 11, 2, 5, 15, 7, 1, 0, 13, 12, 6, 10, 4, 3, 8, 3, 14, 5, 9, 6, 8, 0, 13, 10, 11, 7, 12, 2, 1, 15, 4, 8, 15, 6, 11, 1, 9, 12, 5, 13, 3, 7, 10, 0, 14, 2, 4, 9, 11, 12, 0, 3, 6, 7, 5, 4, 8, 14, 15, 1, 10, 2, 13, 12, 6, 5, 2, 11, 0, 9, 13, 3, 14, 7, 10, 15, 4, 1, 8});
        hashtable.put(AbstractC1071k.m2680h("E-A"), new byte[]{9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 14, 15, 12, 0, 13, 5, 3, 7, 14, 9, 8, 10, 15, 0, 5, 2, 6, 12, 11, 4, 13, 1, 14, 4, 6, 2, 11, 3, 13, 8, 12, 15, 5, 10, 0, 7, 1, 9, 14, 7, 10, 12, 13, 1, 3, 9, 0, 2, 11, 4, 15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 15, 0, 14, 4, 2, 3, 12, 7, 10, 6, 3, 10, 13, 12, 1, 2, 0, 11, 7, 5, 9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, 12, 4, 5, 15, 3, 11, 14, 11, 10, 15, 5, 0, 12, 14, 8, 6, 2, 3, 9, 1, 7, 13, 4});
        hashtable.put(AbstractC1071k.m2680h("E-B"), new byte[]{8, 4, 11, 1, 3, 5, 0, 9, 2, 14, 10, 12, 13, 6, 7, 15, 0, 1, 2, 10, 4, 13, 5, 12, 9, 7, 3, 15, 11, 8, 6, 14, 14, 12, 0, 10, 9, 2, 13, 11, 7, 5, 8, 15, 3, 6, 1, 4, 7, 5, 0, 13, 11, 6, 1, 2, 3, 10, 12, 15, 4, 14, 9, 8, 2, 7, 12, 15, 9, 5, 10, 11, 1, 4, 0, 13, 6, 8, 14, 3, 8, 3, 2, 6, 4, 13, 14, 11, 12, 1, 7, 15, 10, 0, 9, 5, 5, 2, 10, 11, 9, 1, 12, 3, 7, 4, 13, 0, 6, 15, 8, 14, 0, 4, 11, 14, 8, 3, 7, 1, 10, 2, 9, 6, 15, 13, 5, 12});
        hashtable.put(AbstractC1071k.m2680h("E-C"), new byte[]{1, 11, 12, 2, 9, 13, 0, 15, 4, 5, 8, 14, 10, 7, 6, 3, 0, 1, 7, 13, 11, 4, 5, 2, 8, 14, 15, 12, 9, 10, 6, 3, 8, 2, 5, 0, 4, 9, 15, 10, 3, 7, 12, 13, 6, 14, 1, 11, 3, 6, 0, 1, 5, 13, 10, 8, 11, 2, 9, 7, 14, 15, 12, 4, 8, 13, 11, 0, 4, 5, 1, 2, 9, 3, 12, 14, 6, 15, 10, 7, 12, 9, 11, 1, 8, 14, 2, 4, 7, 3, 6, 5, 10, 0, 15, 13, 10, 9, 6, 8, 13, 14, 2, 0, 15, 3, 5, 11, 4, 1, 12, 7, 7, 4, 0, 5, 10, 2, 15, 14, 12, 6, 1, 11, 13, 9, 3, 8});
        hashtable.put(AbstractC1071k.m2680h("E-D"), new byte[]{15, 12, 2, 10, 6, 4, 5, 0, 7, 9, 14, 13, 1, 11, 8, 3, 11, 6, 3, 4, 12, 15, 14, 2, 7, 13, 8, 0, 5, 10, 9, 1, 1, 12, 11, 0, 15, 14, 6, 5, 10, 13, 4, 8, 9, 3, 7, 2, 1, 5, 14, 12, 10, 7, 0, 13, 6, 2, 11, 4, 9, 3, 15, 8, 0, 12, 8, 9, 13, 2, 10, 11, 7, 3, 6, 5, 4, 14, 15, 1, 8, 0, 15, 3, 2, 5, 14, 11, 1, 10, 4, 7, 12, 9, 13, 6, 3, 0, 6, 15, 1, 14, 9, 2, 13, 8, 12, 4, 11, 10, 5, 7, 1, 10, 6, 8, 15, 11, 0, 4, 12, 3, 5, 9, 7, 13, 2, 14});
        hashtable.put(AbstractC1071k.m2680h("Param-Z"), new byte[]{12, 4, 6, 2, 10, 5, 11, 9, 14, 8, 13, 7, 0, 3, 15, 1, 6, 8, 2, 3, 9, 10, 5, 12, 1, 14, 4, 7, 11, 13, 0, 15, 11, 3, 5, 8, 2, 15, 10, 13, 14, 1, 7, 4, 12, 9, 6, 0, 12, 8, 2, 1, 13, 4, 15, 6, 7, 0, 10, 5, 3, 14, 9, 11, 7, 15, 5, 10, 8, 1, 6, 13, 0, 9, 3, 14, 11, 4, 2, 12, 5, 13, 15, 6, 9, 2, 12, 10, 11, 7, 8, 1, 4, 3, 14, 0, 8, 14, 2, 5, 6, 9, 1, 12, 15, 4, 11, 0, 13, 10, 3, 7, 1, 7, 14, 13, 0, 5, 8, 3, 4, 15, 10, 6, 9, 12, 11, 2});
        hashtable.put(AbstractC1071k.m2680h("D-TEST"), new byte[]{4, 10, 9, 2, 13, 8, 0, 14, 6, 11, 1, 12, 7, 15, 5, 3, 14, 11, 4, 12, 6, 13, 15, 10, 2, 3, 8, 1, 0, 7, 5, 9, 5, 8, 1, 13, 10, 3, 4, 2, 14, 15, 12, 7, 6, 0, 9, 11, 7, 13, 10, 1, 0, 8, 9, 15, 14, 4, 6, 12, 11, 2, 5, 3, 6, 12, 7, 1, 5, 15, 13, 8, 4, 10, 9, 14, 0, 3, 11, 2, 4, 11, 10, 0, 7, 2, 1, 13, 3, 6, 8, 5, 9, 12, 15, 14, 13, 11, 4, 1, 3, 15, 5, 9, 0, 10, 14, 7, 6, 8, 2, 12, 1, 15, 13, 0, 5, 7, 10, 4, 9, 2, 3, 14, 6, 11, 8, 12});
        hashtable.put(AbstractC1071k.m2680h("D-A"), new byte[]{10, 4, 5, 6, 8, 1, 3, 7, 13, 12, 14, 0, 9, 2, 11, 15, 5, 15, 4, 0, 2, 13, 11, 9, 1, 7, 6, 3, 12, 14, 10, 8, 7, 15, 12, 14, 9, 4, 1, 0, 3, 11, 5, 2, 6, 10, 8, 13, 4, 10, 7, 12, 0, 15, 2, 8, 14, 1, 6, 5, 13, 11, 9, 3, 7, 6, 4, 11, 9, 12, 2, 10, 1, 8, 0, 14, 15, 13, 3, 5, 7, 6, 2, 4, 13, 9, 15, 0, 10, 1, 5, 11, 8, 14, 12, 3, 13, 14, 4, 1, 7, 0, 5, 10, 3, 12, 8, 15, 6, 2, 9, 11, 1, 3, 10, 9, 5, 11, 4, 15, 8, 6, 7, 14, 13, 0, 2, 12});
    }

    public C7746p() {
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    /* JADX INFO: renamed from: d */
    public static int m16383d(int i11, byte[] bArr) {
        return ((bArr[i11 + 3] << 24) & (-16777216)) + ((bArr[i11 + 2] << 16) & 16711680) + ((bArr[i11 + 1] << 8) & 65280) + (bArr[i11] & 255);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m16384f(String str) {
        byte[] bArr = (byte[]) f32416e.get(AbstractC1071k.m2680h(str));
        if (bArr != null) {
            return AbstractC1064d.m2647h(bArr);
        }
        throw new IllegalArgumentException("Unknown S-Box - possible types: \"Default\", \"E-Test\", \"E-A\", \"E-B\", \"E-C\", \"E-D\", \"Param-Z\", \"D-Test\", \"D-A\".");
    }

    /* JADX INFO: renamed from: g */
    public static void m16385g(int i11, int i12, byte[] bArr) {
        bArr[i12 + 3] = (byte) (i11 >>> 24);
        bArr[i12 + 2] = (byte) (i11 >>> 16);
        bArr[i12 + 1] = (byte) (i11 >>> 8);
        bArr[i12] = (byte) i11;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: a */
    public final void mo11668a(boolean z9, InterfaceC5238g interfaceC5238g) {
        if (interfaceC5238g instanceof C1350g1) {
            C1350g1 c1350g1 = (C1350g1) interfaceC5238g;
            byte[] bArr = c1350g1.f5526b;
            if (bArr.length != 128) {
                throw new IllegalArgumentException("invalid S-box passed to GOST28147 init");
            }
            this.f32419c = AbstractC1064d.m2647h(bArr);
            InterfaceC5238g interfaceC5238g2 = c1350g1.f5525a;
            if (interfaceC5238g2 != null) {
                this.f32417a = m16387e(((C1388t0) interfaceC5238g2).f5653a, z9);
            }
        } else if (interfaceC5238g instanceof C1388t0) {
            this.f32417a = m16387e(((C1388t0) interfaceC5238g).f5653a, z9);
        } else if (interfaceC5238g != null) {
            throw new IllegalArgumentException(AbstractC6317a.m14166j(interfaceC5238g, "invalid parameter passed to GOST28147 init - "));
        }
        if (interfaceC5238g instanceof EnumC5244j) {
            throw new IllegalArgumentException("params should not be CryptoServicePurpose");
        }
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: b */
    public final String mo11669b() {
        return "GOST28147";
    }

    /* JADX INFO: renamed from: c */
    public final int m16386c(int i11, int i12) {
        int i13 = i12 + i11;
        byte[] bArr = this.f32419c;
        int i14 = bArr[i13 & 15] + (bArr[((i13 >> 4) & 15) + 16] << 4) + (bArr[((i13 >> 8) & 15) + 32] << 8) + (bArr[((i13 >> 12) & 15) + 48] << 12) + (bArr[((i13 >> 16) & 15) + 64] << 16) + (bArr[((i13 >> 20) & 15) + 80] << 20) + (bArr[((i13 >> 24) & 15) + 96] << 24) + (bArr[((i13 >> 28) & 15) + 112] << 28);
        return (i14 << 11) | (i14 >>> 21);
    }

    /* JADX INFO: renamed from: e */
    public final int[] m16387e(byte[] bArr, boolean z9) {
        this.f32418b = z9;
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
        }
        int[] iArr = new int[8];
        for (int i11 = 0; i11 != 8; i11++) {
            iArr[i11] = m16383d(i11 * 4, bArr);
        }
        return iArr;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: p */
    public final int mo11673p() {
        return 8;
    }

    @Override // h00.InterfaceC5232d
    /* JADX INFO: renamed from: q */
    public final int mo11674q(byte[] bArr, byte[] bArr2, int i11, int i12) {
        int i13;
        int i14;
        int[] iArr = this.f32417a;
        if (iArr == null) {
            throw new IllegalStateException("GOST28147 engine not initialised");
        }
        if (i11 + 8 > bArr.length) {
            throw new C5258q("input buffer too short");
        }
        if (i12 + 8 > bArr2.length) {
            throw new C5231c0("output buffer too short");
        }
        int iM16383d = m16383d(i11, bArr);
        int iM16383d2 = m16383d(i11 + 4, bArr);
        int i15 = 7;
        if (this.f32418b) {
            for (int i16 = 0; i16 < 3; i16++) {
                int i17 = 0;
                while (i17 < 8) {
                    int iM16386c = iM16383d2 ^ m16386c(iM16383d, iArr[i17]);
                    i17++;
                    int i18 = iM16383d;
                    iM16383d = iM16386c;
                    iM16383d2 = i18;
                }
            }
            i13 = iM16383d2;
            i14 = iM16383d;
            while (i15 > 0) {
                int iM16386c2 = i13 ^ m16386c(i14, iArr[i15]);
                i15--;
                i13 = i14;
                i14 = iM16386c2;
            }
        } else {
            int i19 = 0;
            while (i19 < 8) {
                int iM16386c3 = iM16383d2 ^ m16386c(iM16383d, iArr[i19]);
                i19++;
                int i21 = iM16383d;
                iM16383d = iM16386c3;
                iM16383d2 = i21;
            }
            i13 = iM16383d2;
            i14 = iM16383d;
            for (int i22 = 0; i22 < 3; i22++) {
                int i23 = 7;
                while (i23 >= 0 && (i22 != 2 || i23 != 0)) {
                    int iM16386c4 = i13 ^ m16386c(i14, iArr[i23]);
                    i23--;
                    i13 = i14;
                    i14 = iM16386c4;
                }
            }
        }
        int iM16386c5 = m16386c(i14, iArr[0]) ^ i13;
        m16385g(i14, i12, bArr2);
        m16385g(iM16386c5, i12 + 4, bArr2);
        return 8;
    }

    @Override // h00.InterfaceC5232d
    public final void reset() {
    }
}
