package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Locale;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C3482o extends AbstractC3490q {

    /* JADX INFO: renamed from: b */
    public final byte[] f19254b;

    /* JADX INFO: renamed from: c */
    public final int f19255c;

    /* JADX INFO: renamed from: d */
    public int f19256d;

    public C3482o(int i11, int i12, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i13 = i11 + i12;
        if ((i11 | i12 | (bArr.length - i13)) >= 0) {
            this.f19254b = bArr;
            this.f19256d = i11;
            this.f19255c = i13;
        } else {
            Locale locale = Locale.US;
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Array range is invalid. Buffer.length=", ", offset=", ", length=", bArr.length, i11);
            sbM8502s.append(i12);
            throw new IllegalArgumentException(sbM8502s.toString());
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: A */
    public final void mo10659A(int i11, long j11) throws C0374l {
        mo10678x(i11, 0);
        mo10660B(j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: B */
    public final void mo10660B(long j11) throws C0374l {
        int i11 = this.f19256d;
        long j12 = j11 & (-128);
        byte[] bArr = this.f19254b;
        try {
            if (j12 == 0) {
                bArr[i11] = (byte) j11;
                this.f19256d = i11 + 1;
                return;
            }
            bArr[i11] = (byte) (((int) j11) | 128);
            long j13 = j11 >>> 7;
            if ((j13 & (-128)) == 0) {
                bArr[i11 + 1] = (byte) j13;
                this.f19256d = i11 + 2;
                return;
            }
            bArr[i11 + 1] = (byte) (((int) j13) | 128);
            long j14 = j11 >>> 14;
            if ((j14 & (-128)) == 0) {
                bArr[i11 + 2] = (byte) j14;
                this.f19256d = i11 + 3;
                return;
            }
            bArr[i11 + 2] = (byte) (((int) j14) | 128);
            long j15 = j11 >>> 21;
            if ((j15 & (-128)) == 0) {
                bArr[i11 + 3] = (byte) j15;
                this.f19256d = i11 + 4;
                return;
            }
            bArr[i11 + 3] = (byte) (((int) j15) | 128);
            long j16 = j11 >>> 28;
            if ((j16 & (-128)) == 0) {
                bArr[i11 + 4] = (byte) j16;
                this.f19256d = i11 + 5;
                return;
            }
            bArr[i11 + 4] = (byte) (((int) j16) | 128);
            long j17 = j11 >>> 35;
            if ((j17 & (-128)) == 0) {
                bArr[i11 + 5] = (byte) j17;
                this.f19256d = i11 + 6;
                return;
            }
            bArr[i11 + 5] = (byte) (((int) j17) | 128);
            long j18 = j11 >>> 42;
            if ((j18 & (-128)) == 0) {
                bArr[i11 + 6] = (byte) j18;
                this.f19256d = i11 + 7;
                return;
            }
            bArr[i11 + 6] = (byte) (((int) j18) | 128);
            long j19 = j11 >>> 49;
            if ((j19 & (-128)) == 0) {
                bArr[i11 + 7] = (byte) j19;
                this.f19256d = i11 + 8;
                return;
            }
            bArr[i11 + 7] = (byte) (((int) j19) | 128);
            long j21 = j11 >>> 56;
            if (((-128) & j21) == 0) {
                bArr[i11 + 8] = (byte) j21;
                this.f19256d = i11 + 9;
            } else {
                bArr[i11 + 8] = (byte) (((int) j21) | 128);
                bArr[i11 + 9] = (byte) (j11 >>> 63);
                this.f19256d = i11 + 10;
            }
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(i11, this.f19255c, 1, e2);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m10661C(byte[] bArr, int i11, int i12) throws C0374l {
        try {
            System.arraycopy(bArr, i11, this.f19254b, this.f19256d, i12);
            this.f19256d += i12;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(this.f19256d, this.f19255c, i12, e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: h */
    public final int mo10662h() {
        return this.f19255c - this.f19256d;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: i */
    public final void mo10663i(byte b9) throws C0374l {
        int i11 = this.f19256d;
        try {
            int i12 = i11 + 1;
            try {
                this.f19254b[i11] = b9;
                this.f19256d = i12;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                i11 = i12;
                throw new C0374l(i11, this.f19255c, 1, e);
            }
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: j */
    public final void mo10664j(int i11, boolean z9) throws C0374l {
        mo10678x(i11, 0);
        mo10663i(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: k */
    public final void mo10665k(int i11, byte[] bArr) throws C0374l {
        mo10680z(i11);
        m10661C(bArr, 0, i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: l */
    public final void mo10666l(int i11, AbstractC3458i abstractC3458i) throws C0374l {
        mo10678x(i11, 2);
        mo10667m(abstractC3458i);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: m */
    public final void mo10667m(AbstractC3458i abstractC3458i) throws C0374l {
        mo10680z(abstractC3458i.size());
        abstractC3458i.mo10530w(this);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: n */
    public final void mo10668n(int i11, int i12) throws C0374l {
        mo10678x(i11, 5);
        mo10669o(i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: o */
    public final void mo10669o(int i11) throws C0374l {
        int i12 = this.f19256d;
        try {
            byte[] bArr = this.f19254b;
            bArr[i12] = (byte) i11;
            bArr[i12 + 1] = (byte) (i11 >> 8);
            bArr[i12 + 2] = (byte) (i11 >> 16);
            bArr[i12 + 3] = (byte) (i11 >> 24);
            this.f19256d = i12 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(i12, this.f19255c, 4, e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: p */
    public final void mo10670p(int i11, long j11) throws C0374l {
        mo10678x(i11, 1);
        mo10671q(j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: q */
    public final void mo10671q(long j11) throws C0374l {
        int i11 = this.f19256d;
        try {
            byte[] bArr = this.f19254b;
            bArr[i11] = (byte) j11;
            bArr[i11 + 1] = (byte) (j11 >> 8);
            bArr[i11 + 2] = (byte) (j11 >> 16);
            bArr[i11 + 3] = (byte) (j11 >> 24);
            bArr[i11 + 4] = (byte) (j11 >> 32);
            bArr[i11 + 5] = (byte) (j11 >> 40);
            bArr[i11 + 6] = (byte) (j11 >> 48);
            bArr[i11 + 7] = (byte) (j11 >> 56);
            this.f19256d = i11 + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(i11, this.f19255c, 8, e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: r */
    public final void mo10672r(int i11, int i12) throws C0374l {
        mo10678x(i11, 0);
        mo10673s(i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: s */
    public final void mo10673s(int i11) throws C0374l {
        if (i11 >= 0) {
            mo10680z(i11);
            return;
        }
        long j11 = i11;
        int i12 = this.f19256d;
        try {
            byte[] bArr = this.f19254b;
            int i13 = i12 + 1;
            try {
                bArr[i12] = (byte) (((int) j11) | 128);
                int i14 = i12 + 2;
                try {
                    bArr[i13] = (byte) (((int) (j11 >>> 7)) | 128);
                    int i15 = i12 + 3;
                    bArr[i14] = (byte) (((int) (j11 >>> 14)) | 128);
                    i14 = i12 + 4;
                    bArr[i15] = (byte) (((int) (j11 >>> 21)) | 128);
                    int i16 = i12 + 5;
                    bArr[i14] = (byte) (((int) (j11 >>> 28)) | 128);
                    int i17 = i12 + 6;
                    try {
                        bArr[i16] = -1;
                        int i18 = i12 + 7;
                        bArr[i17] = -1;
                        i17 = i12 + 8;
                        bArr[i18] = -1;
                        i13 = i12 + 9;
                        bArr[i17] = -1;
                        i12 += 10;
                        bArr[i13] = 1;
                        this.f19256d = i12;
                    } catch (IndexOutOfBoundsException e2) {
                        int i19 = i17;
                        e = e2;
                        i12 = i19;
                        throw new C0374l(i12, this.f19255c, 10, e);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    i12 = i14;
                }
            } catch (IndexOutOfBoundsException e12) {
                e = e12;
                i12 = i13;
            }
        } catch (IndexOutOfBoundsException e13) {
            e = e13;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: t */
    public final void mo10674t(int i11, int i12, byte[] bArr) throws C0374l {
        m10661C(bArr, i11, i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: u */
    public final void mo10675u(AbstractC3426a abstractC3426a) throws C0374l {
        mo10680z(((AbstractC3455h0) abstractC3426a).mo10432b(null));
        abstractC3426a.mo10434d(this);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: v */
    public final void mo10676v(int i11, String str) throws C0374l {
        mo10678x(i11, 2);
        mo10677w(str);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: w */
    public final void mo10677w(String str) throws C0374l {
        int i11 = this.f19256d;
        try {
            int iM10721f = AbstractC3490q.m10721f(str.length() * 3);
            int iM10721f2 = AbstractC3490q.m10721f(str.length());
            byte[] bArr = this.f19254b;
            if (iM10721f2 != iM10721f) {
                C3453g2 c3453g2 = AbstractC3465j2.f19225a;
                mo10680z(c3453g2.mo10566n(str));
                int i12 = this.f19256d;
                this.f19256d = c3453g2.m10565l(str, bArr, i12, bArr.length - i12);
                return;
            }
            int i13 = i11 + iM10721f2;
            this.f19256d = i13;
            int iM10565l = AbstractC3465j2.f19225a.m10565l(str, bArr, i13, bArr.length - i13);
            this.f19256d = i11;
            mo10680z((iM10565l - i11) - iM10721f2);
            this.f19256d = iM10565l;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: x */
    public final void mo10678x(int i11, int i12) throws C0374l {
        mo10680z((i11 << 3) | i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: y */
    public final void mo10679y(int i11, int i12) throws C0374l {
        mo10678x(i11, 0);
        mo10680z(i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: z */
    public final void mo10680z(int i11) throws C0374l {
        int i12 = this.f19256d;
        int i13 = i11 & (-128);
        byte[] bArr = this.f19254b;
        try {
            if (i13 == 0) {
                int i14 = i12 + 1;
                bArr[i12] = (byte) i11;
                this.f19256d = i14;
                return;
            }
            int i15 = i12 + 1;
            bArr[i12] = (byte) (i11 | 128);
            int i16 = i11 >>> 7;
            try {
                if ((i16 & (-128)) == 0) {
                    int i17 = i12 + 2;
                    bArr[i15] = (byte) i16;
                    this.f19256d = i17;
                    return;
                }
                int i18 = i12 + 2;
                try {
                    bArr[i15] = (byte) (i16 | 128);
                    int i19 = i11 >>> 14;
                    if ((i19 & (-128)) == 0) {
                        int i21 = i12 + 3;
                        bArr[i18] = (byte) i19;
                        this.f19256d = i21;
                        return;
                    }
                    int i22 = i12 + 3;
                    try {
                        bArr[i18] = (byte) (i19 | 128);
                        int i23 = i11 >>> 21;
                        if ((i23 & (-128)) == 0) {
                            int i24 = i12 + 4;
                            bArr[i22] = (byte) i23;
                            this.f19256d = i24;
                            return;
                        } else {
                            i18 = i12 + 4;
                            bArr[i22] = (byte) (i23 | 128);
                            int i25 = i12 + 5;
                            bArr[i18] = (byte) (i11 >>> 28);
                            this.f19256d = i25;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        i13 = i22;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    e = e11;
                    i13 = i18;
                }
                throw new C0374l(i13, this.f19255c, 1, e);
            } catch (IndexOutOfBoundsException e12) {
                i13 = i11;
                e = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            e = e13;
        }
    }
}
