package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0374l;
import java.util.logging.Level;
import java.util.logging.Logger;
import p474u9.AbstractC10105e5;

/* JADX INFO: renamed from: com.google.protobuf.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1993u extends AbstractC10105e5 {

    /* JADX INFO: renamed from: b */
    public static final Logger f8112b = Logger.getLogger(AbstractC1993u.class.getName());

    /* JADX INFO: renamed from: c */
    public static final boolean f8113c = AbstractC1896la.f7808e;

    /* JADX INFO: renamed from: a */
    public C2001u7 f8114a;

    /* JADX INFO: renamed from: c */
    public static int m4635c(int i11) {
        return m4644l(i11) + 1;
    }

    /* JADX INFO: renamed from: d */
    public static int m4636d(int i11, ByteString byteString) {
        int iM4644l = m4644l(i11);
        int size = byteString.size();
        return m4645m(size) + size + iM4644l;
    }

    /* JADX INFO: renamed from: e */
    public static int m4637e(int i11, int i12) {
        return m4646n(i12) + m4644l(i11);
    }

    /* JADX INFO: renamed from: f */
    public static int m4638f(int i11, int i12) {
        return m4646n(i12) + m4644l(i11);
    }

    /* JADX INFO: renamed from: g */
    public static int m4639g(C1881k7 c1881k7) {
        int iMo3885k;
        if (c1881k7.f7744d != null) {
            iMo3885k = c1881k7.f7744d.size();
        } else {
            ByteString byteString = c1881k7.f7741a;
            if (byteString != null) {
                iMo3885k = byteString.size();
            } else {
                iMo3885k = c1881k7.f7743c != null ? c1881k7.f7743c.mo3885k() : 0;
            }
        }
        return m4645m(iMo3885k) + iMo3885k;
    }

    /* JADX INFO: renamed from: h */
    public static int m4640h(int i11, InterfaceC1870j8 interfaceC1870j8) {
        int iM4644l = m4644l(i11);
        int iMo3885k = interfaceC1870j8.mo3885k();
        return m4645m(iMo3885k) + iMo3885k + iM4644l;
    }

    /* JADX INFO: renamed from: i */
    public static int m4641i(int i11) {
        return m4645m((i11 >> 31) ^ (i11 << 1));
    }

    /* JADX INFO: renamed from: j */
    public static int m4642j(long j11) {
        return m4646n((j11 >> 63) ^ (j11 << 1));
    }

    /* JADX INFO: renamed from: k */
    public static int m4643k(String str) {
        int length;
        try {
            length = AbstractC1932oa.m4402c(str);
        } catch (C1920na unused) {
            length = str.getBytes(AbstractC2048y6.f8318a).length;
        }
        return m4645m(length) + length;
    }

    /* JADX INFO: renamed from: l */
    public static int m4644l(int i11) {
        return m4645m(i11 << 3);
    }

    /* JADX INFO: renamed from: m */
    public static int m4645m(int i11) {
        return (352 - (Integer.numberOfLeadingZeros(i11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: n */
    public static int m4646n(long j11) {
        return (640 - (Long.numberOfLeadingZeros(j11) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo4570A(int i11);

    /* JADX INFO: renamed from: B */
    public abstract void mo4571B(int i11, InterfaceC1870j8 interfaceC1870j8);

    /* JADX INFO: renamed from: C */
    public abstract void mo4572C(int i11, InterfaceC1870j8 interfaceC1870j8, InterfaceC1835g9 interfaceC1835g9);

    /* JADX INFO: renamed from: D */
    public abstract void mo4573D(InterfaceC1870j8 interfaceC1870j8);

    /* JADX INFO: renamed from: E */
    public abstract void mo4574E(int i11, InterfaceC1870j8 interfaceC1870j8);

    /* JADX INFO: renamed from: F */
    public abstract void mo4575F(int i11, ByteString byteString);

    /* JADX INFO: renamed from: G */
    public abstract void mo4576G(int i11, String str);

    /* JADX INFO: renamed from: H */
    public abstract void mo4577H(String str);

    /* JADX INFO: renamed from: I */
    public abstract void mo4578I(int i11, int i12);

    /* JADX INFO: renamed from: J */
    public abstract void mo4579J(int i11, int i12);

    /* JADX INFO: renamed from: K */
    public abstract void mo4580K(int i11);

    /* JADX INFO: renamed from: L */
    public abstract void mo4581L(int i11, long j11);

    /* JADX INFO: renamed from: M */
    public abstract void mo4582M(long j11);

    /* JADX INFO: renamed from: b */
    public final void m4647b() {
        if (mo4585p() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m4648o(String str, C1920na c1920na) throws C0374l {
        f8112b.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c1920na);
        byte[] bytes = str.getBytes(AbstractC2048y6.f8318a);
        try {
            mo4580K(bytes.length);
            mo4584a(0, bytes.length, bytes);
        } catch (IndexOutOfBoundsException e2) {
            throw new C0374l(e2);
        }
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo4585p();

    /* JADX INFO: renamed from: q */
    public abstract void mo4586q(byte b9);

    /* JADX INFO: renamed from: r */
    public abstract void mo4587r(int i11, boolean z9);

    /* JADX INFO: renamed from: s */
    public abstract void mo4588s(int i11, byte[] bArr);

    /* JADX INFO: renamed from: t */
    public abstract void mo4589t(int i11, ByteString byteString);

    /* JADX INFO: renamed from: u */
    public abstract void mo4590u(ByteString byteString);

    /* JADX INFO: renamed from: v */
    public abstract void mo4591v(int i11, int i12);

    /* JADX INFO: renamed from: w */
    public abstract void mo4592w(int i11);

    /* JADX INFO: renamed from: x */
    public abstract void mo4593x(int i11, long j11);

    /* JADX INFO: renamed from: y */
    public abstract void mo4594y(long j11);

    /* JADX INFO: renamed from: z */
    public abstract void mo4595z(int i11, int i12);
}
