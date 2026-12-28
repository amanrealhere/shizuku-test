package p545x9;

import mn.AbstractC7286a;
import p348on.C7886d;
import sn.AbstractC9460a;
import sn.AbstractC9475p;

/* JADX INFO: renamed from: x9.a9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11663a9 {
    /* JADX INFO: renamed from: a */
    public static AbstractC9460a m20950a(boolean z9) {
        if (AbstractC7286a.m15613a() != null) {
            return z9 ? AbstractC9475p.f38930a : AbstractC9475p.f38931b;
        }
        throw new C7886d(80000000, "SDK is not set up. please check if Scsp.setUp has been called.");
    }
}
