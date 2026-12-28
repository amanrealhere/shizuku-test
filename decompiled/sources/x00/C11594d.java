package x00;

import b50.AbstractC1064d;
import c10.C1344e1;
import c10.C1388t0;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import h00.C5231c0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5232d;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: x00.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C11594d implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: H */
    public int f44864H;

    /* JADX INFO: renamed from: L */
    public int f44865L;

    /* JADX INFO: renamed from: M */
    public int f44866M;

    /* JADX INFO: renamed from: Q */
    public int f44867Q;

    /* JADX INFO: renamed from: V1 */
    public int f44868V1;

    /* JADX INFO: renamed from: X */
    public int f44869X;

    /* JADX INFO: renamed from: Y */
    public int f44870Y;

    /* JADX INFO: renamed from: Z */
    public int f44871Z;

    /* JADX INFO: renamed from: a */
    public final InterfaceC5232d f44872a;

    /* JADX INFO: renamed from: b */
    public final byte[] f44873b;

    /* JADX INFO: renamed from: c */
    public int f44874c;

    /* JADX INFO: renamed from: d */
    public int f44875d;

    /* JADX INFO: renamed from: e */
    public int f44876e;

    /* JADX INFO: renamed from: f */
    public int f44877f;

    /* JADX INFO: renamed from: h2 */
    public final byte[] f44878h2;

    /* JADX INFO: renamed from: i2 */
    public int f44879i2;

    /* JADX INFO: renamed from: j2 */
    public int f44880j2;

    /* JADX INFO: renamed from: k2 */
    public int f44881k2;

    /* JADX INFO: renamed from: l2 */
    public int f44882l2;

    /* JADX INFO: renamed from: m2 */
    public int f44883m2;

    /* JADX INFO: renamed from: n2 */
    public int f44884n2;

    /* JADX INFO: renamed from: s */
    public int f44885s;

    public C11594d() {
        this.f44873b = new byte[1];
        this.f44878h2 = new byte[16];
        this.f44879i2 = 0;
        this.f44872a = null;
    }

    /* JADX INFO: renamed from: f */
    public static final long m20904f(int i11, int i12) {
        return (((long) i11) & SeslTokenColorPrimitives.basic_token_gray_white) * ((long) i12);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        byte[] bArr;
        InterfaceC5232d interfaceC5232d = this.f44872a;
        if (interfaceC5232d == null) {
            bArr = null;
        } else {
            if (!(interfaceC5238g instanceof C1344e1)) {
                throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
            }
            C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
            bArr = c1344e1.f5515a;
            interfaceC5238g = c1344e1.f5516b;
        }
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("Poly1305 requires a key.");
        }
        byte[] bArr2 = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr2.length != 32) {
            throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
        }
        int i11 = 16;
        if (interfaceC5232d != null && (bArr == null || bArr.length != 16)) {
            throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
        }
        int iM2621I = AbstractC1064d.m2621I(0, bArr2);
        int iM2621I2 = AbstractC1064d.m2621I(4, bArr2);
        int iM2621I3 = AbstractC1064d.m2621I(8, bArr2);
        int iM2621I4 = AbstractC1064d.m2621I(12, bArr2);
        this.f44874c = 67108863 & iM2621I;
        int i12 = ((iM2621I >>> 26) | (iM2621I2 << 6)) & 67108611;
        this.f44875d = i12;
        int i13 = ((iM2621I2 >>> 20) | (iM2621I3 << 12)) & 67092735;
        this.f44876e = i13;
        int i14 = ((iM2621I3 >>> 14) | (iM2621I4 << 18)) & 66076671;
        this.f44877f = i14;
        int i15 = (iM2621I4 >>> 8) & 1048575;
        this.f44885s = i15;
        this.f44864H = i12 * 5;
        this.f44865L = i13 * 5;
        this.f44866M = i14 * 5;
        this.f44867Q = i15 * 5;
        if (interfaceC5232d != null) {
            byte[] bArr3 = new byte[16];
            interfaceC5232d.mo11668a(true, new C1388t0(16, 16, bArr2));
            interfaceC5232d.mo11674q(bArr, bArr3, 0, 0);
            i11 = 0;
            bArr2 = bArr3;
        }
        this.f44869X = AbstractC1064d.m2621I(i11, bArr2);
        this.f44870Y = AbstractC1064d.m2621I(i11 + 4, bArr2);
        this.f44871Z = AbstractC1064d.m2621I(i11 + 8, bArr2);
        this.f44868V1 = AbstractC1064d.m2621I(i11 + 12, bArr2);
        reset();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public final String mo308b() {
        InterfaceC5232d interfaceC5232d = this.f44872a;
        if (interfaceC5232d == null) {
            return "Poly1305";
        }
        return "Poly1305-" + interfaceC5232d.mo11669b();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public final int mo309c(int i11, byte[] bArr) {
        if (16 > bArr.length) {
            throw new C5231c0("Output buffer is too short.");
        }
        if (this.f44879i2 > 0) {
            m20905g();
        }
        int i12 = this.f44881k2;
        int i13 = this.f44880j2;
        int i14 = i12 + (i13 >>> 26);
        int i15 = this.f44882l2 + (i14 >>> 26);
        int i16 = this.f44883m2 + (i15 >>> 26);
        int i17 = i15 & 67108863;
        int i18 = this.f44884n2 + (i16 >>> 26);
        int i19 = i16 & 67108863;
        int i21 = ((i18 >>> 26) * 5) + (i13 & 67108863);
        int i22 = i18 & 67108863;
        int i23 = (i14 & 67108863) + (i21 >>> 26);
        int i24 = i21 & 67108863;
        int i25 = i24 + 5;
        int i26 = (i25 >>> 26) + i23;
        int i27 = (i26 >>> 26) + i17;
        int i28 = (i27 >>> 26) + i19;
        int i29 = 67108863 & i28;
        int i31 = ((i28 >>> 26) + i22) - 67108864;
        int i32 = (i31 >>> 31) - 1;
        int i33 = ~i32;
        int i34 = (i24 & i33) | (i25 & 67108863 & i32);
        this.f44880j2 = i34;
        int i35 = (i23 & i33) | (i26 & 67108863 & i32);
        this.f44881k2 = i35;
        int i36 = (i17 & i33) | (i27 & 67108863 & i32);
        this.f44882l2 = i36;
        int i37 = (i29 & i32) | (i19 & i33);
        this.f44883m2 = i37;
        int i38 = (i22 & i33) | (i31 & i32);
        this.f44884n2 = i38;
        long j11 = (((long) ((i35 << 26) | i34)) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) this.f44869X) & SeslTokenColorPrimitives.basic_token_gray_white);
        long j12 = (((long) ((i35 >>> 6) | (i36 << 20))) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) this.f44870Y) & SeslTokenColorPrimitives.basic_token_gray_white);
        long j13 = (((long) ((i36 >>> 12) | (i37 << 14))) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) this.f44871Z) & SeslTokenColorPrimitives.basic_token_gray_white);
        long j14 = (((long) ((i37 >>> 18) | (i38 << 8))) & SeslTokenColorPrimitives.basic_token_gray_white) + (((long) this.f44868V1) & SeslTokenColorPrimitives.basic_token_gray_white);
        AbstractC1064d.m2618F((int) j11, 0, bArr);
        long j15 = j12 + (j11 >>> 32);
        AbstractC1064d.m2618F((int) j15, 4, bArr);
        long j16 = j13 + (j15 >>> 32);
        AbstractC1064d.m2618F((int) j16, 8, bArr);
        AbstractC1064d.m2618F((int) (j14 + (j16 >>> 32)), 12, bArr);
        reset();
        return 16;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        byte[] bArr = this.f44873b;
        bArr[0] = b9;
        mo311e(0, 1, bArr);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        int i13 = 0;
        while (i12 > i13) {
            if (this.f44879i2 == 16) {
                m20905g();
                this.f44879i2 = 0;
            }
            int iMin = Math.min(i12 - i13, 16 - this.f44879i2);
            System.arraycopy(bArr, i13 + i11, this.f44878h2, this.f44879i2, iMin);
            i13 += iMin;
            this.f44879i2 += iMin;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m20905g() {
        int i11 = this.f44879i2;
        byte[] bArr = this.f44878h2;
        if (i11 < 16) {
            bArr[i11] = 1;
            for (int i12 = i11 + 1; i12 < 16; i12++) {
                bArr[i12] = 0;
            }
        }
        long jM2621I = AbstractC1064d.m2621I(0, bArr);
        long j11 = jM2621I & SeslTokenColorPrimitives.basic_token_gray_white;
        long jM2621I2 = ((long) AbstractC1064d.m2621I(4, bArr)) & SeslTokenColorPrimitives.basic_token_gray_white;
        long jM2621I3 = ((long) AbstractC1064d.m2621I(8, bArr)) & SeslTokenColorPrimitives.basic_token_gray_white;
        long jM2621I4 = SeslTokenColorPrimitives.basic_token_gray_white & ((long) AbstractC1064d.m2621I(12, bArr));
        int i13 = (int) (((long) this.f44880j2) + (jM2621I & 67108863));
        this.f44880j2 = i13;
        this.f44881k2 = (int) (((long) this.f44881k2) + ((((jM2621I2 << 32) | j11) >>> 26) & 67108863));
        this.f44882l2 = (int) (((long) this.f44882l2) + ((((jM2621I3 << 32) | jM2621I2) >>> 20) & 67108863));
        this.f44883m2 = (int) (((long) this.f44883m2) + ((((jM2621I4 << 32) | jM2621I3) >>> 14) & 67108863));
        int i14 = (int) (((long) this.f44884n2) + (jM2621I4 >>> 8));
        this.f44884n2 = i14;
        if (this.f44879i2 == 16) {
            this.f44884n2 = i14 + SpenWritingView.CAPTURE_BACKGROUND;
        }
        long jM20904f = m20904f(this.f44884n2, this.f44864H) + m20904f(this.f44883m2, this.f44865L) + m20904f(this.f44882l2, this.f44866M) + m20904f(this.f44881k2, this.f44867Q) + m20904f(i13, this.f44874c);
        long jM20904f2 = m20904f(this.f44884n2, this.f44865L) + m20904f(this.f44883m2, this.f44866M) + m20904f(this.f44882l2, this.f44867Q) + m20904f(this.f44881k2, this.f44874c) + m20904f(this.f44880j2, this.f44875d);
        long jM20904f3 = m20904f(this.f44884n2, this.f44866M) + m20904f(this.f44883m2, this.f44867Q) + m20904f(this.f44882l2, this.f44874c) + m20904f(this.f44881k2, this.f44875d) + m20904f(this.f44880j2, this.f44876e);
        long jM20904f4 = m20904f(this.f44884n2, this.f44867Q) + m20904f(this.f44883m2, this.f44874c) + m20904f(this.f44882l2, this.f44875d) + m20904f(this.f44881k2, this.f44876e) + m20904f(this.f44880j2, this.f44877f);
        long jM20904f5 = m20904f(this.f44884n2, this.f44874c) + m20904f(this.f44883m2, this.f44875d) + m20904f(this.f44882l2, this.f44876e) + m20904f(this.f44881k2, this.f44877f) + m20904f(this.f44880j2, this.f44885s);
        long j12 = jM20904f2 + (jM20904f >>> 26);
        long j13 = jM20904f3 + (j12 >>> 26);
        this.f44882l2 = ((int) j13) & 67108863;
        long j14 = jM20904f4 + (j13 >>> 26);
        this.f44883m2 = ((int) j14) & 67108863;
        long j15 = jM20904f5 + (j14 >>> 26);
        this.f44884n2 = ((int) j15) & 67108863;
        int i15 = (((int) (j15 >>> 26)) * 5) + (((int) jM20904f) & 67108863);
        this.f44881k2 = (((int) j12) & 67108863) + (i15 >>> 26);
        this.f44880j2 = i15 & 67108863;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public final int mo314k() {
        return 16;
    }

    @Override // h00.InterfaceC5227a0
    public final void reset() {
        this.f44879i2 = 0;
        this.f44884n2 = 0;
        this.f44883m2 = 0;
        this.f44882l2 = 0;
        this.f44881k2 = 0;
        this.f44880j2 = 0;
    }

    public C11594d(InterfaceC5232d interfaceC5232d) {
        this.f44873b = new byte[1];
        this.f44878h2 = new byte[16];
        this.f44879i2 = 0;
        if (interfaceC5232d.mo11673p() != 16) {
            throw new IllegalArgumentException("Poly1305 requires a 128 bit block cipher.");
        }
        this.f44872a = interfaceC5232d;
    }
}
