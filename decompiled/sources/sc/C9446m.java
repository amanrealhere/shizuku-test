package sc;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p581yc.InterfaceC12799a;

/* JADX INFO: renamed from: sc.m */
/* JADX INFO: loaded from: classes.dex */
public final class C9446m implements InterfaceC12799a {

    /* JADX INFO: renamed from: a */
    public volatile Set f38861a;

    /* JADX INFO: renamed from: b */
    public volatile Set f38862b;

    @Override // p581yc.InterfaceC12799a
    public final Object get() {
        if (this.f38862b == null) {
            synchronized (this) {
                try {
                    if (this.f38862b == null) {
                        this.f38862b = Collections.newSetFromMap(new ConcurrentHashMap());
                        synchronized (this) {
                            try {
                                Iterator it = this.f38861a.iterator();
                                while (it.hasNext()) {
                                    this.f38862b.add(((InterfaceC12799a) it.next()).get());
                                }
                                this.f38861a = null;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return Collections.unmodifiableSet(this.f38862b);
    }
}
