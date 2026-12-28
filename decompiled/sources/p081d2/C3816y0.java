package p081d2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.HashMap;
import java.util.Iterator;
import p042c2.C1433h0;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: d2.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3816y0 extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final HashMap f20301a;

    /* JADX INFO: renamed from: b */
    public final HashMap f20302b;

    public C3816y0(Context context) {
        super(context);
        setClipChildren(false);
        this.f20301a = new HashMap();
        this.f20302b = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<Object, C1433h0> getHolderToLayoutNode() {
        return this.f20301a;
    }

    public final HashMap<C1433h0, Object> getLayoutNodeToHolder() {
        return this.f20302b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Iterator it = this.f20301a.keySet().iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            AbstractC12687ve.m22202a("widthMeasureSpec should be EXACTLY");
            throw null;
        }
        if (View.MeasureSpec.getMode(i12) != 1073741824) {
            AbstractC12687ve.m22202a("heightMeasureSpec should be EXACTLY");
            throw null;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i11), View.MeasureSpec.getSize(i12));
        Iterator it = this.f20301a.keySet().iterator();
        if (it.hasNext()) {
            throw AbstractC2834b.m8490g(it);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C1433h0 c1433h0 = (C1433h0) this.f20301a.get(childAt);
            if (childAt.isLayoutRequested() && c1433h0 != null) {
                C1433h0.m3144T(c1433h0, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
