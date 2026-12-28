package p430rr;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.OutputStream;
import java.util.ArrayList;
import p321nd.C7539a;
import sr.C9506x;

/* JADX INFO: renamed from: rr.i3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9032i3 extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final ArrayList f37474a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public C9506x f37475b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9039j3 f37476c;

    public C9032i3(C9039j3 c9039j3) {
        this.f37476c = c9039j3;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        C9506x c9506x = this.f37475b;
        if (c9506x == null || c9506x.f39097b <= 0) {
            write(new byte[]{(byte) i11}, 0, 1);
            return;
        }
        c9506x.f39096a.m13524a0((byte) i11);
        c9506x.f39097b--;
        c9506x.f39098c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        C7539a c7539a = this.f37476c.f37529H;
        C9506x c9506x = this.f37475b;
        ArrayList arrayList = this.f37474a;
        if (c9506x == null) {
            int iMax = Math.max(SpenSettingSelectionInfo.FIND_TYPE_WEB, i12);
            c7539a.getClass();
            C9506x c9506xM16071c = C7539a.m16071c(iMax);
            this.f37475b = c9506xM16071c;
            arrayList.add(c9506xM16071c);
        }
        while (i12 > 0) {
            int iMin = Math.min(i12, this.f37475b.f39097b);
            if (iMin == 0) {
                int iMax2 = Math.max(i12, this.f37475b.f39098c * 2);
                c7539a.getClass();
                C9506x c9506xM16071c2 = C7539a.m16071c(iMax2);
                this.f37475b = c9506xM16071c2;
                arrayList.add(c9506xM16071c2);
            } else {
                this.f37475b.m18666a(bArr, i11, iMin);
                i11 += iMin;
                i12 -= iMin;
            }
        }
    }
}
