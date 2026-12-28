package l00;

import b50.AbstractC1064d;
import b50.InterfaceC1065e;
import c10.C1392u1;
import com.samsung.android.ocr.MOCRLang;
import g10.C5031p;
import h00.C5231c0;
import j10.C5990f;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import o00.C7737k0;
import p027b4.C0998f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l00.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6495k0 implements InterfaceC1065e {

    /* JADX INFO: renamed from: M */
    public static final Hashtable f28438M = new Hashtable();

    /* JADX INFO: renamed from: H */
    public final C5031p f28439H;

    /* JADX INFO: renamed from: L */
    public final byte[] f28440L;

    /* JADX INFO: renamed from: a */
    public final C7737k0 f28441a;

    /* JADX INFO: renamed from: b */
    public final int f28442b;

    /* JADX INFO: renamed from: c */
    public long[] f28443c;

    /* JADX INFO: renamed from: d */
    public long[] f28444d;

    /* JADX INFO: renamed from: e */
    public byte[] f28445e;

    /* JADX INFO: renamed from: f */
    public C5990f[] f28446f;

    /* JADX INFO: renamed from: s */
    public C5990f[] f28447s;

    static {
        m14430d(256, 128, new long[]{-2228972824489528736L, -8629553674646093540L, 1155188648486244218L, -3677226592081559102L});
        m14430d(256, MOCRLang.GURMUKHI, new long[]{1450197650740764312L, 3081844928540042640L, -3136097061834271170L, 3301952811952417661L});
        m14430d(256, 224, new long[]{-4176654842910610933L, -8688192972455077604L, -7364642305011795836L, 4056579644589979102L});
        m14430d(256, 256, new long[]{-243853671043386295L, 3443677322885453875L, -5531612722399640561L, 7662005193972177513L});
        m14430d(512, 128, new long[]{-6288014694233956526L, 2204638249859346602L, 3502419045458743507L, -4829063503441264548L, 983504137758028059L, 1880512238245786339L, -6715892782214108542L, 7602827311880509485L});
        m14430d(512, MOCRLang.GURMUKHI, new long[]{2934123928682216849L, -4399710721982728305L, 1684584802963255058L, 5744138295201861711L, 2444857010922934358L, -2807833639722848072L, -5121587834665610502L, 118355523173251694L});
        m14430d(512, 224, new long[]{-3688341020067007964L, -3772225436291745297L, -8300862168937575580L, 4146387520469897396L, 1106145742801415120L, 7455425944880474941L, -7351063101234211863L, -7048981346965512457L});
        m14430d(512, 384, new long[]{-6631894876634615969L, -5692838220127733084L, -7099962856338682626L, -2911352911530754598L, 2000907093792408677L, 9140007292425499655L, 6093301768906360022L, 2769176472213098488L});
        m14430d(512, 512, new long[]{5261240102383538638L, 978932832955457283L, -8083517948103779378L, -7339365279355032399L, 6752626034097301424L, -1531723821829733388L, -7417126464950782685L, -5901786942805128141L});
    }

    public C6495k0(int i11, int i12) {
        this.f28440L = new byte[1];
        if (i12 % 8 != 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i12, "Output size must be a multiple of 8 bits. :"));
        }
        this.f28442b = i12 / 8;
        C7737k0 c7737k0 = new C7737k0(i11);
        this.f28441a = c7737k0;
        this.f28439H = new C5031p(this, c7737k0.f32353a);
    }

    /* JADX INFO: renamed from: d */
    public static void m14430d(int i11, int i12, long[] jArr) {
        f28438M.put(Integer.valueOf((i11 / 8) | ((i12 / 8) << 16)), jArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m14431e(C5990f[] c5990fArr) {
        if (c5990fArr == null) {
            return;
        }
        for (int i11 = 1; i11 < c5990fArr.length; i11++) {
            C5990f c5990f = c5990fArr[i11];
            int i12 = i11;
            while (i12 > 0) {
                int i13 = c5990f.f26838a;
                int i14 = i12 - 1;
                C5990f c5990f2 = c5990fArr[i14];
                if (i13 >= c5990f2.f26838a) {
                    break;
                }
                c5990fArr[i12] = c5990f2;
                i12 = i14;
            }
            c5990fArr[i12] = c5990f;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14432a(C6495k0 c6495k0) {
        C5031p c5031p = c6495k0.f28439H;
        C5031p c5031p2 = this.f28439H;
        c5031p2.getClass();
        byte[] bArr = (byte[]) c5031p.f23750f;
        byte[] bArrM2647h = (byte[]) c5031p2.f23750f;
        C5990f[] c5990fArr = null;
        if (bArr == null) {
            bArrM2647h = null;
        } else if (bArrM2647h == null || bArrM2647h.length != bArr.length) {
            bArrM2647h = AbstractC1064d.m2647h(bArr);
        } else {
            System.arraycopy(bArr, 0, bArrM2647h, 0, bArrM2647h.length);
        }
        c5031p2.f23750f = bArrM2647h;
        c5031p2.f23746b = c5031p.f23746b;
        c5031p2.f23748d = AbstractC1064d.m2649j((long[]) c5031p.f23748d, (long[]) c5031p2.f23748d);
        C0998f c0998f = (C0998f) c5031p2.f23747c;
        C0998f c0998f2 = (C0998f) c5031p.f23747c;
        c0998f.getClass();
        c0998f.f4149c = AbstractC1064d.m2649j((long[]) c0998f2.f4149c, (long[]) c0998f.f4149c);
        c0998f.f4148b = c0998f2.f4148b;
        this.f28443c = AbstractC1064d.m2649j(c6495k0.f28443c, this.f28443c);
        this.f28444d = AbstractC1064d.m2649j(c6495k0.f28444d, this.f28444d);
        byte[] bArr2 = c6495k0.f28445e;
        byte[] bArrM2647h2 = this.f28445e;
        if (bArr2 == null) {
            bArrM2647h2 = null;
        } else if (bArrM2647h2 == null || bArrM2647h2.length != bArr2.length) {
            bArrM2647h2 = AbstractC1064d.m2647h(bArr2);
        } else {
            System.arraycopy(bArr2, 0, bArrM2647h2, 0, bArrM2647h2.length);
        }
        this.f28445e = bArrM2647h2;
        C5990f[] c5990fArr2 = c6495k0.f28446f;
        C5990f[] c5990fArr3 = this.f28446f;
        if (c5990fArr2 == null) {
            c5990fArr3 = null;
        } else {
            if (c5990fArr3 == null || c5990fArr3.length != c5990fArr2.length) {
                c5990fArr3 = new C5990f[c5990fArr2.length];
            }
            System.arraycopy(c5990fArr2, 0, c5990fArr3, 0, c5990fArr3.length);
        }
        this.f28446f = c5990fArr3;
        C5990f[] c5990fArr4 = c6495k0.f28447s;
        C5990f[] c5990fArr5 = this.f28447s;
        if (c5990fArr4 != null) {
            if (c5990fArr5 == null || c5990fArr5.length != c5990fArr4.length) {
                c5990fArr5 = new C5990f[c5990fArr4.length];
            }
            c5990fArr = c5990fArr5;
            System.arraycopy(c5990fArr4, 0, c5990fArr, 0, c5990fArr.length);
        }
        this.f28447s = c5990fArr;
    }

    /* JADX INFO: renamed from: b */
    public final int m14433b(int i11, byte[] bArr) {
        byte[] bArr2;
        int i12;
        C5031p c5031p = this.f28439H;
        if (c5031p == null) {
            throw new IllegalArgumentException("Skein engine is not initialised.");
        }
        int length = bArr.length;
        int i13 = this.f28442b;
        if (length < i11 + i13) {
            throw new C5231c0("Output buffer is too short to hold output");
        }
        c5031p.m12512x(this.f28443c);
        int i14 = 0;
        if (this.f28447s != null) {
            int i15 = 0;
            while (true) {
                C5990f[] c5990fArr = this.f28447s;
                if (i15 >= c5990fArr.length) {
                    break;
                }
                C5990f c5990f = c5990fArr[i15];
                m14435g(c5990f.f26838a, c5990f.f26839b);
                i15++;
            }
        }
        int i16 = this.f28441a.f32353a;
        int i17 = ((i13 + i16) - 1) / i16;
        int i18 = 0;
        while (i18 < i17) {
            int i19 = i18 * i16;
            int iMin = Math.min(i16, i13 - i19);
            int i21 = i11 + i19;
            int i22 = 8;
            byte[] bArr3 = new byte[8];
            AbstractC1064d.m2631S(i18, i14, bArr3);
            long[] jArr = new long[this.f28443c.length];
            m14436h(63);
            c5031p.m12494O(bArr3, i14, 8, jArr);
            c5031p.m12512x(jArr);
            int i23 = (iMin + 7) / 8;
            int i24 = i14;
            while (i24 < i23) {
                int i25 = i24 * 8;
                int iMin2 = Math.min(i22, iMin - i25);
                byte[] bArr4 = bArr3;
                if (iMin2 == i22) {
                    AbstractC1064d.m2631S(jArr[i24], i25 + i21, bArr);
                    bArr2 = bArr4;
                    i12 = 0;
                } else {
                    bArr2 = bArr4;
                    i12 = 0;
                    AbstractC1064d.m2631S(jArr[i24], 0, bArr2);
                    System.arraycopy(bArr2, 0, bArr, i25 + i21, iMin2);
                }
                i24++;
                bArr3 = bArr2;
                i14 = i12;
                i16 = i16;
                c5031p = c5031p;
                i22 = 8;
            }
            i18++;
            i16 = i16;
        }
        int i26 = i14;
        long[] jArr2 = this.f28444d;
        long[] jArr3 = this.f28443c;
        System.arraycopy(jArr2, i26, jArr3, i26, jArr3.length);
        m14436h(48);
        return i13;
    }

    /* JADX INFO: renamed from: c */
    public final void m14434c(C1392u1 c1392u1) {
        this.f28443c = null;
        this.f28445e = null;
        this.f28446f = null;
        this.f28447s = null;
        int i11 = 0;
        if (c1392u1 != null) {
            Hashtable hashtable = c1392u1.f5658a;
            if (((byte[]) hashtable.get(0)).length < 16) {
                throw new IllegalArgumentException("Skein key must be at least 128 bits.");
            }
            Enumeration enumerationKeys = hashtable.keys();
            Vector vector = new Vector();
            Vector vector2 = new Vector();
            while (enumerationKeys.hasMoreElements()) {
                Integer num = (Integer) enumerationKeys.nextElement();
                byte[] bArr = (byte[]) hashtable.get(num);
                if (num.intValue() == 0) {
                    this.f28445e = bArr;
                } else if (num.intValue() < 48) {
                    vector.addElement(new C5990f(num.intValue(), bArr));
                } else {
                    vector2.addElement(new C5990f(num.intValue(), bArr));
                }
            }
            C5990f[] c5990fArr = new C5990f[vector.size()];
            this.f28446f = c5990fArr;
            vector.copyInto(c5990fArr);
            m14431e(this.f28446f);
            C5990f[] c5990fArr2 = new C5990f[vector2.size()];
            this.f28447s = c5990fArr2;
            vector2.copyInto(c5990fArr2);
            m14431e(this.f28447s);
        }
        C7737k0 c7737k0 = this.f28441a;
        int i12 = c7737k0.f32353a;
        int i13 = this.f28442b;
        long[] jArr = (long[]) f28438M.get(Integer.valueOf(i12 | (i13 << 16)));
        byte[] bArr2 = this.f28445e;
        if (bArr2 != null || jArr == null) {
            this.f28443c = new long[c7737k0.f32353a / 8];
            if (bArr2 != null) {
                m14435g(0, bArr2);
            }
            byte[] bArr3 = new byte[32];
            bArr3[0] = 83;
            bArr3[1] = 72;
            bArr3[2] = 65;
            bArr3[3] = 51;
            bArr3[4] = 1;
            bArr3[5] = 0;
            AbstractC1064d.m2631S(((long) i13) * 8, 8, bArr3);
            m14435g(4, bArr3);
        } else {
            this.f28443c = (long[]) jArr.clone();
        }
        if (this.f28446f != null) {
            while (true) {
                C5990f[] c5990fArr3 = this.f28446f;
                if (i11 >= c5990fArr3.length) {
                    break;
                }
                C5990f c5990f = c5990fArr3[i11];
                m14435g(c5990f.f26838a, c5990f.f26839b);
                i11++;
            }
        }
        long[] jArr2 = this.f28443c;
        this.f28444d = jArr2 != null ? (long[]) jArr2.clone() : null;
        m14436h(48);
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6495k0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6495k0 c6495k0 = (C6495k0) interfaceC1065e;
        if (this.f28441a.f32353a != c6495k0.f28441a.f32353a || this.f28442b != c6495k0.f28442b) {
            throw new IllegalArgumentException("Incompatible parameters in provided SkeinEngine.");
        }
        m14432a(c6495k0);
    }

    /* JADX INFO: renamed from: g */
    public final void m14435g(int i11, byte[] bArr) {
        m14436h(i11);
        int length = bArr.length;
        long[] jArr = this.f28443c;
        C5031p c5031p = this.f28439H;
        c5031p.m12494O(bArr, 0, length, jArr);
        c5031p.m12512x(this.f28443c);
    }

    /* JADX INFO: renamed from: h */
    public final void m14436h(int i11) {
        C5031p c5031p = this.f28439H;
        C0998f c0998f = (C0998f) c5031p.f23747c;
        long[] jArr = (long[]) c0998f.f4149c;
        jArr[0] = 0;
        jArr[1] = 0;
        c0998f.f4148b = false;
        jArr[1] = 4611686018427387904L;
        jArr[1] = (4611686018427387904L & (-274877906944L)) | ((((long) i11) & 63) << 56);
        c5031p.f23746b = 0;
    }

    public C6495k0(C6495k0 c6495k0) {
        this(c6495k0.f28441a.f32353a * 8, c6495k0.f28442b * 8);
        m14432a(c6495k0);
    }
}
