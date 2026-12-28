package p410qz;

import b50.AbstractC1064d;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import p334o2.C7783n;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qz.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C8759i extends AbstractC8792t {

    /* JADX INFO: renamed from: c */
    public static final C8735a f36655c = new C8735a(3, C8759i.class);

    /* JADX INFO: renamed from: d */
    public static final C8759i[] f36656d = new C8759i[16];

    /* JADX INFO: renamed from: a */
    public final byte[] f36657a;

    /* JADX INFO: renamed from: b */
    public final int f36658b;

    public C8759i(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f36657a = BigInteger.valueOf(i11).toByteArray();
        this.f36658b = 0;
    }

    /* JADX INFO: renamed from: B */
    public static C8759i m17973B(C8785q1 c8785q1) throws IOException {
        int iM18024d = c8785q1.m18024d();
        if (iM18024d > 1) {
            return new C8759i(c8785q1.m18026h());
        }
        if (iM18024d == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i11 = c8785q1.read();
        if (i11 >= 16) {
            return new C8759i(i11);
        }
        C8759i[] c8759iArr = f36656d;
        C8759i c8759i = c8759iArr[i11];
        if (c8759i != null) {
            return c8759i;
        }
        C8759i c8759i2 = new C8759i(i11);
        c8759iArr[i11] = c8759i2;
        return c8759i2;
    }

    /* JADX INFO: renamed from: C */
    public static C8759i m17974C(Object obj) {
        if (obj == null || (obj instanceof C8759i)) {
            return (C8759i) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: ".concat(obj.getClass().getName()));
        }
        try {
            return (C8759i) f36655c.m2702L0((byte[]) obj);
        } catch (Exception e2) {
            throw new IllegalArgumentException(AbstractC8471a.m17548i(e2, new StringBuilder("encoding error in getInstance: ")));
        }
    }

    /* JADX INFO: renamed from: D */
    public final int m17975D() {
        byte[] bArr = this.f36657a;
        int length = bArr.length;
        int i11 = this.f36658b;
        if (length - i11 <= 4) {
            return C8768l.m17995G(i11, -1, bArr);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        return AbstractC1064d.m2664y(this.f36657a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (abstractC8792t instanceof C8759i) {
            return Arrays.equals(this.f36657a, ((C8759i) abstractC8792t).f36657a);
        }
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: r */
    public final void mo17940r(C7783n c7783n, boolean z9) throws IOException {
        c7783n.m16465H(10, z9, this.f36657a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return false;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: v */
    public final int mo17942v(boolean z9) {
        return C7783n.m16457t(this.f36657a.length, z9);
    }

    public C8759i(byte[] bArr) {
        if (C8768l.m17996I(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        int i11 = 0;
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f36657a = bArr;
        int length = bArr.length - 1;
        while (i11 < length) {
            int i12 = i11 + 1;
            if (bArr[i11] != (bArr[i12] >> 7)) {
                break;
            } else {
                i11 = i12;
            }
        }
        this.f36658b = i11;
    }
}
