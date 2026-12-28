package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import lt.C6845c;
import mt.AbstractC7309c;
import mt.C7308b;

/* JADX INFO: renamed from: w9.ke */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11153ke {
    /* JADX INFO: renamed from: a */
    public static final void m20446a(C6845c c6845c, byte[] src, int i11, int i12) {
        AbstractC6405j.m14278f(c6845c, "<this>");
        AbstractC6405j.m14278f(src, "src");
        C7308b c7308bM15635f = AbstractC7309c.m15635f(c6845c, 1, null);
        while (true) {
            try {
                int iMin = Math.min(i12, c7308bM15635f.f29798e - c7308bM15635f.f29796c);
                AbstractC11021de.m20361b(c7308bM15635f, src, i11, iMin);
                i11 += iMin;
                i12 -= iMin;
                if (i12 <= 0) {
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
