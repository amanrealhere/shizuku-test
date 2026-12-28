package androidx.fragment.app;

import android.util.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C6415t;

/* JADX INFO: renamed from: androidx.fragment.app.v */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0502v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2082a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2083b;

    public /* synthetic */ RunnableC0502v(int i11, Object obj) {
        this.f2082a = i11;
        this.f2083b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f2082a;
        Object obj = this.f2083b;
        switch (i11) {
            case 0:
                Fragment fragment = (Fragment) obj;
                C0516z1 c0516z1 = fragment.mViewLifecycleOwner;
                c0516z1.f2106e.m11375b(fragment.mSavedViewRegistryState);
                fragment.mSavedViewRegistryState = null;
                return;
            case 1:
                Function0 function0 = (Function0) ((C6415t) obj).f28155a;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 2:
                C0471n c0471n = (C0471n) obj;
                if (AbstractC0441f1.m1276J(2)) {
                    Log.v("FragmentManager", "Transition for all operations has completed");
                }
                Iterator it = c0471n.f1997c.iterator();
                while (it.hasNext()) {
                    ((C0475o) it.next()).f1916a.m1381c(c0471n);
                }
                return;
            case 3:
                AbstractC0489r1.m1430a(4, (ArrayList) obj);
                return;
            default:
                Iterator it2 = ((AbstractC0441f1) obj).f1883n.iterator();
                if (it2.hasNext()) {
                    throw AbstractC2834b.m8490g(it2);
                }
                return;
        }
    }
}
