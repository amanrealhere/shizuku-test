package l00;

import b50.C1066f;
import b50.InterfaceC1065e;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import h00.AbstractC5254o;
import h00.EnumC5244j;

/* JADX INFO: renamed from: l00.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6487g0 extends AbstractC6502o {

    /* JADX INFO: renamed from: i2 */
    public final int f28413i2;

    /* JADX INFO: renamed from: j2 */
    public long f28414j2;

    /* JADX INFO: renamed from: k2 */
    public long f28415k2;

    /* JADX INFO: renamed from: l2 */
    public long f28416l2;

    /* JADX INFO: renamed from: m2 */
    public long f28417m2;

    /* JADX INFO: renamed from: n2 */
    public long f28418n2;

    /* JADX INFO: renamed from: o2 */
    public long f28419o2;

    /* JADX INFO: renamed from: p2 */
    public long f28420p2;

    /* JADX INFO: renamed from: q2 */
    public long f28421q2;

    public C6487g0(int i11, int i12) {
        super(EnumC5244j.ANY);
        if (i11 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i11 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        int i13 = i11 / 8;
        this.f28413i2 = i13;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        int i14 = i13 * 8;
        this.f28494f = -3482333909917012819L;
        this.f28495s = 2216346199247487646L;
        this.f28481H = -7364697282686394994L;
        this.f28482L = 65953792586715988L;
        this.f28483M = -816286391624063116L;
        this.f28484Q = 4512832404995164602L;
        this.f28486X = -5033199132376557362L;
        this.f28487Y = -124578254951840548L;
        mo11226d((byte) 83);
        mo11226d((byte) 72);
        mo11226d((byte) 65);
        mo11226d((byte) 45);
        mo11226d((byte) 53);
        mo11226d((byte) 49);
        mo11226d((byte) 50);
        mo11226d((byte) 47);
        if (i14 <= 100) {
            if (i14 > 10) {
            }
            mo11226d((byte) (i14 + 48));
            m14458n();
            this.f28414j2 = this.f28494f;
            this.f28415k2 = this.f28495s;
            this.f28416l2 = this.f28481H;
            this.f28417m2 = this.f28482L;
            this.f28418n2 = this.f28483M;
            this.f28419o2 = this.f28484Q;
            this.f28420p2 = this.f28486X;
            this.f28421q2 = this.f28487Y;
            reset();
        }
        mo11226d((byte) ((i14 / 100) + 48));
        i14 %= 100;
        mo11226d((byte) ((i14 / 10) + 48));
        i14 %= 10;
        mo11226d((byte) (i14 + 48));
        m14458n();
        this.f28414j2 = this.f28494f;
        this.f28415k2 = this.f28495s;
        this.f28416l2 = this.f28481H;
        this.f28417m2 = this.f28482L;
        this.f28418n2 = this.f28483M;
        this.f28419o2 = this.f28484Q;
        this.f28420p2 = this.f28486X;
        this.f28421q2 = this.f28487Y;
        reset();
    }

    /* JADX INFO: renamed from: p */
    public static void m14424p(long j11, byte[] bArr, int i11, int i12) {
        if (i12 <= 0) {
            return;
        }
        int i13 = (int) (j11 >>> 32);
        int iMin = Math.min(4, i12);
        while (true) {
            iMin--;
            if (iMin < 0) {
                break;
            } else {
                bArr[i11 + iMin] = (byte) (i13 >>> ((3 - iMin) * 8));
            }
        }
        if (i12 <= 4) {
            return;
        }
        int i14 = (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white);
        int i15 = i11 + 4;
        int iMin2 = Math.min(4, i12 - 4);
        while (true) {
            iMin2--;
            if (iMin2 < 0) {
                return;
            } else {
                bArr[i15 + iMin2] = (byte) (i14 >>> ((3 - iMin2) * 8));
            }
        }
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: b */
    public final String mo11224b() {
        return "SHA-512/" + Integer.toString(this.f28413i2 * 8);
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: c */
    public final int mo11225c(int i11, byte[] bArr) {
        m14458n();
        long j11 = this.f28494f;
        int i12 = this.f28413i2;
        m14424p(j11, bArr, i11, i12);
        m14424p(this.f28495s, bArr, i11 + 8, i12 - 8);
        m14424p(this.f28481H, bArr, i11 + 16, i12 - 16);
        m14424p(this.f28482L, bArr, i11 + 24, i12 - 24);
        m14424p(this.f28483M, bArr, i11 + 32, i12 - 32);
        m14424p(this.f28484Q, bArr, i11 + 40, i12 - 40);
        m14424p(this.f28486X, bArr, i11 + 48, i12 - 48);
        m14424p(this.f28487Y, bArr, i11 + 56, i12 - 56);
        reset();
        return i12;
    }

    @Override // b50.InterfaceC1065e
    public final InterfaceC1065e copy() {
        return new C6487g0(this);
    }

    @Override // b50.InterfaceC1065e
    /* JADX INFO: renamed from: f */
    public final void mo2666f(InterfaceC1065e interfaceC1065e) {
        C6487g0 c6487g0 = (C6487g0) interfaceC1065e;
        if (this.f28413i2 != c6487g0.f28413i2) {
            throw new C1066f("digestLength inappropriate in other");
        }
        m14457m(c6487g0);
        this.f28414j2 = c6487g0.f28414j2;
        this.f28415k2 = c6487g0.f28415k2;
        this.f28416l2 = c6487g0.f28416l2;
        this.f28417m2 = c6487g0.f28417m2;
        this.f28418n2 = c6487g0.f28418n2;
        this.f28419o2 = c6487g0.f28419o2;
        this.f28420p2 = c6487g0.f28420p2;
        this.f28421q2 = c6487g0.f28421q2;
    }

    @Override // h00.InterfaceC5263v
    /* JADX INFO: renamed from: i */
    public final int mo11228i() {
        return this.f28413i2;
    }

    @Override // l00.AbstractC6502o, h00.InterfaceC5263v
    public final void reset() {
        super.reset();
        this.f28494f = this.f28414j2;
        this.f28495s = this.f28415k2;
        this.f28481H = this.f28416l2;
        this.f28482L = this.f28417m2;
        this.f28483M = this.f28418n2;
        this.f28484Q = this.f28419o2;
        this.f28486X = this.f28420p2;
        this.f28487Y = this.f28421q2;
    }

    public C6487g0(C6487g0 c6487g0) {
        super(c6487g0);
        this.f28413i2 = c6487g0.f28413i2;
        AbstractC6503o0.m14460a(this);
        AbstractC5254o.m12721a();
        mo2666f(c6487g0);
    }
}
