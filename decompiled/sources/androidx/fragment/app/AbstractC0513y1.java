package androidx.fragment.app;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import j20.C6010m;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;

/* JADX INFO: renamed from: androidx.fragment.app.y1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0513y1 {
    /* JADX INFO: renamed from: f */
    public static void m1473f(View view, List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (list.get(i11) == view) {
                return;
            }
        }
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        if (AbstractC3880h0.m11274d(view) != null) {
            list.add(view);
        }
        for (int i12 = size; i12 < list.size(); i12++) {
            View view2 = (View) list.get(i12);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = viewGroup.getChildAt(i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            if (AbstractC3880h0.m11274d(childAt) == null) {
                                break;
                            }
                            list.add(childAt);
                            break;
                        } else if (list.get(i14) == childAt) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m1474j(Rect rect, View view) {
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset(-view2.getScrollX(), -view2.getScrollY());
                view2.getMatrix().mapRect(rectF);
                rectF.offset(view2.getLeft(), view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset(iArr[0], iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1475k(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo1452a(View view, Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo1453b(Object obj, ArrayList arrayList);

    /* JADX INFO: renamed from: c */
    public void mo1476c(Object obj) {
    }

    /* JADX INFO: renamed from: d */
    public void mo1477d(Object obj, RunnableC0467m runnableC0467m) {
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo1454e(ViewGroup viewGroup, Object obj);

    /* JADX INFO: renamed from: g */
    public abstract boolean mo1455g(Object obj);

    /* JADX INFO: renamed from: h */
    public abstract Object mo1456h(Object obj);

    /* JADX INFO: renamed from: i */
    public Object mo1478i(ViewGroup viewGroup, Object obj) {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public abstract boolean mo1457l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo1458m(Object obj);

    /* JADX INFO: renamed from: n */
    public abstract Object mo1459n(Object obj, Object obj2, Object obj3);

    /* JADX INFO: renamed from: o */
    public abstract Object mo1460o(Object obj, Object obj2);

    /* JADX INFO: renamed from: p */
    public abstract void mo1461p(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: q */
    public abstract void mo1462q(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    /* JADX INFO: renamed from: r */
    public void mo1479r(Object obj, float f11) {
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo1463s(View view, Object obj);

    /* JADX INFO: renamed from: t */
    public abstract void mo1464t(Object obj, Rect rect);

    /* JADX INFO: renamed from: u */
    public abstract void mo1465u(Fragment fragment, Object obj, C6010m c6010m, Runnable runnable);

    /* JADX INFO: renamed from: v */
    public void mo1480v(Object obj, C6010m c6010m, RunnableC0502v runnableC0502v, Runnable runnable) {
        ((RunnableC0455j) runnable).run();
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo1466w(Object obj, View view, ArrayList arrayList);

    /* JADX INFO: renamed from: x */
    public abstract void mo1467x(Object obj, ArrayList arrayList, ArrayList arrayList2);

    /* JADX INFO: renamed from: y */
    public abstract Object mo1468y(Object obj);
}
