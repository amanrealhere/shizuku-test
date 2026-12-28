package u30;

import b50.AbstractC1064d;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.security.auth.Destroyable;

/* JADX INFO: renamed from: u30.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10022e implements Destroyable {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f40969a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final byte[] f40970b;

    /* JADX INFO: renamed from: c */
    public final byte[] f40971c;

    public C10022e(byte[] bArr, byte[] bArr2) {
        this.f40970b = bArr;
        this.f40971c = bArr2;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m19290a() {
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f40971c);
        if (this.f40969a.get()) {
            throw new IllegalStateException("data has been destroyed");
        }
        return bArrM2647h;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m19291b() {
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f40970b);
        if (this.f40969a.get()) {
            throw new IllegalStateException("data has been destroyed");
        }
        return bArrM2647h;
    }

    @Override // javax.security.auth.Destroyable
    public final void destroy() {
        if (this.f40969a.getAndSet(true)) {
            return;
        }
        AbstractC1064d.m2646g(this.f40970b);
        AbstractC1064d.m2646g(this.f40971c);
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.f40969a.get();
    }
}
