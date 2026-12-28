package br;

import android.content.Context;
import java.io.Closeable;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p035bp.C1187d;
import p099dq.AbstractC4012c;
import p127eq.AbstractC4292d;
import p244jq.AbstractC6185e;
import p513vy.C10852a0;
import p513vy.C10869j;

/* JADX INFO: renamed from: br.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1195a implements Closeable {

    /* JADX INFO: renamed from: a */
    public final Context f5082a;

    /* JADX INFO: renamed from: b */
    public final C1187d f5083b;

    public C1195a(Context context, C1187d c1187d) {
        this.f5082a = context;
        this.f5083b = c1187d;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C10852a0 c10852a0;
        C10852a0 c10852a1;
        C10869j c10869j;
        AbstractC6185e.f27522e.set(true);
        Object obj = AbstractC6185e.f27520c;
        synchronized (obj) {
            c10852a0 = AbstractC6185e.f27521d;
        }
        if (c10852a0 != null) {
            synchronized (obj) {
                c10852a1 = AbstractC6185e.f27521d;
            }
            if (c10852a1 != null && (c10869j = c10852a1.f43202b) != null) {
                c10869j.m20249a();
            }
            AbstractC4012c.m11451c("OhttpSharedHttpClient", "Evicted idle OHTTP relay connections");
        }
        C6866o c6866o = AbstractC4292d.f21549b;
        if (c6866o.mo429b()) {
            ((C10869j) c6866o.getValue()).m20249a();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1195a)) {
            return false;
        }
        C1195a c1195a = (C1195a) obj;
        return AbstractC6405j.m14274b(this.f5082a, c1195a.f5082a) && AbstractC6405j.m14274b(this.f5083b, c1195a.f5083b);
    }

    public final int hashCode() {
        return this.f5083b.hashCode() + (this.f5082a.hashCode() * 31);
    }

    public final String toString() {
        return "CoreInfrastructure(context=" + this.f5082a + ", config=" + this.f5083b + ")";
    }
}
