package c50;

import c10.C1383r1;
import java.io.ByteArrayOutputStream;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: c50.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1557a {

    /* JADX INFO: renamed from: a */
    public static final C1383r1 f6366a = new C1383r1(2);

    /* JADX INFO: renamed from: a */
    public static byte[] m3435a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((str.length() / 4) * 3);
        try {
            f6366a.m3057a(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e2) {
            throw new C1558b(0, e2, AbstractC8471a.m17565z(e2, new StringBuilder("unable to decode base64 string: ")));
        }
    }
}
