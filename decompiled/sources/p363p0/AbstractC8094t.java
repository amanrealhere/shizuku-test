package p363p0;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: p0.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8094t {

    /* JADX INFO: renamed from: a */
    public static final boolean f34216a = AbstractC6405j.m14274b(Build.DEVICE, "layoutlib");

    /* JADX INFO: renamed from: a */
    public static final C8086l m17178a(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt instanceof C8086l) {
                return (C8086l) childAt;
            }
        }
        C8086l c8086l = new C8086l(viewGroup.getContext());
        viewGroup.addView(c8086l);
        return c8086l;
    }

    /* JADX INFO: renamed from: b */
    public static final ViewGroup m17179b(View view) {
        Object obj = view;
        while (!(obj instanceof ViewGroup)) {
            ViewParent parent = ((View) obj).getParent();
            if (!(parent instanceof View)) {
                throw new IllegalArgumentException(("Couldn't find a valid parent for " + obj + ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?").toString());
            }
            obj = parent;
        }
        return (ViewGroup) obj;
    }
}
