package p522w9;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import mt.AbstractC7309c;
import mt.C7308b;

/* JADX INFO: renamed from: w9.je */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11134je {
    /* JADX INFO: renamed from: a */
    public static final void m20431a(C6845c c6845c, ByteBuffer bb2) {
        AbstractC6405j.m14278f(c6845c, "<this>");
        AbstractC6405j.m14278f(bb2, "bb");
        int iLimit = bb2.limit();
        C7308b c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, null);
        while (true) {
            try {
                bb2.limit(bb2.position() + Math.min(bb2.remaining(), c7308bM15635f.f29798e - c7308bM15635f.f29796c));
                AbstractC11002ce.m20353a(c7308bM15635f, bb2);
                bb2.limit(iLimit);
                if (!bb2.hasRemaining()) {
                    c6845c.m15026a();
                    return;
                }
                c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, c7308bM15635f);
            } catch (Throwable th2) {
                c6845c.m15026a();
                throw th2;
            }
        }
    }
}
