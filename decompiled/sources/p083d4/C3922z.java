package p083d4;

import android.graphics.Rect;
import android.graphics.Region;
import android.util.ArrayMap;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;

/* JADX INFO: renamed from: d4.z */
/* JADX INFO: loaded from: classes.dex */
public final class C3922z extends TouchDelegate {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f20509c = 0;

    /* JADX INFO: renamed from: a */
    public final HashSet f20510a;

    /* JADX INFO: renamed from: b */
    public final View f20511b;

    public C3922z(View view) {
        super(new Rect(), view);
        this.f20510a = new HashSet();
        this.f20511b = view;
    }

    /* JADX INFO: renamed from: b */
    public static Rect m11348b(View view, View view2) {
        Rect rect = new Rect(0, 0, view2.getWidth(), view2.getHeight());
        Rect rect2 = new Rect();
        while (!view2.equals(view)) {
            view2.getHitRect(rect2);
            rect.left += rect2.left;
            rect.right += rect2.left;
            rect.top += rect2.top;
            rect.bottom += rect2.top;
            Object parent = view2.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
        }
        if (view2.equals(view)) {
            return rect;
        }
        throw new C3920y("TouchTargetDelegate's delegateView must be child of anchorView");
    }

    /* JADX INFO: renamed from: a */
    public final void m11349a(View view, C3918x c3918x) {
        try {
            Rect rectM11348b = m11348b(this.f20511b, view);
            if (c3918x != null) {
                rectM11348b.left -= c3918x.f20505c;
                rectM11348b.top -= c3918x.f20503a;
                rectM11348b.right += c3918x.f20506d;
                rectM11348b.bottom += c3918x.f20504b;
            }
            this.f20510a.add(new C3916w(rectM11348b, view));
        } catch (C3920y e2) {
            Log.w("SeslTouchTargetDelegate", "delegateView must be child of anchorView");
            e2.printStackTrace();
        }
    }

    @Override // android.view.TouchDelegate
    public final AccessibilityNodeInfo.TouchDelegateInfo getTouchDelegateInfo() {
        Log.i("SeslTouchTargetDelegate", "SeslTouchTargetDelegate does not support accessibility because it cannot support multi-touch delegation with AOSP View");
        ArrayMap arrayMap = new ArrayMap(1);
        arrayMap.put(new Region(), this.f20511b);
        return new AccessibilityNodeInfo.TouchDelegateInfo(arrayMap);
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        for (C3916w c3916w : this.f20510a) {
            if (c3916w.f20497a.getParent() == null) {
                Log.w("SeslTouchTargetDelegate", "delegate view(" + c3916w.f20497a + ")'s getParent() is null");
            } else if (c3916w.onTouchEvent(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchExplorationHoverEvent(MotionEvent motionEvent) {
        Log.i("SeslTouchTargetDelegate", "SeslTouchTargetDelegate does not support accessibility because it cannot support multi-touch delegation with AOSP View");
        return false;
    }
}
