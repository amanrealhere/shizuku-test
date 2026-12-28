package androidx.room;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.room.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0682w {

    /* JADX INFO: renamed from: b */
    public final long[] f3304b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f3305c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f3306d;

    /* JADX INFO: renamed from: f */
    public volatile boolean f3308f;

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f3303a = new ReentrantLock();

    /* JADX INFO: renamed from: e */
    public final ReentrantLock f3307e = new ReentrantLock();

    public C0682w(int i11) {
        this.f3304b = new long[i11];
        this.f3305c = new boolean[i11];
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2094a(int[] tableIds) {
        AbstractC6405j.m14278f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f3303a;
        reentrantLock.lock();
        try {
            boolean z9 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f3304b;
                long j11 = jArr[i11];
                jArr[i11] = 1 + j11;
                if (j11 == 0) {
                    this.f3306d = true;
                    z9 = true;
                }
            }
            return z9 || this.f3306d || this.f3308f;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2095b(int[] tableIds) {
        AbstractC6405j.m14278f(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f3303a;
        reentrantLock.lock();
        try {
            boolean z9 = false;
            for (int i11 : tableIds) {
                long[] jArr = this.f3304b;
                long j11 = jArr[i11];
                jArr[i11] = j11 - 1;
                if (j11 == 1) {
                    this.f3306d = true;
                    z9 = true;
                }
            }
            return z9 || this.f3306d || this.f3308f;
        } finally {
            reentrantLock.unlock();
        }
    }
}
