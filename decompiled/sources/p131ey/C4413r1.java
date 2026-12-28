package p131ey;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import p160fy.AbstractC4912b;
import p160fy.AbstractC4913c;
import p160fy.AbstractC4914d;

/* JADX INFO: renamed from: ey.r1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4413r1 extends AbstractC4914d {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f21896a = new AtomicReference(null);

    @Override // p160fy.AbstractC4914d
    /* JADX INFO: renamed from: a */
    public final boolean mo11852a(AbstractC4912b abstractC4912b) {
        AtomicReference atomicReference = this.f21896a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC4374e1.f21786b);
        return true;
    }

    @Override // p160fy.AbstractC4914d
    /* JADX INFO: renamed from: b */
    public final Continuation[] mo11853b(AbstractC4912b abstractC4912b) {
        this.f21896a.set(null);
        return AbstractC4913c.f23363a;
    }
}
