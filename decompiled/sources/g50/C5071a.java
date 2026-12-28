package g50;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import java.io.InputStream;
import p143f9.C4679l;

/* JADX INFO: renamed from: g50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5071a {

    /* JADX INFO: renamed from: d */
    public InputStream f23813d;

    /* JADX INFO: renamed from: e */
    public boolean f23814e;

    /* JADX INFO: renamed from: f */
    public long f23815f;

    /* JADX INFO: renamed from: g */
    public int f23816g;

    /* JADX INFO: renamed from: h */
    public int f23817h;

    /* JADX INFO: renamed from: a */
    public final byte[] f23810a = new byte[4160];

    /* JADX INFO: renamed from: b */
    public final int[] f23811b = new int[1040];

    /* JADX INFO: renamed from: c */
    public final C4679l f23812c = new C4679l(8, false);

    /* JADX INFO: renamed from: i */
    public int f23818i = 0;

    /* JADX INFO: renamed from: a */
    public static void m12532a(C5071a c5071a, boolean z9) {
        if (c5071a.f23814e) {
            int i11 = ((c5071a.f23817h << 2) + ((c5071a.f23816g + 7) >> 3)) - 8;
            int i12 = c5071a.f23818i;
            if (i11 > i12) {
                throw new C5073c("Read after end");
            }
            if (z9 && i11 != i12) {
                throw new C5073c("Unused bytes after end");
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m12533b(C5071a c5071a) {
        int i11 = c5071a.f23816g;
        if (i11 >= 32) {
            int[] iArr = c5071a.f23811b;
            int i12 = c5071a.f23817h;
            c5071a.f23817h = i12 + 1;
            c5071a.f23815f = (((long) iArr[i12]) << 32) | (c5071a.f23815f >>> 32);
            c5071a.f23816g = i11 - 32;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m12534c(C5071a c5071a) {
        return (c5071a.f23814e ? (c5071a.f23818i + 3) >> 2 : SpenSettingSelectionInfo.FIND_TYPE_FORMULA) - c5071a.f23817h;
    }

    /* JADX INFO: renamed from: d */
    public static int m12535d(C5071a c5071a, int i11) {
        m12533b(c5071a);
        long j11 = c5071a.f23815f;
        int i12 = c5071a.f23816g;
        int i13 = ((int) (j11 >>> i12)) & ((1 << i11) - 1);
        c5071a.f23816g = i12 + i11;
        return i13;
    }

    /* JADX INFO: renamed from: e */
    public static void m12536e(C5071a c5071a) {
        int i11 = c5071a.f23817h;
        byte[] bArr = c5071a.f23810a;
        if (i11 <= 1015) {
            return;
        }
        if (c5071a.f23814e) {
            if (m12534c(c5071a) < -2) {
                throw new C5073c("No more input");
            }
            return;
        }
        int i12 = i11 << 2;
        int i13 = 4096 - i12;
        System.arraycopy(bArr, i12, bArr, 0, i13);
        c5071a.f23817h = 0;
        while (i13 < 4096) {
            try {
                int i14 = c5071a.f23813d.read(bArr, i13, 4096 - i13);
                if (i14 <= 0) {
                    c5071a.f23814e = true;
                    c5071a.f23818i = i13;
                    i13 += 3;
                    break;
                }
                i13 += i14;
            } catch (IOException e2) {
                throw new C5073c("Failed to read input", e2);
            }
        }
        C4679l c4679l = c5071a.f23812c;
        int i15 = i13 >> 2;
        for (int i16 = 0; i16 < i15; i16++) {
            int[] iArr = (int[]) c4679l.f22898c;
            byte[] bArr2 = (byte[]) c4679l.f22897b;
            int i17 = i16 * 4;
            iArr[i16] = ((bArr2[i17 + 3] & 255) << 24) | (bArr2[i17] & 255) | ((bArr2[i17 + 1] & 255) << 8) | ((bArr2[i17 + 2] & 255) << 16);
        }
    }
}
