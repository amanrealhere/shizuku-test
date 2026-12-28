package p594yr;

import java.util.concurrent.atomic.AtomicLong;
import p403qr.AbstractC8630h;
import p403qr.C8668t1;

/* JADX INFO: renamed from: yr.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C12868s extends AbstractC8630h {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C12869t f47619b;

    public C12868s(C12869t c12869t) {
        this.f47619b = c12869t;
    }

    @Override // p403qr.AbstractC8630h
    /* JADX INFO: renamed from: q */
    public final void mo17764q(C8668t1 c8668t1) {
        C12861l c12861l = this.f47619b.f47620a;
        boolean zM17839f = c8668t1.m17839f();
        C12866q c12866q = c12861l.f47589a;
        if (c12866q.f47614e == null && c12866q.f47615f == null) {
            return;
        }
        if (zM17839f) {
            ((AtomicLong) c12861l.f47590b.f40026b).getAndIncrement();
        } else {
            ((AtomicLong) c12861l.f47590b.f40027c).getAndIncrement();
        }
    }
}
