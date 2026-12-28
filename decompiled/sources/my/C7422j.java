package my;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import p203hy.AbstractC5532q;

/* JADX INFO: renamed from: my.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C7422j extends AbstractC5532q {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AtomicReferenceArray f31059e;

    public C7422j(long j11, C7422j c7422j, int i11) {
        super(j11, c7422j, i11);
        this.f31059e = new AtomicReferenceArray(AbstractC7421i.f31058f);
    }

    @Override // p203hy.AbstractC5532q
    /* JADX INFO: renamed from: g */
    public final int mo11511g() {
        return AbstractC7421i.f31058f;
    }

    @Override // p203hy.AbstractC5532q
    /* JADX INFO: renamed from: h */
    public final void mo11512h(int i11, CoroutineContext coroutineContext) {
        this.f31059e.set(i11, AbstractC7421i.f31057e);
        m13077i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f25396c + ", hashCode=" + hashCode() + ']';
    }
}
