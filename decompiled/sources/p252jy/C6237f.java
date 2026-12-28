package p252jy;

import kotlinx.coroutines.AbstractC6422a;
import p203hy.AbstractC5516a;

/* JADX INFO: renamed from: jy.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C6237f extends AbstractC6240i {

    /* JADX INFO: renamed from: d */
    public static final C6237f f27670d;

    static {
        int i11 = AbstractC6243l.f27678c;
        int i12 = AbstractC6243l.f27679d;
        long j11 = AbstractC6243l.f27680e;
        String str = AbstractC6243l.f27676a;
        C6237f c6237f = new C6237f();
        c6237f.f27672c = new ExecutorC6235d(j11, str, i11, i12);
        f27670d = c6237f;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    /* JADX INFO: renamed from: h0 */
    public final AbstractC6422a mo2470h0(int i11) {
        AbstractC5516a.m13043a(1);
        return 1 >= AbstractC6243l.f27678c ? this : super.mo2470h0(1);
    }

    @Override // kotlinx.coroutines.AbstractC6422a
    public final String toString() {
        return "Dispatchers.Default";
    }
}
