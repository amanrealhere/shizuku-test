package md;

import java.util.HashMap;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: md.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7250e {

    /* JADX INFO: renamed from: a */
    public final HashMap f30712a;

    public AbstractC7250e() {
        this.f30712a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public void mo15598a(AbstractC7250e from) {
        AbstractC6405j.m14278f(from, "from");
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo15599b(Object obj);

    /* JADX INFO: renamed from: c */
    public Object m15600c(Object obj) {
        synchronized (this.f30712a) {
            try {
                if (this.f30712a.containsKey(obj)) {
                    return this.f30712a.get(obj);
                }
                Object objMo15599b = mo15599b(obj);
                this.f30712a.put(obj, objMo15599b);
                return objMo15599b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AbstractC7250e(HashMap map) {
        this.f30712a = map;
    }
}
