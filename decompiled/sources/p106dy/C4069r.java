package p106dy;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.InterfaceC0945z1;
import p203hy.AbstractC5532q;

/* JADX INFO: renamed from: dy.r */
/* JADX INFO: loaded from: classes2.dex */
public final class C4069r extends AbstractC5532q {

    /* JADX INFO: renamed from: e */
    public final C4061j f20958e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray f20959f;

    public C4069r(long j11, C4069r c4069r, C4061j c4061j, int i11) {
        super(j11, c4069r, i11);
        this.f20958e = c4061j;
        this.f20959f = new AtomicReferenceArray(AbstractC4063l.f20934b * 2);
    }

    @Override // p203hy.AbstractC5532q
    /* JADX INFO: renamed from: g */
    public final int mo11511g() {
        return AbstractC4063l.f20934b;
    }

    @Override // p203hy.AbstractC5532q
    /* JADX INFO: renamed from: h */
    public final void mo11512h(int i11, CoroutineContext coroutineContext) {
        C4061j c4061j;
        int i12 = AbstractC4063l.f20934b;
        boolean z9 = i11 >= i12;
        if (z9) {
            i11 -= i12;
        }
        this.f20959f.get(i11 * 2);
        while (true) {
            Object objM11514l = m11514l(i11);
            boolean z11 = objM11514l instanceof InterfaceC0945z1;
            c4061j = this.f20958e;
            if (z11 || (objM11514l instanceof C4055d0)) {
                if (m11513k(i11, objM11514l, z9 ? AbstractC4063l.f20942j : AbstractC4063l.f20943k)) {
                    m11516n(i11, null);
                    m11515m(i11, !z9);
                    if (z9) {
                        AbstractC6405j.m14275c(c4061j);
                        return;
                    }
                    return;
                }
            } else {
                if (objM11514l == AbstractC4063l.f20942j || objM11514l == AbstractC4063l.f20943k) {
                    break;
                }
                if (objM11514l != AbstractC4063l.f20939g && objM11514l != AbstractC4063l.f20938f) {
                    if (objM11514l == AbstractC4063l.f20941i || objM11514l == AbstractC4063l.f20936d || objM11514l == AbstractC4063l.f20944l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + objM11514l).toString());
                }
            }
        }
        m11516n(i11, null);
        if (z9) {
            AbstractC6405j.m14275c(c4061j);
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11513k(int i11, Object obj, Object obj2) {
        return this.f20959f.compareAndSet((i11 * 2) + 1, obj, obj2);
    }

    /* JADX INFO: renamed from: l */
    public final Object m11514l(int i11) {
        return this.f20959f.get((i11 * 2) + 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m11515m(int i11, boolean z9) {
        if (z9) {
            C4061j c4061j = this.f20958e;
            AbstractC6405j.m14275c(c4061j);
            c4061j.m11491K((this.f25396c * ((long) AbstractC4063l.f20934b)) + ((long) i11));
        }
        m13077i();
    }

    /* JADX INFO: renamed from: n */
    public final void m11516n(int i11, Object obj) {
        this.f20959f.set(i11 * 2, obj);
    }

    /* JADX INFO: renamed from: o */
    public final void m11517o(int i11, Object obj) {
        this.f20959f.set((i11 * 2) + 1, obj);
    }
}
