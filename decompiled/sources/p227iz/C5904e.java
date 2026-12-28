package p227iz;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import p263kd.C6359a;

/* JADX INFO: renamed from: iz.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5904e extends C5900a0 {

    /* JADX INFO: renamed from: h */
    public static final ReentrantLock f26501h;

    /* JADX INFO: renamed from: i */
    public static final Condition f26502i;

    /* JADX INFO: renamed from: j */
    public static final long f26503j;

    /* JADX INFO: renamed from: k */
    public static final long f26504k;

    /* JADX INFO: renamed from: l */
    public static C5904e f26505l;

    /* JADX INFO: renamed from: e */
    public int f26506e;

    /* JADX INFO: renamed from: f */
    public C5904e f26507f;

    /* JADX INFO: renamed from: g */
    public long f26508g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f26501h = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        AbstractC6405j.m14277e(conditionNewCondition, "newCondition(...)");
        f26502i = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f26503j = millis;
        f26504k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: renamed from: h */
    public final void m13501h() {
        long j11 = this.f26494c;
        boolean z9 = this.f26492a;
        if (j11 != 0 || z9) {
            ReentrantLock reentrantLock = f26501h;
            reentrantLock.lock();
            try {
                if (this.f26506e != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f26506e = 1;
                C6359a.m14222c(this, j11, z9);
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13502i() {
        ReentrantLock reentrantLock = f26501h;
        reentrantLock.lock();
        try {
            int i11 = this.f26506e;
            this.f26506e = 0;
            if (i11 != 1) {
                boolean z9 = i11 == 2;
                reentrantLock.unlock();
                return z9;
            }
            C5904e c5904e = f26505l;
            while (c5904e != null) {
                C5904e c5904e2 = c5904e.f26507f;
                if (c5904e2 == this) {
                    c5904e.f26507f = this.f26507f;
                    this.f26507f = null;
                    reentrantLock.unlock();
                    return false;
                }
                c5904e = c5904e2;
            }
            throw new IllegalStateException("node was not found in the queue");
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public void mo10858j() {
    }
}
