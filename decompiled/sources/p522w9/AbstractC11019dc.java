package p522w9;

import ai.C0261d;
import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.InterfaceC5908i;
import p376pp.C8246e;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.dc */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11019dc {
    /* JADX INFO: renamed from: a */
    public static void m20359a(InterfaceC5908i src, C0261d c0261d) throws IOException {
        AbstractC6405j.m14278f(src, "src");
        while (!src.mo13540n()) {
            src.mo13521Y(5L);
            src.readByte();
            int i11 = src.readInt();
            if (i11 < 0) {
                throw new IOException(AbstractC8471a.m17545f(i11, "Invalid negative frame length: "));
            }
            if (i11 > 10485760) {
                throw new IOException(AbstractC8471a.m17546g(i11, "Frame too large: ", " > 10485760"));
            }
            try {
                c0261d.invoke(src.mo13514N(i11));
            } catch (Exception e2) {
                throw new C8246e(800000, e2, "Frame processing failed");
            }
        }
    }
}
