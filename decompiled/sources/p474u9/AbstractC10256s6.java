package p474u9;

import androidx.datastore.preferences.protobuf.C0374l;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: u9.s6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10256s6 {
    /* JADX INFO: renamed from: a */
    public static byte[] m19524a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        while (true) {
            int i11 = inputStream.read(bArr, 0, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            if (i11 < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m19525b(InputStream inputStream, int i11) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        long j11 = i11;
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        long j12 = 0;
        while (true) {
            int i12 = inputStream.read(bArr, 0, SpenSettingSelectionInfo.FIND_TYPE_WEB);
            if (i12 < 0) {
                return byteArrayOutputStream.toByteArray();
            }
            long j13 = i12;
            if (j11 - j12 < j13) {
                throw new C0374l("Data Overflow");
            }
            j12 += j13;
            byteArrayOutputStream.write(bArr, 0, i12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m19526c(InputStream inputStream, byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        while (i13 < i12) {
            int i14 = inputStream.read(bArr, i11 + i13, i12 - i13);
            if (i14 < 0) {
                break;
            }
            i13 += i14;
        }
        return i13;
    }
}
