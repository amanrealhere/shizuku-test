package androidx.fragment.app;

import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: androidx.fragment.app.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0437e1 implements InterfaceC0429c1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0441f1 f1848a;

    public C0437e1(AbstractC0441f1 abstractC0441f1) {
        this.f1848a = abstractC0441f1;
    }

    @Override // androidx.fragment.app.InterfaceC0429c1
    /* JADX INFO: renamed from: a */
    public final boolean mo1249a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC0441f1 abstractC0441f1 = this.f1848a;
        ArrayList arrayList3 = abstractC0441f1.f1883n;
        if (AbstractC0441f1.m1276J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + abstractC0441f1.f1870a);
        }
        boolean zM1293R = false;
        if (abstractC0441f1.f1873d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
        } else {
            C0419a c0419a = (C0419a) AbstractC2834b.m8491h(1, abstractC0441f1.f1873d);
            abstractC0441f1.f1877h = c0419a;
            Iterator it = c0419a.f1777a.iterator();
            while (it.hasNext()) {
                Fragment fragment = ((C0485q1) it.next()).f2050b;
                if (fragment != null) {
                    fragment.mTransitioning = true;
                }
            }
            zM1293R = abstractC0441f1.m1293R(arrayList, arrayList2, -1, 0);
        }
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(AbstractC0441f1.m1275E((C0419a) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return zM1293R;
    }
}
