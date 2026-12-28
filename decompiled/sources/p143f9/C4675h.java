package p143f9;

import android.os.Looper;
import ca.ExecutorC1614l;
import p172g9.AbstractC5116s;
import p336o4.C7801h;

/* JADX INFO: renamed from: f9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C4675h {

    /* JADX INFO: renamed from: a */
    public final Object f22888a;

    /* JADX INFO: renamed from: b */
    public volatile Object f22889b;

    /* JADX INFO: renamed from: c */
    public volatile Object f22890c;

    public C4675h(Looper looper, Object obj, String str) {
        this.f22888a = new ExecutorC1614l(looper);
        AbstractC5116s.m12596f(obj, "Listener must not be null");
        this.f22889b = obj;
        AbstractC5116s.m12593c(str);
        this.f22890c = new C4674g(obj, str);
    }

    public C4675h(C7801h c7801h) {
        this.f22888a = c7801h;
    }
}
