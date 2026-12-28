package tr;

import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import cz.C3590c0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p227iz.C5909j;
import p227iz.C5918s;

/* JADX INFO: renamed from: tr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C9878c {

    /* JADX INFO: renamed from: b */
    public final C5918s f40511b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f40510a = new ArrayList();

    /* JADX INFO: renamed from: e */
    public C9877b[] f40514e = new C9877b[8];

    /* JADX INFO: renamed from: f */
    public int f40515f = 7;

    /* JADX INFO: renamed from: g */
    public int f40516g = 0;

    /* JADX INFO: renamed from: h */
    public int f40517h = 0;

    /* JADX INFO: renamed from: c */
    public int f40512c = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    /* JADX INFO: renamed from: d */
    public int f40513d = SpenSettingSelectionInfo.FIND_TYPE_WEB;

    public C9878c(C9881f c9881f) {
        this.f40511b = new C5918s(c9881f);
    }

    /* JADX INFO: renamed from: a */
    public final int m19104a(int i11) {
        int i12;
        int i13 = 0;
        if (i11 > 0) {
            int length = this.f40514e.length;
            while (true) {
                length--;
                i12 = this.f40515f;
                if (length < i12 || i11 <= 0) {
                    break;
                }
                int i14 = this.f40514e[length].f40509c;
                i11 -= i14;
                this.f40517h -= i14;
                this.f40516g--;
                i13++;
            }
            C9877b[] c9877bArr = this.f40514e;
            System.arraycopy(c9877bArr, i12 + 1, c9877bArr, i12 + 1 + i13, this.f40516g);
            this.f40515f += i13;
        }
        return i13;
    }

    /* JADX INFO: renamed from: b */
    public final C5909j m19105b(int i11) throws IOException {
        if (i11 >= 0) {
            C9877b[] c9877bArr = AbstractC9880e.f40524b;
            if (i11 <= c9877bArr.length - 1) {
                return c9877bArr[i11].f40507a;
            }
        }
        int length = this.f40515f + 1 + (i11 - AbstractC9880e.f40524b.length);
        if (length >= 0) {
            C9877b[] c9877bArr2 = this.f40514e;
            if (length < c9877bArr2.length) {
                return c9877bArr2[length].f40507a;
            }
        }
        throw new IOException("Header index too large " + (i11 + 1));
    }

    /* JADX INFO: renamed from: c */
    public final void m19106c(C9877b c9877b) {
        this.f40510a.add(c9877b);
        int i11 = c9877b.f40509c;
        int i12 = this.f40513d;
        if (i11 > i12) {
            Arrays.fill(this.f40514e, (Object) null);
            this.f40515f = this.f40514e.length - 1;
            this.f40516g = 0;
            this.f40517h = 0;
            return;
        }
        m19104a((this.f40517h + i11) - i12);
        int i13 = this.f40516g + 1;
        C9877b[] c9877bArr = this.f40514e;
        if (i13 > c9877bArr.length) {
            C9877b[] c9877bArr2 = new C9877b[c9877bArr.length * 2];
            System.arraycopy(c9877bArr, 0, c9877bArr2, c9877bArr.length, c9877bArr.length);
            this.f40515f = this.f40514e.length - 1;
            this.f40514e = c9877bArr2;
        }
        int i14 = this.f40515f;
        this.f40515f = i14 - 1;
        this.f40514e[i14] = c9877b;
        this.f40516g++;
        this.f40517h += i11;
    }

    /* JADX INFO: renamed from: d */
    public final C5909j m19107d() throws IOException {
        C5918s c5918s = this.f40511b;
        byte b9 = c5918s.readByte();
        int i11 = b9 & 255;
        boolean z9 = (b9 & 128) == 128;
        int iM19108e = m19108e(i11, 127);
        if (!z9) {
            return c5918s.mo13534i(iM19108e);
        }
        C9886k c9886k = C9886k.f40548d;
        byte[] bArrMo13514N = c5918s.mo13514N(iM19108e);
        c9886k.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C3590c0 c3590c0 = c9886k.f40549a;
        C3590c0 c3590c1 = c3590c0;
        int i12 = 0;
        int i13 = 0;
        for (byte b11 : bArrMo13514N) {
            i12 = (i12 << 8) | (b11 & 255);
            i13 += 8;
            while (i13 >= 8) {
                c3590c1 = ((C3590c0[]) c3590c1.f19439c)[(i12 >>> (i13 - 8)) & ScoverState.TYPE_NFC_SMART_COVER];
                if (((C3590c0[]) c3590c1.f19439c) == null) {
                    byteArrayOutputStream.write(c3590c1.f19437a);
                    i13 -= c3590c1.f19438b;
                    c3590c1 = c3590c0;
                } else {
                    i13 -= 8;
                }
            }
        }
        while (i13 > 0) {
            C3590c0 c3590c2 = ((C3590c0[]) c3590c1.f19439c)[(i12 << (8 - i13)) & ScoverState.TYPE_NFC_SMART_COVER];
            C3590c0[] c3590c0Arr = (C3590c0[]) c3590c2.f19439c;
            int i14 = c3590c2.f19438b;
            if (c3590c0Arr != null || i14 > i13) {
                break;
            }
            byteArrayOutputStream.write(c3590c2.f19437a);
            i13 -= i14;
            c3590c1 = c3590c0;
        }
        return C5909j.m13543g(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: e */
    public final int m19108e(int i11, int i12) throws IOException {
        int i13 = i11 & i12;
        if (i13 < i12) {
            return i13;
        }
        int i14 = 0;
        do {
            byte b9 = this.f40511b.readByte();
            int i15 = b9 & 255;
            if ((b9 & 128) == 0) {
                return i12 + (i15 << i14);
            }
            i12 += (b9 & 127) << i14;
            i14 += 7;
        } while (i14 < 28);
        throw new IOException("Varint overflowed");
    }
}
