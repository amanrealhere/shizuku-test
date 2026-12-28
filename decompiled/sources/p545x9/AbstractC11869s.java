package p545x9;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.AbstractC6405j;
import p566xx.AbstractC12151a;
import p578y9.AbstractC12417gd;

/* JADX INFO: renamed from: x9.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11869s {
    /* JADX INFO: renamed from: a */
    public static String m21227a(String str) {
        try {
            byte[] bytes = str.getBytes(AbstractC12151a.f46090a);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            if (bytes.length <= 1024) {
                return str;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bytes);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                AbstractC6405j.m14277e(byteArray, "toByteArray(...)");
                return "GZIP:" + Base64.encodeToString(byteArray, 2);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AbstractC12417gd.m21935a(gZIPOutputStream, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
        }
    }
}
