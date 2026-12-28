package p279l6;

import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p600z.C12935e;

/* JADX INFO: renamed from: l6.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6655y {

    /* JADX INFO: renamed from: a */
    public static final C6620a f29034a;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal f29035b;

    /* JADX INFO: renamed from: c */
    public static final ArrayList f29036c;

    static {
        C6620a c6620a = new C6620a();
        c6620a.f28929x2 = false;
        c6620a.m14699W(new C6634h(2));
        c6620a.m14699W(new C6630f());
        c6620a.m14699W(new C6634h(1));
        f29034a = c6620a;
        f29035b = new ThreadLocal();
        f29036c = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static void m14740a(ViewGroup viewGroup, AbstractC6651u abstractC6651u) {
        ArrayList arrayList = f29036c;
        if (arrayList.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        arrayList.add(viewGroup);
        if (abstractC6651u == null) {
            abstractC6651u = f29034a;
        }
        AbstractC6651u abstractC6651uClone = abstractC6651u.clone();
        m14742c(viewGroup, abstractC6651uClone);
        viewGroup.setTag(R.id.transition_current_scene, null);
        ViewTreeObserverOnPreDrawListenerC6654x viewTreeObserverOnPreDrawListenerC6654x = new ViewTreeObserverOnPreDrawListenerC6654x();
        viewTreeObserverOnPreDrawListenerC6654x.f29032a = abstractC6651uClone;
        viewTreeObserverOnPreDrawListenerC6654x.f29033b = viewGroup;
        viewGroup.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC6654x);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC6654x);
    }

    /* JADX INFO: renamed from: b */
    public static C12935e m14741b() {
        C12935e c12935e;
        ThreadLocal threadLocal = f29035b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (c12935e = (C12935e) weakReference.get()) != null) {
            return c12935e;
        }
        C12935e c12935e2 = new C12935e(0);
        threadLocal.set(new WeakReference(c12935e2));
        return c12935e2;
    }

    /* JADX INFO: renamed from: c */
    public static void m14742c(ViewGroup viewGroup, AbstractC6651u abstractC6651u) {
        ArrayList arrayList = (ArrayList) m14741b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC6651u) it.next()).mo14685H(viewGroup);
            }
        }
        if (abstractC6651u != null) {
            abstractC6651u.m14734i(viewGroup, true);
        }
        if (viewGroup.getTag(R.id.transition_current_scene) != null) {
            throw new ClassCastException();
        }
    }
}
