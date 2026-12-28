package p430rr;

import java.io.Closeable;
import java.io.OutputStream;

/* JADX INFO: renamed from: rr.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8993d implements Closeable {
    /* JADX INFO: renamed from: a */
    public final void m18286a(int i11) {
        if (mo18293s() < i11) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public void mo18287d() {
    }

    /* JADX INFO: renamed from: e */
    public boolean mo18288e() {
        return this instanceof C8998d4;
    }

    /* JADX INFO: renamed from: h */
    public abstract AbstractC8993d mo18289h(int i11);

    /* JADX INFO: renamed from: j */
    public abstract void mo18290j(int i11, int i12, byte[] bArr);

    /* JADX INFO: renamed from: l */
    public abstract void mo18291l(OutputStream outputStream, int i11);

    /* JADX INFO: renamed from: r */
    public abstract int mo18292r();

    public void reset() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: s */
    public abstract int mo18293s();

    /* JADX INFO: renamed from: t */
    public abstract void mo18294t(int i11);
}
