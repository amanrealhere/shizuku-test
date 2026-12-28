package p430rr;

import java.io.IOException;
import p403qr.C8657q;
import sr.C9485c;

/* JADX INFO: renamed from: rr.f0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractRunnableC9008f0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37396a;

    /* JADX INFO: renamed from: b */
    public final Object f37397b;

    public /* synthetic */ AbstractRunnableC9008f0(int i11, Object obj) {
        this.f37396a = i11;
        this.f37397b = obj;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo18308a();

    /* JADX INFO: renamed from: b */
    public abstract void mo18309b();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f37396a) {
            case 0:
                C8657q c8657q = (C8657q) this.f37397b;
                C8657q c8657qM17822a = c8657q.m17822a();
                try {
                    mo18309b();
                    return;
                } finally {
                    c8657q.m17823c(c8657qM17822a);
                }
            default:
                C9485c c9485c = (C9485c) this.f37397b;
                try {
                    if (c9485c.f38944L == null) {
                        throw new IOException("Unable to perform write due to unavailable sink.");
                    }
                    mo18308a();
                    return;
                } catch (Exception e2) {
                    c9485c.f38952d.m18653o(e2);
                    return;
                }
        }
    }
}
