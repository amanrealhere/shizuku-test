package androidx.lifecycle;

import android.os.Looper;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.Map;
import p012ab.RunnableC0209u;
import p515w.C10889a;
import p537x.C11579d;
import p537x.C11581f;

/* JADX INFO: renamed from: androidx.lifecycle.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0530e0 {

    /* JADX INFO: renamed from: k */
    public static final Object f2134k = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f2135a;

    /* JADX INFO: renamed from: b */
    public final C11581f f2136b;

    /* JADX INFO: renamed from: c */
    public int f2137c;

    /* JADX INFO: renamed from: d */
    public boolean f2138d;

    /* JADX INFO: renamed from: e */
    public volatile Object f2139e;

    /* JADX INFO: renamed from: f */
    public volatile Object f2140f;

    /* JADX INFO: renamed from: g */
    public int f2141g;

    /* JADX INFO: renamed from: h */
    public boolean f2142h;

    /* JADX INFO: renamed from: i */
    public boolean f2143i;

    /* JADX INFO: renamed from: j */
    public final RunnableC0209u f2144j;

    public AbstractC0530e0(Object obj) {
        this.f2135a = new Object();
        this.f2136b = new C11581f();
        this.f2137c = 0;
        this.f2140f = f2134k;
        this.f2144j = new RunnableC0209u(6, this);
        this.f2139e = obj;
        this.f2141g = 0;
    }

    /* JADX INFO: renamed from: a */
    public static void m1498a(String str) {
        C10889a.m20283a().f43423a.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC2834b.m8493j("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1499b(AbstractC0527d0 abstractC0527d0) {
        if (abstractC0527d0.f2131b) {
            if (!abstractC0527d0.mo1487c()) {
                abstractC0527d0.m1495a(false);
                return;
            }
            int i11 = abstractC0527d0.f2132c;
            int i12 = this.f2141g;
            if (i11 >= i12) {
                return;
            }
            abstractC0527d0.f2132c = i12;
            abstractC0527d0.f2130a.mo1263a(this.f2139e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1500c(AbstractC0527d0 abstractC0527d0) {
        if (this.f2142h) {
            this.f2143i = true;
            return;
        }
        this.f2142h = true;
        do {
            this.f2143i = false;
            if (abstractC0527d0 != null) {
                m1499b(abstractC0527d0);
                abstractC0527d0 = null;
            } else {
                C11581f c11581f = this.f2136b;
                c11581f.getClass();
                C11579d c11579d = new C11579d(c11581f);
                c11581f.f44816c.put(c11579d, Boolean.FALSE);
                while (c11579d.hasNext()) {
                    m1499b((AbstractC0527d0) ((Map.Entry) c11579d.next()).getValue());
                    if (this.f2143i) {
                        break;
                    }
                }
            }
        } while (this.f2143i);
        this.f2142h = false;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo1501d(Object obj);

    public AbstractC0530e0() {
        this.f2135a = new Object();
        this.f2136b = new C11581f();
        this.f2137c = 0;
        Object obj = f2134k;
        this.f2140f = obj;
        this.f2144j = new RunnableC0209u(6, this);
        this.f2139e = obj;
        this.f2141g = -1;
    }
}
