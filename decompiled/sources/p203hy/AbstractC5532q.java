package p203hy;

import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import p021ay.InterfaceC0909n1;

/* JADX INFO: renamed from: hy.q */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5532q extends AbstractC5517b implements InterfaceC0909n1 {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25395d = AtomicIntegerFieldUpdater.newUpdater(AbstractC5532q.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c */
    public final long f25396c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public AbstractC5532q(long j11, AbstractC5532q abstractC5532q, int i11) {
        super(abstractC5532q);
        this.f25396c = j11;
        this.cleanedAndPointers$volatile = i11 << 16;
    }

    @Override // p203hy.AbstractC5517b
    /* JADX INFO: renamed from: d */
    public final boolean mo13057d() {
        return f25395d.get(this) == mo11511g() && m13056c() != null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m13076f() {
        return f25395d.addAndGet(this, -65536) == mo11511g() && m13056c() != null;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo11511g();

    /* JADX INFO: renamed from: h */
    public abstract void mo11512h(int i11, CoroutineContext coroutineContext);

    /* JADX INFO: renamed from: i */
    public final void m13077i() {
        if (f25395d.incrementAndGet(this) == mo11511g()) {
            m13058e();
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13078j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f25395d;
            i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 == mo11511g() && m13056c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, SpenSettingSelectionInfo.FIND_TYPE_LINK + i11));
        return true;
    }
}
