package gu;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: gu.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5172b {

    /* JADX INFO: renamed from: a */
    public final int f24177a;

    /* JADX INFO: renamed from: b */
    public final C5173c[] f24178b;

    /* JADX INFO: renamed from: c */
    public long f24179c;

    public C5172b(int i11, ThreadFactory threadFactory) {
        this.f24177a = i11;
        this.f24178b = new C5173c[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f24178b[i12] = new C5173c(threadFactory);
        }
    }
}
