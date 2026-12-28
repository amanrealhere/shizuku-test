package bz;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.C5906g;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: bz.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C1233g extends AbstractC1228b {

    /* JADX INFO: renamed from: d */
    public boolean f5160d;

    @Override // bz.AbstractC1228b, p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        AbstractC6405j.m14278f(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17547h(j11, "byteCount < 0: ").toString());
        }
        if (this.f5146b) {
            throw new IllegalStateException("closed");
        }
        if (this.f5160d) {
            return -1L;
        }
        long jMo2962O = super.mo2962O(sink, j11);
        if (jMo2962O != -1) {
            return jMo2962O;
        }
        this.f5160d = true;
        m2963a();
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f5146b) {
            return;
        }
        if (!this.f5160d) {
            m2963a();
        }
        this.f5146b = true;
    }
}
