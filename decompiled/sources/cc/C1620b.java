package cc;

import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: cc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1620b extends C1623e {

    /* JADX INFO: renamed from: g */
    public final char[] f6568g;

    public C1620b(C1619a c1619a) {
        super(c1619a, (Character) null);
        this.f6568g = new char[512];
        char[] cArr = c1619a.f6560b;
        AbstractC12580pf.m22107d(cArr.length == 16);
        for (int i11 = 0; i11 < 256; i11++) {
            char[] cArr2 = this.f6568g;
            cArr2[i11] = cArr[i11 >>> 4];
            cArr2[i11 | 256] = cArr[i11 & 15];
        }
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: b */
    public final int mo3469b(byte[] bArr, CharSequence charSequence) throws C1622d {
        if (charSequence.length() % 2 == 1) {
            throw new C1622d("Invalid input length " + charSequence.length());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            C1619a c1619a = this.f6572a;
            bArr[i12] = (byte) ((c1619a.m3468a(cCharAt) << 4) | c1619a.m3468a(charSequence.charAt(i11 + 1)));
            i11 += 2;
            i12++;
        }
        return i12;
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: e */
    public final void mo3470e(StringBuilder sb2, byte[] bArr, int i11) {
        AbstractC12580pf.m22114k(0, i11, bArr.length);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = bArr[i12] & 255;
            char[] cArr = this.f6568g;
            sb2.append(cArr[i13]);
            sb2.append(cArr[i13 | 256]);
        }
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: g */
    public final C1623e mo3471g(C1619a c1619a, Character ch2) {
        return new C1620b(c1619a);
    }
}
