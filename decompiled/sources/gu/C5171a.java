package gu;

import au.C0783c;
import au.EnumC0782b;
import java.util.concurrent.TimeUnit;
import p530wt.AbstractC11519e;
import p530wt.RunnableC11518d;
import p562xt.InterfaceC12092a;

/* JADX INFO: renamed from: gu.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5171a extends AbstractC11519e {

    /* JADX INFO: renamed from: a */
    public final C0783c f24173a;

    /* JADX INFO: renamed from: b */
    public final C0783c f24174b;

    /* JADX INFO: renamed from: c */
    public final C5173c f24175c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f24176d;

    public C5171a(C5173c c5173c) {
        this.f24175c = c5173c;
        C0783c c0783c = new C0783c(0);
        C0783c c0783c2 = new C0783c(1);
        this.f24173a = c0783c2;
        C0783c c0783c3 = new C0783c(0);
        this.f24174b = c0783c3;
        c0783c3.m2312a(c0783c);
        c0783c3.m2312a(c0783c2);
    }

    @Override // p530wt.AbstractC11519e
    /* JADX INFO: renamed from: a */
    public final InterfaceC12092a mo12632a(RunnableC11518d runnableC11518d, long j11, TimeUnit timeUnit) {
        return this.f24176d ? EnumC0782b.INSTANCE : this.f24175c.m12635b(runnableC11518d, j11, timeUnit, this.f24173a);
    }

    @Override // p562xt.InterfaceC12092a
    public final void dispose() {
        if (this.f24176d) {
            return;
        }
        this.f24176d = true;
        this.f24174b.dispose();
    }
}
