package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p279l6.C6643m;

/* JADX INFO: renamed from: androidx.fragment.app.r1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0489r1 {

    /* JADX INFO: renamed from: a */
    public static final C0507w1 f2061a = new C0507w1();

    /* JADX INFO: renamed from: b */
    public static final AbstractC0513y1 f2062b;

    static {
        AbstractC0513y1 abstractC0513y1 = null;
        try {
            abstractC0513y1 = (AbstractC0513y1) C6643m.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f2062b = abstractC0513y1;
    }

    /* JADX INFO: renamed from: a */
    public static final void m1430a(int i11, ArrayList views) {
        AbstractC6405j.m14278f(views, "views");
        Iterator it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i11);
        }
    }
}
