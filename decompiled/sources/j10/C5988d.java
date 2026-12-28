package j10;

import c10.C1397w0;
import c10.C1403y0;
import p410qz.AbstractC8741c;
import p410qz.AbstractC8786r;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8801w;

/* JADX INFO: renamed from: j10.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5988d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26836a;

    public /* synthetic */ C5988d(int i11) {
        this.f26836a = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C1403y0 m13698a(C1397w0 c1397w0, AbstractC8741c abstractC8741c) {
        try {
            AbstractC8792t abstractC8792tM18030y = AbstractC8792t.m18030y(abstractC8741c.m17955E());
            if (!(abstractC8792tM18030y instanceof AbstractC8801w)) {
                return new C1403y0(c1397w0, AbstractC8786r.m18027B(abstractC8792tM18030y).f36714a);
            }
            AbstractC8801w abstractC8801wM18046D = AbstractC8801w.m18046D(abstractC8792tM18030y);
            return new C1403y0(c1397w0, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(0)).f36714a, AbstractC8786r.m18027B(abstractC8801wM18046D.mo18042F(1)).f36714a);
        } catch (Exception unused) {
            return new C1403y0(c1397w0, abstractC8741c.m17955E());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13699b(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length / 2; i11++) {
            byte b9 = bArr[i11];
            bArr[i11] = bArr[(bArr.length - 1) - i11];
            bArr[(bArr.length - 1) - i11] = b9;
        }
    }
}
