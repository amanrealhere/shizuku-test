package k50;

import java.io.IOException;
import org.tensorflow.lite.InterfaceC7964c;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;
import p321nd.C7539a;

/* JADX INFO: renamed from: k50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6326a implements InterfaceC7964c, AutoCloseable {

    /* JADX INFO: renamed from: a */
    public C7539a f27947a;

    /* JADX INFO: renamed from: b */
    public NnApiDelegateImpl f27948b;

    /* JADX INFO: renamed from: c */
    public boolean f27949c;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        NnApiDelegateImpl nnApiDelegateImpl = this.f27948b;
        if (nnApiDelegateImpl != null) {
            nnApiDelegateImpl.close();
            this.f27948b = null;
        }
    }

    @Override // org.tensorflow.lite.InterfaceC7964c
    public final long getNativeHandle() {
        NnApiDelegateImpl nnApiDelegateImpl = this.f27948b;
        if (nnApiDelegateImpl == null) {
            throw new IllegalStateException(this.f27949c ? "Should not access delegate after delegate has been closed." : "Should not access delegate before interpreter has been constructed.");
        }
        return nnApiDelegateImpl.f33836a;
    }
}
