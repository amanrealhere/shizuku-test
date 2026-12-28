package p491v;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: v.h1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10533h1 {

    /* JADX INFO: renamed from: a */
    public static final Method f42067a;

    /* JADX INFO: renamed from: b */
    public static final Method f42068b;

    /* JADX INFO: renamed from: c */
    public static final Method f42069c;

    /* JADX INFO: renamed from: d */
    public static final boolean f42070d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f42067a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f42068b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f42069c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f42070d = true;
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        }
    }
}
