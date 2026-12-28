package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.sdk.cover.ScoverState;

/* JADX INFO: renamed from: com.google.protobuf.s */
/* JADX INFO: loaded from: classes.dex */
public final class C1969s extends AbstractC1993u {

    /* JADX INFO: renamed from: d */
    public final byte[] f8051d;

    /* JADX INFO: renamed from: e */
    public final int f8052e;

    /* JADX INFO: renamed from: f */
    public int f8053f;

    public C1969s(int i11, int i12, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i13 = i11 + i12;
        if ((i11 | i12 | (bArr.length - i13)) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        this.f8051d = bArr;
        this.f8053f = i11;
        this.f8052e = i13;
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: A */
    public final void mo4570A(int i11) throws C0374l {
        if (i11 >= 0) {
            mo4580K(i11);
        } else {
            mo4582M(i11);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: B */
    public final void mo4571B(int i11, InterfaceC1870j8 interfaceC1870j8) throws C0374l {
        mo4578I(i11, 2);
        mo4573D(interfaceC1870j8);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: C */
    public final void mo4572C(int i11, InterfaceC1870j8 interfaceC1870j8, InterfaceC1835g9 interfaceC1835g9) throws C0374l {
        mo4578I(i11, 2);
        mo4580K(((AbstractC1801e) interfaceC1870j8).mo3995j(interfaceC1835g9));
        interfaceC1835g9.mo4055e(interfaceC1870j8, this.f8114a);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: D */
    public final void mo4573D(InterfaceC1870j8 interfaceC1870j8) throws C0374l {
        mo4580K(interfaceC1870j8.mo3885k());
        interfaceC1870j8.mo3884f(this);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: E */
    public final void mo4574E(int i11, InterfaceC1870j8 interfaceC1870j8) throws C0374l {
        mo4578I(1, 3);
        mo4579J(2, i11);
        mo4571B(3, interfaceC1870j8);
        mo4578I(1, 4);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: F */
    public final void mo4575F(int i11, ByteString byteString) throws C0374l {
        mo4578I(1, 3);
        mo4579J(2, i11);
        mo4589t(3, byteString);
        mo4578I(1, 4);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: G */
    public final void mo4576G(int i11, String str) throws C0374l {
        mo4578I(i11, 2);
        mo4577H(str);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: H */
    public final void mo4577H(String str) throws C0374l {
        int i11 = this.f8053f;
        try {
            int iM4645m = AbstractC1993u.m4645m(str.length() * 3);
            int iM4645m2 = AbstractC1993u.m4645m(str.length());
            byte[] bArr = this.f8051d;
            if (iM4645m2 != iM4645m) {
                mo4580K(AbstractC1932oa.m4402c(str));
                this.f8053f = AbstractC1932oa.f7904a.m4314c(str, bArr, this.f8053f, mo4585p());
                return;
            }
            int i12 = i11 + iM4645m2;
            this.f8053f = i12;
            int iM4314c = AbstractC1932oa.f7904a.m4314c(str, bArr, i12, mo4585p());
            this.f8053f = i11;
            mo4580K((iM4314c - i11) - iM4645m2);
            this.f8053f = iM4314c;
        } catch (C1920na e2) {
            this.f8053f = i11;
            m4648o(str, e2);
        } catch (IndexOutOfBoundsException e11) {
            throw new C0374l(e11);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: I */
    public final void mo4578I(int i11, int i12) throws C0374l {
        mo4580K((i11 << 3) | i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: J */
    public final void mo4579J(int i11, int i12) throws C0374l {
        mo4578I(i11, 0);
        mo4580K(i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: K */
    public final void mo4580K(int i11) throws C0374l {
        while (true) {
            int i12 = i11 & (-128);
            byte[] bArr = this.f8051d;
            if (i12 == 0) {
                int i13 = this.f8053f;
                this.f8053f = i13 + 1;
                bArr[i13] = (byte) i11;
                return;
            } else {
                try {
                    int i14 = this.f8053f;
                    this.f8053f = i14 + 1;
                    bArr[i14] = (byte) ((i11 | 128) & ScoverState.TYPE_NFC_SMART_COVER);
                    i11 >>>= 7;
                } catch (IndexOutOfBoundsException e2) {
                    throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
                }
            }
            throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: L */
    public final void mo4581L(int i11, long j11) throws C0374l {
        mo4578I(i11, 0);
        mo4582M(j11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: M */
    public final void mo4582M(long j11) throws C0374l {
        boolean z9 = AbstractC1993u.f8113c;
        byte[] bArr = this.f8051d;
        if (z9 && mo4585p() >= 10) {
            while ((j11 & (-128)) != 0) {
                int i11 = this.f8053f;
                this.f8053f = i11 + 1;
                AbstractC1896la.m4295k(bArr, i11, (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER));
                j11 >>>= 7;
            }
            int i12 = this.f8053f;
            this.f8053f = i12 + 1;
            AbstractC1896la.m4295k(bArr, i12, (byte) j11);
            return;
        }
        while ((j11 & (-128)) != 0) {
            try {
                int i13 = this.f8053f;
                this.f8053f = i13 + 1;
                bArr[i13] = (byte) ((((int) j11) | 128) & ScoverState.TYPE_NFC_SMART_COVER);
                j11 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
            }
        }
        int i14 = this.f8053f;
        this.f8053f = i14 + 1;
        bArr[i14] = (byte) j11;
    }

    /* JADX INFO: renamed from: N */
    public final void m4583N(byte[] bArr, int i11, int i12) throws C0374l {
        try {
            System.arraycopy(bArr, i11, this.f8051d, this.f8053f, i12);
            this.f8053f += i12;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), Integer.valueOf(i12)), e2);
        }
    }

    @Override // p474u9.AbstractC10105e5
    /* JADX INFO: renamed from: a */
    public final void mo4584a(int i11, int i12, byte[] bArr) throws C0374l {
        m4583N(bArr, i11, i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: p */
    public final int mo4585p() {
        return this.f8052e - this.f8053f;
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: q */
    public final void mo4586q(byte b9) throws C0374l {
        try {
            byte[] bArr = this.f8051d;
            int i11 = this.f8053f;
            this.f8053f = i11 + 1;
            bArr[i11] = b9;
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: r */
    public final void mo4587r(int i11, boolean z9) throws C0374l {
        mo4578I(i11, 0);
        mo4586q(z9 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: s */
    public final void mo4588s(int i11, byte[] bArr) throws C0374l {
        mo4580K(i11);
        m4583N(bArr, 0, i11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: t */
    public final void mo4589t(int i11, ByteString byteString) throws C0374l {
        mo4578I(i11, 2);
        mo4590u(byteString);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: u */
    public final void mo4590u(ByteString byteString) throws C0374l {
        mo4580K(byteString.size());
        byteString.mo3838F(this);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: v */
    public final void mo4591v(int i11, int i12) throws C0374l {
        mo4578I(i11, 5);
        mo4592w(i12);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: w */
    public final void mo4592w(int i11) throws C0374l {
        try {
            byte[] bArr = this.f8051d;
            int i12 = this.f8053f;
            int i13 = i12 + 1;
            this.f8053f = i13;
            bArr[i12] = (byte) (i11 & ScoverState.TYPE_NFC_SMART_COVER);
            int i14 = i12 + 2;
            this.f8053f = i14;
            bArr[i13] = (byte) ((i11 >> 8) & ScoverState.TYPE_NFC_SMART_COVER);
            int i15 = i12 + 3;
            this.f8053f = i15;
            bArr[i14] = (byte) ((i11 >> 16) & ScoverState.TYPE_NFC_SMART_COVER);
            this.f8053f = i12 + 4;
            bArr[i15] = (byte) ((i11 >> 24) & ScoverState.TYPE_NFC_SMART_COVER);
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: x */
    public final void mo4593x(int i11, long j11) throws C0374l {
        mo4578I(i11, 1);
        mo4594y(j11);
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: y */
    public final void mo4594y(long j11) throws C0374l {
        try {
            byte[] bArr = this.f8051d;
            int i11 = this.f8053f;
            int i12 = i11 + 1;
            this.f8053f = i12;
            bArr[i11] = (byte) (((int) j11) & ScoverState.TYPE_NFC_SMART_COVER);
            int i13 = i11 + 2;
            this.f8053f = i13;
            bArr[i12] = (byte) (((int) (j11 >> 8)) & ScoverState.TYPE_NFC_SMART_COVER);
            int i14 = i11 + 3;
            this.f8053f = i14;
            bArr[i13] = (byte) (((int) (j11 >> 16)) & ScoverState.TYPE_NFC_SMART_COVER);
            int i15 = i11 + 4;
            this.f8053f = i15;
            bArr[i14] = (byte) (((int) (j11 >> 24)) & ScoverState.TYPE_NFC_SMART_COVER);
            int i16 = i11 + 5;
            this.f8053f = i16;
            bArr[i15] = (byte) (((int) (j11 >> 32)) & ScoverState.TYPE_NFC_SMART_COVER);
            int i17 = i11 + 6;
            this.f8053f = i17;
            bArr[i16] = (byte) (((int) (j11 >> 40)) & ScoverState.TYPE_NFC_SMART_COVER);
            int i18 = i11 + 7;
            this.f8053f = i18;
            bArr[i17] = (byte) (((int) (j11 >> 48)) & ScoverState.TYPE_NFC_SMART_COVER);
            this.f8053f = i11 + 8;
            bArr[i18] = (byte) (((int) (j11 >> 56)) & ScoverState.TYPE_NFC_SMART_COVER);
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f8053f), Integer.valueOf(this.f8052e), 1), e2);
        }
    }

    @Override // com.google.protobuf.AbstractC1993u
    /* JADX INFO: renamed from: z */
    public final void mo4595z(int i11, int i12) throws C0374l {
        mo4578I(i11, 0);
        mo4570A(i12);
    }
}
