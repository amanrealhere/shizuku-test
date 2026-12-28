package mt;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6843a;
import p247jt.AbstractC6191b;
import p326nt.InterfaceC7650g;

/* JADX INFO: renamed from: mt.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7308b extends AbstractC6843a {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f30888i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f30889j;

    /* JADX INFO: renamed from: k */
    public static final C7307a f30890k;

    /* JADX INFO: renamed from: l */
    public static final C7308b f30891l;

    /* JADX INFO: renamed from: g */
    public final InterfaceC7650g f30892g;

    /* JADX INFO: renamed from: h */
    public C7308b f30893h;
    private volatile /* synthetic */ Object nextRef;
    private volatile /* synthetic */ int refCount;

    static {
        C7307a c7307a = new C7307a();
        f30890k = c7307a;
        f30891l = new C7308b(AbstractC6191b.f27533a, null, c7307a);
        f30888i = AtomicReferenceFieldUpdater.newUpdater(C7308b.class, Object.class, "nextRef");
        f30889j = AtomicIntegerFieldUpdater.newUpdater(C7308b.class, "refCount");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7308b(ByteBuffer memory, C7308b c7308b, InterfaceC7650g interfaceC7650g) {
        super(memory);
        AbstractC6405j.m14278f(memory, "memory");
        this.f30892g = interfaceC7650g;
        if (c7308b == this) {
            throw new IllegalArgumentException("A chunk couldn't be a view of itself.");
        }
        this.nextRef = null;
        this.refCount = 1;
        this.f30893h = c7308b;
    }

    /* JADX INFO: renamed from: g */
    public final C7308b m15622g() {
        return (C7308b) f30888i.getAndSet(this, null);
    }

    /* JADX INFO: renamed from: h */
    public final C7308b m15623h() {
        int i11;
        C7308b c7308b = this.f30893h;
        if (c7308b == null) {
            c7308b = this;
        }
        do {
            i11 = c7308b.refCount;
            if (i11 <= 0) {
                throw new IllegalStateException("Unable to acquire chunk: it is already released.");
            }
        } while (!f30889j.compareAndSet(c7308b, i11, i11 + 1));
        C7308b c7308b2 = new C7308b(this.f29794a, c7308b, this.f30892g);
        c7308b2.f29798e = this.f29798e;
        c7308b2.f29797d = this.f29797d;
        c7308b2.f29795b = this.f29795b;
        c7308b2.f29796c = this.f29796c;
        return c7308b2;
    }

    /* JADX INFO: renamed from: i */
    public final C7308b m15624i() {
        return (C7308b) this.nextRef;
    }

    /* JADX INFO: renamed from: j */
    public final int m15625j() {
        return this.refCount;
    }

    /* JADX INFO: renamed from: k */
    public final void m15626k(InterfaceC7650g pool) {
        int i11;
        int i12;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        AbstractC6405j.m14278f(pool, "pool");
        do {
            i11 = this.refCount;
            if (i11 <= 0) {
                throw new IllegalStateException("Unable to release: it is already released.");
            }
            i12 = i11 - 1;
            atomicIntegerFieldUpdater = f30889j;
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, i12));
        if (i12 == 0) {
            C7308b c7308b = this.f30893h;
            if (c7308b == null) {
                InterfaceC7650g interfaceC7650g = this.f30892g;
                if (interfaceC7650g != null) {
                    pool = interfaceC7650g;
                }
                pool.mo13349R(this);
                return;
            }
            if (!atomicIntegerFieldUpdater.compareAndSet(this, 0, -1)) {
                throw new IllegalStateException("Unable to unlink: buffer is in use.");
            }
            m15622g();
            this.f30893h = null;
            c7308b.m15626k(pool);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m15627l() {
        if (this.f30893h != null) {
            throw new IllegalArgumentException("Unable to reset buffer with origin");
        }
        m15024e(0);
        int i11 = this.f29799f;
        int i12 = this.f29797d;
        this.f29795b = i12;
        this.f29796c = i12;
        this.f29798e = i11 - i12;
        this.nextRef = null;
    }

    /* JADX INFO: renamed from: m */
    public final void m15628m(C7308b c7308b) {
        if (c7308b == null) {
            m15622g();
        } else if (!f30888i.compareAndSet(this, null, c7308b)) {
            throw new IllegalStateException("This chunk has already a next chunk.");
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15629n() {
        int i11;
        do {
            i11 = this.refCount;
            if (i11 < 0) {
                throw new IllegalStateException("This instance is already disposed and couldn't be borrowed.");
            }
            if (i11 > 0) {
                throw new IllegalStateException("This instance is already in use but somehow appeared in the pool.");
            }
        } while (!f30889j.compareAndSet(this, i11, 1));
    }
}
