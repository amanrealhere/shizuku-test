package gu;

import java.util.concurrent.ThreadFactory;
import p530wt.AbstractC11519e;
import p530wt.AbstractC11520f;

/* JADX INFO: renamed from: gu.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5179i extends AbstractC11520f {

    /* JADX INFO: renamed from: b */
    public static final ThreadFactoryC5182l f24204b = new ThreadFactoryC5182l("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())), false);

    /* JADX INFO: renamed from: a */
    public final ThreadFactory f24205a = f24204b;

    @Override // p530wt.AbstractC11520f
    /* JADX INFO: renamed from: a */
    public final AbstractC11519e mo12633a() {
        return new C5180j(this.f24205a);
    }
}
