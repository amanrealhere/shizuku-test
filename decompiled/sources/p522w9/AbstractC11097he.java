package p522w9;

import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6850h;
import mt.AbstractC7309c;
import mt.C7308b;

/* JADX INFO: renamed from: w9.he */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11097he {
    /* JADX INFO: renamed from: a */
    public static final void m20402a(AbstractC6850h abstractC6850h, byte[] bArr, int i11) {
        AbstractC6405j.m14278f(abstractC6850h, "<this>");
        boolean z9 = true;
        C7308b c7308bM15633d = AbstractC7309c.m15633d(abstractC6850h, 1);
        if (c7308bM15633d != null) {
            int i12 = 0;
            do {
                try {
                    int iMin = Math.min(i11, c7308bM15633d.f29796c - c7308bM15633d.f29795b);
                    AbstractC11021de.m20360a(c7308bM15633d, bArr, i12, iMin);
                    i11 -= iMin;
                    i12 += iMin;
                    if (i11 <= 0) {
                        AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                        break;
                    }
                    try {
                        c7308bM15633d = AbstractC7309c.m15634e(abstractC6850h, c7308bM15633d);
                    } catch (Throwable th2) {
                        th = th2;
                        z9 = false;
                        if (z9) {
                            AbstractC7309c.m15630a(abstractC6850h, c7308bM15633d);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } while (c7308bM15633d != null);
        }
        if (i11 <= 0) {
            return;
        }
        AbstractC11210ne.m20505a(i11);
        throw null;
    }
}
