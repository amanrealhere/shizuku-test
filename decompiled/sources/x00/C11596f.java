package x00;

import b50.AbstractC1064d;
import c10.C1388t0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;

/* JADX INFO: renamed from: x00.f */
/* JADX INFO: loaded from: classes2.dex */
public class C11596f implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: H */
    public long f44886H;

    /* JADX INFO: renamed from: L */
    public long f44887L = 0;

    /* JADX INFO: renamed from: M */
    public int f44888M = 0;

    /* JADX INFO: renamed from: Q */
    public int f44889Q = 0;

    /* JADX INFO: renamed from: a */
    public final int f44890a = 2;

    /* JADX INFO: renamed from: b */
    public final int f44891b = 4;

    /* JADX INFO: renamed from: c */
    public long f44892c;

    /* JADX INFO: renamed from: d */
    public long f44893d;

    /* JADX INFO: renamed from: e */
    public long f44894e;

    /* JADX INFO: renamed from: f */
    public long f44895f;

    /* JADX INFO: renamed from: s */
    public long f44896s;

    public C11596f() {
    }

    /* JADX INFO: renamed from: i */
    public static long m20907i(int i11, long j11) {
        return (j11 >>> (-i11)) | (j11 << i11);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public final void mo307a(InterfaceC5238g interfaceC5238g) {
        if (!(interfaceC5238g instanceof C1388t0)) {
            throw new IllegalArgumentException("'params' must be an instance of KeyParameter");
        }
        byte[] bArr = ((C1388t0) interfaceC5238g).f5653a;
        if (bArr.length != 16) {
            throw new IllegalArgumentException("'params' must be a 128-bit key");
        }
        this.f44892c = AbstractC1064d.m2625M(0, bArr);
        this.f44893d = AbstractC1064d.m2625M(8, bArr);
        reset();
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return "SipHash-" + this.f44890a + "-" + this.f44891b;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        AbstractC1064d.m2631S(mo20906g(), 0, bArr);
        return 8;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public final void mo310d(byte b9) {
        this.f44887L = (this.f44887L >>> 8) | ((((long) b9) & 255) << 56);
        int i11 = this.f44888M + 1;
        this.f44888M = i11;
        if (i11 == 8) {
            m20909h();
            this.f44888M = 0;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public final void mo311e(int i11, int i12, byte[] bArr) {
        int i13 = i12 & (-8);
        int i14 = this.f44888M;
        char c11 = '8';
        long j11 = 255;
        int i15 = 0;
        if (i14 == 0) {
            while (i15 < i13) {
                this.f44887L = AbstractC1064d.m2625M(i11 + i15, bArr);
                m20909h();
                i15 += 8;
            }
            while (i15 < i12) {
                long j12 = this.f44887L >>> 8;
                this.f44887L = j12;
                this.f44887L = j12 | ((((long) bArr[i11 + i15]) & 255) << 56);
                i15++;
            }
            this.f44888M = i12 - i13;
            return;
        }
        int i16 = i14 << 3;
        int i17 = 0;
        while (i17 < i13) {
            long jM2625M = AbstractC1064d.m2625M(i11 + i17, bArr);
            this.f44887L = (this.f44887L >>> (-i16)) | (jM2625M << i16);
            m20909h();
            this.f44887L = jM2625M;
            i17 += 8;
            c11 = c11;
            j11 = j11;
        }
        char c12 = c11;
        long j13 = j11;
        while (i17 < i12) {
            long j14 = this.f44887L >>> 8;
            this.f44887L = j14;
            this.f44887L = j14 | ((((long) bArr[i11 + i17]) & j13) << c12);
            int i18 = this.f44888M + 1;
            this.f44888M = i18;
            if (i18 == 8) {
                m20909h();
                this.f44888M = 0;
            }
            i17++;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m20908f(int i11) {
        long jM20907i = this.f44894e;
        long jM20907i2 = this.f44895f;
        long jM20907i3 = this.f44896s;
        long jM20907i4 = this.f44886H;
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = jM20907i + jM20907i2;
            long j12 = jM20907i3 + jM20907i4;
            long jM20907i5 = m20907i(13, jM20907i2) ^ j11;
            long jM20907i6 = m20907i(16, jM20907i4) ^ j12;
            long j13 = j12 + jM20907i5;
            jM20907i = m20907i(32, j11) + jM20907i6;
            jM20907i2 = m20907i(17, jM20907i5) ^ j13;
            jM20907i4 = m20907i(21, jM20907i6) ^ jM20907i;
            jM20907i3 = m20907i(32, j13);
        }
        this.f44894e = jM20907i;
        this.f44895f = jM20907i2;
        this.f44896s = jM20907i3;
        this.f44886H = jM20907i4;
    }

    /* JADX INFO: renamed from: g */
    public long mo20906g() {
        long j11 = this.f44887L;
        int i11 = this.f44888M;
        this.f44887L = ((j11 >>> ((7 - i11) << 3)) >>> 8) | ((((long) ((this.f44889Q << 3) + i11)) & 255) << 56);
        m20909h();
        this.f44896s ^= 255;
        m20908f(this.f44891b);
        long j12 = ((this.f44894e ^ this.f44895f) ^ this.f44896s) ^ this.f44886H;
        reset();
        return j12;
    }

    /* JADX INFO: renamed from: h */
    public final void m20909h() {
        this.f44889Q++;
        this.f44886H ^= this.f44887L;
        m20908f(this.f44890a);
        this.f44894e ^= this.f44887L;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return 8;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        long j11 = this.f44892c;
        this.f44894e = 8317987319222330741L ^ j11;
        long j12 = this.f44893d;
        this.f44895f = 7237128888997146477L ^ j12;
        this.f44896s = j11 ^ 7816392313619706465L;
        this.f44886H = 8387220255154660723L ^ j12;
        this.f44887L = 0L;
        this.f44888M = 0;
        this.f44889Q = 0;
    }

    public C11596f(int i11) {
    }
}
