package p403qr;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Logger;
import p312n1.C7441d;
import p578y9.AbstractC12580pf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: qr.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8661r0 {

    /* JADX INFO: renamed from: c */
    public static final Logger f36434c = Logger.getLogger(C8661r0.class.getName());

    /* JADX INFO: renamed from: d */
    public static C8661r0 f36435d;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet f36436a = new LinkedHashSet();

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f36437b = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public static synchronized C8661r0 m17827a() {
        try {
            if (f36435d == null) {
                List<AbstractC8658q0> listM17697t = AbstractC8618d.m17697t(AbstractC8658q0.class, AbstractC8471a.m17557r(), new C7441d(8), new C8633i(6));
                f36435d = new C8661r0();
                for (AbstractC8658q0 abstractC8658q0 : listM17697t) {
                    f36434c.fine("Service loader found " + abstractC8658q0);
                    C8661r0 c8661r0 = f36435d;
                    synchronized (c8661r0) {
                        abstractC8658q0.getClass();
                        c8661r0.f36436a.add(abstractC8658q0);
                    }
                }
                f36435d.m17829c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f36435d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized AbstractC8658q0 m17828b(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.f36437b;
        AbstractC12580pf.m22112i(str, "policy");
        return (AbstractC8658q0) linkedHashMap.get(str);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m17829c() {
        this.f36437b.clear();
        for (AbstractC8658q0 abstractC8658q0 : this.f36436a) {
            String strMo13233O = abstractC8658q0.mo13233O();
            if (((AbstractC8658q0) this.f36437b.get(strMo13233O)) == null) {
                this.f36437b.put(strMo13233O, abstractC8658q0);
            }
        }
    }
}
