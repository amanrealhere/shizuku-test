package p578y9;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: y9.fd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12399fd {
    /* JADX INFO: renamed from: a */
    public static final long m21914a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
        int i11 = inputStream.read(bArr);
        long j11 = 0;
        while (i11 >= 0) {
            outputStream.write(bArr, 0, i11);
            j11 += (long) i11;
            i11 = inputStream.read(bArr);
        }
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m21915b(FileInputStream fileInputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(SpenSettingSelectionInfo.FIND_TYPE_PAINTING, fileInputStream.available()));
        m21914a(fileInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
