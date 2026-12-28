package p326nt;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: nt.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7648e implements InterfaceC7650g {

    /* JADX INFO: renamed from: e */
    public static final AtomicLongFieldUpdater f32060e;

    /* JADX INFO: renamed from: a */
    public final int f32061a;

    /* JADX INFO: renamed from: b */
    public final int f32062b;

    /* JADX INFO: renamed from: c */
    public final AtomicReferenceArray f32063c;

    /* JADX INFO: renamed from: d */
    public final int[] f32064d;
    private volatile long top;

    static {
        AtomicLongFieldUpdater atomicLongFieldUpdaterNewUpdater = AtomicLongFieldUpdater.newUpdater(AbstractC7648e.class, C7647d.f32059b.getName());
        AbstractC6405j.m14277e(atomicLongFieldUpdaterNewUpdater, "newUpdater(Owner::class.java, p.name)");
        f32060e = atomicLongFieldUpdaterNewUpdater;
    }

    public AbstractC7648e(int i11) {
        if (i11 <= 0) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "capacity should be positive but it is ").toString());
        }
        if (i11 > 536870911) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "capacity should be less or equal to 536870911 but it is ").toString());
        }
        int iHighestOneBit = Integer.highestOneBit((i11 * 4) - 1) * 2;
        this.f32061a = iHighestOneBit;
        this.f32062b = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i12 = iHighestOneBit + 1;
        this.f32063c = new AtomicReferenceArray(i12);
        this.f32064d = new int[i12];
    }

    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: R */
    public final void mo13349R(Object instance) {
        AbstractC6405j.m14278f(instance, "instance");
        mo15040l(instance);
        int iIdentityHashCode = ((System.identityHashCode(instance) * (-1640531527)) >>> this.f32062b) + 1;
        int i11 = 0;
        while (i11 < 8) {
            if (!this.f32063c.compareAndSet(iIdentityHashCode, null, instance)) {
                AbstractC7648e abstractC7648e = this;
                iIdentityHashCode--;
                if (iIdentityHashCode == 0) {
                    iIdentityHashCode = abstractC7648e.f32061a;
                }
                i11++;
                this = abstractC7648e;
            } else {
                if (iIdentityHashCode <= 0) {
                    throw new IllegalArgumentException("index should be positive");
                }
                while (true) {
                    long j11 = this.top;
                    long j12 = ((j11 >> 32) & SeslTokenColorPrimitives.basic_token_gray_white) + 1;
                    long j13 = iIdentityHashCode;
                    this.f32064d[iIdentityHashCode] = (int) (SeslTokenColorPrimitives.basic_token_gray_white & j11);
                    AbstractC7648e abstractC7648e2 = this;
                    if (f32060e.compareAndSet(abstractC7648e2, j11, j13 | (j12 << 32))) {
                        return;
                    } else {
                        this = abstractC7648e2;
                    }
                }
            }
        }
        this.mo13351e(instance);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        while (true) {
            Object objM16165j = m16165j();
            if (objM16165j == null) {
                return;
            } else {
                mo13351e(objM16165j);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public Object mo15039d(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: e */
    public void mo13351e(Object instance) {
        AbstractC6405j.m14278f(instance, "instance");
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo13352h();

    /* JADX INFO: renamed from: j */
    public final Object m16165j() {
        int i11;
        AbstractC7648e abstractC7648e;
        while (true) {
            long j11 = this.top;
            if (j11 != 0) {
                long j12 = ((j11 >> 32) & SeslTokenColorPrimitives.basic_token_gray_white) + 1;
                i11 = (int) (SeslTokenColorPrimitives.basic_token_gray_white & j11);
                if (i11 != 0) {
                    abstractC7648e = this;
                    if (f32060e.compareAndSet(abstractC7648e, j11, (j12 << 32) | ((long) this.f32064d[i11]))) {
                        break;
                    }
                    this = abstractC7648e;
                }
            }
            i11 = 0;
            abstractC7648e = this;
            break;
        }
        if (i11 == 0) {
            return null;
        }
        return abstractC7648e.f32063c.getAndSet(i11, null);
    }

    @Override // p326nt.InterfaceC7650g
    /* JADX INFO: renamed from: k */
    public final Object mo13350k() {
        Object objM16165j = m16165j();
        return objM16165j != null ? mo15039d(objM16165j) : mo13352h();
    }

    /* JADX INFO: renamed from: l */
    public void mo15040l(Object instance) {
        AbstractC6405j.m14278f(instance, "instance");
    }
}
