package com.sec.spac.shaded.google.protobuf;

import androidx.datastore.preferences.protobuf.C0374l;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.sec.spac.shaded.google.protobuf.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3486p extends AbstractC3490q {

    /* JADX INFO: renamed from: b */
    public final byte[] f19259b;

    /* JADX INFO: renamed from: c */
    public final int f19260c;

    /* JADX INFO: renamed from: d */
    public int f19261d;

    /* JADX INFO: renamed from: e */
    public final OutputStream f19262e;

    public C3486p(OutputStream outputStream, int i11) {
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f19262e = outputStream;
        if (i11 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i11, 20)];
        this.f19259b = bArr;
        this.f19260c = bArr.length;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: A */
    public final void mo10659A(int i11, long j11) throws IOException {
        m10713I(20);
        m10709E(i11, 0);
        m10711G(j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: B */
    public final void mo10660B(long j11) throws IOException {
        m10713I(10);
        m10711G(j11);
    }

    /* JADX INFO: renamed from: C */
    public final void m10707C(int i11) {
        int i12 = this.f19261d;
        byte[] bArr = this.f19259b;
        bArr[i12] = (byte) i11;
        bArr[i12 + 1] = (byte) (i11 >> 8);
        bArr[i12 + 2] = (byte) (i11 >> 16);
        bArr[i12 + 3] = (byte) (i11 >> 24);
        this.f19261d = i12 + 4;
    }

    /* JADX INFO: renamed from: D */
    public final void m10708D(long j11) {
        int i11 = this.f19261d;
        byte[] bArr = this.f19259b;
        bArr[i11] = (byte) j11;
        bArr[i11 + 1] = (byte) (j11 >> 8);
        bArr[i11 + 2] = (byte) (j11 >> 16);
        bArr[i11 + 3] = (byte) (j11 >> 24);
        bArr[i11 + 4] = (byte) (j11 >> 32);
        bArr[i11 + 5] = (byte) (j11 >> 40);
        bArr[i11 + 6] = (byte) (j11 >> 48);
        bArr[i11 + 7] = (byte) (j11 >> 56);
        this.f19261d = i11 + 8;
    }

    /* JADX INFO: renamed from: E */
    public final void m10709E(int i11, int i12) {
        m10710F((i11 << 3) | i12);
    }

    /* JADX INFO: renamed from: F */
    public final void m10710F(int i11) {
        int i12 = this.f19261d;
        int i13 = i11 & (-128);
        byte[] bArr = this.f19259b;
        if (i13 == 0) {
            bArr[i12] = (byte) i11;
            this.f19261d = i12 + 1;
            return;
        }
        bArr[i12] = (byte) (i11 | 128);
        int i14 = i11 >>> 7;
        if ((i14 & (-128)) == 0) {
            bArr[i12 + 1] = (byte) i14;
            this.f19261d = i12 + 2;
            return;
        }
        bArr[i12 + 1] = (byte) (i14 | 128);
        int i15 = i11 >>> 14;
        if ((i15 & (-128)) == 0) {
            bArr[i12 + 2] = (byte) i15;
            this.f19261d = i12 + 3;
            return;
        }
        bArr[i12 + 2] = (byte) (i15 | 128);
        int i16 = i11 >>> 21;
        if ((i16 & (-128)) == 0) {
            bArr[i12 + 3] = (byte) i16;
            this.f19261d = i12 + 4;
        } else {
            bArr[i12 + 3] = (byte) (i16 | 128);
            bArr[i12 + 4] = (byte) (i11 >>> 28);
            this.f19261d = i12 + 5;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m10711G(long j11) {
        int i11 = this.f19261d;
        long j12 = j11 & (-128);
        byte[] bArr = this.f19259b;
        if (j12 == 0) {
            bArr[i11] = (byte) j11;
            this.f19261d = i11 + 1;
            return;
        }
        bArr[i11] = (byte) (((int) j11) | 128);
        long j13 = j11 >>> 7;
        if ((j13 & (-128)) == 0) {
            bArr[i11 + 1] = (byte) j13;
            this.f19261d = i11 + 2;
            return;
        }
        bArr[i11 + 1] = (byte) (((int) j13) | 128);
        long j14 = j11 >>> 14;
        if ((j14 & (-128)) == 0) {
            bArr[i11 + 2] = (byte) j14;
            this.f19261d = i11 + 3;
            return;
        }
        bArr[i11 + 2] = (byte) (((int) j14) | 128);
        long j15 = j11 >>> 21;
        if ((j15 & (-128)) == 0) {
            bArr[i11 + 3] = (byte) j15;
            this.f19261d = i11 + 4;
            return;
        }
        bArr[i11 + 3] = (byte) (((int) j15) | 128);
        long j16 = j11 >>> 28;
        if ((j16 & (-128)) == 0) {
            bArr[i11 + 4] = (byte) j16;
            this.f19261d = i11 + 5;
            return;
        }
        bArr[i11 + 4] = (byte) (((int) j16) | 128);
        long j17 = j11 >>> 35;
        if ((j17 & (-128)) == 0) {
            bArr[i11 + 5] = (byte) j17;
            this.f19261d = i11 + 6;
            return;
        }
        bArr[i11 + 5] = (byte) (((int) j17) | 128);
        long j18 = j11 >>> 42;
        if ((j18 & (-128)) == 0) {
            bArr[i11 + 6] = (byte) j18;
            this.f19261d = i11 + 7;
            return;
        }
        bArr[i11 + 6] = (byte) (((int) j18) | 128);
        long j19 = j11 >>> 49;
        if ((j19 & (-128)) == 0) {
            bArr[i11 + 7] = (byte) j19;
            this.f19261d = i11 + 8;
            return;
        }
        bArr[i11 + 7] = (byte) (((int) j19) | 128);
        long j21 = j11 >>> 56;
        if (((-128) & j21) == 0) {
            bArr[i11 + 8] = (byte) j21;
            this.f19261d = i11 + 9;
        } else {
            bArr[i11 + 8] = (byte) (((int) j21) | 128);
            bArr[i11 + 9] = (byte) (j11 >>> 63);
            this.f19261d = i11 + 10;
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m10712H() throws IOException {
        this.f19262e.write(this.f19259b, 0, this.f19261d);
        this.f19261d = 0;
    }

    /* JADX INFO: renamed from: I */
    public final void m10713I(int i11) throws IOException {
        if (this.f19260c - this.f19261d < i11) {
            m10712H();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m10714J(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f19261d;
        int i14 = this.f19260c;
        int i15 = i14 - i13;
        byte[] bArr2 = this.f19259b;
        if (i15 >= i12) {
            System.arraycopy(bArr, i11, bArr2, i13, i12);
            this.f19261d += i12;
            return;
        }
        System.arraycopy(bArr, i11, bArr2, i13, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f19261d = i14;
        m10712H();
        if (i17 > i14) {
            this.f19262e.write(bArr, i16, i17);
        } else {
            System.arraycopy(bArr, i16, bArr2, 0, i17);
            this.f19261d = i17;
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: h */
    public final int mo10662h() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: i */
    public final void mo10663i(byte b9) throws IOException {
        if (this.f19261d == this.f19260c) {
            m10712H();
        }
        int i11 = this.f19261d;
        this.f19259b[i11] = b9;
        this.f19261d = i11 + 1;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: j */
    public final void mo10664j(int i11, boolean z9) throws IOException {
        m10713I(11);
        m10709E(i11, 0);
        byte b9 = z9 ? (byte) 1 : (byte) 0;
        int i12 = this.f19261d;
        this.f19259b[i12] = b9;
        this.f19261d = i12 + 1;
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: k */
    public final void mo10665k(int i11, byte[] bArr) throws IOException {
        mo10680z(i11);
        m10714J(bArr, 0, i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: l */
    public final void mo10666l(int i11, AbstractC3458i abstractC3458i) throws IOException {
        mo10678x(i11, 2);
        mo10667m(abstractC3458i);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: m */
    public final void mo10667m(AbstractC3458i abstractC3458i) throws IOException {
        mo10680z(abstractC3458i.size());
        abstractC3458i.mo10530w(this);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: n */
    public final void mo10668n(int i11, int i12) throws IOException {
        m10713I(14);
        m10709E(i11, 5);
        m10707C(i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: o */
    public final void mo10669o(int i11) throws IOException {
        m10713I(4);
        m10707C(i11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: p */
    public final void mo10670p(int i11, long j11) throws IOException {
        m10713I(18);
        m10709E(i11, 1);
        m10708D(j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: q */
    public final void mo10671q(long j11) throws IOException {
        m10713I(8);
        m10708D(j11);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: r */
    public final void mo10672r(int i11, int i12) throws IOException {
        m10713I(20);
        m10709E(i11, 0);
        if (i12 >= 0) {
            m10710F(i12);
        } else {
            m10711G(i12);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: s */
    public final void mo10673s(int i11) throws IOException {
        if (i11 >= 0) {
            mo10680z(i11);
        } else {
            mo10660B(i11);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: t */
    public final void mo10674t(int i11, int i12, byte[] bArr) throws IOException {
        m10714J(bArr, i11, i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: u */
    public final void mo10675u(AbstractC3426a abstractC3426a) throws IOException {
        mo10680z(((AbstractC3455h0) abstractC3426a).mo10432b(null));
        abstractC3426a.mo10434d(this);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: v */
    public final void mo10676v(int i11, String str) throws IOException {
        mo10678x(i11, 2);
        mo10677w(str);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: w */
    public final void mo10677w(String str) throws IOException {
        int length = str.length() * 3;
        int iM10721f = AbstractC3490q.m10721f(length);
        int i11 = iM10721f + length;
        int i12 = this.f19260c;
        if (i11 > i12) {
            byte[] bArr = new byte[length];
            int iM10565l = AbstractC3465j2.f19225a.m10565l(str, bArr, 0, length);
            mo10680z(iM10565l);
            m10714J(bArr, 0, iM10565l);
            return;
        }
        if (i11 > i12 - this.f19261d) {
            m10712H();
        }
        int iM10721f2 = AbstractC3490q.m10721f(str.length());
        int i13 = this.f19261d;
        byte[] bArr2 = this.f19259b;
        try {
            if (iM10721f2 == iM10721f) {
                int i14 = i13 + iM10721f2;
                this.f19261d = i14;
                int iM10565l2 = AbstractC3465j2.f19225a.m10565l(str, bArr2, i14, i12 - i14);
                this.f19261d = i13;
                m10710F((iM10565l2 - i13) - iM10721f2);
                this.f19261d = iM10565l2;
            } else {
                C3453g2 c3453g2 = AbstractC3465j2.f19225a;
                int iMo10566n = c3453g2.mo10566n(str);
                m10710F(iMo10566n);
                this.f19261d = c3453g2.m10565l(str, bArr2, this.f19261d, iMo10566n);
            }
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new C0374l(e2);
        }
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: x */
    public final void mo10678x(int i11, int i12) throws IOException {
        mo10680z((i11 << 3) | i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: y */
    public final void mo10679y(int i11, int i12) throws IOException {
        m10713I(20);
        m10709E(i11, 0);
        m10710F(i12);
    }

    @Override // com.sec.spac.shaded.google.protobuf.AbstractC3490q
    /* JADX INFO: renamed from: z */
    public final void mo10680z(int i11) throws IOException {
        m10713I(5);
        m10710F(i11);
    }
}
