package p177gv;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.AbstractC6405j;
import p157fv.AbstractC4891a;

/* JADX INFO: renamed from: gv.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5189a extends AbstractC4891a {
    @Override // p157fv.AbstractC4894d
    /* JADX INFO: renamed from: c */
    public final int mo12352c(int i11, int i12) {
        return ThreadLocalRandom.current().nextInt(i11, i12);
    }

    @Override // p157fv.AbstractC4894d
    /* JADX INFO: renamed from: e */
    public final long mo12353e(long j11) {
        return ThreadLocalRandom.current().nextLong(0L, j11);
    }

    @Override // p157fv.AbstractC4891a
    /* JADX INFO: renamed from: f */
    public final Random mo12350f() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        AbstractC6405j.m14277e(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
