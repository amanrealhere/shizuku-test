package p578y9;

import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.widget.InterfaceC0322j0;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.AbstractC6405j;
import md.C7247b;
import p546xa.AbstractC11977g0;
import p579ya.C12760a;
import za.C13071b;
import za.C13072c;
import za.InterfaceC13073d;

/* JADX INFO: renamed from: y9.ge */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12418ge {
    /* JADX INFO: renamed from: a */
    public static void m21936a(AbstractC11977g0 abstractC11977g0, InterfaceC0322j0 interfaceC0322j0) {
        synchronized (C12760a.f47187Y) {
            try {
                WeakHashMap weakHashMap = C12760a.f47185Q;
                weakHashMap.remove(abstractC11977g0);
                Set setEntrySet = weakHashMap.entrySet();
                AbstractC6405j.m14277e(setEntrySet, "<get-entries>(...)");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry it2 = (Map.Entry) it.next();
                    AbstractC6405j.m14278f(it2, "it");
                    if (((WeakReference) it2.getValue()).get() == null) {
                        it.remove();
                    }
                }
                C12760a c12760a = (C12760a) C12760a.f47186X.remove(abstractC11977g0);
                if (c12760a != null) {
                    c12760a.dispose();
                }
                if (interfaceC0322j0 != null) {
                    Set setEntrySet2 = weakHashMap.entrySet();
                    AbstractC6405j.m14277e(setEntrySet2, "<get-entries>(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : setEntrySet2) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (((View) entry.getKey()).isAttachedToWindow() && ((WeakReference) entry.getValue()).get() == interfaceC0322j0) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        C12760a c12760a2 = (C12760a) C12760a.f47184M.remove(interfaceC0322j0);
                        if (c12760a2 != null) {
                            Log.i("FloatingScrollManager", "clearInstance disposing manager for scrollableView=" + interfaceC0322j0.hashCode() + ", floatingLayout=" + abstractC11977g0);
                        }
                        if (c12760a2 != null) {
                            c12760a2.dispose();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C12760a m21937b(FrameLayout frameLayout) {
        WeakHashMap weakHashMap = C12760a.f47186X;
        Object c12760a = weakHashMap.get(frameLayout);
        if (c12760a == null) {
            Log.i("FloatingScrollManager", "getFallbackInstance new noop manager for floatingLayout=" + frameLayout);
            c12760a = new C12760a(new C7247b(21));
            weakHashMap.put(frameLayout, c12760a);
        }
        return (C12760a) c12760a;
    }

    /* JADX INFO: renamed from: c */
    public static C12760a m21938c(FrameLayout frameLayout, InterfaceC0322j0 interfaceC0322j0, InterfaceC13073d interfaceC13073d) {
        C12760a c12760a;
        C12760a c12760aM21937b;
        if (interfaceC0322j0 == null) {
            Log.i("FloatingScrollManager", "getInstance scrollableView=null, using fallback. floatingLayout=" + frameLayout);
            synchronized (C12760a.f47187Y) {
                c12760aM21937b = m21937b(frameLayout);
            }
            return c12760aM21937b;
        }
        synchronized (C12760a.f47187Y) {
            try {
                C12760a.f47185Q.put(frameLayout, new WeakReference(interfaceC0322j0));
                WeakHashMap weakHashMap = C12760a.f47184M;
                Object c12760a2 = weakHashMap.get(interfaceC0322j0);
                if (c12760a2 == null) {
                    if (interfaceC0322j0 instanceof RecyclerView) {
                        interfaceC13073d = new C13072c((RecyclerView) interfaceC0322j0);
                    } else if (interfaceC0322j0 instanceof NestedScrollView) {
                        interfaceC13073d = new C13071b((NestedScrollView) interfaceC0322j0);
                    }
                    StringBuilder sb2 = new StringBuilder("getInstance new manager floatingLayout=");
                    sb2.append(frameLayout);
                    sb2.append(" scrollableView=");
                    sb2.append(interfaceC0322j0.hashCode());
                    sb2.append('(');
                    sb2.append(interfaceC0322j0.getClass().getSimpleName());
                    sb2.append(") adapter=");
                    sb2.append(interfaceC13073d != null ? interfaceC13073d.getClass().getSimpleName() : "none(fallback)");
                    Log.i("FloatingScrollManager", sb2.toString());
                    c12760a2 = interfaceC13073d != null ? new C12760a(interfaceC13073d) : m21937b(frameLayout);
                    weakHashMap.put(interfaceC0322j0, c12760a2);
                }
                c12760a = (C12760a) c12760a2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12760a;
    }
}
