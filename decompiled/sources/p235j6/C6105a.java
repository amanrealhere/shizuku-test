package p235j6;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p258k6.AbstractC6327a;
import p522w9.AbstractC11001cd;

/* JADX INFO: renamed from: j6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6105a {

    /* JADX INFO: renamed from: d */
    public static volatile C6105a f27195d;

    /* JADX INFO: renamed from: e */
    public static final Object f27196e = new Object();

    /* JADX INFO: renamed from: c */
    public final Context f27199c;

    /* JADX INFO: renamed from: b */
    public final HashSet f27198b = new HashSet();

    /* JADX INFO: renamed from: a */
    public final HashMap f27197a = new HashMap();

    public C6105a(Context context) {
        this.f27199c = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: c */
    public static C6105a m13879c(Context context) {
        if (f27195d == null) {
            synchronized (f27196e) {
                try {
                    if (f27195d == null) {
                        f27195d = new C6105a(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f27195d;
    }

    /* JADX INFO: renamed from: a */
    public final void m13880a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f27199c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f27198b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC6106b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m13881b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new C0436e0(e2, 5);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final Object m13881b(Class cls, HashSet hashSet) {
        Object objCreate;
        HashMap map = this.f27197a;
        if (AbstractC6327a.m14184a()) {
            try {
                Trace.beginSection(AbstractC11001cd.m20352a(cls.getSimpleName()));
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objCreate = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC6106b interfaceC6106b = (InterfaceC6106b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo1244a = interfaceC6106b.mo1244a();
                if (!listMo1244a.isEmpty()) {
                    for (Class cls2 : listMo1244a) {
                        if (!map.containsKey(cls2)) {
                            m13881b(cls2, hashSet);
                        }
                    }
                }
                objCreate = interfaceC6106b.create(this.f27199c);
                hashSet.remove(cls);
                map.put(cls, objCreate);
            } catch (Throwable th3) {
                throw new C0436e0(th3, 5);
            }
        }
        Trace.endSection();
        return objCreate;
    }
}
