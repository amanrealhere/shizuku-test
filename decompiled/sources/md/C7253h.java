package md;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p172g9.AbstractC5116s;
import r50.C8886s;
import sc.C9434a;
import sc.C9438e;
import sc.C9447n;

/* JADX INFO: renamed from: md.h */
/* JADX INFO: loaded from: classes.dex */
public final class C7253h {

    /* JADX INFO: renamed from: b */
    public static final Object f30716b = new Object();

    /* JADX INFO: renamed from: c */
    public static C7253h f30717c;

    /* JADX INFO: renamed from: a */
    public C9438e f30718a;

    /* JADX INFO: renamed from: c */
    public static C7253h m15604c() {
        C7253h c7253h;
        synchronized (f30716b) {
            AbstractC5116s.m12597g("MlKitContext has not been initialized", f30717c != null);
            c7253h = f30717c;
            AbstractC5116s.m12595e(c7253h);
        }
        return c7253h;
    }

    /* JADX INFO: renamed from: d */
    public static C7253h m15605d(Context context, Executor executor) {
        HashMap map;
        C7253h c7253h;
        synchronized (f30716b) {
            AbstractC5116s.m12597g("MlKitContext is already initialized", f30717c == null);
            C7253h c7253h2 = new C7253h();
            f30717c = c7253h2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList arrayListM18151a = new C8886s(context, new C9447n()).m18151a();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            arrayList.addAll(arrayListM18151a);
            arrayList2.add(C9434a.m18595b(context, Context.class, new Class[0]));
            arrayList2.add(C9434a.m18595b(c7253h2, C7253h.class, new Class[0]));
            C9438e c9438e = new C9438e(executor, arrayList, arrayList2);
            c7253h2.f30718a = c9438e;
            if (c9438e.f38847e.compareAndSet(null, Boolean.TRUE)) {
                synchronized (c9438e) {
                    map = new HashMap(c9438e.f38843a);
                }
                c9438e.m18598e(map, true);
            }
            c7253h = f30717c;
        }
        return c7253h;
    }

    /* JADX INFO: renamed from: a */
    public final Object m15606a(Class cls) {
        AbstractC5116s.m12597g("MlKitContext has been deleted", f30717c == this);
        AbstractC5116s.m12595e(this.f30718a);
        return this.f30718a.mo18602a(cls);
    }

    /* JADX INFO: renamed from: b */
    public final Context m15607b() {
        return (Context) m15606a(Context.class);
    }
}
