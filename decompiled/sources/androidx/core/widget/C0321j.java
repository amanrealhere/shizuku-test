package androidx.core.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ScrollView;
import p083d4.C3861b;
import p111e4.C4176b;
import p111e4.C4179e;

/* JADX INFO: renamed from: androidx.core.widget.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0321j extends C3861b {
    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        accessibilityEvent.setClassName(ScrollView.class.getName());
        accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
        accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
        accessibilityEvent.setMaxScrollX(nestedScrollView.getScrollX());
        accessibilityEvent.setMaxScrollY(nestedScrollView.getScrollRange());
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View view, C4179e c4179e) {
        int scrollRange;
        super.onInitializeAccessibilityNodeInfo(view, c4179e);
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        c4179e.m11583f("android.widget.ScrollView");
        if (!nestedScrollView.isEnabled() || (scrollRange = nestedScrollView.getScrollRange()) <= 0) {
            return;
        }
        c4179e.m11586i(true);
        if (nestedScrollView.getScrollY() > 0) {
            c4179e.m11580b(C4176b.f21278i);
            c4179e.m11580b(C4176b.f21283n);
        }
        if (nestedScrollView.getScrollY() < scrollRange) {
            c4179e.m11580b(C4176b.f21277h);
            c4179e.m11580b(C4176b.f21285p);
        }
    }

    @Override // p083d4.C3861b
    public final boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        if (super.performAccessibilityAction(view, i11, bundle)) {
            return true;
        }
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        if (!nestedScrollView.isEnabled()) {
            return false;
        }
        int height = nestedScrollView.getHeight();
        Rect rect = new Rect();
        if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
            height = rect.height();
        }
        if (i11 != 4096) {
            if (i11 == 8192 || i11 == 16908344) {
                int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                if (iMax == nestedScrollView.getScrollY()) {
                    return false;
                }
                nestedScrollView.scrollBy(iMax - nestedScrollView.getScrollY(), nestedScrollView.getWidth() / 2, 1, false);
                return true;
            }
            if (i11 != 16908346) {
                return false;
            }
        }
        int iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
        if (iMin == nestedScrollView.getScrollY()) {
            return false;
        }
        nestedScrollView.scrollBy(iMin - nestedScrollView.getScrollY(), nestedScrollView.getWidth() / 2, 1, false);
        return true;
    }
}
