package c50;

import b50.AbstractC1071k;
import c10.C1383r1;
import java.io.ByteArrayOutputStream;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: c50.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1559c {

    /* JADX INFO: renamed from: a */
    public static final C1383r1 f6369a = new C1383r1(3);

    /* JADX INFO: renamed from: a */
    public static byte[] m3436a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            f6369a.m3057a(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new C1558b(0, e2, AbstractC8471a.m17565z(e2, new StringBuilder("exception decoding Hex string: ")));
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m3437b(int i11, String str) {
        try {
            return f6369a.m3058b(1, i11, str);
        } catch (Exception e2) {
            throw new C1558b(0, e2, AbstractC8471a.m17565z(e2, new StringBuilder("exception decoding Hex string: ")));
        }
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m3438c(String str) {
        try {
            return f6369a.m3058b(0, str.length(), str);
        } catch (Exception e2) {
            throw new C1558b(0, e2, AbstractC8471a.m17565z(e2, new StringBuilder("exception decoding Hex string: ")));
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m3439d(int i11, int i12, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C1383r1 c1383r1 = f6369a;
            c1383r1.getClass();
            if (i12 >= 0) {
                byte[] bArr2 = new byte[72];
                while (i12 > 0) {
                    int iMin = Math.min(36, i12);
                    int i13 = i11 + iMin;
                    int i14 = 0;
                    while (i11 < i13) {
                        int i15 = i11 + 1;
                        byte b9 = bArr[i11];
                        int i16 = i14 + 1;
                        byte[] bArr3 = c1383r1.f5638b;
                        bArr2[i14] = bArr3[(b9 & 255) >>> 4];
                        i14 += 2;
                        bArr2[i16] = bArr3[b9 & 15];
                        i11 = i15;
                    }
                    byteArrayOutputStream.write(bArr2, 0, i14);
                    i12 -= iMin;
                    i11 = i13;
                }
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new C1558b(1, e2, AbstractC8471a.m17565z(e2, new StringBuilder("exception encoding Hex string: ")));
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m3440e(int i11, int i12, byte[] bArr) {
        return AbstractC1071k.m2673a(m3439d(i11, i12, bArr));
    }
}
