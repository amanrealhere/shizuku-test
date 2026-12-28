package p545x9;

import a20.C0071b;
import android.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import p415r4.AbstractC8845h;
import p415r4.C8839b;

/* JADX INFO: renamed from: x9.z7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11961z7 {
    /* JADX INFO: renamed from: a */
    public static String m21367a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b9 : bArr) {
            sb2.append(String.format("%02x", Byte.valueOf(b9)));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m21368b(FileDescriptor fileDescriptor) {
        try {
            AbstractC8845h.m18125a(fileDescriptor);
        } catch (Exception unused) {
            Log.e("ExifInterfaceUtils", "Error closing fd.");
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m21369c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static long[] m21370d(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            jArr[i11] = iArr[i11];
        }
        return jArr;
    }

    /* JADX INFO: renamed from: e */
    public static void m21371e(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m21372f(C8839b c8839b, C0071b c0071b, int i11) throws IOException {
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        while (i11 > 0) {
            int iMin = Math.min(i11, SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
            int i12 = c8839b.read(bArr, 0, iMin);
            if (i12 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i11 -= i12;
            c0071b.write(bArr, 0, i12);
        }
    }
}
