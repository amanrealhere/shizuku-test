package p227iz;

import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: iz.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C5916q implements InterfaceC5924y {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5908i f26531a;

    /* JADX INFO: renamed from: b */
    public final C5906g f26532b;

    /* JADX INFO: renamed from: c */
    public C5919t f26533c;

    /* JADX INFO: renamed from: d */
    public int f26534d;

    /* JADX INFO: renamed from: e */
    public boolean f26535e;

    /* JADX INFO: renamed from: f */
    public long f26536f;

    public C5916q(InterfaceC5908i interfaceC5908i) {
        this.f26531a = interfaceC5908i;
        C5906g c5906gMo13525b = interfaceC5908i.mo13525b();
        this.f26532b = c5906gMo13525b;
        C5919t c5919t = c5906gMo13525b.f26511a;
        this.f26533c = c5919t;
        this.f26534d = c5919t != null ? c5919t.f26544b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r5.f26544b) goto L15;
     */
    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo2962O(C5906g sink, long j11) {
        C5919t c5919t;
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f26535e) {
            throw new IllegalStateException("closed");
        }
        C5919t c5919t2 = this.f26533c;
        C5906g c5906g = this.f26532b;
        if (c5919t2 != null) {
            C5919t c5919t3 = c5906g.f26511a;
            if (c5919t2 == c5919t3) {
                int i11 = this.f26534d;
                AbstractC6405j.m14275c(c5919t3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j11 == 0) {
            return 0L;
        }
        if (!this.f26531a.mo13509I(this.f26536f + 1)) {
            return -1L;
        }
        if (this.f26533c == null && (c5919t = c5906g.f26511a) != null) {
            this.f26533c = c5919t;
            this.f26534d = c5919t.f26544b;
        }
        long jMin = Math.min(j11, c5906g.f26512b - this.f26536f);
        this.f26532b.m13529e(sink, this.f26536f, jMin);
        this.f26536f += jMin;
        return jMin;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: c */
    public final C5900a0 mo2964c() {
        return this.f26531a.mo2964c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f26535e = true;
    }
}
