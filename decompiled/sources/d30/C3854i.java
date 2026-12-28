package d30;

import b50.AbstractC1064d;
import h00.InterfaceC5263v;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.WeakHashMap;
import p004a3.AbstractC0073a;
import p080d1.C3705k;
import p115e8.C4208e;
import p410qz.C8783q;
import p474u9.AbstractC10150i6;
import p474u9.AbstractC10226p6;
import p474u9.AbstractC10256s6;

/* JADX INFO: renamed from: d30.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3854i extends AbstractC3852g {

    /* JADX INFO: renamed from: X */
    public static final C3853h f20396X;

    /* JADX INFO: renamed from: Y */
    public static final C3853h[] f20397Y;

    /* JADX INFO: renamed from: H */
    public final int f20398H;

    /* JADX INFO: renamed from: L */
    public final InterfaceC5263v f20399L;

    /* JADX INFO: renamed from: M */
    public int f20400M;

    /* JADX INFO: renamed from: Q */
    public C3855j f20401Q;

    /* JADX INFO: renamed from: b */
    public final byte[] f20402b;

    /* JADX INFO: renamed from: c */
    public final C3857l f20403c;

    /* JADX INFO: renamed from: d */
    public final C3850e f20404d;

    /* JADX INFO: renamed from: e */
    public final int f20405e;

    /* JADX INFO: renamed from: f */
    public final byte[] f20406f;

    /* JADX INFO: renamed from: s */
    public final WeakHashMap f20407s;

    static {
        C3853h c3853h = new C3853h(1);
        f20396X = c3853h;
        C3853h[] c3853hArr = new C3853h[129];
        f20397Y = c3853hArr;
        c3853hArr[1] = c3853h;
        int i11 = 2;
        while (true) {
            C3853h[] c3853hArr2 = f20397Y;
            if (i11 >= c3853hArr2.length) {
                return;
            }
            c3853hArr2[i11] = new C3853h(i11);
            i11++;
        }
    }

    public C3854i(C3857l c3857l, C3850e c3850e, int i11, byte[] bArr, int i12, byte[] bArr2) {
        super(true);
        this.f20403c = c3857l;
        this.f20404d = c3850e;
        this.f20400M = i11;
        this.f20402b = AbstractC1064d.m2647h(bArr);
        this.f20405e = i12;
        this.f20406f = AbstractC1064d.m2647h(bArr2);
        this.f20398H = 1 << (c3857l.f20419c + 1);
        this.f20407s = new WeakHashMap();
        this.f20399L = AbstractC10150i6.m19394a(c3857l.f20418b, c3857l.f20420d);
    }

    /* JADX INFO: renamed from: e */
    public static C3854i m11233e(Object obj) throws Throwable {
        Throwable th2;
        if (obj instanceof C3854i) {
            return (C3854i) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("expected version 0 lms private key");
            }
            C3857l c3857l = (C3857l) C3857l.f20416e.get(Integer.valueOf(dataInputStream.readInt()));
            C3850e c3850e = (C3850e) C3850e.f20385g.get(Integer.valueOf(dataInputStream.readInt()));
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i11 = dataInputStream.readInt();
            int i12 = dataInputStream.readInt();
            int i13 = dataInputStream.readInt();
            if (i13 < 0) {
                throw new IllegalStateException("secret length less than zero");
            }
            if (i13 <= dataInputStream.available()) {
                byte[] bArr2 = new byte[i13];
                dataInputStream.readFully(bArr2);
                return new C3854i(c3857l, c3850e, i11, bArr, i12, bArr2);
            }
            throw new IOException("secret length exceeded " + dataInputStream.available());
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m11233e(AbstractC10256s6.m19524a((InputStream) obj));
            }
            throw new IllegalArgumentException(AbstractC0073a.m158j(obj, "cannot parse "));
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                C3854i c3854iM11233e = m11233e(dataInputStream3);
                dataInputStream3.close();
                return c3854iM11233e;
            } catch (Throwable th3) {
                th2 = th3;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th2;
                }
                dataInputStream2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final byte[] m11234a(int i11) {
        int i12;
        int i13 = 1;
        int i14 = 1 << this.f20403c.f20419c;
        byte[] bArr = this.f20402b;
        InterfaceC5263v interfaceC5263v = this.f20399L;
        if (i11 < i14) {
            int i15 = i11 * 2;
            byte[] bArrM11235b = m11235b(i15);
            byte[] bArrM11235b2 = m11235b(i15 + 1);
            byte[] bArrM2647h = AbstractC1064d.m2647h(bArr);
            interfaceC5263v.mo11227e(0, bArrM2647h.length, bArrM2647h);
            AbstractC10226p6.m19489a(i11, interfaceC5263v);
            interfaceC5263v.mo11226d((byte) 16777091);
            interfaceC5263v.mo11226d((byte) (-31869));
            interfaceC5263v.mo11227e(0, bArrM11235b.length, bArrM11235b);
            interfaceC5263v.mo11227e(0, bArrM11235b2.length, bArrM11235b2);
            byte[] bArr2 = new byte[interfaceC5263v.mo11228i()];
            interfaceC5263v.mo11225c(0, bArr2);
            return bArr2;
        }
        byte[] bArrM2647h2 = AbstractC1064d.m2647h(bArr);
        interfaceC5263v.mo11227e(0, bArrM2647h2.length, bArrM2647h2);
        AbstractC10226p6.m19489a(i11, interfaceC5263v);
        interfaceC5263v.mo11226d((byte) 16777090);
        interfaceC5263v.mo11226d((byte) (-32126));
        byte[] bArrM2647h3 = AbstractC1064d.m2647h(bArr);
        int i16 = i11 - i14;
        byte[] bArrM2647h4 = AbstractC1064d.m2647h(this.f20406f);
        C3850e c3850e = this.f20404d;
        InterfaceC5263v interfaceC5263vM19395b = AbstractC10150i6.m19395b(c3850e);
        C8783q c8783q = c3850e.f20391f;
        int i17 = c3850e.f20387b;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bArrM2647h3);
            byte b9 = (byte) (i16 >>> 24);
            byteArrayOutputStream.write(b9);
            byte b11 = (byte) (i16 >>> 16);
            byteArrayOutputStream.write(b11);
            byte b12 = (byte) (i16 >>> 8);
            byteArrayOutputStream.write(b12);
            byte b13 = (byte) i16;
            byteArrayOutputStream.write(b13);
            byteArrayOutputStream.write((byte) 128);
            byteArrayOutputStream.write((byte) 32896);
            while (true) {
                i12 = i13;
                if (byteArrayOutputStream.size() >= 22) {
                    break;
                }
                byteArrayOutputStream.write(0);
                i13 = i12;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            interfaceC5263vM19395b.mo11227e(0, byteArray.length, byteArray);
            InterfaceC5263v interfaceC5263vM19394a = AbstractC10150i6.m19394a(i17, c8783q);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream2.write(bArrM2647h3);
                byteArrayOutputStream2.write(b9);
                byteArrayOutputStream2.write(b11);
                byteArrayOutputStream2.write(b12);
                byteArrayOutputStream2.write(b13);
                int iMo11228i = interfaceC5263vM19394a.mo11228i() + 23;
                while (byteArrayOutputStream2.size() < iMo11228i) {
                    byteArrayOutputStream2.write(0);
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                C3705k c3705k = new C3705k(bArrM2647h3, bArrM2647h4, AbstractC10150i6.m19394a(i17, c8783q));
                c3705k.f19835a = i16;
                c3705k.f19836b = 0;
                int i18 = c3850e.f20389d;
                int i19 = (i12 << c3850e.f20388c) - 1;
                int i21 = 0;
                while (i21 < i18) {
                    c3705k.m10952g(23, i21 < i18 + (-1) ? i12 : 0, byteArray2);
                    AbstractC1064d.m2634V((short) i21, byteArray2, 20);
                    for (int i22 = 0; i22 < i19; i22++) {
                        byteArray2[22] = (byte) i22;
                        interfaceC5263vM19394a.mo11227e(0, byteArray2.length, byteArray2);
                        interfaceC5263vM19394a.mo11225c(23, byteArray2);
                    }
                    interfaceC5263vM19395b.mo11227e(23, i17, byteArray2);
                    i21++;
                }
                int iMo11228i2 = interfaceC5263vM19395b.mo11228i();
                byte[] bArr3 = new byte[iMo11228i2];
                interfaceC5263vM19395b.mo11225c(0, bArr3);
                interfaceC5263v.mo11227e(0, iMo11228i2, bArr3);
                byte[] bArr4 = new byte[interfaceC5263v.mo11228i()];
                interfaceC5263v.mo11225c(0, bArr4);
                return bArr4;
            } catch (Exception e2) {
                throw new RuntimeException(e2.getMessage(), e2);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11.getMessage(), e11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m11235b(int i11) {
        if (i11 < this.f20398H) {
            return m11236c(i11 < 129 ? f20397Y[i11] : new C3853h(i11));
        }
        return m11234a(i11);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m11236c(C3853h c3853h) {
        synchronized (this.f20407s) {
            try {
                byte[] bArr = (byte[]) this.f20407s.get(c3853h);
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrM11234a = m11234a(c3853h.f20395a);
                this.f20407s.put(c3853h, bArrM11234a);
                return bArrM11234a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized int m11237d() {
        return this.f20400M;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C3854i.class != obj.getClass()) {
            return false;
        }
        C3854i c3854i = (C3854i) obj;
        C3850e c3850e = c3854i.f20404d;
        C3857l c3857l = c3854i.f20403c;
        if (this.f20400M != c3854i.f20400M || this.f20405e != c3854i.f20405e || !Arrays.equals(this.f20402b, c3854i.f20402b)) {
            return false;
        }
        C3857l c3857l2 = this.f20403c;
        if (c3857l2 == null ? c3857l != null : !c3857l2.equals(c3857l)) {
            return false;
        }
        C3850e c3850e2 = this.f20404d;
        if (c3850e2 == null ? c3850e == null : c3850e2.equals(c3850e)) {
            return AbstractC1064d.m2657r(this.f20406f, c3854i.f20406f);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final C3855j m11238f() {
        C3855j c3855j;
        synchronized (this) {
            try {
                if (this.f20401Q == null) {
                    this.f20401Q = new C3855j(this.f20403c, this.f20404d, m11236c(f20396X), this.f20402b);
                }
                c3855j = this.f20401Q;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3855j;
    }

    @Override // b50.InterfaceC1063c
    public final byte[] getEncoded() {
        C4208e c4208e = new C4208e(7);
        c4208e.m11672d0(0);
        c4208e.m11672d0(this.f20403c.f20417a);
        c4208e.m11672d0(this.f20404d.f20386a);
        c4208e.m11655I(this.f20402b);
        c4208e.m11672d0(this.f20400M);
        c4208e.m11672d0(this.f20405e);
        byte[] bArr = this.f20406f;
        c4208e.m11672d0(bArr.length);
        c4208e.m11655I(bArr);
        return ((ByteArrayOutputStream) c4208e.f21324b).toByteArray();
    }

    public final int hashCode() {
        return m11238f().hashCode();
    }
}
