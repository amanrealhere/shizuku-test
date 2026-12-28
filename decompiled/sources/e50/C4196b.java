package e50;

import c10.C1383r1;
import c50.AbstractC1557a;
import c50.C1558b;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: e50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4196b extends BufferedWriter {

    /* JADX INFO: renamed from: a */
    public char[] f21309a;

    /* JADX INFO: renamed from: a */
    public final void m11589a(C4195a c4195a) throws IOException {
        int i11;
        String str = c4195a.f21306a;
        write("-----BEGIN " + str + "-----");
        newLine();
        List list = c4195a.f21307b;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw AbstractC2834b.m8490g(it);
            }
            newLine();
        }
        byte[] bArr = c4195a.f21308c;
        char[] cArr = this.f21309a;
        C1383r1 c1383r1 = AbstractC1557a.f6366a;
        int length = bArr.length;
        C1383r1 c1383r2 = AbstractC1557a.f6366a;
        c1383r2.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((length + 2) / 3) * 4);
        try {
            c1383r2.m3059c(bArr, 0, length, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            for (int length2 = 0; length2 < byteArray.length; length2 += cArr.length) {
                int i12 = 0;
                while (i12 != cArr.length && (i11 = length2 + i12) < byteArray.length) {
                    cArr[i12] = (char) byteArray[i11];
                    i12++;
                }
                write(cArr, 0, i12);
                newLine();
            }
            write("-----END " + str + "-----");
            newLine();
        } catch (Exception e2) {
            throw new C1558b(1, e2, AbstractC8471a.m17565z(e2, new StringBuilder("exception encoding base64 string: ")));
        }
    }
}
