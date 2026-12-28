package et;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7340w;
import p500v9.C10736h;

/* JADX INFO: renamed from: et.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4298b {
    private volatile /* synthetic */ Object current = C7340w.f30922a;

    static {
        AtomicReferenceFieldUpdater.newUpdater(C4298b.class, Object.class, "current");
    }

    /* JADX INFO: renamed from: a */
    public final Object m11761a(C10736h key) {
        AbstractC6405j.m14278f(key, "key");
        return ((Map) this.current).get(key);
    }
}
