package tr;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.util.Arrays;
import p227iz.C5906g;
import p227iz.C5909j;

/* JADX INFO: renamed from: tr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C9879d {

    /* JADX INFO: renamed from: a */
    public final C5906g f40518a;

    /* JADX INFO: renamed from: c */
    public int f40520c;

    /* JADX INFO: renamed from: e */
    public int f40522e;

    /* JADX INFO: renamed from: b */
    public C9877b[] f40519b = new C9877b[8];

    /* JADX INFO: renamed from: d */
    public int f40521d = 7;

    public C9879d(C5906g c5906g) {
        this.f40518a = c5906g;
    }

    /* JADX INFO: renamed from: a */
    public final void m19109a(C9877b c9877b) {
        int i11;
        int i12 = c9877b.f40509c;
        if (i12 > 4096) {
            Arrays.fill(this.f40519b, (Object) null);
            this.f40521d = this.f40519b.length - 1;
            this.f40520c = 0;
            this.f40522e = 0;
            return;
        }
        int i13 = (this.f40522e + i12) - SpenSettingSelectionInfo.FIND_TYPE_WEB;
        if (i13 > 0) {
            int length = this.f40519b.length - 1;
            int i14 = 0;
            while (true) {
                i11 = this.f40521d;
                if (length < i11 || i13 <= 0) {
                    break;
                }
                int i15 = this.f40519b[length].f40509c;
                i13 -= i15;
                this.f40522e -= i15;
                this.f40520c--;
                i14++;
                length--;
            }
            C9877b[] c9877bArr = this.f40519b;
            int i16 = i11 + 1;
            System.arraycopy(c9877bArr, i16, c9877bArr, i16 + i14, this.f40520c);
            this.f40521d += i14;
        }
        int i17 = this.f40520c + 1;
        C9877b[] c9877bArr2 = this.f40519b;
        if (i17 > c9877bArr2.length) {
            C9877b[] c9877bArr3 = new C9877b[c9877bArr2.length * 2];
            System.arraycopy(c9877bArr2, 0, c9877bArr3, c9877bArr2.length, c9877bArr2.length);
            this.f40521d = this.f40519b.length - 1;
            this.f40519b = c9877bArr3;
        }
        int i18 = this.f40521d;
        this.f40521d = i18 - 1;
        this.f40519b[i18] = c9877b;
        this.f40520c++;
        this.f40522e += i12;
    }

    /* JADX INFO: renamed from: b */
    public final void m19110b(C5909j c5909j) throws IOException {
        m19111c(c5909j.mo13546c(), 127, 0);
        this.f40518a.m13519W(c5909j);
    }

    /* JADX INFO: renamed from: c */
    public final void m19111c(int i11, int i12, int i13) throws IOException {
        C5906g c5906g = this.f40518a;
        if (i11 < i12) {
            c5906g.m13524a0(i11 | i13);
            return;
        }
        c5906g.m13524a0(i13 | i12);
        int i14 = i11 - i12;
        if (i14 > 268435455) {
            throw new IOException("Varint would overflow reader");
        }
        while (i14 >= 128) {
            c5906g.m13524a0(128 | (i14 & 127));
            i14 >>>= 7;
        }
        c5906g.m13524a0(i14);
    }
}
