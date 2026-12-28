package us;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: us.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10411k {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f41666a = AtomicReferenceFieldUpdater.newUpdater(C10411k.class, Object.class, "_cur");
    private volatile /* synthetic */ Object _cur = new C10413m(8);

    /* JADX INFO: renamed from: a */
    public final boolean m19664a(C10417q element) {
        AbstractC6405j.m14278f(element, "element");
        while (true) {
            C10413m c10413m = (C10413m) this._cur;
            int iM19668a = c10413m.m19668a(element);
            if (iM19668a == 0) {
                return true;
            }
            if (iM19668a == 1) {
                f41666a.compareAndSet(this, c10413m, c10413m.m19671d());
            } else if (iM19668a == 2) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m19665b() {
        while (true) {
            C10413m c10413m = (C10413m) this._cur;
            if (c10413m.m19669b()) {
                return;
            } else {
                f41666a.compareAndSet(this, c10413m, c10413m.m19671d());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m19666c() {
        return ((C10413m) this._cur).m19670c();
    }

    /* JADX INFO: renamed from: d */
    public final Object m19667d() {
        while (true) {
            C10413m c10413m = (C10413m) this._cur;
            Object objM19672e = c10413m.m19672e();
            if (objM19672e != C10413m.f41670f) {
                return objM19672e;
            }
            f41666a.compareAndSet(this, c10413m, c10413m.m19671d());
        }
    }
}
