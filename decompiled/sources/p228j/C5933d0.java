package p228j;

import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import p449t.C9606d;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: j.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5933d0 extends ContentFrameLayout {

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ LayoutInflaterFactory2C5937f0 f26574M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5933d0(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0, C9606d c9606d) {
        super(c9606d);
        this.f26574M = layoutInflaterFactory2C5937f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f26574M.m13604u(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x2 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            if (x2 < -5 || y6 < -5 || x2 > getWidth() + 5 || y6 > getHeight() + 5) {
                LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = this.f26574M;
                layoutInflaterFactory2C5937f0.m13603s(layoutInflaterFactory2C5937f0.m13609z(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i11) {
        setBackgroundDrawable(AbstractC11227oc.m20516a(getContext(), i11));
    }
}
