package p081d2;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;
import p299m1.AbstractC7041c;
import p299m1.InterfaceC7062n;

/* JADX INFO: renamed from: d2.i1 */
/* JADX INFO: loaded from: classes.dex */
public class C3756i1 extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public boolean f20041a;

    public C3756i1(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    public final void m11086a(InterfaceC7062n interfaceC7062n, C3733c2 c3733c2, long j11) {
        super.drawChild(AbstractC7041c.m15258a(interfaceC7062n), c3733c2, j11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int childCount = super.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            AbstractC6405j.m14276d(childAt, "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            if (((C3733c2) childAt).f19938H) {
                this.f20041a = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.f20041a = false;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        if (this.f20041a) {
            return super.getChildCount();
        }
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
