package r50;

import java.util.concurrent.CompletableFuture;

/* JADX INFO: renamed from: r50.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8864h extends CompletableFuture {

    /* JADX INFO: renamed from: a */
    public final C8892x f36956a;

    public C8864h(C8892x c8892x) {
        this.f36956a = c8892x;
    }

    @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
    public final boolean cancel(boolean z9) {
        if (z9) {
            this.f36956a.cancel();
        }
        return super.cancel(z9);
    }
}
