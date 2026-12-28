package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.graphics.drawable.SeslRecoilDrawable;
import java.util.WeakHashMap;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p143f9.C4679l;
import p179h.AbstractC5200a;
import p436s.C9360c;
import p491v.AbstractC10578q1;
import p491v.C10505c0;
import p573y3.C12263a;

/* JADX INFO: loaded from: classes.dex */
public class SeslLinearLayoutCompat extends AbstractC10578q1 {

    /* JADX INFO: renamed from: k2 */
    public final C10505c0 f1030k2;

    /* JADX INFO: renamed from: l2 */
    public final C4679l f1031l2;

    /* JADX INFO: renamed from: m2 */
    public final C9360c f1032m2;

    public SeslLinearLayoutCompat(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: n */
    public static View m667n(View view, int i11, int i12) {
        View viewM667n = null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int[] iArr = {i11 - viewGroup.getLeft(), i12 - viewGroup.getTop()};
            for (int i13 = 0; i13 < viewGroup.getChildCount(); i13++) {
                View childAt = viewGroup.getChildAt(i13);
                if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains(iArr[0], iArr[1]) && (viewM667n = m667n(childAt, iArr[0], iArr[1])) != null) {
                    break;
                }
            }
        }
        return (viewM667n == null && view.isClickable() && view.getVisibility() == 0 && view.isEnabled()) ? view : viewM667n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getBackground() instanceof SeslRecoilDrawable) {
                C12263a.m21795a(childAt);
            }
        }
        super.dispatchDraw(canvas);
        C9360c c9360c = this.f1032m2;
        canvas.getClipBounds(c9360c.f38404k);
        c9360c.m18525a(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 66) {
            int action = keyEvent.getAction();
            C4679l c4679l = this.f1031l2;
            if (action == 0) {
                View focusedChild = getFocusedChild();
                if (focusedChild != null) {
                    c4679l.m12140M(focusedChild);
                }
            } else {
                c4679l.m12141N();
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[LOOP:0: B:26:0x004d->B:31:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0081 A[EDGE_INSN: B:52:0x0081->B:33:0x0081 BREAK  A[LOOP:0: B:26:0x004d->B:31:0x007d], SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i11;
        View childAt;
        View viewM667n;
        Drawable drawable;
        Drawable background;
        Drawable drawable2;
        int action = motionEvent.getAction();
        C4679l c4679l = this.f1031l2;
        C10505c0 c10505c0 = this.f1030k2;
        if (action == 0) {
            i11 = 0;
            while (true) {
                if (i11 < getChildCount()) {
                    childAt = null;
                    break;
                }
                childAt = getChildAt(i11);
                if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                }
                i11++;
            }
            if (childAt != null) {
                viewM667n = m667n(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
                if (viewM667n != null && viewM667n != childAt) {
                    if (viewM667n.getHeight() * viewM667n.getWidth() < ((double) (childAt.getHeight() * childAt.getWidth())) * 0.5d) {
                        viewM667n = null;
                    }
                }
            } else {
                viewM667n = null;
            }
            if (viewM667n != null) {
                drawable = (Drawable) c10505c0.f42025a;
                if (drawable != null) {
                    drawable.setState(new int[0]);
                    c10505c0.f42025a = null;
                }
                background = viewM667n.getBackground();
                c10505c0.f42025a = background;
                if (background != null) {
                    background.setState(new int[]{R.attr.state_hovered});
                }
                c4679l.m12140M(viewM667n);
            }
        } else if (action == 1) {
            drawable2 = (Drawable) c10505c0.f42025a;
            if (drawable2 != null) {
                drawable2.setState(new int[0]);
                c10505c0.f42025a = null;
            }
            c4679l.m12141N();
        } else if (action == 3) {
            Drawable drawable3 = (Drawable) c10505c0.f42025a;
            if (drawable3 != null) {
                if (drawable3 instanceof SeslRecoilDrawable) {
                    ((SeslRecoilDrawable) drawable3).setState(new int[0]);
                } else {
                    drawable3.setState(new int[0]);
                }
                c10505c0.f42025a = null;
            }
            c4679l.m12141N();
        } else if (action == 211) {
            i11 = 0;
            while (true) {
                if (i11 < getChildCount()) {
                    childAt = null;
                    break;
                }
                childAt = getChildAt(i11);
                if (new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    break;
                    break;
                }
                i11++;
            }
            if (childAt != null) {
                viewM667n = m667n(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
                if (viewM667n != null) {
                    if (viewM667n.getHeight() * viewM667n.getWidth() < ((double) (childAt.getHeight() * childAt.getWidth())) * 0.5d) {
                        viewM667n = null;
                    }
                }
            } else {
                viewM667n = null;
            }
            if (viewM667n != null) {
                drawable = (Drawable) c10505c0.f42025a;
                if (drawable != null) {
                    drawable.setState(new int[0]);
                    c10505c0.f42025a = null;
                }
                background = viewM667n.getBackground();
                c10505c0.f42025a = background;
                if (background != null) {
                    background.setState(new int[]{R.attr.state_hovered});
                }
                c4679l.m12140M(viewM667n);
            }
        } else if (action == 212) {
            drawable2 = (Drawable) c10505c0.f42025a;
            if (drawable2 != null) {
                drawable2.setState(new int[0]);
                c10505c0.f42025a = null;
            }
            c4679l.m12141N();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public C9360c getRoundedCorner() {
        return this.f1032m2;
    }

    public SeslLinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SeslLinearLayoutCompat(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int[] iArr = AbstractC5200a.f24278v;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, 0);
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i11, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        C9360c c9360c = new C9360c(context, 0);
        this.f1032m2 = c9360c;
        c9360c.m18527c(i12);
        C10505c0 c10505c0 = new C10505c0();
        c10505c0.f42025a = null;
        this.f1030k2 = c10505c0;
        this.f1031l2 = new C4679l(context);
    }
}
