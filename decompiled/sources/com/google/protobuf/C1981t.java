package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.protobuf.t */
/* JADX INFO: loaded from: classes.dex */
public final class C1981t extends AbstractC1993u {

    /* JADX INFO: renamed from: d */
    public final byte[] f8085d;

    /* JADX INFO: renamed from: e */
    public final int f8086e;

    /* JADX INFO: renamed from: f */
    public int f8087f;

    /* JADX INFO: renamed from: g */
    public final OutputStream f8088g;

    public C1981t(OutputStream outputStream, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int iMax = Math.max(i11, 20);
        this.f8085d = new byte[iMax];
        this.f8086e = iMax;
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f8088g = outputStream;
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: A */
    public final void mo4570A(int i11) {
        if (i11 >= 0) {
            mo4580K(i11);
        } else {
            mo4582M(i11);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: B */
    public final void mo4571B(int i11, InterfaceC1870j8 interfaceC1870j8) {
        mo4578I(i11, 2);
        mo4573D(interfaceC1870j8);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: C */
    public final void mo4572C(int i11, InterfaceC1870j8 interfaceC1870j8, InterfaceC1835g9 interfaceC1835g9) {
        mo4578I(i11, 2);
        mo4580K(((AbstractC1801e) interfaceC1870j8).mo3995j(interfaceC1835g9));
        interfaceC1835g9.mo4055e(interfaceC1870j8, this.f8114a);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: D */
    public final void mo4573D(InterfaceC1870j8 interfaceC1870j8) {
        mo4580K(interfaceC1870j8.mo3885k());
        interfaceC1870j8.mo3884f(this);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: E */
    public final void mo4574E(int i11, InterfaceC1870j8 interfaceC1870j8) {
        mo4578I(1, 3);
        mo4579J(2, i11);
        mo4571B(3, interfaceC1870j8);
        mo4578I(1, 4);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: F */
    public final void mo4575F(int i11, ByteString byteString) {
        mo4578I(1, 3);
        mo4579J(2, i11);
        mo4589t(3, byteString);
        mo4578I(1, 4);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: G */
    public final void mo4576G(int i11, String str) throws IOException {
        mo4578I(i11, 2);
        mo4577H(str);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: H */
    public final void mo4577H(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iM4645m = AbstractC1993u.m4645m(length);
            int i11 = iM4645m + length;
            int i12 = this.f8086e;
            if (i11 > i12) {
                byte[] bArr = new byte[length];
                int iM4314c = AbstractC1932oa.f7904a.m4314c(str, bArr, 0, length);
                mo4580K(iM4314c);
                m4621U(bArr, 0, iM4314c);
                return;
            }
            if (i11 > i12 - this.f8087f) {
                m4619S();
            }
            int iM4645m2 = AbstractC1993u.m4645m(str.length());
            int i13 = this.f8087f;
            byte[] bArr2 = this.f8085d;
            try {
                try {
                    if (iM4645m2 == iM4645m) {
                        int i14 = i13 + iM4645m2;
                        this.f8087f = i14;
                        int iM4314c2 = AbstractC1932oa.f7904a.m4314c(str, bArr2, i14, i12 - i14);
                        this.f8087f = i13;
                        m4617Q((iM4314c2 - i13) - iM4645m2);
                        this.f8087f = iM4314c2;
                    } else {
                        int iM4402c = AbstractC1932oa.m4402c(str);
                        m4617Q(iM4402c);
                        this.f8087f = AbstractC1932oa.f7904a.m4314c(str, bArr2, this.f8087f, iM4402c);
                    }
                } catch (C1920na e2) {
                    this.f8087f = i13;
                    throw e2;
                }
            } catch (ArrayIndexOutOfBoundsException e11) {
                throw new C0374l(e11);
            }
        } catch (C1920na e12) {
            m4648o(str, e12);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: I */
    public final void mo4578I(int i11, int i12) {
        mo4580K((i11 << 3) | i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: J */
    public final void mo4579J(int i11, int i12) {
        m4620T(20);
        m4616P(i11, 0);
        m4617Q(i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: K */
    public final void mo4580K(int i11) {
        m4620T(5);
        m4617Q(i11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: L */
    public final void mo4581L(int i11, long j11) {
        m4620T(20);
        m4616P(i11, 0);
        m4618R(j11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: M */
    public final void mo4582M(long j11) {
        m4620T(10);
        m4618R(j11);
    }

    /* JADX INFO: renamed from: N */
    public final void m4614N(int i11) {
        int i12 = this.f8087f;
        int i13 = i12 + 1;
        this.f8087f = i13;
        byte b9 = (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER);
        byte[] bArr = this.f8085d;
        bArr[i12] = b9;
        int i14 = i12 + 2;
        this.f8087f = i14;
        bArr[i13] = (byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
        int i15 = i12 + 3;
        this.f8087f = i15;
        bArr[i14] = (byte) ((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
        this.f8087f = i12 + 4;
        bArr[i15] = (byte) ((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: O */
    public final void m4615O(long j11) {
        int i11 = this.f8087f;
        int i12 = i11 + 1;
        this.f8087f = i12;
        byte[] bArr = this.f8085d;
        bArr[i11] = (byte) (j11 & 255);
        int i13 = i11 + 2;
        this.f8087f = i13;
        bArr[i12] = (byte) ((j11 >> 8) & 255);
        int i14 = i11 + 3;
        this.f8087f = i14;
        bArr[i13] = (byte) ((j11 >> 16) & 255);
        int i15 = i11 + 4;
        this.f8087f = i15;
        bArr[i14] = (byte) (255 & (j11 >> 24));
        int i16 = i11 + 5;
        this.f8087f = i16;
        bArr[i15] = (byte) (((int) (j11 >> 32)) & ScoverState.TYPE_NFC_SMART_COVER);
        int i17 = i11 + 6;
        this.f8087f = i17;
        bArr[i16] = (byte) (((int) (j11 >> 40)) & ScoverState.TYPE_NFC_SMART_COVER);
        int i18 = i11 + 7;
        this.f8087f = i18;
        bArr[i17] = (byte) (((int) (j11 >> 48)) & ScoverState.TYPE_NFC_SMART_COVER);
        this.f8087f = i11 + 8;
        bArr[i18] = (byte) (((int) (j11 >> 56)) & ScoverState.TYPE_NFC_SMART_COVER);
    }

    /* JADX INFO: renamed from: P */
    public final void m4616P(int i11, int i12) {
        m4617Q((i11 << 3) | i12);
    }

    /* JADX INFO: renamed from: Q */
    public final void m4617Q(int i11) {
        boolean z9 = AbstractC1993u.f8113c;
        byte[] bArr = this.f8085d;
        if (z9) {
            while ((i11 & (-128)) != 0) {
                int i12 = this.f8087f;
                this.f8087f = i12 + 1;
                AbstractC1896la.m4295k(bArr, i12, (byte) ((i11 | 128) & ScoverState.TYPE_NFC_SMART_COVER));
                i11 >>>= 7;
            }
            int i13 = this.f8087f;
            this.f8087f = i13 + 1;
            AbstractC1896la.m4295k(bArr, i13, (byte) i11);
            return;
        }
        while ((i11 & (-128)) != 0) {
            int i14 = this.f8087f;
            this.f8087f = i14 + 1;
            bArr[i14] = (byte) ((i11 | 128) & ScoverState.TYPE_NFC_SMART_COVER);
            i11 >>>= 7;
        }
        int i15 = this.f8087f;
        this.f8087f = i15 + 1;
        bArr[i15] = (byte) i11;
    }

    /* JADX INFO: renamed from: R */
    public final void m4618R(long j11) {
        boolean z9 = AbstractC1993u.f8113c;
        byte[] bArr = this.f8085d;
        if (z9) {
            while ((j11 & (-128)) != 0) {
                int i11 = this.f8087f;
                this.f8087f = i11 + 1;
                AbstractC1896la.m4295k(bArr, i11, (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER));
                j11 >>>= 7;
            }
            int i12 = this.f8087f;
            this.f8087f = i12 + 1;
            AbstractC1896la.m4295k(bArr, i12, (byte) j11);
            return;
        }
        while ((j11 & (-128)) != 0) {
            int i13 = this.f8087f;
            this.f8087f = i13 + 1;
            bArr[i13] = (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER);
            j11 >>>= 7;
        }
        int i14 = this.f8087f;
        this.f8087f = i14 + 1;
        bArr[i14] = (byte) j11;
    }

    /* JADX INFO: renamed from: S */
    public final void m4619S() {
        this.f8088g.write(this.f8085d, 0, this.f8087f);
        this.f8087f = 0;
    }

    /* JADX INFO: renamed from: T */
    public final void m4620T(int i11) {
        if (this.f8086e - this.f8087f < i11) {
            m4619S();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m4621U(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f8087f;
        int i14 = this.f8086e;
        int i15 = i14 - i13;
        byte[] bArr2 = this.f8085d;
        if (i15 >= i12) {
            System.arraycopy(bArr, i11, bArr2, i13, i12);
            this.f8087f += i12;
            return;
        }
        System.arraycopy(bArr, i11, bArr2, i13, i15);
        int i16 = i11 + i15;
        int i17 = i12 - i15;
        this.f8087f = i14;
        m4619S();
        if (i17 > i14) {
            this.f8088g.write(bArr, i16, i17);
        } else {
            System.arraycopy(bArr, i16, bArr2, 0, i17);
            this.f8087f = i17;
        }
    }

    @Override // p474u9.AbstractC10105e5
    /* JADX INFO: renamed from: a */
    public final void mo4584a(int i11, int i12, byte[] bArr) throws IOException {
        m4621U(bArr, i11, i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: p */
    public final int mo4585p() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: q */
    public final void mo4586q(byte b9) {
        if (this.f8087f == this.f8086e) {
            m4619S();
        }
        int i11 = this.f8087f;
        this.f8087f = i11 + 1;
        this.f8085d[i11] = b9;
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: r */
    public final void mo4587r(int i11, boolean z9) {
        m4620T(11);
        m4616P(i11, 0);
        byte b9 = z9 ? (byte) 1 : (byte) 0;
        int i12 = this.f8087f;
        this.f8087f = i12 + 1;
        this.f8085d[i12] = b9;
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: s */
    public final void mo4588s(int i11, byte[] bArr) throws IOException {
        mo4580K(i11);
        m4621U(bArr, 0, i11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: t */
    public final void mo4589t(int i11, ByteString byteString) {
        mo4578I(i11, 2);
        mo4590u(byteString);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: u */
    public final void mo4590u(ByteString byteString) {
        mo4580K(byteString.size());
        byteString.mo3838F(this);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: v */
    public final void mo4591v(int i11, int i12) {
        m4620T(14);
        m4616P(i11, 5);
        m4614N(i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: w */
    public final void mo4592w(int i11) {
        m4620T(4);
        m4614N(i11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: x */
    public final void mo4593x(int i11, long j11) {
        m4620T(18);
        m4616P(i11, 1);
        m4615O(j11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: y */
    public final void mo4594y(long j11) {
        m4620T(8);
        m4615O(j11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: z */
    public final void mo4595z(int i11, int i12) {
        m4620T(20);
        m4616P(i11, 0);
        if (i12 >= 0) {
            m4617Q(i12);
        } else {
            m4618R(i12);
        }
    }
}
