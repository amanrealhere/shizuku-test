package io.ktor.utils.p222io.internal;

import com.samsung.android.ocr.AbstractC2834b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C5774s {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26143b = AtomicIntegerFieldUpdater.newUpdater(C5774s.class, "_availableForRead$internal");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26144c = AtomicIntegerFieldUpdater.newUpdater(C5774s.class, "_availableForWrite$internal");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f26145d = AtomicIntegerFieldUpdater.newUpdater(C5774s.class, "_pendingToFlush");
    public volatile /* synthetic */ int _availableForWrite$internal;

    /* JADX INFO: renamed from: a */
    public final int f26146a;
    public volatile /* synthetic */ int _availableForRead$internal = 0;
    volatile /* synthetic */ int _pendingToFlush = 0;

    public C5774s(int i11) {
        this.f26146a = i11;
        this._availableForWrite$internal = i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m13362a(int i11) {
        int i12;
        int i13;
        do {
            i12 = this._availableForWrite$internal;
            i13 = i12 + i11;
            if (i13 > this.f26146a) {
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Completed read overflow: ", " + ", " = ", i12, i11);
                sbM8502s.append(i13);
                sbM8502s.append(" > ");
                sbM8502s.append(this.f26146a);
                throw new IllegalArgumentException(sbM8502s.toString());
            }
        } while (!f26144c.compareAndSet(this, i12, i13));
    }

    /* JADX INFO: renamed from: b */
    public final void m13363b(int i11) {
        int i12;
        int i13;
        do {
            i12 = this._pendingToFlush;
            i13 = i12 + i11;
            if (i13 > this.f26146a) {
                StringBuilder sbM8502s = AbstractC2834b.m8502s("Complete write overflow: ", " + ", " > ", i12, i11);
                sbM8502s.append(this.f26146a);
                throw new IllegalArgumentException(sbM8502s.toString());
            }
        } while (!f26145d.compareAndSet(this, i12, i13));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13364c() {
        int andSet = f26145d.getAndSet(this, 0);
        if (andSet == 0) {
            return this._availableForRead$internal > 0;
        }
        return f26143b.addAndGet(this, andSet) > 0;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m13365d() {
        return this._availableForWrite$internal == 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m13366e() {
        this._availableForRead$internal = this.f26146a;
        this._availableForWrite$internal = 0;
        this._pendingToFlush = 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m13367f() {
        this._availableForRead$internal = 0;
        this._pendingToFlush = 0;
        this._availableForWrite$internal = this.f26146a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m13368g() {
        int i11;
        do {
            i11 = this._availableForWrite$internal;
            if (this._pendingToFlush > 0 || this._availableForRead$internal > 0 || i11 != this.f26146a) {
                return false;
            }
        } while (!f26144c.compareAndSet(this, i11, 0));
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final int m13369h(int i11) {
        int i12;
        int iMin;
        do {
            i12 = this._availableForRead$internal;
            iMin = Math.min(i11, i12);
            if (iMin == 0) {
                return 0;
            }
        } while (!f26143b.compareAndSet(this, i12, i12 - iMin));
        return Math.min(i11, i12);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13370i(int i11) {
        int i12;
        do {
            i12 = this._availableForRead$internal;
            if (i12 < i11) {
                return false;
            }
        } while (!f26143b.compareAndSet(this, i12, i12 - i11));
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final int m13371j(int i11) {
        int i12;
        int iMin;
        do {
            i12 = this._availableForWrite$internal;
            iMin = Math.min(i11, i12);
            if (iMin == 0) {
                return 0;
            }
        } while (!f26144c.compareAndSet(this, i12, i12 - iMin));
        return Math.min(i11, i12);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13372k(int i11) {
        int i12;
        do {
            i12 = this._availableForWrite$internal;
            if (i12 < i11) {
                return false;
            }
        } while (!f26144c.compareAndSet(this, i12, i12 - i11));
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RingBufferCapacity[read: ");
        sb2.append(this._availableForRead$internal);
        sb2.append(", write: ");
        sb2.append(this._availableForWrite$internal);
        sb2.append(", flush: ");
        sb2.append(this._pendingToFlush);
        sb2.append(", capacity: ");
        return AbstractC0073a.m166r(sb2, this.f26146a, ']');
    }
}
