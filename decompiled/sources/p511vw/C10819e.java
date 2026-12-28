package p511vw;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import p036bq.C1192c;

/* JADX INFO: renamed from: vw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10819e {

    /* JADX INFO: renamed from: c */
    public int f43133c;

    /* JADX INFO: renamed from: e */
    public final InputStream f43135e;

    /* JADX INFO: renamed from: f */
    public int f43136f;

    /* JADX INFO: renamed from: i */
    public int f43139i;

    /* JADX INFO: renamed from: h */
    public int f43138h = EnumC1814f0.EDITION_MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public final byte[] f43131a = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];

    /* JADX INFO: renamed from: b */
    public int f43132b = 0;

    /* JADX INFO: renamed from: d */
    public int f43134d = 0;

    /* JADX INFO: renamed from: g */
    public int f43137g = 0;

    public C10819e(InputStream inputStream) {
        this.f43135e = inputStream;
    }

    /* JADX INFO: renamed from: a */
    public final void m20172a(int i11) throws C10843t {
        if (this.f43136f != i11) {
            throw new C10843t("Protocol message end-group tag did not match expected tag.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m20173b() {
        int i11 = this.f43138h;
        if (i11 == Integer.MAX_VALUE) {
            return -1;
        }
        return i11 - (this.f43137g + this.f43134d);
    }

    /* JADX INFO: renamed from: c */
    public final void m20174c(int i11) {
        this.f43138h = i11;
        m20186o();
    }

    /* JADX INFO: renamed from: d */
    public final int m20175d(int i11) throws C10843t {
        if (i11 < 0) {
            throw new C10843t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i12 = this.f43137g + this.f43134d + i11;
        int i13 = this.f43138h;
        if (i12 > i13) {
            throw C10843t.m20222b();
        }
        this.f43138h = i12;
        m20186o();
        return i13;
    }

    /* JADX INFO: renamed from: e */
    public final C10846w m20176e() {
        int iM20182k = m20182k();
        int i11 = this.f43132b;
        int i12 = this.f43134d;
        if (iM20182k > i11 - i12 || iM20182k <= 0) {
            return iM20182k == 0 ? AbstractC10817d.f43128a : new C10846w(m20179h(iM20182k));
        }
        byte[] bArr = new byte[iM20182k];
        System.arraycopy(this.f43131a, i12, bArr, 0, iM20182k);
        C10846w c10846w = new C10846w(bArr);
        this.f43134d += iM20182k;
        return c10846w;
    }

    /* JADX INFO: renamed from: f */
    public final int m20177f() {
        return m20182k();
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC10811a m20178g(InterfaceC10848y interfaceC10848y, C10823g c10823g) throws C10843t {
        int iM20182k = m20182k();
        if (this.f43139i >= 64) {
            throw new C10843t("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
        }
        int iM20175d = m20175d(iM20182k);
        this.f43139i++;
        AbstractC10811a abstractC10811a = (AbstractC10811a) interfaceC10848y.mo17376a(this, c10823g);
        m20172a(0);
        this.f43139i--;
        m20174c(iM20175d);
        return abstractC10811a;
    }

    /* JADX INFO: renamed from: h */
    public final byte[] m20179h(int i11) throws IOException {
        if (i11 <= 0) {
            if (i11 == 0) {
                return AbstractC10842s.f43167a;
            }
            throw new C10843t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i12 = this.f43137g;
        int i13 = this.f43134d;
        int i14 = i12 + i13 + i11;
        int i15 = this.f43138h;
        if (i14 > i15) {
            m20189r((i15 - i12) - i13);
            throw C10843t.m20222b();
        }
        byte[] bArr = this.f43131a;
        if (i11 < 4096) {
            byte[] bArr2 = new byte[i11];
            int i16 = this.f43132b - i13;
            System.arraycopy(bArr, i13, bArr2, 0, i16);
            this.f43134d = this.f43132b;
            int i17 = i11 - i16;
            if (i17 > 0) {
                m20187p(i17);
            }
            System.arraycopy(bArr, 0, bArr2, i16, i17);
            this.f43134d = i17;
            return bArr2;
        }
        int i18 = this.f43132b;
        this.f43137g = i12 + i18;
        this.f43134d = 0;
        this.f43132b = 0;
        int length = i18 - i13;
        int i19 = i11 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i19 > 0) {
            int iMin = Math.min(i19, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            byte[] bArr3 = new byte[iMin];
            int i21 = 0;
            while (i21 < iMin) {
                int i22 = this.f43135e.read(bArr3, i21, iMin - i21);
                if (i22 == -1) {
                    throw C10843t.m20222b();
                }
                this.f43137g += i22;
                i21 += i22;
            }
            i19 -= iMin;
            arrayList.add(bArr3);
        }
        byte[] bArr4 = new byte[i11];
        System.arraycopy(bArr, i13, bArr4, 0, length);
        for (byte[] bArr5 : arrayList) {
            System.arraycopy(bArr5, 0, bArr4, length, bArr5.length);
            length += bArr5.length;
        }
        return bArr4;
    }

    /* JADX INFO: renamed from: i */
    public final int m20180i() throws C10843t {
        int i11 = this.f43134d;
        if (this.f43132b - i11 < 4) {
            m20187p(4);
            i11 = this.f43134d;
        }
        this.f43134d = i11 + 4;
        byte[] bArr = this.f43131a;
        return ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: j */
    public final long m20181j() throws C10843t {
        int i11 = this.f43134d;
        if (this.f43132b - i11 < 8) {
            m20187p(8);
            i11 = this.f43134d;
        }
        this.f43134d = i11 + 8;
        byte[] bArr = this.f43131a;
        return ((((long) bArr[i11 + 1]) & 255) << 8) | (((long) bArr[i11]) & 255) | ((((long) bArr[i11 + 2]) & 255) << 16) | ((((long) bArr[i11 + 3]) & 255) << 24) | ((((long) bArr[i11 + 4]) & 255) << 32) | ((((long) bArr[i11 + 5]) & 255) << 40) | ((((long) bArr[i11 + 6]) & 255) << 48) | ((((long) bArr[i11 + 7]) & 255) << 56);
    }

    /* JADX INFO: renamed from: k */
    public final int m20182k() {
        int i11;
        int i12 = this.f43134d;
        int i13 = this.f43132b;
        if (i13 != i12) {
            int i14 = i12 + 1;
            byte[] bArr = this.f43131a;
            byte b9 = bArr[i12];
            if (b9 >= 0) {
                this.f43134d = i14;
                return b9;
            }
            if (i13 - i14 >= 9) {
                int i15 = i12 + 2;
                int i16 = (bArr[i14] << 7) ^ b9;
                long j11 = i16;
                if (j11 < 0) {
                    i11 = (int) ((-128) ^ j11);
                } else {
                    int i17 = i12 + 3;
                    int i18 = (bArr[i15] << 14) ^ i16;
                    long j12 = i18;
                    if (j12 >= 0) {
                        i11 = (int) (16256 ^ j12);
                    } else {
                        int i19 = i12 + 4;
                        int i21 = i18 ^ (bArr[i17] << 21);
                        long j13 = i21;
                        if (j13 < 0) {
                            i11 = (int) ((-2080896) ^ j13);
                        } else {
                            i17 = i12 + 5;
                            byte b11 = bArr[i19];
                            int i22 = (int) (((long) (i21 ^ (b11 << 28))) ^ 266354560);
                            if (b11 < 0) {
                                i19 = i12 + 6;
                                if (bArr[i17] < 0) {
                                    i17 = i12 + 7;
                                    if (bArr[i19] < 0) {
                                        i19 = i12 + 8;
                                        if (bArr[i17] < 0) {
                                            i17 = i12 + 9;
                                            if (bArr[i19] < 0) {
                                                int i23 = i12 + 10;
                                                if (bArr[i17] >= 0) {
                                                    i15 = i23;
                                                    i11 = i22;
                                                }
                                            }
                                        }
                                    }
                                }
                                i11 = i22;
                            }
                            i11 = i22;
                        }
                        i15 = i19;
                    }
                    i15 = i17;
                }
                this.f43134d = i15;
                return i11;
            }
        }
        return (int) m20184m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m20183l() {
        long j11;
        long j12;
        long j13;
        int i11 = this.f43134d;
        int i12 = this.f43132b;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f43131a;
            byte b9 = bArr[i11];
            if (b9 >= 0) {
                this.f43134d = i13;
                return b9;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                long j14 = (bArr[i13] << 7) ^ b9;
                if (j14 >= 0) {
                    int i15 = i11 + 3;
                    long j15 = j14 ^ ((long) (bArr[i14] << 14));
                    if (j15 >= 0) {
                        j13 = 16256;
                    } else {
                        i14 = i11 + 4;
                        j14 = j15 ^ ((long) (bArr[i15] << 21));
                        if (j14 < 0) {
                            j12 = -2080896;
                        } else {
                            i15 = i11 + 5;
                            j15 = j14 ^ (((long) bArr[i14]) << 28);
                            if (j15 >= 0) {
                                j13 = 266354560;
                            } else {
                                i14 = i11 + 6;
                                j14 = j15 ^ (((long) bArr[i15]) << 35);
                                if (j14 >= 0) {
                                    i15 = i11 + 7;
                                    j15 = j14 ^ (((long) bArr[i14]) << 42);
                                    if (j15 >= 0) {
                                        j13 = 4363953127296L;
                                    } else {
                                        i14 = i11 + 8;
                                        j14 = j15 ^ (((long) bArr[i15]) << 49);
                                        if (j14 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            int i16 = i11 + 9;
                                            long j16 = (j14 ^ (((long) bArr[i14]) << 56)) ^ 71499008037633920L;
                                            i14 = j16 < 0 ? i11 + 10 : i16;
                                            j11 = j16;
                                        }
                                    }
                                    this.f43134d = i14;
                                    return j11;
                                }
                                j12 = -34093383808L;
                            }
                        }
                    }
                    i14 = i15;
                    j11 = j13 ^ j15;
                    this.f43134d = i14;
                    return j11;
                }
                j12 = -128;
                j11 = j12 ^ j14;
                this.f43134d = i14;
                return j11;
            }
        }
        return m20184m();
    }

    /* JADX INFO: renamed from: m */
    public final long m20184m() throws C10843t {
        long j11 = 0;
        for (int i11 = 0; i11 < 64; i11 += 7) {
            if (this.f43134d == this.f43132b) {
                m20187p(1);
            }
            int i12 = this.f43134d;
            this.f43134d = i12 + 1;
            byte b9 = this.f43131a[i12];
            j11 |= ((long) (b9 & 127)) << i11;
            if ((b9 & 128) == 0) {
                return j11;
            }
        }
        throw new C10843t("CodedInputStream encountered a malformed varint.");
    }

    /* JADX INFO: renamed from: n */
    public final int m20185n() throws C10843t {
        if (this.f43134d == this.f43132b && !m20190s(1)) {
            this.f43136f = 0;
            return 0;
        }
        int iM20182k = m20182k();
        this.f43136f = iM20182k;
        if ((iM20182k >>> 3) != 0) {
            return iM20182k;
        }
        throw new C10843t("Protocol message contained an invalid tag (zero).");
    }

    /* JADX INFO: renamed from: o */
    public final void m20186o() {
        int i11 = this.f43132b + this.f43133c;
        this.f43132b = i11;
        int i12 = this.f43137g + i11;
        int i13 = this.f43138h;
        if (i12 <= i13) {
            this.f43133c = 0;
            return;
        }
        int i14 = i12 - i13;
        this.f43133c = i14;
        this.f43132b = i11 - i14;
    }

    /* JADX INFO: renamed from: p */
    public final void m20187p(int i11) throws C10843t {
        if (!m20190s(i11)) {
            throw C10843t.m20222b();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m20188q(int i11, C1192c c1192c) throws IOException {
        int iM20185n;
        int i12 = i11 & 7;
        if (i12 == 0) {
            long jM20183l = m20183l();
            c1192c.m2874C(i11);
            c1192c.m2875D(jM20183l);
            return true;
        }
        if (i12 == 1) {
            long jM20181j = m20181j();
            c1192c.m2874C(i11);
            c1192c.m2873B(jM20181j);
            return true;
        }
        if (i12 == 2) {
            C10846w c10846wM20176e = m20176e();
            c1192c.m2874C(i11);
            c1192c.m2874C(c10846wM20176e.size());
            c1192c.m2892y(c10846wM20176e);
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw new C10843t("Protocol message tag had invalid wire type.");
            }
            int iM20180i = m20180i();
            c1192c.m2874C(i11);
            c1192c.m2872A(iM20180i);
            return true;
        }
        c1192c.m2874C(i11);
        do {
            iM20185n = m20185n();
            if (iM20185n == 0) {
                break;
            }
        } while (m20188q(iM20185n, c1192c));
        int i13 = ((i11 >>> 3) << 3) | 4;
        m20172a(i13);
        c1192c.m2874C(i13);
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m20189r(int i11) throws C10843t {
        int i12 = this.f43132b;
        int i13 = this.f43134d;
        int i14 = i12 - i13;
        if (i11 <= i14 && i11 >= 0) {
            this.f43134d = i13 + i11;
            return;
        }
        if (i11 < 0) {
            throw new C10843t("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i15 = this.f43137g;
        int i16 = i15 + i13 + i11;
        int i17 = this.f43138h;
        if (i16 > i17) {
            m20189r((i17 - i15) - i13);
            throw C10843t.m20222b();
        }
        this.f43134d = i12;
        m20187p(1);
        while (true) {
            int i18 = i11 - i14;
            int i19 = this.f43132b;
            if (i18 <= i19) {
                this.f43134d = i18;
                return;
            } else {
                i14 += i19;
                this.f43134d = i19;
                m20187p(1);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final boolean m20190s(int i11) throws IOException {
        InputStream inputStream;
        int i12 = this.f43134d;
        int i13 = i12 + i11;
        int i14 = this.f43132b;
        if (i13 <= i14) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i11);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f43137g + i12 + i11 <= this.f43138h && (inputStream = this.f43135e) != null) {
            byte[] bArr = this.f43131a;
            if (i12 > 0) {
                if (i14 > i12) {
                    System.arraycopy(bArr, i12, bArr, 0, i14 - i12);
                }
                this.f43137g += i12;
                this.f43132b -= i12;
                this.f43134d = 0;
            }
            int i15 = this.f43132b;
            int i16 = inputStream.read(bArr, i15, bArr.length - i15);
            if (i16 == 0 || i16 < -1 || i16 > bArr.length) {
                StringBuilder sb3 = new StringBuilder(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i16);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i16 > 0) {
                this.f43132b += i16;
                if ((this.f43137g + i11) - 67108864 > 0) {
                    throw new C10843t("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
                }
                m20186o();
                if (this.f43132b >= i11) {
                    return true;
                }
                return m20190s(i11);
            }
        }
        return false;
    }
}
