package p545x9;

import b50.AbstractC1068h;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import p004a3.AbstractC0073a;
import p233j4.C6095z;
import p410qz.AbstractC8800v1;
import p410qz.C8765k;

/* JADX INFO: renamed from: x9.l7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11793l7 {
    /* JADX INFO: renamed from: a */
    public static void m21098a(long j11, long j12) {
        if (j11 <= j12) {
            return;
        }
        StringBuilder sbM169u = AbstractC0073a.m169u(j11, "corrupted stream - out of bounds length found: ", " > ");
        sbM169u.append(j12);
        throw new C6095z(sbM169u.toString());
    }

    /* JADX INFO: renamed from: b */
    public static int m21099b(InputStream inputStream) {
        if (inputStream instanceof AbstractC8800v1) {
            return ((AbstractC8800v1) inputStream).f36738b;
        }
        if (inputStream instanceof C8765k) {
            return ((C8765k) inputStream).f36664b;
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        String strM2668b = AbstractC1068h.m2668b("org.bouncycastle.asn1.max_limit");
        if (strM2668b == null) {
            long jMaxMemory = Runtime.getRuntime().maxMemory();
            return jMaxMemory > 2147483647L ? EnumC1814f0.EDITION_MAX_VALUE : (int) jMaxMemory;
        }
        char cCharAt = strM2668b.charAt(strM2668b.length() - 1);
        if (cCharAt == 'g') {
            return Integer.parseInt(strM2668b.substring(0, strM2668b.length() - 1)) * 1073741824;
        }
        if (cCharAt != 'k') {
            return cCharAt != 'm' ? Integer.parseInt(strM2668b) : Integer.parseInt(strM2668b.substring(0, strM2668b.length() - 1)) * SpenSettingSelectionInfo.FIND_TYPE_MATH;
        }
        return Integer.parseInt(strM2668b.substring(0, strM2668b.length() - 1)) * SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
    }
}
