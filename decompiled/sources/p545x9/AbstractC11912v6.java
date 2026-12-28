package p545x9;

import p404qs.C8691e;
import p404qs.C8696j;
import p578y9.AbstractC12524md;

/* JADX INFO: renamed from: x9.v6 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11912v6 {
    /* JADX INFO: renamed from: a */
    public static final int m21303a(C8691e c8691e, C8696j c8696j) {
        int i11 = c8696j.f36524a;
        int i12 = c8696j.f36525b;
        if (i11 < i12 && !AbstractC12524md.m22042c(c8691e.charAt(i11))) {
            do {
                i11++;
                if (i11 >= i12) {
                    break;
                }
            } while (!AbstractC12524md.m22042c(c8691e.charAt(i11)));
        }
        return i11;
    }

    /* JADX INFO: renamed from: b */
    public static final void m21304b(C8691e c8691e, C8696j c8696j) {
        int i11 = c8696j.f36524a;
        int i12 = c8696j.f36525b;
        if (i11 >= i12 || !AbstractC12524md.m22042c(c8691e.charAt(i11))) {
            return;
        }
        do {
            i11++;
            if (i11 >= i12) {
                break;
            }
        } while (AbstractC12524md.m22042c(c8691e.charAt(i11)));
        c8696j.f36524a = i11;
    }
}
