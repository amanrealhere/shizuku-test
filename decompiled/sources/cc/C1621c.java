package cc;

import com.samsung.android.sdk.cover.ScoverState;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: cc.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1621c extends C1623e {
    public C1621c(String str, String str2) {
        this(new C1619a(str, str2.toCharArray()), (Character) '=');
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: b */
    public final int mo3469b(byte[] bArr, CharSequence charSequence) throws C1622d {
        CharSequence charSequenceM3476h = m3476h(charSequence);
        int length = charSequenceM3476h.length();
        C1619a c1619a = this.f6572a;
        if (!c1619a.f6566h[length % c1619a.f6563e]) {
            throw new C1622d("Invalid input length " + charSequenceM3476h.length());
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < charSequenceM3476h.length()) {
            int i13 = i11 + 2;
            int iM3468a = (c1619a.m3468a(charSequenceM3476h.charAt(i11 + 1)) << 12) | (c1619a.m3468a(charSequenceM3476h.charAt(i11)) << 18);
            int i14 = i12 + 1;
            bArr[i12] = (byte) (iM3468a >>> 16);
            if (i13 < charSequenceM3476h.length()) {
                int i15 = i11 + 3;
                int iM3468a2 = iM3468a | (c1619a.m3468a(charSequenceM3476h.charAt(i13)) << 6);
                int i16 = i12 + 2;
                bArr[i14] = (byte) ((iM3468a2 >>> 8) & ScoverState.TYPE_NFC_SMART_COVER);
                if (i15 < charSequenceM3476h.length()) {
                    i11 += 4;
                    i12 += 3;
                    bArr[i16] = (byte) ((iM3468a2 | c1619a.m3468a(charSequenceM3476h.charAt(i15))) & ScoverState.TYPE_NFC_SMART_COVER);
                } else {
                    i12 = i16;
                    i11 = i15;
                }
            } else {
                i12 = i14;
                i11 = i13;
            }
        }
        return i12;
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: e */
    public final void mo3470e(StringBuilder sb2, byte[] bArr, int i11) {
        int i12 = 0;
        AbstractC12580pf.m22114k(0, i11, bArr.length);
        for (int i13 = i11; i13 >= 3; i13 -= 3) {
            int i14 = i12 + 2;
            int i15 = ((bArr[i12 + 1] & 255) << 8) | ((bArr[i12] & 255) << 16);
            i12 += 3;
            int i16 = i15 | (bArr[i14] & 255);
            C1619a c1619a = this.f6572a;
            char[] cArr = c1619a.f6560b;
            char[] cArr2 = c1619a.f6560b;
            sb2.append(cArr[i16 >>> 18]);
            sb2.append(cArr2[(i16 >>> 12) & 63]);
            sb2.append(cArr2[(i16 >>> 6) & 63]);
            sb2.append(cArr2[i16 & 63]);
        }
        if (i12 < i11) {
            m3474d(sb2, bArr, i12, i11 - i12);
        }
    }

    @Override // cc.C1623e
    /* JADX INFO: renamed from: g */
    public final C1623e mo3471g(C1619a c1619a, Character ch2) {
        return new C1621c(c1619a, ch2);
    }

    public C1621c(C1619a c1619a, Character ch2) {
        super(c1619a, ch2);
        AbstractC12580pf.m22107d(c1619a.f6560b.length == 64);
    }
}
