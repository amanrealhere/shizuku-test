package p430rr;

import java.util.concurrent.atomic.AtomicBoolean;
import p403qr.AbstractC8630h;

/* JADX INFO: renamed from: rr.m5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9062m5 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8630h[] f37596a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f37597b = new AtomicBoolean(false);

    static {
        new C9062m5(new AbstractC8630h[0]);
    }

    public C9062m5(AbstractC8630h[] abstractC8630hArr) {
        this.f37596a = abstractC8630hArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m18381a(long j11) {
        for (AbstractC8630h abstractC8630h : this.f37596a) {
            abstractC8630h.mo17755h(j11);
        }
    }
}
