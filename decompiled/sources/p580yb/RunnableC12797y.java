package p580yb;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.C1742q;
import com.google.common.util.concurrent.EnumC1736k;
import p005a4.RunnableC0089a;
import p359ow.C8055d;
import p430rr.RunnableC9043k0;

/* JADX INFO: renamed from: yb.y */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC12797y extends AbstractFuture implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C1742q f47358a;

    public RunnableC12797y(C1742q c1742q, RunnableC9043k0 runnableC9043k0) {
        this.f47358a = c1742q;
        EnumC1736k enumC1736k = EnumC1736k.INSTANCE;
        c1742q.addListener(runnableC9043k0, enumC1736k);
        c1742q.addListener(new RunnableC0089a(8, c1742q, new C8055d(this)), enumC1736k);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f47358a.run();
    }
}
