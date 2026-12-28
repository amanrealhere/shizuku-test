package p227iz;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p253jz.AbstractC6247b;

/* JADX INFO: renamed from: iz.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C5921v extends C5909j {

    /* JADX INFO: renamed from: e */
    public final transient byte[][] f26553e;

    /* JADX INFO: renamed from: f */
    public final transient int[] f26554f;

    public C5921v(byte[][] bArr, int[] iArr) {
        super(C5909j.f26513d.f26514a);
        this.f26553e = bArr;
        this.f26554f = iArr;
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: a */
    public final String mo13544a() {
        throw null;
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: b */
    public final C5909j mo13545b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f26553e;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int[] iArr = this.f26554f;
            int i13 = iArr[length + i11];
            int i14 = iArr[i11];
            messageDigest.update(bArr[i11], i13, i14 - i12);
            i11++;
            i12 = i14;
        }
        byte[] bArrDigest = messageDigest.digest();
        AbstractC6405j.m14275c(bArrDigest);
        return new C5909j(bArrDigest);
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: c */
    public final int mo13546c() {
        return this.f26554f[this.f26553e.length - 1];
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: d */
    public final String mo13547d() {
        return new C5909j(mo13553k()).mo13547d();
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: e */
    public final byte[] mo13548e() {
        return mo13553k();
    }

    @Override // p227iz.C5909j
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C5909j)) {
            return false;
        }
        C5909j c5909j = (C5909j) obj;
        return c5909j.mo13546c() == mo13546c() && mo13550h(c5909j, mo13546c());
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: f */
    public final byte mo13549f(int i11) {
        byte[][] bArr = this.f26553e;
        int length = bArr.length - 1;
        int[] iArr = this.f26554f;
        AbstractC5901b.m13494d(iArr[length], i11, 1L);
        int iM14077b = AbstractC6247b.m14077b(this, i11);
        return bArr[iM14077b][(i11 - (iM14077b == 0 ? 0 : iArr[iM14077b - 1])) + iArr[bArr.length + iM14077b]];
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: h */
    public final boolean mo13550h(C5909j other, int i11) {
        AbstractC6405j.m14278f(other, "other");
        if (mo13546c() - i11 >= 0) {
            int iM14077b = AbstractC6247b.m14077b(this, 0);
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int[] iArr = this.f26554f;
                int i14 = iM14077b == 0 ? 0 : iArr[iM14077b - 1];
                int i15 = iArr[iM14077b] - i14;
                byte[][] bArr = this.f26553e;
                int i16 = iArr[bArr.length + iM14077b];
                int iMin = Math.min(i11, i15 + i14) - i12;
                if (other.mo13551i(bArr[iM14077b], i13, (i12 - i14) + i16, iMin)) {
                    i13 += iMin;
                    i12 += iMin;
                    iM14077b++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p227iz.C5909j
    public final int hashCode() {
        int i11 = this.f26515b;
        if (i11 != 0) {
            return i11;
        }
        byte[][] bArr = this.f26553e;
        int length = bArr.length;
        int i12 = 0;
        int i13 = 1;
        int i14 = 0;
        while (i12 < length) {
            int[] iArr = this.f26554f;
            int i15 = iArr[length + i12];
            int i16 = iArr[i12];
            byte[] bArr2 = bArr[i12];
            int i17 = (i16 - i14) + i15;
            while (i15 < i17) {
                i13 = (i13 * 31) + bArr2[i15];
                i15++;
            }
            i12++;
            i14 = i16;
        }
        this.f26515b = i13;
        return i13;
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: i */
    public final boolean mo13551i(byte[] other, int i11, int i12, int i13) {
        AbstractC6405j.m14278f(other, "other");
        if (i11 < 0 || i11 > mo13546c() - i13 || i12 < 0 || i12 > other.length - i13) {
            return false;
        }
        int i14 = i13 + i11;
        int iM14077b = AbstractC6247b.m14077b(this, i11);
        while (i11 < i14) {
            int[] iArr = this.f26554f;
            int i15 = iM14077b == 0 ? 0 : iArr[iM14077b - 1];
            int i16 = iArr[iM14077b] - i15;
            byte[][] bArr = this.f26553e;
            int i17 = iArr[bArr.length + iM14077b];
            int iMin = Math.min(i14, i16 + i15) - i11;
            if (!AbstractC5901b.m13491a(bArr[iM14077b], (i11 - i15) + i17, i12, other, iMin)) {
                return false;
            }
            i12 += iMin;
            i11 += iMin;
            iM14077b++;
        }
        return true;
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: j */
    public final C5909j mo13552j() {
        return new C5909j(mo13553k()).mo13552j();
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: k */
    public final byte[] mo13553k() {
        byte[] bArr = new byte[mo13546c()];
        byte[][] bArr2 = this.f26553e;
        int length = bArr2.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.f26554f;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            int i16 = i15 - i12;
            AbstractC7329l.m15693j(bArr2[i11], i13, i14, bArr, i14 + i16);
            i13 += i16;
            i11++;
            i12 = i15;
        }
        return bArr;
    }

    @Override // p227iz.C5909j
    /* JADX INFO: renamed from: n */
    public final void mo13555n(C5906g c5906g, int i11) {
        int iM14077b = AbstractC6247b.m14077b(this, 0);
        int i12 = 0;
        while (i12 < i11) {
            int[] iArr = this.f26554f;
            int i13 = iM14077b == 0 ? 0 : iArr[iM14077b - 1];
            int i14 = iArr[iM14077b] - i13;
            byte[][] bArr = this.f26553e;
            int i15 = iArr[bArr.length + iM14077b];
            int iMin = Math.min(i11, i14 + i13) - i12;
            int i16 = (i12 - i13) + i15;
            C5919t c5919t = new C5919t(bArr[iM14077b], i16, i16 + iMin, true, false);
            C5919t c5919t2 = c5906g.f26511a;
            if (c5919t2 == null) {
                c5919t.f26549g = c5919t;
                c5919t.f26548f = c5919t;
                c5906g.f26511a = c5919t;
            } else {
                C5919t c5919t3 = c5919t2.f26549g;
                AbstractC6405j.m14275c(c5919t3);
                c5919t3.m13564b(c5919t);
            }
            i12 += iMin;
            iM14077b++;
        }
        c5906g.f26512b += (long) i11;
    }

    @Override // p227iz.C5909j
    public final String toString() {
        return new C5909j(mo13553k()).toString();
    }
}
