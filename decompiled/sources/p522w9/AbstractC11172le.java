package p522w9;

import at.C0776a;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import mt.C7308b;

/* JADX INFO: renamed from: w9.le */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11172le {
    /* JADX INFO: renamed from: a */
    public static final void m20472a(C6845c c6845c, short s5) throws C0776a {
        AbstractC6405j.m14278f(c6845c, "<this>");
        int i11 = c6845c.f29806e;
        if (c6845c.f29807f - i11 > 2) {
            c6845c.f29806e = i11 + 2;
            c6845c.f29805d.putShort(i11, s5);
            return;
        }
        C7308b c7308bM15033s = c6845c.m15033s(2);
        ByteBuffer byteBuffer = c7308bM15033s.f29794a;
        int i12 = c7308bM15033s.f29796c;
        int i13 = c7308bM15033s.f29798e - i12;
        if (i13 < 2) {
            throw new C0776a("short integer", 2, i13);
        }
        byteBuffer.putShort(i12, s5);
        c7308bM15033s.m15020a(2);
        c6845c.m15026a();
    }
}
